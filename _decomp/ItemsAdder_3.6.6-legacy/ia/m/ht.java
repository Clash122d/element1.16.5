// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hT extends iw
{
    public hT() {
        Main.bs("iadebug").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!iw.a(1, array)) {
            ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
            ru.i(commandSender, rL.f("&e/iadebug <action> [arguments]"));
            ru.i(commandSender, rL.f("&6Example: &e/iadebug region"));
            return true;
        }
        if (array[0].equals("region")) {
            di di = null;
            if (commandSender instanceof Player) {
                final Player player = (Player)commandSender;
                if (array.length == 1) {
                    di = G.k().a(player.getLocation());
                }
            }
            if (di == null) {
                if (!iw.a(4, array)) {
                    ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
                    ru.i(commandSender, rL.f("&e/iadebug <action> [arguments]"));
                    ru.i(commandSender, rL.f("&6Example: &e/iadebug region"));
                    return true;
                }
                try {
                    di = G.k().a(Bukkit.getWorld(array[1]), Integer.parseInt(array[2]), Integer.parseInt(array[3]));
                }
                catch (final Throwable t) {
                    ru.i(commandSender, "Command error. Make sure you used it correctly.");
                    return true;
                }
            }
            ru.i(commandSender, "Region: " + di.fY());
            ru.i(commandSender, "Loaded Chunks: " + di.fX());
            ru.i(commandSender, "Size: " + di.fZ());
        }
        return true;
    }
}
