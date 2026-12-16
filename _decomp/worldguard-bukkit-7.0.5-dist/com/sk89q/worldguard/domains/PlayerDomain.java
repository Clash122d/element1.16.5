// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.domains;

import java.util.Collections;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collection;
import com.google.common.base.Preconditions;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.UUID;
import java.util.Set;
import com.sk89q.worldguard.util.ChangeTracked;

public class PlayerDomain implements Domain, ChangeTracked
{
    private final Set<UUID> uniqueIds;
    private final Set<String> names;
    private boolean dirty;
    
    public PlayerDomain() {
        this.uniqueIds = new CopyOnWriteArraySet<UUID>();
        this.names = new CopyOnWriteArraySet<String>();
        this.dirty = true;
    }
    
    public PlayerDomain(final PlayerDomain domain) {
        this.uniqueIds = new CopyOnWriteArraySet<UUID>();
        this.names = new CopyOnWriteArraySet<String>();
        this.dirty = true;
        Preconditions.checkNotNull((Object)domain, (Object)"domain");
        this.uniqueIds.addAll(domain.getUniqueIds());
        this.names.addAll(domain.getPlayers());
        this.dirty = true;
    }
    
    @Deprecated
    public PlayerDomain(final String[] names) {
        this.uniqueIds = new CopyOnWriteArraySet<UUID>();
        this.names = new CopyOnWriteArraySet<String>();
        this.dirty = true;
        for (final String name : names) {
            this.addPlayer(name);
        }
    }
    
    @Deprecated
    public void addPlayer(final String name) {
        Preconditions.checkNotNull((Object)name);
        if (!name.trim().isEmpty()) {
            this.setDirty(true);
            this.names.add(name.trim().toLowerCase());
        }
    }
    
    public void addPlayer(final UUID uniqueId) {
        Preconditions.checkNotNull((Object)uniqueId);
        this.setDirty(true);
        this.uniqueIds.add(uniqueId);
    }
    
    public void addPlayer(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        this.setDirty(true);
        this.addPlayer(player.getUniqueId());
    }
    
    @Deprecated
    public void removePlayer(final String name) {
        Preconditions.checkNotNull((Object)name);
        this.setDirty(true);
        this.names.remove(name.trim().toLowerCase());
    }
    
    public void removePlayer(final UUID uuid) {
        Preconditions.checkNotNull((Object)uuid);
        this.setDirty(true);
        this.uniqueIds.remove(uuid);
    }
    
    public void removePlayer(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        this.setDirty(true);
        this.removePlayer(player.getName());
        this.removePlayer(player.getUniqueId());
    }
    
    @Override
    public boolean contains(final LocalPlayer player) {
        Preconditions.checkNotNull((Object)player);
        return this.contains(player.getUniqueId()) || (!this.names.isEmpty() && this.contains(player.getName()));
    }
    
    @Deprecated
    public Set<String> getPlayers() {
        return Collections.unmodifiableSet((Set<? extends String>)this.names);
    }
    
    public Set<UUID> getUniqueIds() {
        return Collections.unmodifiableSet((Set<? extends UUID>)this.uniqueIds);
    }
    
    @Override
    public boolean contains(final UUID uniqueId) {
        Preconditions.checkNotNull((Object)uniqueId);
        return this.uniqueIds.contains(uniqueId);
    }
    
    @Override
    public boolean contains(final String playerName) {
        Preconditions.checkNotNull((Object)playerName);
        return this.names.contains(playerName.trim().toLowerCase());
    }
    
    @Override
    public int size() {
        return this.names.size() + this.uniqueIds.size();
    }
    
    @Override
    public void clear() {
        this.setDirty(true);
        this.uniqueIds.clear();
        this.names.clear();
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
        return "{uuids=" + this.uniqueIds + ", names=" + this.names + '}';
    }
}
