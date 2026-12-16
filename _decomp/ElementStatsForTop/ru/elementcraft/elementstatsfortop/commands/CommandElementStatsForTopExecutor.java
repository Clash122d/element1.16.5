// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CommandElementStatsForTopExecutor implements CommandExecutor, TabCompleter
{
    private final CommandNodeBukkit node;
    
    public CommandElementStatsForTopExecutor(final ConfigManager configManager, final StatisticsManager statisticsManager) {
        final CommandMain root = new CommandMain(configManager);
        root.addNode(new CommandReload(configManager, root));
        root.addNode(new CommandSave(configManager, root, statisticsManager));
        root.addNode(new CommandReset(configManager, root, statisticsManager));
        root.addNode(new CommandReward(configManager, root, statisticsManager));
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
