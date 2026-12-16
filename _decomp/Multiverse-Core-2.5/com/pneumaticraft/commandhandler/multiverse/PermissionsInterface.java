// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

import java.util.List;
import org.bukkit.command.CommandSender;

public interface PermissionsInterface
{
    boolean hasPermission(final CommandSender p0, final String p1, final boolean p2);
    
    boolean hasAnyPermission(final CommandSender p0, final List<String> p1, final boolean p2);
    
    boolean hasAllPermission(final CommandSender p0, final List<String> p1, final boolean p2);
}
