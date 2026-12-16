// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import ru.elementcraft.elementstatsfortop.StatsType;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;

public class CommandReset extends CommandNodeBukkit
{
    private final StatisticsManager statisticsManager;
    
    public CommandReset(final ConfigManager configManager, final CommandNodeBukkit root, final StatisticsManager statisticsManager) {
        super(configManager, root, "reset", "elementstatsfortop.command.reset");
        this.statisticsManager = statisticsManager;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_reset"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 1) {
            this.sendCurrentHelp(sender);
            return;
        }
        StatsType statsType;
        try {
            statsType = StatsType.valueOf(args[0]);
        }
        catch (final Exception e) {
            sender.sendMessage(this.configManager.getMessage("stats_does_not_exists"));
            return;
        }
        this.statisticsManager.reset(statsType);
        sender.sendMessage(this.configManager.getMessage("stats_reset"));
    }
    
    @Override
    public Collection<String> onSuggest(final CommandSender sender, final String[] args) {
        if (args.length != 1) {
            return (Collection<String>)Collections.emptyList();
        }
        final Set<String> matches = new HashSet<String>();
        final String search = args[0].toLowerCase();
        for (final StatsType statsType : StatsType.values()) {
            if (statsType.name().toLowerCase().startsWith(search)) {
                matches.add(statsType.name());
            }
        }
        return matches;
    }
}
