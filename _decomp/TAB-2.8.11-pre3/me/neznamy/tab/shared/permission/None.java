// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import me.neznamy.tab.api.TabPlayer;

public class None implements PermissionPlugin
{
    @Override
    public String getPrimaryGroup(final TabPlayer p) {
        return "<null>";
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) {
        return new String[] { "<null>" };
    }
    
    @Override
    public String getName() {
        return "Unknown/None";
    }
    
    @Override
    public String getVersion() {
        return "-";
    }
}
