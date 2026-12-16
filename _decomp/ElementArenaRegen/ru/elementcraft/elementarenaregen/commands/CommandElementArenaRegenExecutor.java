// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CommandElementArenaRegenExecutor implements CommandExecutor, TabCompleter
{
    private final CommandNodeBukkit node;
    
    public CommandElementArenaRegenExecutor(final ConfigManager configManager, final ElementArenaRegen elementArenaRegen) {
        final CommandMain root = new CommandMain(configManager);
        root.addNode(new CommandReload(configManager, root, elementArenaRegen));
        root.addNode(new CommandCreate(configManager, root, elementArenaRegen));
        root.addNode(new CommandRegen(configManager, root, elementArenaRegen));
        root.addNode(new CommandInfo(configManager, root, elementArenaRegen));
        this.node = root;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        this.node.execute(sender, args);
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        return new ArrayList<String>(this.node.suggest(sender, args));
    }
}
