// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.domains;

import java.util.UUID;
import java.util.Collections;
import java.util.Iterator;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collection;
import com.google.common.base.Preconditions;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.Set;
import com.sk89q.worldguard.util.ChangeTracked;

public class GroupDomain implements Domain, ChangeTracked
{
    private final Set<String> groups;
    private boolean dirty;
    
    public GroupDomain() {
        this.groups = new CopyOnWriteArraySet<String>();
        this.dirty = true;
    }
    
    public GroupDomain(final GroupDomain domain) {
        this.groups = new CopyOnWriteArraySet<String>();
        this.dirty = true;
        Preconditions.checkNotNull((Object)domain, (Object)"domain");
        this.groups.addAll(domain.getGroups());
    }
    
    public GroupDomain(final String[] groups) {
        this.groups = new CopyOnWriteArraySet<String>();
        this.dirty = true;
        Preconditions.checkNotNull((Object)groups);
        for (final String group : groups) {
            this.addGroup(group);
        }
    }
    
    public void addGroup(final String name) {
        Preconditions.checkNotNull((Object)name);
        if (!name.trim().isEmpty()) {
            this.setDirty(true);
            this.groups.add(name.trim().toLowerCase());
        }
    }
    
    public void removeGroup(final String name) {
        Preconditions.checkNotNull((Object)name);
        this.setDirty(true);
        this.groups.remove(name.trim().toLowerCase());
    }
    
    @Override
    public boolean contains(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        for (final String group : this.groups) {
            if (player.hasGroup(group)) {
                return true;
            }
        }
        return false;
    }
    
    public Set<String> getGroups() {
        return Collections.unmodifiableSet((Set<? extends String>)this.groups);
    }
    
    @Override
    public boolean contains(final UUID uniqueId) {
        return false;
    }
    
    @Override
    public boolean contains(final String playerName) {
        return false;
    }
    
    @Override
    public int size() {
        return this.groups.size();
    }
    
    @Override
    public void clear() {
        this.setDirty(true);
        this.groups.clear();
    }
    
    @Override
    public boolean isDirty() {
        return this.dirty;
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        this.dirty = dirty;
    }
    
    @Override
    public String toString() {
        return "{names=" + this.groups + '}';
    }
}
