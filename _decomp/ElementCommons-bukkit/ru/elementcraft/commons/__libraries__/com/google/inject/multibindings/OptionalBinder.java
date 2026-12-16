// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.RealOptionalBinder;

public class OptionalBinder<T>
{
    private final RealOptionalBinder<T> delegate;
    
    public static <T> OptionalBinder<T> newOptionalBinder(final Binder binder, final Class<T> type) {
        return new OptionalBinder<T>(RealOptionalBinder.newRealOptionalBinder(binder, (Key<T>)Key.get((Class<T>)type)));
    }
    
    public static <T> OptionalBinder<T> newOptionalBinder(final Binder binder, final TypeLiteral<T> type) {
        return new OptionalBinder<T>(RealOptionalBinder.newRealOptionalBinder(binder, (Key<T>)Key.get((TypeLiteral<T>)type)));
    }
    
    public static <T> OptionalBinder<T> newOptionalBinder(final Binder binder, final Key<T> type) {
        return new OptionalBinder<T>(RealOptionalBinder.newRealOptionalBinder(binder, type));
    }
    
    private OptionalBinder(final RealOptionalBinder<T> delegate) {
        this.delegate = delegate;
    }
    
    public LinkedBindingBuilder<T> setDefault() {
        return this.delegate.setDefault();
    }
    
    public LinkedBindingBuilder<T> setBinding() {
        return this.delegate.setBinding();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof OptionalBinder && this.delegate.equals(((OptionalBinder)obj).delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
}
