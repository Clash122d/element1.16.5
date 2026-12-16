// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import com.onarandombox.MultiverseCore.api.MultiverseMessaging;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.pneumaticraft.commandhandler.multiverse.Command;

public abstract class MultiverseCommand extends Command
{
    protected MultiverseCore plugin;
    protected MultiverseMessaging messaging;
    
    public MultiverseCommand(final MultiverseCore plugin) {
        super((Plugin)plugin);
        this.plugin = plugin;
        this.messaging = this.plugin.getMessaging();
    }
    
    @Override
    public abstract void runCommand(final CommandSender p0, final List<String> p1);
}
