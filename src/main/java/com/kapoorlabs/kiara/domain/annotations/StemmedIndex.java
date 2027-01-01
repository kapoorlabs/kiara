package com.kapoorlabs.kiara.domain.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Enables English stemming for the indexed string values of a field.
 *
 * <p>During index creation, string values are processed using the English
 * Snowball stemmer. Search keywords for this field are also stemmed before
 * matching, allowing related word forms to share an index key.
 *
 * <p>This annotation is applicable to fields.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface StemmedIndex {

}
