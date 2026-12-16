// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import org.bukkit.World;
import java.util.List;

public class EntityGroupTypeContainer
{
    String GroupName;
    boolean use;
    int limit;
    List<String> TypeList;
    private List<String> worlds;
    private Boolean removeExisting;
    
    public EntityGroupTypeContainer(final String groupName, final int limit, final boolean use, final List<String> typeList) {
        this.removeExisting = null;
        this.GroupName = groupName;
        this.use = use;
        this.limit = limit;
        this.TypeList = typeList;
    }
    
    public String getGroupName() {
        return this.GroupName;
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    public List<String> getTypeList() {
        return this.TypeList;
    }
    
    public boolean isUse() {
        return this.use;
    }
    
    public List<String> getWorlds() {
        return this.worlds;
    }
    
    public boolean enabledInWorld(final World world) {
        return this.enabledInWorld(world.getName());
    }
    
    public boolean enabledInWorld(final String s) {
        return this.worlds.contains(s.toLowerCase());
    }
    
    public void setWorlds(final List<String> worlds) {
        for (int i = 0; i < worlds.size(); ++i) {
            worlds.set(i, ((String)worlds.get(i)).toLowerCase());
        }
        this.worlds = worlds;
    }
    
    public Boolean isRemoveExisting() {
        return this.removeExisting;
    }
    
    public void setRemoveExisting(final Boolean removeExisting) {
        this.removeExisting = removeExisting;
    }
}
