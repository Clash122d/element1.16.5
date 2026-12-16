// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import java.util.Iterator;
import org.bukkit.Bukkit;
import ru.elementcraft.elementstatsfortop.StatisticsRewards;
import java.util.Collection;
import ru.elementcraft.elementstatsfortop.PlayerStats;
import java.util.ArrayList;
import ru.elementcraft.elementstatsfortop.StatsType;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;

public class CommandReward extends CommandNodeBukkit
{
    private final StatisticsManager statisticsManager;
    
    public CommandReward(final ConfigManager configManager, final CommandNodeBukkit root, final StatisticsManager statisticsManager) {
        super(configManager, root, "reward", "elementstatsfortop.command.reward");
        this.statisticsManager = statisticsManager;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_reward"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        for (final StatsType type : StatsType.values()) {
            final List<PlayerStats> sortedStats = new ArrayList<PlayerStats>(this.statisticsManager.getStatistics(type).getAllPlayerStats());
            Collections.sort(sortedStats);
            if (!sortedStats.isEmpty()) {
                final StatisticsRewards rewards = this.configManager.getStatisticsRewards(type);
                final PlayerStats first = sortedStats.get(0);
                this.sendReward(rewards.getFirst(), first.getName());
                if (sortedStats.size() >= 2) {
                    final PlayerStats second = sortedStats.get(1);
                    this.sendReward(rewards.getSecond(), second.getName());
                }
                if (sortedStats.size() >= 3) {
                    final PlayerStats third = sortedStats.get(2);
                    this.sendReward(rewards.getThird(), third.getName());
                }
                if (sortedStats.size() > 3) {
                    for (int i = 3; i < sortedStats.size(); ++i) {
                        final PlayerStats other = sortedStats.get(i);
                        this.sendReward(rewards.getOther(), other.getName());
                    }
                }
            }
        }
        sender.sendMessage(this.configManager.getMessage("reward_successfully"));
    }
    
    private void sendReward(final List<String> commands, final String name) {
        for (final String command : commands) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", name));
        }
    }
}
