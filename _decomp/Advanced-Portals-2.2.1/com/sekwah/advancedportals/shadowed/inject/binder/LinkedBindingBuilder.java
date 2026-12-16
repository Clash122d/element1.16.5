// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.binder;

import java.lang.reflect.Constructor;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;

public interface LinkedBindingBuilder<T> extends ScopedBindingBuilder
{
    ScopedBindingBuilder to(final Class<? extends T> p0);
    
    ScopedBindingBuilder to(final TypeLiteral<? extends T> p0);
    
    ScopedBindingBuilder to(final Key<? extends T> p0);
    
    void toInstance(final T p0);
    
    ScopedBindingBuilder toProvider(final Provider<? extends T> p0);
    
    ScopedBindingBuilder toProvider(final com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T> p0);
    
    ScopedBindingBuilder toProvider(final Class<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>> p0);
    
    ScopedBindingBuilder toProvider(final TypeLiteral<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>> p0);
    
    ScopedBindingBuilder toProvider(final Key<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>> p0);
    
     <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> p0);
    
     <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> p0, final TypeLiteral<? extends S> p1);
}
