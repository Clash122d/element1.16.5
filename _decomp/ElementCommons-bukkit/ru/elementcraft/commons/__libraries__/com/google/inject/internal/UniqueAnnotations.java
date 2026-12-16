// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.BindingAnnotation;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Annotation;
import java.util.concurrent.atomic.AtomicInteger;

public class UniqueAnnotations
{
    private static final AtomicInteger nextUniqueValue;
    private static final String INTERNAL_INSTANCE_STRING;
    
    private UniqueAnnotations() {
    }
    
    public static Annotation create() {
        return create(UniqueAnnotations.nextUniqueValue.getAndIncrement());
    }
    
    static Annotation create(final int value) {
        return new Internal() {
            @Override
            public int value() {
                return value;
            }
            
            @Override
            public Class<? extends Annotation> annotationType() {
                return Internal.class;
            }
            
            @Override
            public String toString() {
                return UniqueAnnotations.INTERNAL_INSTANCE_STRING + '(' + Annotations.memberValueString("value", value) + ')';
            }
            
            @Override
            public boolean equals(final Object o) {
                return o instanceof Internal && ((Internal)o).value() == this.value();
            }
            
            @Override
            public int hashCode() {
                return 127 * "value".hashCode() ^ value;
            }
        };
    }
    
    static {
        nextUniqueValue = new AtomicInteger(1);
        INTERNAL_INSTANCE_STRING = Annotations.annotationInstanceClassString(Internal.class, true);
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @BindingAnnotation
    @interface Internal {
        int value();
    }
}
