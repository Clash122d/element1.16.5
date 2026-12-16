// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTemplate;
import java.util.Iterator;
import net.md_5.bungee.api.chat.ClickEvent;
import java.util.List;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import me.jasperjh.animatedscoreboard.objects.trigger.Trigger;
import me.jasperjh.animatedscoreboard.objects.ScoreboardWorld;
import org.bukkit.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import org.bukkit.entity.Player;
import net.md_5.bungee.api.chat.TextComponent;
import me.jasperjh.animatedscoreboard.objects.ScoreboardOption;
import me.jasperjh.animatedscoreboard.enums.WorldOption;
import java.util.Map;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class ListCommand implements SubCommandExecutor
{
    private final AnimatedScoreboard plugin;
    
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        this.plugin.getScoreboardHandler().getOptionsWithBoards().entrySet().forEach(option -> this.send(sender, this.buildOptionMessage(option)));
        this.plugin.getScoreboardHandler().getWorlds().keySet().forEach(world -> this.send(sender, this.buildWorldMessage(world)));
        if (this.plugin.getTriggerHandler() != null) {
            this.plugin.getTriggerHandler().getTriggers().values().forEach(trigger -> this.send(sender, this.buildTriggerMessage(trigger)));
        }
    }
    
    private void send(final CommandSender commandSender, final TextComponent textComponent) {
        if (commandSender instanceof Player) {
            ((Player)commandSender).spigot().sendMessage((BaseComponent)textComponent);
        }
        else {
            commandSender.sendMessage(textComponent.toLegacyText());
        }
    }
    
    public TextComponent buildWorldMessage(final String world) {
        final ScoreboardWorld scoreboardWorld = this.plugin.getScoreboardHandler().getScoreboardWorldByName(world);
        final TextComponent message = new TextComponent(ChatColor.YELLOW + world + ChatColor.GRAY + ": ");
        this.addScoreboard(scoreboardWorld.getBoards(), message);
        return message;
    }
    
    public TextComponent buildTriggerMessage(final Trigger trigger) {
        String name = trigger.getEventName();
        final String[] split = name.split("\\.");
        name = split[split.length - 1];
        final TextComponent message = new TextComponent(ChatColor.YELLOW + name + " trigger" + ChatColor.GRAY + ": ");
        final TextComponent text = new TextComponent(ChatColor.AQUA + trigger.getBoardToTrigger().getName());
        final ComponentBuilder hover = new ComponentBuilder(ChatColor.AQUA + "Unable to switch to trigger scoreboards!");
        text.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, hover.create()));
        message.addExtra((BaseComponent)text);
        return message;
    }
    
    private TextComponent buildOptionMessage(final Map.Entry<WorldOption, ScoreboardOption> entry) {
        final String name = entry.getKey().getKeyWord().toUpperCase();
        final TextComponent message = new TextComponent(ChatColor.YELLOW + name + "" + ChatColor.GRAY + ": ");
        final ComponentBuilder hover = new ComponentBuilder(ChatColor.AQUA + "This is a " + ChatColor.DARK_AQUA + entry.getKey().getKeyWord() + ChatColor.AQUA + " scoreboard and will be used when " + ChatColor.DARK_AQUA + entry.getKey().getWhenUsed());
        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, hover.create()));
        this.addScoreboard(entry.getValue().getBoards(), message);
        return message;
    }
    
    private void addScoreboard(final List<String> scoreboards, final TextComponent message) {
        int i = scoreboards.size();
        for (final String scoreboardName : scoreboards) {
            final TextComponent text = new TextComponent(ChatColor.AQUA + scoreboardName + ((i-- > 1) ? (ChatColor.GRAY + ", ") : ""));
            text.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/asb switch " + scoreboardName));
            final ComponentBuilder hover = new ComponentBuilder(ChatColor.AQUA + "Click to switch to " + scoreboardName);
            final PlayerScoreboardTemplate scoreboard = this.plugin.getScoreboardHandler().getScoreboardByName(scoreboardName);
            if (scoreboard != null && scoreboard.hasPermission()) {
                hover.append("\n" + ChatColor.AQUA + "Permission: " + ChatColor.DARK_AQUA + scoreboard.getPermission());
            }
            text.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, hover.create()));
            message.addExtra((BaseComponent)text);
        }
    }
    
    public ListCommand(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
