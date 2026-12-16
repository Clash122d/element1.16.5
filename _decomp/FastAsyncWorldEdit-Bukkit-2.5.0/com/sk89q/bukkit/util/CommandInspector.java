// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import org.bukkit.command.CommandSender;
import org.bukkit.command.Command;

public interface CommandInspector
{
    String getShortText(final Command command);
    
    String getFullText(final Command command);
    
    boolean testPermission(final CommandSender sender, final Command command);
}
