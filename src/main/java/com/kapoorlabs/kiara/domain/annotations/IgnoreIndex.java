package com.kapoorlabs.kiara.domain.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Excludes a field from inverted-index creation.
 *
 * <p>Values of an annotated field are not added to the store's inverted
 * index. The annotation does not remove the field or its values from
 * the underlying object.
 *
 * <p>This annotation is applicable to fields.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface IgnoreIndex {

}
