// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry;

import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import java.util.Collections;
import com.fastasyncworldedit.core.registry.RegistryItem;
import com.google.common.base.Preconditions;
import java.util.Objects;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class NamespacedRegistry<V extends Keyed> extends Registry<V>
{
    private static final String MINECRAFT_NAMESPACE = "minecraft";
    private final Set<String> knownNamespaces;
    private final String defaultNamespace;
    private final List<V> values;
    private int lastInternalId;
    
    public NamespacedRegistry(final String name) {
        this(name, "minecraft");
    }
    
    public NamespacedRegistry(final String name, final String defaultNamespace) {
        super(name);
        this.knownNamespaces = new HashSet<String>();
        this.values = new ArrayList<V>();
        this.lastInternalId = 0;
        this.defaultNamespace = defaultNamespace;
    }
    
    @Nullable
    @Override
    public V get(final String key) {
        return super.get(this.orDefaultNamespace(key));
    }
    
    @Override
    public synchronized V register(final String key, final V value) {
        Objects.requireNonNull(key, "key");
        final int i = key.indexOf(58);
        Preconditions.checkState(i > 0, (Object)"key is not namespaced");
        if (value instanceof final RegistryItem registryItem) {
            registryItem.setInternalId(this.lastInternalId++);
        }
        this.values.add(value);
        final V registered = super.register(key, value);
        this.knownNamespaces.add(key.substring(0, i));
        return registered;
    }
    
    public V getByInternalId(final int index) {
        try {
            return this.values.get(index);
        }
        catch (final IndexOutOfBoundsException e) {
            return null;
        }
    }
    
    public int size() {
        return this.values.size();
    }
    
    public Set<String> getKnownNamespaces() {
        return Collections.unmodifiableSet((Set<? extends String>)this.knownNamespaces);
    }
    
    public String getDefaultNamespace() {
        return this.defaultNamespace;
    }
    
    private String orDefaultNamespace(final String key) {
        if (key.indexOf(58) == -1) {
            return this.defaultNamespace + ":" + key;
        }
        return key;
    }
    
    public <V1 extends Keyed> Stream<String> getSuggestions(final String input) {
        return SuggestionHelper.getNamespacedRegistrySuggestions((NamespacedRegistry<Keyed>)this, input);
    }
}
