// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.Iterator;
import java.util.HashMap;

public class EntityGroupManager
{
    private HashMap<String, EntityGroupTypeContainer> list;
    private HashMap<String, String> listbyEntityType;
    private HashMap<String, HashMap<String, String>> listbyWorld;
    
    public EntityGroupManager() {
        this.list = new HashMap<String, EntityGroupTypeContainer>();
        this.listbyEntityType = new HashMap<String, String>();
        this.listbyWorld = new HashMap<String, HashMap<String, String>>();
    }
    
    public void addToList(final EntityGroupTypeContainer value) {
        if (value.isUse()) {
            this.list.put(value.getGroupName(), value);
            final Iterator<String> iterator = value.getTypeList().iterator();
            while (iterator.hasNext()) {
                this.listbyEntityType.put(iterator.next().toLowerCase(), value.getGroupName());
            }
            if (value.getWorlds() != null) {
                for (final String s : value.getWorlds()) {
                    final HashMap<String, String> value2 = this.listbyWorld.getOrDefault(s.toLowerCase(), new HashMap<String, String>());
                    final Iterator<String> iterator3 = value.getTypeList().iterator();
                    while (iterator3.hasNext()) {
                        value2.put(iterator3.next().toLowerCase(), value.getGroupName());
                    }
                    this.listbyWorld.put(s.toLowerCase(), value2);
                }
            }
        }
    }
    
    public String getGroupByEntity(final String s, final String s2) {
        if (s2 != null) {
            final HashMap hashMap = this.listbyWorld.get(s2.toLowerCase());
            if (hashMap != null) {
                final String s3 = (String)hashMap.get(s.toLowerCase());
                if (s3 != null) {
                    return s3;
                }
            }
        }
        return this.listbyEntityType.get(s.toLowerCase());
    }
    
    public int getMaxAllowed(final String key) {
        final EntityGroupTypeContainer entityGroupTypeContainer = this.list.get(key);
        if (entityGroupTypeContainer == null) {
            return -1;
        }
        return entityGroupTypeContainer.getLimit();
    }
    
    public Boolean isRemoveExisting(final String key) {
        final EntityGroupTypeContainer entityGroupTypeContainer = this.list.get(key);
        if (entityGroupTypeContainer == null) {
            return null;
        }
        return entityGroupTypeContainer.isRemoveExisting();
    }
    
    public void clearList() {
        this.list.clear();
        this.listbyEntityType.clear();
        this.listbyWorld.clear();
    }
    
    public boolean isThisEnabled(final String s) {
        return this.list.containsKey(s) && this.list.get(s).isUse();
    }
}
