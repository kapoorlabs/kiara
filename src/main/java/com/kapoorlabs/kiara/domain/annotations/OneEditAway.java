package com.kapoorlabs.kiara.domain.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Enables one-edit keyword correction using indexed values from the store.
 *
 * <p>Values from fields annotated with this annotation are added to the
 * spell-check trie. When a search keyword has no direct match, the search
 * can use a candidate that differs from the keyword by one edit.
 *
 * <p>Correction is only attempted for keywords longer than three characters.
 * This annotation is applicable to fields.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface OneEditAway {

}
