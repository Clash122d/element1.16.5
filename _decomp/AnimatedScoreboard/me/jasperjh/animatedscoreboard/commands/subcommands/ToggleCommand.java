// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import java.util.Optional;
import me.jasperjh.animatedscoreboard.enums.Messages;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class ToggleCommand implements SubCommandExecutor
{
    private final AnimatedScoreboard plugin;
    private final SubToggleOnCommand toggleOnSubCommand;
    private final SubToggleOffCommand toggleOffSubCommand;
    
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        final Optional<Player> optionalTarget = placeholderData.getData("target", Player.class);
        if (optionalTarget.isPresent()) {
            final Player target = optionalTarget.get();
            final ScoreboardPlayer scoreboardPlayer = this.plugin.getScoreboardHandler().getPlayer(target);
            if (scoreboardPlayer.toggle()) {
                Messages.TOGGLE_ON_OTHER_TARGET.send((CommandSender)target, "%sender%", sender.getName());
                Messages.TOGGLE_ON_OTHER_SENDER.send(sender, "%target%", target.getName());
            }
            else {
                Messages.TOGGLE_OFF_OTHER_TARGET.send((CommandSender)target, "%sender%", sender.getName());
                Messages.TOGGLE_OFF_OTHER_SENDER.send(sender, "%target%", target.getName());
            }
            return;
        }
        if (!(sender instanceof Player)) {
            Messages.ONLY_PLAYER.send(sender, new String[0]);
            return;
        }
        final Player player = (Player)sender;
        final ScoreboardPlayer scoreboardPlayer = this.plugin.getScoreboardHandler().getPlayer(player);
        if (scoreboardPlayer.toggle()) {
            Messages.TOGGLE_ON.send((CommandSender)player, new String[0]);
        }
        else {
            Messages.TOGGLE_OFF.send((CommandSender)player, new String[0]);
        }
    }
    
    public ToggleCommand(final AnimatedScoreboard plugin) {
        this.toggleOnSubCommand = new SubToggleOnCommand();
        this.toggleOffSubCommand = new SubToggleOffCommand();
        this.plugin = plugin;
    }
    
    public SubToggleOnCommand getToggleOnSubCommand() {
        return this.toggleOnSubCommand;
    }
    
    public SubToggleOffCommand getToggleOffSubCommand() {
        return this.toggleOffSubCommand;
    }
    
    private class SubToggleOnCommand implements SubCommandExecutor
    {
        @Override
        public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
            final Optional<Player> optionalTarget = placeholderData.getData("target", Player.class);
            if (optionalTarget.isPresent()) {
                final Player target = optionalTarget.get();
                final ScoreboardPlayer scoreboardPlayer = ToggleCommand.this.plugin.getScoreboardHandler().getPlayer(target);
                scoreboardPlayer.enableScoreboard();
                Messages.TOGGLE_ON_OTHER_TARGET.send((CommandSender)target, "%sender%", sender.getName());
                Messages.TOGGLE_ON_OTHER_SENDER.send(sender, "%target%", target.getName());
                return;
            }
            if (!(sender instanceof Player)) {
                Messages.ONLY_PLAYER.send(sender, new String[0]);
                return;
            }
            final Player player = (Player)sender;
            final ScoreboardPlayer scoreboardPlayer = ToggleCommand.this.plugin.getScoreboardHandler().getPlayer(player);
            scoreboardPlayer.enableScoreboard();
            Messages.TOGGLE_ON.send((CommandSender)player, new String[0]);
        }
    }
    
    private class SubToggleOffCommand implements SubCommandExecutor
    {
        @Override
        public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
            final Optional<Player> optionalTarget = placeholderData.getData("target", Player.class);
            if (optionalTarget.isPresent()) {
                final Player target = optionalTarget.get();
                final ScoreboardPlayer scoreboardPlayer = ToggleCommand.this.plugin.getScoreboardHandler().getPlayer(target);
                scoreboardPlayer.disableScoreboard();
                Messages.TOGGLE_OFF_OTHER_TARGET.send((CommandSender)target, "%sender%", sender.getName());
                Messages.TOGGLE_OFF_OTHER_SENDER.send(sender, "%target%", target.getName());
                return;
            }
            if (!(sender instanceof Player)) {
                Messages.ONLY_PLAYER.send(sender, new String[0]);
                return;
            }
            final Player player = (Player)sender;
            final ScoreboardPlayer scoreboardPlayer = ToggleCommand.this.plugin.getScoreboardHandler().getPlayer(player);
            scoreboardPlayer.disableScoreboard();
            Messages.TOGGLE_OFF.send((CommandSender)player, new String[0]);
        }
    }
}
