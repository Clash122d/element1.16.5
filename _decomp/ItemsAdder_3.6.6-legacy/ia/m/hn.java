// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hN extends iw
{
    public hN() {
        Main.bs("ia").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        final iK br = G.k().bR;
        if (!G.k().ak || br == null) {
            return true;
        }
        if (array.length == 0) {
            if (!(commandSender instanceof Player)) {
                return a(commandSender);
            }
            br.EX.aG((Player)commandSender);
        }
        else {
            if (!a.b(commandSender, "ia.user.ia.categories")) {
                return true;
            }
            Player player;
            if (array.length == 2) {
                if (!a.b(commandSender, "ia.user.ia.categories.others")) {
                    return true;
                }
                player = Bukkit.getPlayer(array[1]);
                if (player == null) {
                    ru.h(commandSender, "player-offline");
                    return true;
                }
            }
            else {
                if (!(commandSender instanceof Player)) {
                    return a(commandSender);
                }
                player = (Player)commandSender;
            }
            final String replacement = array[0];
            final iI bg = br.EX.bG(replacement);
            if (bg != null) {
                if (bg.getPermission() == null || commandSender.hasPermission(bg.getPermission())) {
                    bg.h(player, true);
                }
                else {
                    ru.i(commandSender, Main.Ax.dR("no-permission"));
                }
            }
            else {
                ru.i(commandSender, Main.Ax.dR("unknown-category").replace("{name}", replacement));
            }
        }
        return true;
    }
    
    public static boolean a(final CommandSender commandSender) {
        ru.dV(Main.Ax.dR("command-ingame-only"));
        return true;
    }
}
