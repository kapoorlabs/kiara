package com.kapoorlabs.kiara.domain.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Enables case-insensitive matching for a field's indexed string values.
 *
 * <p>When the field is loaded, its string value is converted to lowercase.
 * Search keywords are also converted to lowercase before matching against
 * this field's index.
 *
 * <p>This annotation is applicable to fields.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface CaseInsensitive {

}
