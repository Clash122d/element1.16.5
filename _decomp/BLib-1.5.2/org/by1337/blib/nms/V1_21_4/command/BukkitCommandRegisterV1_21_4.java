// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_4.command;

import java.util.Iterator;
import org.bukkit.command.CommandMap;
import org.bukkit.command.Command;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.command.defaults.BukkitCommand;
import org.by1337.blib.command.BukkitCommandRegister;

public class BukkitCommandRegisterV1_21_4 implements BukkitCommandRegister
{
    @Override
    public void register(final BukkitCommand bukkitCommand) {
        final CraftServer server = (CraftServer)Bukkit.getServer();
        server.getCommandMap().register(bukkitCommand.getName(), (Command)bukkitCommand);
    }
    
    @Override
    public void unregister(final BukkitCommand bukkitCommand) {
        for (String s : bukkitCommand.getAliases()) {
            ((CraftServer)Bukkit.getServer()).getCommandMap().getKnownCommands().remove(bukkitCommand.getName() + ":" + s);
            ((CraftServer)Bukkit.getServer()).getCommandMap().getKnownCommands().remove(s);
        }
        ((CraftServer)Bukkit.getServer()).getCommandMap().getKnownCommands().remove(bukkitCommand.getName() + ":" + bukkitCommand.getName());
        ((CraftServer)Bukkit.getServer()).getCommandMap().getKnownCommands().remove(bukkitCommand.getName());
        bukkitCommand.unregister((CommandMap)((CraftServer)Bukkit.getServer()).getCommandMap());
    }
}
