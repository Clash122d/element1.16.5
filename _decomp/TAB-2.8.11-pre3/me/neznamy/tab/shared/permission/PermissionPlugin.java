// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import me.neznamy.tab.api.TabPlayer;

public interface PermissionPlugin
{
    String getPrimaryGroup(final TabPlayer p0) throws Throwable;
    
    String[] getAllGroups(final TabPlayer p0) throws Throwable;
    
    String getVersion();
    
    default String getName() {
        return this.getClass().getSimpleName();
    }
}
