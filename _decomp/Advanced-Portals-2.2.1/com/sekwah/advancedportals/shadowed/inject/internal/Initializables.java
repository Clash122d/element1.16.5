// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

final class Initializables
{
    static <T> Initializable<T> of(final T instance) {
        return new Initializable<T>() {
            @Override
            public T get() {
                return instance;
            }
            
            @Override
            public String toString() {
                return String.valueOf(instance);
            }
        };
    }
}
