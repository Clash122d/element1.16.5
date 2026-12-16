// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.HashMap;

public class EntityTypeContainer
{
    String name;
    boolean use;
    int limit;
    private HashMap<String, Integer> worlds;
    private Boolean removeExisting;
    private boolean manualClean;
    private boolean autoClean;
    private boolean naturalSpawn;
    
    public EntityTypeContainer(final String name, final boolean use, final int limit) {
        this.worlds = new HashMap<String, Integer>();
        this.removeExisting = null;
        this.manualClean = true;
        this.autoClean = true;
        this.naturalSpawn = true;
        this.name = name;
        this.use = use;
        this.limit = limit;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getLimit(final String s) {
        if (s == null) {
            return this.limit;
        }
        final Integer n = this.worlds.get(s.toLowerCase());
        if (n == null) {
            return this.limit;
        }
        return n;
    }
    
    public boolean isUse() {
        return this.use;
    }
    
    public HashMap<String, Integer> getWorlds() {
        return this.worlds;
    }
    
    public void addWorld(final String key, final int i) {
        this.worlds.put(key, i);
    }
    
    public Boolean isRemoveExisting() {
        return this.removeExisting;
    }
    
    public void setRemoveExisting(final Boolean removeExisting) {
        this.removeExisting = removeExisting;
    }
    
    public boolean isManualClean() {
        return this.manualClean;
    }
    
    public void setManualClean(final boolean manualClean) {
        this.manualClean = manualClean;
    }
    
    public boolean isAutoClean() {
        return this.autoClean;
    }
    
    public void setAutoClean(final boolean autoClean) {
        this.autoClean = autoClean;
    }
    
    public boolean isNaturalSpawn() {
        return this.naturalSpawn;
    }
    
    public void setNaturalSpawn(final boolean naturalSpawn) {
        this.naturalSpawn = naturalSpawn;
    }
}
