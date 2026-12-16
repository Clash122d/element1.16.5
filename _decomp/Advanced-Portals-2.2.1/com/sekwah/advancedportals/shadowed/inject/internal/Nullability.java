// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.lang.annotation.Annotation;

public class Nullability
{
    private Nullability() {
    }
    
    public static boolean hasNullableAnnotation(final Annotation[] annotations) {
        for (final Annotation a : annotations) {
            final Class<? extends Annotation> type = a.annotationType();
            if ("Nullable".equals(type.getSimpleName())) {
                return true;
            }
        }
        return false;
    }
}
