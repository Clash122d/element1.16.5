// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import org.bukkit.entity.Entity;
import java.util.HashMap;
import com.MobFarmManager.Zrips.MFM;

public class EntityTypeManager
{
    private MFM plugin;
    private HashMap<String, EntityTypeContainer> list;
    
    public EntityTypeManager(final MFM plugin) {
        this.list = new HashMap<String, EntityTypeContainer>();
        this.plugin = plugin;
    }
    
    public HashMap<String, EntityTypeContainer> getList() {
        return this.list;
    }
    
    public void addToList(final EntityTypeContainer value) {
        if (value.isUse()) {
            this.list.put(value.getName(), value);
        }
    }
    
    public int getMaxAllowed(final Entity entity, final String s) {
        return this.getMaxAllowed(Util.getFullName(entity), s);
    }
    
    public int getMaxAllowed(final String key, final String s) {
        final EntityTypeContainer entityTypeContainer = this.list.get(key);
        if (entityTypeContainer == null) {
            return -1;
        }
        return entityTypeContainer.getLimit(s);
    }
    
    public EntityTypeContainer getTypeContainer(final Entity entity) {
        return this.getTypeContainer(Util.getFullName(entity));
    }
    
    public EntityTypeContainer getTypeContainer(final String key) {
        final EntityTypeContainer entityTypeContainer = this.list.get(key);
        if (entityTypeContainer == null) {
            return null;
        }
        return entityTypeContainer;
    }
    
    public Boolean isRemoveExisting(final String key) {
        final EntityTypeContainer entityTypeContainer = this.list.get(key);
        if (entityTypeContainer == null) {
            return null;
        }
        return entityTypeContainer.isRemoveExisting();
    }
    
    public void clearList() {
        this.list.clear();
    }
    
    public boolean isThisEnabled(final String key) {
        final EntityTypeContainer entityTypeContainer = this.list.get(key);
        return entityTypeContainer != null && entityTypeContainer.isUse();
    }
}
