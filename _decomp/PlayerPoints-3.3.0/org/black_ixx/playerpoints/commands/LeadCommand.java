// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.commands.arguments.StringSuggestingArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.List;
import org.black_ixx.playerpoints.config.SettingKey;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import java.util.HashMap;
import org.black_ixx.playerpoints.PlayerPoints;
import java.util.Map;

public class LeadCommand extends BasePointsCommand
{
    private final Map<String, Integer> pageMap;
    
    public LeadCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
        this.pageMap = new HashMap<String, Integer>();
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String pageArg) {
        final CommandSender sender = context.getSender();
        final String name = sender.getName();
        int current = this.pageMap.getOrDefault(name, 0);
        if (pageArg == null) {
            this.pageMap.put(name, 0);
            this.send(context);
            return;
        }
        if (pageArg.equalsIgnoreCase("prev")) {
            this.pageMap.put(name, current - 1);
            this.send(context);
            return;
        }
        if (pageArg.equalsIgnoreCase("next")) {
            this.pageMap.put(name, current + 1);
            this.send(context);
            return;
        }
        try {
            current = Integer.parseInt(pageArg);
            this.pageMap.put(name, current - 1);
            this.send(context);
        }
        catch (final NumberFormatException ex) {
            this.localeManager.sendCommandMessage(sender, "command-lead-usage");
        }
    }
    
    private void send(final CommandContext context) {
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            final List<SortedPlayer> leaders = this.rosePlugin.getManager(DataManager.class).getTopSortedPoints(null);
            final CommandSender sender = context.getSender();
            final int limit = SettingKey.LEADERBOARD_PER_PAGE.get();
            int currentPage = this.pageMap.getOrDefault(sender.getName(), 0);
            int numPages = (int)Math.ceil(leaders.size() / (double)limit);
            if (currentPage < 0) {
                currentPage = 0;
                this.pageMap.put(sender.getName(), currentPage);
            }
            else if (currentPage >= numPages) {
                currentPage = numPages - 1;
                this.pageMap.put(sender.getName(), currentPage);
            }
            if (leaders.isEmpty()) {
                currentPage = 0;
                numPages = 0;
            }
            final List<SortedPlayer> listedPlayers = (List<SortedPlayer>)leaders.stream().skip(currentPage * (long)limit).limit(limit).collect(Collectors.toList());
            this.localeManager.sendCommandMessage(sender, "command-lead-title", StringPlaceholders.builder("page", currentPage + 1).add("pages", numPages).build());
            for (int i = 0; i < listedPlayers.size(); ++i) {
                final int position = currentPage * limit + i + 1;
                final SortedPlayer player = listedPlayers.get(i);
                this.localeManager.sendSimpleCommandMessage(sender, "command-lead-entry", StringPlaceholders.builder("position", position).add("player", player.getUsername()).add("amount", PointsUtils.formatPoints(player.getPoints())).add("currency", this.localeManager.getCurrencyName(player.getPoints())).build());
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("lead").descriptionKey("command-lead-description").permission("playerpoints.lead").arguments(ArgumentsDefinition.builder().optional("page", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(new String[] { "prev", "next", "1" })).build()).build();
    }
}
