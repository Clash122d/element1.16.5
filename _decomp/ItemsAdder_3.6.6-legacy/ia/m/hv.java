// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hV extends iw
{
    public hV() {
        Main.bs("iadurability").setExecutor((CommandExecutor)this);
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
        if (!a.b((CommandSender)player, "ia.admin.iadurability")) {
            return true;
        }
        if (!iw.a(1, array)) {
            ru.n(player, Main.Ax.dR("wrong-command-usage"));
            ru.n(player, rL.f("&e/iadurability &b<amount>"));
            ru.n(player, rL.f("&6Example: &e/iadurability &b300"));
            return true;
        }
        final ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        if (!rm.ad(itemInMainHand.getType())) {
            ru.i(commandSender, Main.Ax.dR("cannot-set-durability"));
            return true;
        }
        if (!eT.I(itemInMainHand)) {
            ru.i(commandSender, Main.Ax.dR("set-durability-successfully"));
            rm.l(itemInMainHand, Integer.parseInt(array[0]));
            return true;
        }
        eT.e(itemInMainHand, Integer.parseInt(array[0]));
        eT.R(itemInMainHand);
        eT.O(itemInMainHand);
        ru.i(commandSender, Main.Ax.dR("set-durability-successfully"));
        return true;
    }
}
