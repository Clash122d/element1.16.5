// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.MoreObjects;
import com.sekwah.advancedportals.shadowed.guava.collect.UnmodifiableIterator;
import com.sekwah.advancedportals.shadowed.inject.PrivateBinder;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.inject.spi.ElementVisitor;
import java.util.Iterator;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import java.util.Set;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.spi.PrivateElements;

public final class PrivateElementsImpl implements PrivateElements
{
    private final Object source;
    private List<Element> elementsMutable;
    private List<ExposureBuilder<?>> exposureBuilders;
    private ImmutableList<Element> elements;
    private ImmutableMap<Key<?>, Object> exposedKeysToSources;
    private Injector injector;
    
    public PrivateElementsImpl(final Object source) {
        this.elementsMutable = (List<Element>)Lists.newArrayList();
        this.exposureBuilders = (List<ExposureBuilder<?>>)Lists.newArrayList();
        this.source = Preconditions.checkNotNull(source, (Object)"source");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public List<Element> getElements() {
        if (this.elements == null) {
            this.elements = ImmutableList.copyOf((Collection<? extends Element>)this.elementsMutable);
            this.elementsMutable = null;
        }
        return this.elements;
    }
    
    @Override
    public Injector getInjector() {
        return this.injector;
    }
    
    public void initInjector(final Injector injector) {
        Preconditions.checkState(this.injector == null, (Object)"injector already initialized");
        this.injector = Preconditions.checkNotNull(injector, (Object)"injector");
    }
    
    @Override
    public Set<Key<?>> getExposedKeys() {
        if (this.exposedKeysToSources == null) {
            final Map<Key<?>, Object> exposedKeysToSourcesMutable = (Map<Key<?>, Object>)Maps.newLinkedHashMap();
            for (final ExposureBuilder<?> exposureBuilder : this.exposureBuilders) {
                exposedKeysToSourcesMutable.put(exposureBuilder.getKey(), exposureBuilder.getSource());
            }
            this.exposedKeysToSources = ImmutableMap.copyOf((Map<? extends Key<?>, ?>)exposedKeysToSourcesMutable);
            this.exposureBuilders = null;
        }
        return this.exposedKeysToSources.keySet();
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    public List<Element> getElementsMutable() {
        return this.elementsMutable;
    }
    
    public void addExposureBuilder(final ExposureBuilder<?> exposureBuilder) {
        this.exposureBuilders.add(exposureBuilder);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        final PrivateBinder privateBinder = binder.withSource(this.source).newPrivateBinder();
        for (final Element element : this.getElements()) {
            element.applyTo(privateBinder);
        }
        this.getExposedKeys();
        for (final Map.Entry<Key<?>, Object> entry : this.exposedKeysToSources.entrySet()) {
            privateBinder.withSource(entry.getValue()).expose(entry.getKey());
        }
    }
    
    @Override
    public Object getExposedSource(final Key<?> key) {
        this.getExposedKeys();
        final Object source = this.exposedKeysToSources.get(key);
        Preconditions.checkArgument(source != null, "%s not exposed by %s.", key, this);
        return source;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(PrivateElements.class).add("exposedKeys", this.getExposedKeys()).add("source", this.getSource()).toString();
    }
}
