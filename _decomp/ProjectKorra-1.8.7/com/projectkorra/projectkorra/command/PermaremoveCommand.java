// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class PermaremoveCommand extends PKCommand
{
    private final String playerIsOffline;
    private final String restored;
    private final String restoredConfirm;
    private final String removed;
    private final String removedConfirm;
    
    public PermaremoveCommand() {
        super("permaremove", "/bending permaremove <Player>", ConfigManager.languageConfig.get().getString("Commands.PermaRemove.Description"), new String[] { "permaremove", "premove", "permremove", "pr" });
        this.playerIsOffline = ConfigManager.languageConfig.get().getString("Commands.PermaRemove.PlayerOffline");
        this.restored = ConfigManager.languageConfig.get().getString("Commands.PermaRemove.Restored");
        this.restoredConfirm = ConfigManager.languageConfig.get().getString("Commands.PermaRemove.RestoredConfirm");
        this.removed = ConfigManager.languageConfig.get().getString("Commands.PermaRemove.Removed");
        this.removedConfirm = ConfigManager.languageConfig.get().getString("Commands.PermaRemove.RemovedConfirm");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (args.size() == 1) {
            this.permaremove(sender, args.get(0));
        }
        else if (args.size() == 0 && this.isPlayer(sender)) {
            this.permaremove(sender, sender.getName());
        }
    }
    
    private void permaremove(final CommandSender sender, final String target) {
        final Player player = Bukkit.getPlayer(target);
        if (player == null) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerIsOffline);
            return;
        }
        BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            GeneralMethods.createBendingPlayer(player, player.getName());
            bPlayer = BendingPlayer.getBendingPlayer(player.getName());
        }
        if (bPlayer.isPermaRemoved()) {
            bPlayer.setPermaRemoved(false);
            GeneralMethods.savePermaRemoved(bPlayer);
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.GREEN) + this.restored);
            if (!(sender instanceof Player) || !sender.getName().equalsIgnoreCase(target)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.restoredConfirm.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + player.getName() + String.valueOf(ChatColor.GREEN)));
            }
        }
        else {
            bPlayer.clearAllElement();
            GeneralMethods.saveElements(bPlayer);
            bPlayer.setPermaRemoved(true);
            GeneralMethods.savePermaRemoved(bPlayer);
            GeneralMethods.removeUnusableAbilities(player.getName());
            GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + this.removed);
            if (!(sender instanceof Player) || !sender.getName().equalsIgnoreCase(target)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.removedConfirm.replace((CharSequence)"{target}", String.valueOf(ChatColor.DARK_AQUA) + player.getName() + String.valueOf(ChatColor.RED)));
            }
            Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerChangeElementEvent(sender, player, null, PlayerChangeElementEvent.Result.PERMAREMOVE));
        }
    }
    
    public boolean hasPermission(final CommandSender sender) {
        if (!sender.hasPermission("bending.admin.permaremove")) {
            GeneralMethods.sendBrandingMessage(sender, super.noPermissionMessage);
            return false;
        }
        return true;
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (args.size() >= 1 || !sender.hasPermission("bending.command.permaremove")) {
            return new ArrayList<String>();
        }
        final List<String> players = new ArrayList<String>();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            players.add(p.getName());
        }
        return players;
    }
}
