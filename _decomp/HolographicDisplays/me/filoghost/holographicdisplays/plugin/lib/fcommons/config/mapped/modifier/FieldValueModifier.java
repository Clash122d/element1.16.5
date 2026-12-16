// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.modifier;

import java.lang.annotation.Annotation;

public interface FieldValueModifier<F, A extends Annotation>
{
    F transform(final A p0, final F p1);
    
    Class<A> getAnnotationType();
    
    Class<F> getFieldType();
    
    default boolean isApplicable(final Annotation annotation, final Object value) {
        return this.getAnnotationType().isInstance(annotation) && this.getFieldType().isInstance(value);
    }
}
