// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.List;
import org.bukkit.command.CommandSender;

public interface SubCommand
{
    String getName();
    
    String[] getAliases();
    
    String getProperUse();
    
    String getDescription();
    
    void help(final CommandSender sender, final boolean description);
    
    void execute(final CommandSender sender, final List<String> args);
}
