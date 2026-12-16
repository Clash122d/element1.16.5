// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.HashMap;

public class SpawnReasonManager
{
    private HashMap<String, Boolean> list;
    
    public SpawnReasonManager() {
        this.list = new HashMap<String, Boolean>();
    }
    
    public HashMap<String, Boolean> getList() {
        return this.list;
    }
    
    public void addToList(final String key, final boolean b) {
        this.list.put(key, b);
    }
    
    public void clearList() {
        this.list.clear();
    }
    
    public boolean isThisReasonToCheck(final String s) {
        return this.list.containsKey(s) && this.list.get(s);
    }
}
