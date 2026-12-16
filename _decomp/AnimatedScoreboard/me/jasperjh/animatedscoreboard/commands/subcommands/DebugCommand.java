// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;
import org.bukkit.scoreboard.Objective;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.scoreboard.DisplaySlot;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.jasperjh.animatedscoreboard.hooks.PluginHook;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.enums.ConfigSetting;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.objects.ServerVersion;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class DebugCommand implements SubCommandExecutor
{
    private final AnimatedScoreboard plugin;
    
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        final ServerVersion current = ServerVersion.current();
        this.send(sender, "&7[&cASB&7] &aDebug information:");
        this.send(sender, "&a - Plugin version: " + this.plugin.getDescription().getVersion());
        this.send(sender, "&a - Server version: " + Bukkit.getServer().getVersion());
        this.send(sender, "&a - Detected server version: " + current.getMinecraftVersion().name() + " (" + current.getExactVersion() + ", minor: " + current.getMinorVersion() + ")");
        this.send(sender, "&a - Relocated server: " + current.isRelocated());
        this.send(sender, "&a - Full support: " + current.isFullySupported());
        this.send(sender, "&a - Force legacy: " + ConfigSetting.FORCE_LEGACY.getValue());
        this.send(sender, "&a - Implementation: " + this.plugin.getScoreboardImplementation().getClass().getSimpleName());
        this.send(sender, "&a - Enabled hooks: " + this.compileHooks());
        if (!(sender instanceof Player)) {
            return;
        }
        final Player player = (Player)sender;
        this.send(sender, "&a - Scoreboard State: " + this.getScoreboardState(player));
    }
    
    public void send(final CommandSender sender, final String message) {
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
    }
    
    private String compileHooks() {
        final List<PluginHook> enabledHooks = this.plugin.getHookManager().getEnabledHooks();
        if (enabledHooks == null || enabledHooks.isEmpty()) {
            return "&7None";
        }
        return enabledHooks.stream().map((Function<? super Object, ?>)PluginHook::getName).collect((Collector<? super Object, ?, String>)Collectors.joining("&7, &a"));
    }
    
    private String getScoreboardState(final Player player) {
        final ScoreboardPlayer scoreboardPlayer = this.plugin.getScoreboardHandler().getPlayer(player);
        if (scoreboardPlayer == null) {
            return "Unknown (invalid scoreboard player state)";
        }
        if (!scoreboardPlayer.isScoreboardEnabled()) {
            return "Disabled (Toggled off)";
        }
        if (scoreboardPlayer.isPaused()) {
            final Objective objective = player.getScoreboard().getObjective(DisplaySlot.SIDEBAR);
            String viewing = "unknown scoreboard";
            if (objective != null) {
                viewing = objective.getName() + " / " + objective.getDisplayName();
            }
            return "Paused (occupied by " + viewing + "&a)";
        }
        if (scoreboardPlayer.hasTemporaryScoreboard()) {
            final PlayerScoreboard scoreboard = scoreboardPlayer.getScoreboard();
            String viewing = "no scoreboard";
            if (scoreboard != null) {
                viewing = scoreboard.getName();
            }
            return "Temporary ASB (" + viewing + ")";
        }
        if (scoreboardPlayer.hasScoreboard()) {
            final PlayerScoreboard scoreboard = scoreboardPlayer.getScoreboard();
            String viewing = "no scoreboard";
            if (scoreboard != null) {
                viewing = scoreboard.getName();
            }
            return "ASB (" + viewing + ")";
        }
        return "Nothing";
    }
    
    public DebugCommand(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
