// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

import org.bukkit.command.CommandSender;

public class CommandContext
{
    private final CommandSender sender;
    private final String rootLabel;
    private final String[] args;
    
    public CommandContext(final CommandSender sender, final String rootLabel, final String[] args) {
        this.sender = sender;
        this.rootLabel = rootLabel;
        this.args = args;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public String getRootLabel() {
        return this.rootLabel;
    }
    
    public String[] getArgs() {
        return this.args;
    }
}
