// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.RealMapBinder;

public class MapBinder<K, V>
{
    private final RealMapBinder<K, V> delegate;
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType) {
        return new MapBinder<K, V>(RealMapBinder.newMapRealBinder(binder, keyType, valueType));
    }
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final Class<K> keyType, final Class<V> valueType) {
        return newMapBinder(binder, (TypeLiteral<K>)TypeLiteral.get((Class<K>)keyType), (TypeLiteral<V>)TypeLiteral.get((Class<V>)valueType));
    }
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Annotation annotation) {
        return new MapBinder<K, V>(RealMapBinder.newRealMapBinder(binder, keyType, valueType, annotation));
    }
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final Class<K> keyType, final Class<V> valueType, final Annotation annotation) {
        return newMapBinder(binder, (TypeLiteral<K>)TypeLiteral.get((Class<K>)keyType), (TypeLiteral<V>)TypeLiteral.get((Class<V>)valueType), annotation);
    }
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final TypeLiteral<K> keyType, final TypeLiteral<V> valueType, final Class<? extends Annotation> annotationType) {
        return new MapBinder<K, V>(RealMapBinder.newRealMapBinder(binder, keyType, valueType, annotationType));
    }
    
    public static <K, V> MapBinder<K, V> newMapBinder(final Binder binder, final Class<K> keyType, final Class<V> valueType, final Class<? extends Annotation> annotationType) {
        return newMapBinder(binder, (TypeLiteral<K>)TypeLiteral.get((Class<K>)keyType), (TypeLiteral<V>)TypeLiteral.get((Class<V>)valueType), annotationType);
    }
    
    private MapBinder(final RealMapBinder<K, V> delegate) {
        this.delegate = delegate;
    }
    
    public MapBinder<K, V> permitDuplicates() {
        this.delegate.permitDuplicates();
        return this;
    }
    
    public LinkedBindingBuilder<V> addBinding(final K key) {
        return this.delegate.addBinding(key);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MapBinder && this.delegate.equals(((MapBinder)obj).delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
}
