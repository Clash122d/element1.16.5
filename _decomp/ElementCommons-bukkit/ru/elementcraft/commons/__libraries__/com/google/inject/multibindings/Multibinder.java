// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.RealMultibinder;

public class Multibinder<T>
{
    private final RealMultibinder<T> delegate;
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final TypeLiteral<T> type) {
        return newSetBinder(binder, (Key<T>)Key.get((TypeLiteral<T>)type));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final Class<T> type) {
        return newSetBinder(binder, (Key<T>)Key.get((Class<T>)type));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final TypeLiteral<T> type, final Annotation annotation) {
        return newSetBinder(binder, (Key<T>)Key.get((TypeLiteral<T>)type, annotation));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final Class<T> type, final Annotation annotation) {
        return newSetBinder(binder, (Key<T>)Key.get((Class<T>)type, annotation));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final TypeLiteral<T> type, final Class<? extends Annotation> annotationType) {
        return newSetBinder(binder, (Key<T>)Key.get((TypeLiteral<T>)type, annotationType));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final Key<T> key) {
        return new Multibinder<T>(RealMultibinder.newRealSetBinder(binder, key));
    }
    
    public static <T> Multibinder<T> newSetBinder(final Binder binder, final Class<T> type, final Class<? extends Annotation> annotationType) {
        return newSetBinder(binder, (Key<T>)Key.get((Class<T>)type, annotationType));
    }
    
    private Multibinder(final RealMultibinder<T> delegate) {
        this.delegate = delegate;
    }
    
    public Multibinder<T> permitDuplicates() {
        this.delegate.permitDuplicates();
        return this;
    }
    
    public LinkedBindingBuilder<T> addBinding() {
        return this.delegate.addBinding();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Multibinder && this.delegate.equals(((Multibinder)obj).delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
}
