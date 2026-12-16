// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands.toggle;

public class ToggleSubCommand extends ToggableSubCommand
{
    public ToggleSubCommand() {
        super("toggle", 0, 1);
    }
    
    @Override
    public String getUsage() {
        return "/djp toggle [player]";
    }
}
