// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Objects;

public class Holder<T>
{
    private T value;
    
    public static <T> Holder<T> hold(final T value) {
        return new Holder<T>(value);
    }
    
    private Holder(final T value) {
        this.value = value;
    }
    
    public T getValue() {
        return this.value;
    }
    
    public void setValue(final T value) {
        this.value = value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Holder<?> holder = (Holder<?>)o;
        return Objects.equals(this.value, holder.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
}
