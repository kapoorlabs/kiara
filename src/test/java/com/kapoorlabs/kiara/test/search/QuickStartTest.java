package com.kapoorlabs.kiara.test.search;

import static org.junit.Assert.assertEquals;

import java.util.LinkedList;
import java.util.List;

import org.junit.Test;

import com.kapoorlabs.kiara.domain.Condition;
import com.kapoorlabs.kiara.domain.Operator;
import com.kapoorlabs.kiara.domain.Store;
import com.kapoorlabs.kiara.exception.LoadDataException;
import com.kapoorlabs.kiara.loader.StoreLoader;
import com.kapoorlabs.kiara.search.StoreSearch;

public class QuickStartTest {

    // Mirrors the JavaBean and in-memory example in README section 3.3.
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

    @Test
    public void readmeQuickStartReturnsMiamiAirport() throws LoadDataException {
        Store<Airport> airportStore = new Store<>(Airport.class);
        StoreLoader<Airport> storeLoader = new StoreLoader<>(airportStore);
        storeLoader.loadTable(row("US", "FL", "Miami", "MIA"));
        storeLoader.loadTable(row("US", "NY", "New York", "JFK"));
        storeLoader.loadTable(row("US", "CA", "San Francisco", "SFO"));
        storeLoader.prepareForSearch();

        StoreSearch storeSearch = new StoreSearch();
        List<Condition> conditions = new LinkedList<>();
        conditions.add(new Condition("country", Operator.EQUAL, "US"));
        conditions.add(new Condition("state", Operator.EQUAL, "FL"));

        List<Airport> result = storeSearch.query(airportStore, conditions);

        assertEquals(1, result.size());
        Airport airport = result.get(0);
        assertEquals("MIA", airport.getAirportCode());
        assertEquals("US", airport.getCountry());
        assertEquals("FL", airport.getState());
        assertEquals("Miami", airport.getCity());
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
