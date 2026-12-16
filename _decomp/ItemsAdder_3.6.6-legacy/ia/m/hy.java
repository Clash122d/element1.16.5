// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hY extends iw
{
    public hY() {
        Main.bs("iaget").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!(commandSender instanceof Player)) {
            ru.dV(Main.Ax.dR("command-ingame-only"));
            return true;
        }
        final Player player = (Player)commandSender;
        if (!iw.a(1, array)) {
            ru.n(player, Main.Ax.dR("wrong-command-usage"));
            ru.n(player, ChatColor.YELLOW + "/iaget " + ChatColor.AQUA + "<itemNameInConfig> [amount]");
            ru.n(player, ChatColor.GOLD + "Example: " + ChatColor.YELLOW + "/iaget " + ChatColor.AQUA + "sword1");
            return true;
        }
        if (G.k().o(array[0])) {
            final ItemStack x = G.k().x(array[0]);
            int m = 1;
            if (array.length > 1) {
                m = rL.m(array[1], 1);
            }
            x.setAmount(m);
            rm.d(player, x);
            ru.n(player, Main.Ax.dR("obtained-item").replace("{item}", array[0]));
        }
        else {
            ru.n(player, Main.Ax.dR("item-not-found").replace("{item}", array[0]));
        }
        return true;
    }
}
