// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import dev.lone.itemsadder.Main;
import org.bukkit.command.CommandExecutor;

public class hW implements CommandExecutor
{
    public hW() {
        Main.bs("iaemote").setExecutor((CommandExecutor)this);
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!R.di) {
            ru.i(commandSender, ChatColor.YELLOW + "custom-entities is disabled in config.yml");
            return true;
        }
        if (!R.dj) {
            ru.i(commandSender, ChatColor.RED + "Emotes are disabled in config.yml");
            return true;
        }
        if (array.length > 0) {
            if (ad.Y().aa()) {
                Player player;
                if (array.length > 1) {
                    if (!commandSender.hasPermission("ia.user.iaemote.others")) {
                        ru.i(commandSender, Main.Ax.dR("no-permission-detail").replace("{permission}", "ia.user.iaemote.others"));
                        return true;
                    }
                    player = Bukkit.getPlayer(array[1]);
                }
                else {
                    if (!(commandSender instanceof Player)) {
                        ru.dV(Main.Ax.dR("command-ingame-only"));
                        return true;
                    }
                    player = (Player)commandSender;
                }
                if (player == null) {
                    ru.i(commandSender, Main.Ax.dR("player-offline"));
                    return true;
                }
                if (a.a(commandSender, a.bC(array[0]))) {
                    if (array[0].equals("idle")) {
                        ru.i(commandSender, ChatColor.RED + "This animation cannot be used on players: " + array[0]);
                        return true;
                    }
                    if (ad.Y().f(player, array[0]) == af.UNKNOWN_EMOTE) {
                        ru.i(commandSender, ChatColor.RED + "Unknown emote " + array[0]);
                    }
                }
            }
            else {
                ru.i(commandSender, ChatColor.RED + "FATAL ERROR! Can't find player model.");
                ru.dU("FATAL ERROR! Can't find player model.");
            }
        }
        else {
            ru.i(commandSender, ChatColor.YELLOW + "Specify an animation.");
        }
        return true;
    }
}
