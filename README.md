# Kiara DB

Search in-memory Java data by any combination of fields, with typo correction and
type-ahead. No composite indexes to design. Java 8+, Apache 2.0.

[![Maven Central](https://img.shields.io/maven-central/v/com.kapoorlabs/kiara)](https://central.sonatype.com/artifact/com.kapoorlabs/kiara)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue)](./LICENSE)

```xml
<dependency>
  <groupId>com.kapoorlabs</groupId>
  <artifactId>kiara</artifactId>
  <version>2.0.16</version>
</dependency>
```

- Live demo (TypeScript port, runs in the browser): https://kapoor-labs.github.io/kiara-demo/
- TypeScript / npm: https://github.com/kapoorlabs/kiara-ts
- Spring Boot example: https://github.com/kapoorlabs/kiara-demo
- Paper: [Efficient Storage and Retrieval of In-Memory Static Data](https://doi.org/10.22059/jac.2020.76227)

[![Typo correction and combined filters in the live demo](./doc/images/demo.gif)](https://kapoor-labs.github.io/kiara-demo/)

## Guide

This README explains how to use Kiara DB from scratch, then walks through its advanced capabilities.

Kiara DB is designed for fast in-memory search across many combinations of fields without building composite indexes.

---

## Table of Contents

1. [What Kiara DB Is](#1-what-kiara-db-is)
2. [When to Use It (and When Not To)](#2-when-to-use-it-and-when-not-to)
3. [Quick Start (10 Minutes)](#3-quick-start-10-minutes)
4. [Core Concepts](#4-core-concepts)
5. [Data Modeling](#5-data-modeling)
6. [Loading Data](#6-loading-data)
7. [Querying Data](#7-querying-data)
8. [Type-Ahead / Text Prediction](#8-type-ahead--text-prediction)
9. [Runtime Hierarchical Config Rules](#9-runtime-hierarchical-config-rules)
10. [Performance Characteristics](#10-performance-characteristics)
11. [Memory Optimization Techniques](#11-memory-optimization-techniques)
12. [Scaling Approach](#12-scaling-approach)
13. [Troubleshooting and Practical Notes](#13-troubleshooting-and-practical-notes)
14. [Useful References](#14-useful-references)

---

## 1) What Kiara DB Is

Kiara DB is a Java in-memory, read-only NoSQL data store built around trie-based indexing.

### Key idea
- You can query by many combinations of fields without manually creating composite indexes.
- Query performance is designed to be stable with respect to total database size, and more dependent on:
  - Number of search conditions
  - Number of records returned

### Core tradeoff
- Kiara operates on static/read-mostly data.
- If data changes, the common pattern is to rebuild and reload the in-memory store.

---

## 2) When to Use It (and When Not To)

### Great fit
- Read-heavy, low-mutation workloads
- Fast filtering/search over many key combinations
- In-memory services where response time matters
- Type-ahead / keyword suggestion use cases
- Rule/config engines where best or minimum match is needed

### Not ideal
- High-frequency transactional writes
- Workloads requiring built-in durable persistence
- Strongly relational use cases needing joins between entities

---

## 3) Quick Start (10 Minutes)

### 3.1 Prerequisites

- Java 8 or later. Dependency snippets for Maven and Gradle are below.

See [CONTRIBUTING.md](./CONTRIBUTING.md) to build the project or cut a release.

### 3.2 Add the dependency

**Maven:**

```xml
<dependency>
  <groupId>com.kapoorlabs</groupId>
  <artifactId>kiara</artifactId>
  <version>2.0.16</version>
</dependency>
```

**Gradle:**

```groovy
implementation 'com.kapoorlabs:kiara:2.0.16'
```

Check the [Maven Central badge](https://central.sonatype.com/artifact/com.kapoorlabs/kiara) above or the [GitHub releases](https://github.com/kapoorlabs/kiara/releases) page for the latest version.

### 3.3 A complete, runnable example

This single file compiles and runs as-is — no Lombok, no external data files.
Copy it, add the dependency, and run. Note the JavaBean shape: Kiara reads
records through `get<Field>()` getters and rebuilds result POJOs through
`set<Field>()` setters, so fields need both.

```java
import com.kapoorlabs.kiara.domain.Condition;
import com.kapoorlabs.kiara.domain.Operator;
import com.kapoorlabs.kiara.domain.Store;
import com.kapoorlabs.kiara.exception.LoadDataException;
import com.kapoorlabs.kiara.loader.StoreLoader;
import com.kapoorlabs.kiara.search.StoreSearch;

import java.util.LinkedList;
import java.util.List;

public class QuickStart {

    // JavaBean POJO: getters for loading, setters for result reconstruction.
    // (Lombok @Data generates exactly this, but is not required.)
    public static class Airport {
        private String country;
        private String state;
        private String city;
        private String airportCode;

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getAirportCode() { return airportCode; }
        public void setAirportCode(String airportCode) { this.airportCode = airportCode; }
    }

    public static void main(String[] args) throws LoadDataException {
        // 1. Create a store for your POJO type.
        Store<Airport> airportStore = new Store<>(Airport.class);

        // 2. Load records, then seal the store for searching.
        StoreLoader<Airport> storeLoader = new StoreLoader<>(airportStore);
        storeLoader.loadTable(row("US", "FL", "Miami", "MIA"));
        storeLoader.loadTable(row("US", "NY", "New York", "JFK"));
        storeLoader.loadTable(row("US", "CA", "San Francisco", "SFO"));
        storeLoader.prepareForSearch();

        // 3. Query by any combination of fields — no indexes to design.
        StoreSearch storeSearch = new StoreSearch();
        List<Condition> conditions = new LinkedList<>();
        conditions.add(new Condition("country", Operator.EQUAL, "US"));
        conditions.add(new Condition("state", Operator.EQUAL, "FL"));

        List<Airport> result = storeSearch.query(airportStore, conditions);
        result.forEach(a -> System.out.println(a.getAirportCode())); // MIA
    }

    private static Airport row(String country, String state, String city, String code) {
        Airport a = new Airport();
        a.setCountry(country);
        a.setState(state);
        a.setCity(city);
        a.setAirportCode(code);
        return a;
    }
}
```

You now have a working in-memory searchable store. The sections below cover the
rest — complex field types, projections, typo correction, and type-ahead.

---

## 4) Core Concepts

### Store
- `Store<T>` is the in-memory dataset for a POJO schema.

### Loader
- `StoreLoader<T>` ingests records into the store.
- Call `prepareForSearch()` once loading is complete. This builds the search
  structures (tries and inverted indexes) and is the expensive step — do it
  once, after all rows are loaded.

### Search
- `StoreSearch` executes declarative conditions.
- `KeywordSearch` executes keyword queries with typo correction (see sections 8 and 9).

### Data model style
- Non-relational data-store collections (POJO-based)
- Design favors denormalized, query-optimized structures

---

## 5) Data Modeling

Kiara supports simple and annotation-driven complex field representations.

### 5.1 Simple data types
- Primitives: `byte`, `short`, `char`, `int`, `long`, `float`, `double`
- Boxed: `Byte`, `Short`, `Character`, `Integer`, `Long`, `Float`, `Double`
- `String`, `boolean`

### 5.2 Complex types via annotations (string-backed)

> **Note on dates:** all date/time handling is string-backed. There is no
> `LocalDate`/`Instant` field support — store dates as `String` and annotate
> them with the matching format.

| Category | Annotations |
|---|---|
| Date/time | `@DateFormat`, `@DateTimeFormat` |
| Ranges | `@NumericRange`, `@DateRange`, `@DateTimeRange` |
| Lists | `@CommaSeperatedStrings`, `@CommaSeperatedNumbers`, `@CommaSeperatedDates`, `@CommaSeperatedDateTimes`, `@CommaSeperatedDateRanges`, `@CommaSeperatedDateTimeRanges`, `@CommaSeperatedNumericRanges` |
| Search-assist | `@Predictable` (type-ahead dictionary), `@OneEditAway` (typo correction), `@StemmedIndex` (keyword stemming), `@CaseInsensitive` (case-insensitive matching) |
| Index control | `@IgnoreIndex` (exclude a field from indexing) |

> **Spelling warning:** the list annotations are really spelled `Seperated`
> (not `Separated`) in the published API. `@CommaSeparatedStrings` will not
> compile — copy the names from this table.

Example:

```java
@DateFormat(value = "MM/dd/yy")
private String bookingDate;

@NumericRange
private String seatRange;

@CommaSeperatedStrings
private String tags;

@OneEditAway
private String airportName;
```

---

## 6) Loading Data

Recommended loading workflow:

1. Instantiate `Store<T>`
2. Instantiate `StoreLoader<T>`
3. Call `loadTable(record)` for each input row
4. Call `prepareForSearch()`

If data changes at runtime, rebuild/reload the store from source-of-truth data.

---

## 7) Querying Data

### 7.1 Condition shape
Each condition uses:
- Field name
- Operator
- Value (or list/range depending on operator)

```java
new Condition("city", Operator.EQUAL, "NYC");
```

### 7.2 Result styles

**A) Full POJO result**

```java
List<Airport> result = storeSearch.query(airportStore, conditions);
```

**B) Selected fields only**

```java
Set<String> filterSet = new HashSet<>();
filterSet.add("airportName");
filterSet.add("city");

List<Map<String, String>> result = storeSearch.query(airportStore, conditions, filterSet);
```

Use selected fields when returning large result sets to reduce payload and parsing overhead.

### 7.3 All operators

`EQUAL`, `NOT_EQUAL`, `LESS_THAN`, `LESS_THAN_EQUAL`, `GREATER_THAN`,
`GREATER_THAN_EQUAL`, `BETWEEN`, `CONTAINS_EITHER`, `CONTAINS_ALL`,
`CONTAINS_EITHER_INCLUDING_NULL`, `NOT_CONTAINS`

`CONTAINS_EITHER` / `CONTAINS_ALL` / `NOT_CONTAINS` target list-like
(`@CommaSeperated*`) fields; `CONTAINS_EITHER_INCLUDING_NULL` also matches
rows where the field is null.

Examples:

```java
conditions.add(new Condition("state", Operator.EQUAL, new String[]{"FL", "NY", "MA"}));
conditions.add(new Condition("age", Operator.BETWEEN, 21, 30));
conditions.add(new Condition("bookingDate", Operator.EQUAL, "12/24/25")); // string-backed date, @DateFormat("MM/dd/yy")
conditions.add(new Condition("authors", Operator.CONTAINS_EITHER, "Author A,Author B"));
```

---

## 8) Type-Ahead / Text Prediction

Kiara supports text prediction by building a prediction trie from fields marked `@Predictable`.

Example model:

```java
@Data // Lombok — or write the getters yourself; Lombok is not required by Kiara
public class Airport {
  @Predictable private String airportCode;
  @Predictable private String airportName;
  @Predictable private String countryName;
}
```

Prediction call pattern — the trie lives on the store itself
(`Store.getSpellCheckTrie()`):

```java
List<String> predictions = SpellCheckUtil.getTextPredictions(
    searchString,
    airportStore.getSpellCheckTrie(),
    topNMatches
);
```

This is suitable for instant search bars and auto-complete UX.

For *correcting* mistyped keywords rather than predicting completions, use
`KeywordSearch` against a store whose `@OneEditAway` fields hold the keywords
you want matched. Keyword search treats each field's **value as a whole
keyword** — keep keyword-style values to a single token per field — splits the
query on spaces, and matches each keyword against the field values, falling
back to one-edit correction through the spell-check trie:

```java
KeywordSearch keywordSearch = new KeywordSearch(10);
// "Miam" is corrected to "Miami", then matched against the config store below
KeywordSearchResult<Config> result =
    keywordSearch.getMinimumMatch("US Miam American", configStore);
```

For free-text search inside longer strings, use the structured conditions from
[section 7](#7-querying-data) instead — keyword search is built for the
config-rule pattern in the next section, where this example is worked through.

---

## 9) Runtime Hierarchical Config Rules

A practical pattern shown in the docs is hierarchical config matching using keyword/minimum match behavior.

Use case example:
- Apply surcharges by specificity levels such as:
  - country
  - city
  - airline
- More specific rule overrides broader rule.

Illustrative flow:

```java
KeywordSearchResult<Config> result = keywordSearch.getMinimumMatch(
    country + " " + city + " " + airline,
    configStore
);
Double surcharge = result.getResult().get(0).getSurCharge();
```

---

## 10) Performance Characteristics

From benchmark notes in the published paper and demo materials:

- Response time is not primarily tied to total row count.
- It scales more with:
  - Number of conditions in the query
  - Number of returned records
- Returned row count vs response time is shown as roughly linear in examples.

Treat these as directional — benchmark in your own environment. The
[TypeScript live demo](https://kapoor-labs.github.io/kiara-demo/) lets you
feel the query behavior interactively, and the
[kiara-ts benchmarks](https://github.com/kapoorlabs/kiara-ts#performance)
publish measured numbers for the same engine design.

---

## 11) Memory Optimization Techniques

### 11.1 Implicit compression (trie dedup)
- Shared prefixes are deduplicated naturally in trie structure.
- Design tip: place high-cardinality/unique keys later in POJO field order to improve early-level dedup benefits.

### 11.2 Explicit compression patterns
- Use list fields instead of repeating near-identical records.
- Use ranges for contiguous values.
- Use list-of-ranges for multiple intervals.

These patterns can reduce heap footprint significantly in denormalized datasets.

---

## 12) Scaling Approach

Kiara docs describe horizontal partitioning patterns such as:
- Feature-based partitions (store-level split)
- Key-based partitions (partition key-based routing)
- Directory/custom-rule partitions

Design your partitioning around access patterns so each request touches as few nodes as possible.

---

## 13) Troubleshooting and Practical Notes

### Threading and lifecycle
- Requires Java 8 or later.
- A store is single-threaded to **build** (`loadTable` + `prepareForSearch()`)
  and read-optimized afterwards. Once `prepareForSearch()` has completed,
  concurrent read-only searches against the prepared store are the intended
  usage; rebuild the store off to the side and swap it in if the data changes.

### Data updates
- Kiara is intended for static/read-mostly data.
- Common update strategy is store rebuild/reload.

### Exceptions you may see
- `EmptyColumnException` — the POJO exposed no indexable columns to `Store`.
- `LoadDataException` — a row failed to load (check field formats against the
  declared annotations, e.g. date strings must match `@DateFormat`).

### Null handling and edge semantics
- Validate behavior for nulls/range boundaries in your own tests.
- Use `CONTAINS_EITHER_INCLUDING_NULL` when null list fields should match.

### Persistence
- Built-in durable storage is not the primary model; treat Kiara stores as in-memory acceleration/search layer.

---

## 14) Useful References

- Javadoc (generated, in this repository): [doc/index.html](./doc/index.html)
- Demo repository (Spring Boot): https://github.com/kapoorlabs/kiara-demo
- TypeScript port: https://github.com/kapoorlabs/kiara-ts
- Releases: https://github.com/kapoorlabs/kiara/releases
- Paper: [Efficient Storage and Retrieval of In-Memory Static Data](https://doi.org/10.22059/jac.2020.76227)

---

## Suggested First Learning Path

1. Run the [Quick Start](#3-quick-start-10-minutes) file above.
2. Build one simple filter query (`EQUAL`, `BETWEEN`).
3. Add one complex field type (date/range/list).
4. Add `@Predictable` and test type-ahead.
5. Implement one rule engine pattern (`getMinimumMatch`) if needed.

By then, you will have covered both everyday usage and advanced capabilities.
