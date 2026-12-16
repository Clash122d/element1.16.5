// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.OfflinePlayer;

public interface PermissionsProvider
{
    boolean hasPermission(final String name, final String permission);
    
    boolean hasPermission(final String worldName, final String name, final String permission);
    
    boolean inGroup(final String player, final String group);
    
    String[] getGroups(final String player);
    
    boolean hasPermission(final OfflinePlayer player, final String permission);
    
    boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission);
    
    boolean inGroup(final OfflinePlayer player, final String group);
    
    String[] getGroups(final OfflinePlayer player);
}
