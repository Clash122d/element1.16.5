// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import com.fastasyncworldedit.core.registry.RegistryItem;

public abstract class Category<T extends Keyed> implements RegistryItem
{
    private final Set<T> set;
    protected final String id;
    private boolean empty;
    private int internalId;
    
    protected Category(final String id) {
        this.set = new HashSet<T>();
        this.empty = true;
        this.id = id;
    }
    
    public final String getId() {
        return this.id;
    }
    
    public final Set<T> getAll() {
        if (this.empty) {
            this.set.addAll((Collection<? extends T>)this.load());
            this.empty = false;
        }
        return this.set;
    }
    
    @Override
    public void setInternalId(final int internalId) {
        this.internalId = internalId;
    }
    
    @Override
    public int getInternalId() {
        return this.internalId;
    }
    
    protected abstract Set<T> load();
    
    public boolean contains(final T object) {
        return this.getAll().contains(object);
    }
    
    public void invalidateCache() {
        this.set.clear();
        this.empty = true;
    }
    
    @Override
    public String toString() {
        return this.getId();
    }
}
