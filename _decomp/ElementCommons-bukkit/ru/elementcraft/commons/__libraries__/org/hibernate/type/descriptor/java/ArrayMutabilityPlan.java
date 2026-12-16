// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.lang.reflect.Array;

public class ArrayMutabilityPlan<T> extends MutableMutabilityPlan<T>
{
    public static final ArrayMutabilityPlan INSTANCE;
    
    public T deepCopyNotNull(final T value) {
        if (!value.getClass().isArray()) {
            throw new IllegalArgumentException("Value was not an array [" + value.getClass().getName());
        }
        final int length = Array.getLength(value);
        final T copy = (T)Array.newInstance(value.getClass().getComponentType(), length);
        System.arraycopy(value, 0, copy, 0, length);
        return copy;
    }
    
    static {
        INSTANCE = new ArrayMutabilityPlan();
    }
}
