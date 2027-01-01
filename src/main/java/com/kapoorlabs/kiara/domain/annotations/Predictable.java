package com.kapoorlabs.kiara.domain.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a field whose indexed string values can be used for text predictions.
 *
 * <p>The values of an annotated field are added to the store's spell-check
 * trie, allowing matching prefixes to be used to generate text predictions.
 *
 * <p>This annotation is applicable to fields.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Predictable {

}
