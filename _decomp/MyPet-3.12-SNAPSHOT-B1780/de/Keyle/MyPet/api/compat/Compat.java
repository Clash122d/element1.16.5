// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.compat;

import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import java.util.LinkedList;
import de.Keyle.MyPet.api.util.KeyValue;
import java.util.List;

public class Compat<T>
{
    List<KeyValue<String, CompatValueProvider<T>>> valueProviders;
    CompatValueProvider<T> defaultValueProvider;
    String removedAt;
    KeyValue<String, T> foundValue;
    T defaultValue;
    
    public Compat(final T value) {
        this.valueProviders = new LinkedList<KeyValue<String, CompatValueProvider<T>>>();
        this.defaultValueProvider = null;
        this.removedAt = null;
        this.foundValue = null;
        this.defaultValue = null;
        this.defaultValueProvider = (CompatValueProvider<T>)(() -> value);
    }
    
    public Compat(final CompatValueProvider<T> func) {
        this.valueProviders = new LinkedList<KeyValue<String, CompatValueProvider<T>>>();
        this.defaultValueProvider = null;
        this.removedAt = null;
        this.foundValue = null;
        this.defaultValue = null;
        this.defaultValueProvider = func;
    }
    
    public Compat() {
        this.valueProviders = new LinkedList<KeyValue<String, CompatValueProvider<T>>>();
        this.defaultValueProvider = null;
        this.removedAt = null;
        this.foundValue = null;
        this.defaultValue = null;
    }
    
    public Compat<T> d(final T value) {
        this.defaultValueProvider = (CompatValueProvider<T>)(() -> value);
        return this;
    }
    
    public Compat<T> v(final String version, final T value) {
        this.valueProviders.add(new KeyValue<String, CompatValueProvider<T>>(version, () -> value));
        return this;
    }
    
    public Compat<T> v(final String version, final CompatValueProvider<T> func) {
        this.valueProviders.add(new KeyValue<String, CompatValueProvider<T>>(version, func));
        return this;
    }
    
    public Compat<T> removedAt(final String version) {
        this.removedAt = version;
        return this;
    }
    
    public Compat<T> d(final CompatValueProvider<T> func) {
        this.defaultValueProvider = func;
        return this;
    }
    
    public T get() {
        if (this.foundValue == null) {
            return this.defaultValue;
        }
        return this.foundValue.getValue();
    }
    
    public boolean isRemoved() {
        return this.removedAt != null && MyPetApi.getCompatUtil().isCompatible(this.removedAt);
    }
    
    public Compat<T> search() {
        for (final KeyValue<String, CompatValueProvider<T>> pair : this.valueProviders) {
            if (MyPetApi.getCompatUtil().isCompatible(pair.getKey())) {
                if (this.foundValue != null) {
                    if (Util.versionCompare(this.foundValue.getKey(), pair.getKey()) >= 0) {
                        continue;
                    }
                    this.foundValue = new KeyValue<String, T>(pair.getKey(), pair.getValue().value());
                }
                else {
                    this.foundValue = new KeyValue<String, T>(pair.getKey(), pair.getValue().value());
                }
            }
        }
        if (this.foundValue == null && this.defaultValueProvider != null) {
            this.defaultValue = this.defaultValueProvider.value();
        }
        return this;
    }
    
    public T searchAndGet() {
        this.search();
        return this.get();
    }
    
    public interface CompatValueProvider<T>
    {
        T value();
    }
}
