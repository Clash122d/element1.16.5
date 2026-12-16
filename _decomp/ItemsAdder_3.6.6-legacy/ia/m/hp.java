// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hP extends iw
{
    public hP() {
        Main.bs("iacleancache").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (array.length > 0) {
            final String s2 = array[0];
            switch (s2) {
                case "items": {
                    final int j = pX.ne().j(commandSender);
                    if (!(commandSender instanceof Player)) {
                        ru.i(commandSender, " ");
                        ru.i(commandSender, " ");
                    }
                    ru.i(commandSender, "You should regenerate your resourcepack now. http://bit.ly/host-cleancache");
                    if (!(commandSender instanceof Player)) {
                        ru.i(commandSender, " ");
                        ru.i(commandSender, " ");
                    }
                    if (j > 0) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "iareload");
                    }
                    return true;
                }
                case "blocks": {
                    final int nq = pX.ne().nq();
                    if (!(commandSender instanceof Player)) {
                        ru.i(commandSender, " ");
                        ru.i(commandSender, " ");
                    }
                    ru.i(commandSender, "Removed " + nq + " unused blocks from cache. Check console for more info.");
                    ru.i(commandSender, "You should regenerate your resourcepack now. http://bit.ly/host-cleancache");
                    if (!(commandSender instanceof Player)) {
                        ru.i(commandSender, " ");
                        ru.i(commandSender, " ");
                    }
                    if (nq > 0) {
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "iareload");
                    }
                    return true;
                }
            }
        }
        commandSender.sendMessage(Main.Ax.dR("wrong-command-usage") + ChatColor.YELLOW + " /iacleancache <items|blocks>");
        return true;
    }
}
