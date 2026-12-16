// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.binder;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;

public interface LinkedBindingBuilder<T> extends ScopedBindingBuilder
{
    ScopedBindingBuilder to(final Class<? extends T> implementation);
    
    ScopedBindingBuilder to(final TypeLiteral<? extends T> implementation);
    
    ScopedBindingBuilder to(final Key<? extends T> targetKey);
    
    void toInstance(final T instance);
    
    ScopedBindingBuilder toProvider(final Provider<? extends T> provider);
    
    ScopedBindingBuilder toProvider(final ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T> provider);
    
    ScopedBindingBuilder toProvider(final Class<? extends ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T>> providerType);
    
    ScopedBindingBuilder toProvider(final TypeLiteral<? extends ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T>> providerType);
    
    ScopedBindingBuilder toProvider(final Key<? extends ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T>> providerKey);
    
     <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> constructor);
    
     <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> constructor, final TypeLiteral<? extends S> type);
}
