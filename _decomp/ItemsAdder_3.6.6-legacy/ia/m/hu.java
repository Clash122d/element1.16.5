// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hU extends iw
{
    public hU() {
        Main.bs("iadrop").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!iw.a(2, array)) {
            this.d(commandSender);
            return true;
        }
        boolean b = false;
        if (G.k().o(array[0])) {
            final ItemStack clone = G.k().n(array[0]).clone();
            Location location;
            if (rL.g(array[1])) {
                if (array.length < 5) {
                    this.d(commandSender);
                    return true;
                }
                if (!rL.g(array[1]) || !rL.g(array[2]) || !rL.g(array[3])) {
                    this.d(commandSender);
                    return true;
                }
                final World world = Bukkit.getWorld(array[4]);
                if (world == null) {
                    ru.i(commandSender, ChatColor.RED + "World " + array[4] + " not found");
                    return true;
                }
                location = new Location(world, (double)rL.b(array[1], 0.0f), (double)rL.b(array[2], 0.0f), (double)rL.b(array[3], 0.0f));
                int m = 1;
                if (array.length > 5) {
                    m = rL.m(array[5], 1);
                }
                clone.setAmount(m);
            }
            else {
                final Player player = Bukkit.getPlayer(array[1]);
                if (player == null) {
                    ru.i(commandSender, Main.Ax.dR("player-offline"));
                    return true;
                }
                location = player.getLocation();
                int i = 1;
                if (array.length > 2) {
                    i = rL.m(array[2], 1);
                }
                clone.setAmount(i);
                b = true;
            }
            rR.a(location, clone);
            if (b) {
                ru.i(commandSender, Main.Ax.dR("dropped-item-player").replace("{item}", array[0]).replace("{player}", array[1]));
            }
            else {
                ru.i(commandSender, Main.Ax.dR("dropped-item-coords").replace("{item}", array[0]).replace((CharSequence)"{coords}", location.getBlockX() + " " + location.getBlockY() + " " + location.getBlockZ() + " " + location.getWorld().getName()));
            }
            return true;
        }
        ru.i(commandSender, Main.Ax.dR("item-not-found").replace("{item}", array[0]));
        return true;
    }
    
    private void d(final CommandSender commandSender) {
        ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
        ru.i(commandSender, rL.f("&e/iadrop <itemname> <player|x y z world> [amount]"));
        ru.i(commandSender, rL.f("&6Example: &e/iadrop ruby Notch 3"));
    }
}
