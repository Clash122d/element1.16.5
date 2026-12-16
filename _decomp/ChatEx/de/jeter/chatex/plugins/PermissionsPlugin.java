// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.plugins;

import org.bukkit.entity.Player;

public interface PermissionsPlugin
{
    String getName();
    
    String getPrefix(final Player p);
    
    String getSuffix(final Player p);
    
    String[] getGroupNames(final Player p);
    
    String getMessageFormat(final Player p);
    
    String getGlobalMessageFormat(final Player p);
}
