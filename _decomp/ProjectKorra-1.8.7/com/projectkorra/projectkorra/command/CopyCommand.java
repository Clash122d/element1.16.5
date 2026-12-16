// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.Iterator;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Map;
import java.util.HashMap;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class CopyCommand extends PKCommand
{
    private final String playerNotFound;
    private final String copied;
    private final String failedToBindAll;
    private final String copiedOther;
    
    public CopyCommand() {
        super("copy", "/bending copy <Player> [Player]", ConfigManager.languageConfig.get().getString("Commands.Copy.Description"), new String[] { "copy", "co" });
        this.playerNotFound = ConfigManager.languageConfig.get().getString("Commands.Copy.PlayerNotFound");
        this.copied = ConfigManager.languageConfig.get().getString("Commands.Copy.SuccessfullyCopied");
        this.failedToBindAll = ConfigManager.languageConfig.get().getString("Commands.Copy.FailedToBindAll");
        this.copiedOther = ConfigManager.languageConfig.get().getString("Commands.Copy.Other.SuccessfullyCopied");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.correctLength(sender, args.size(), 1, 2)) {
            return;
        }
        if (args.size() == 1) {
            if (!this.hasPermission(sender) || !this.isPlayer(sender)) {
                return;
            }
            final Player orig = Bukkit.getPlayer((String)args.get(0));
            if (orig == null || !orig.isOnline() || !((Player)sender).canSee(orig)) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerNotFound);
                return;
            }
            final boolean boundAll = this.assignAbilities(sender, orig, (Player)sender, true);
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.copied.replace((CharSequence)"{target}", String.valueOf(ChatColor.YELLOW) + orig.getName() + String.valueOf(ChatColor.GREEN)));
            if (!boundAll) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.failedToBindAll);
            }
        }
        else if (args.size() == 2) {
            if (!this.hasPermission(sender, "assign")) {
                GeneralMethods.sendBrandingMessage(sender, super.noPermissionMessage);
                return;
            }
            final Player orig = ProjectKorra.plugin.getServer().getPlayer((String)args.get(0));
            final Player target = ProjectKorra.plugin.getServer().getPlayer((String)args.get(1));
            if (orig == null || !orig.isOnline() || target == null || !target.isOnline()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.playerNotFound);
                return;
            }
            final boolean boundAll2 = this.assignAbilities(sender, orig, target, false);
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GREEN) + this.copiedOther.replace((CharSequence)"{target1}", String.valueOf(ChatColor.YELLOW) + target.getName() + String.valueOf(ChatColor.GREEN)).replace((CharSequence)"{target2}", String.valueOf(ChatColor.YELLOW) + orig.getName() + String.valueOf(ChatColor.GREEN)));
            GeneralMethods.sendBrandingMessage((CommandSender)target, String.valueOf(ChatColor.GREEN) + this.copied.replace((CharSequence)"{target}", String.valueOf(ChatColor.YELLOW) + orig.getName() + String.valueOf(ChatColor.GREEN)));
            if (!boundAll2) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.failedToBindAll);
            }
        }
    }
    
    private boolean assignAbilities(final CommandSender sender, final Player player, final Player player2, final boolean self) {
        BendingPlayer orig = BendingPlayer.getBendingPlayer(player);
        BendingPlayer target = BendingPlayer.getBendingPlayer(player2);
        if (orig == null) {
            GeneralMethods.createBendingPlayer(player, player.getName());
            orig = BendingPlayer.getBendingPlayer(player);
        }
        if (target == null) {
            GeneralMethods.createBendingPlayer(player2, player2.getName());
            target = BendingPlayer.getBendingPlayer(player2);
        }
        if (orig.isPermaRemoved()) {
            if (self) {
                GeneralMethods.sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.BendingPermanentlyRemoved"));
            }
            else {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + ConfigManager.languageConfig.get().getString("Commands.Preset.Other.BendingPermanentlyRemoved"));
            }
            return false;
        }
        final Map<Integer, String> abilities = new HashMap<Integer, String>(orig.getActualAbilities());
        boolean boundAll = true;
        for (int i = 1; i <= 9; ++i) {
            final CoreAbility coreAbil = CoreAbility.getAbility(abilities.get(i));
            if (coreAbil != null && !target.canBind(coreAbil)) {
                abilities.remove(i);
                boundAll = false;
            }
        }
        target.setAbilities(abilities);
        return boundAll;
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (!sender.hasPermission("bending.command.copy") || args.size() >= 2 || (args.size() >= 1 && !sender.hasPermission("bending.command.copy.assign"))) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if (sender instanceof Player && !((Player)sender).canSee(p)) {
                continue;
            }
            l.add(p.getName());
        }
        return l;
    }
}
