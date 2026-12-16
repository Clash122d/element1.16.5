// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hS extends iw
{
    public hS() {
        Main.bs("iacustommodeldata").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!iw.a(1, array)) {
            ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
            ru.i(commandSender, ChatColor.YELLOW + "/iacustommodeldata " + ChatColor.AQUA + "<itemNameInConfig>");
            ru.i(commandSender, ChatColor.GOLD + "Example: " + ChatColor.YELLOW + "/iacustommodeldata " + ChatColor.AQUA + "sword1");
            return true;
        }
        if (G.k().o(array[0])) {
            final eL n = G.k().n(array[0]);
            ru.i(commandSender, n.getNamespacedID() + " -> " + n.getType() + " {CustomModelData: " + n.bS());
        }
        else {
            ru.i(commandSender, Main.Ax.dR("item-not-found").replace("{item}", array[0]));
        }
        return true;
    }
}
