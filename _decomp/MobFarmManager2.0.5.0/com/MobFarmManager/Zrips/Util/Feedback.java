// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.Chunk;

public class Feedback
{
    int removed;
    boolean same;
    private int entInChunk;
    private Chunk chunk;
    private Set<Player> playersInside;
    private HashMap<String, Integer> breakDown;
    private HashMap<String, Integer> removedMap;
    
    public Feedback() {
        this.removed = 0;
        this.same = false;
        this.entInChunk = 0;
        this.chunk = null;
        this.breakDown = new HashMap<String, Integer>();
        this.removedMap = new HashMap<String, Integer>();
    }
    
    public void setSame(final boolean same) {
        this.same = same;
    }
    
    public boolean isSame() {
        return this.same;
    }
    
    public void addRemoved() {
        ++this.removed;
    }
    
    public void addRemoved(final int n) {
        this.removed += n;
    }
    
    public void setRemoved(final int removed) {
        this.removed = removed;
    }
    
    public int getTotalRemoved() {
        return this.removed;
    }
    
    public int getEntInChunk() {
        return this.entInChunk;
    }
    
    public void setEntInChunk(final int entInChunk) {
        this.entInChunk = entInChunk;
    }
    
    public HashMap<String, Integer> getBreakDown() {
        return this.breakDown;
    }
    
    public void addEntityType(final String s, final Integer n) {
        this.breakDown.put(s, n + this.breakDown.getOrDefault(s, 0));
    }
    
    public Chunk getChunk() {
        return this.chunk;
    }
    
    public void setChunk(final Chunk chunk) {
        this.chunk = chunk;
    }
    
    public HashMap<String, Integer> getRemovedMap() {
        return this.removedMap;
    }
    
    public void addRemoved(final String s, final Integer n) {
        this.removedMap.put(s, n + this.removedMap.getOrDefault(s, 0));
    }
    
    public Set<Player> getPlayersInside() {
        return this.playersInside;
    }
    
    public void setPlayersInside(final Set<Player> playersInside) {
        this.playersInside = playersInside;
    }
    
    public void addPlayersInside(final Player player) {
        this.playersInside.add(player);
    }
}
