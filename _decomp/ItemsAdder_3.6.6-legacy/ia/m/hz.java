// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hZ extends iw
{
    public hZ() {
        Main.bs("iagive").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!iw.a(2, array)) {
            ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
            ru.i(commandSender, rL.f("&e/iagive &b<player> <itemNameInConfig> [amount] [silent]"));
            ru.i(commandSender, rL.f("&6Example: &e/iagive &bNotch sword2 3"));
            return true;
        }
        final boolean b = array.length == 4 && array[3].equalsIgnoreCase("silent");
        final Player player = Bukkit.getPlayer(array[0]);
        if (player == null) {
            if (!b) {
                ru.i(commandSender, Main.Ax.dR("player-offline"));
            }
            return true;
        }
        if (G.k().o(array[1])) {
            final ItemStack x = G.k().x(array[1]);
            int m = 1;
            if (array.length > 2) {
                m = rL.m(array[2], 1);
            }
            x.setAmount(m);
            rm.d(player, x);
            if (!b) {
                ru.i(commandSender, Main.Ax.dR("given-item").replace("{item}", array[1]).replace("{player}", player.getDisplayName()));
                ru.n(player, Main.Ax.dR("obtained-item").replace("{item}", x.getItemMeta().getDisplayName()));
            }
        }
        else if (!b) {
            ru.i(commandSender, Main.Ax.dR("item-not-found").replace("{item}", array[1]));
        }
        return true;
    }
}
