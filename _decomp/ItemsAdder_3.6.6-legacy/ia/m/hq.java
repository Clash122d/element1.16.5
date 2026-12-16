// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.a;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hQ extends iw
{
    public hQ() {
        Main.bs("iacolor").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        Player player;
        if (array.length == 1) {
            if (!(commandSender instanceof Player)) {
                return hN.a(commandSender);
            }
            player = (Player)commandSender;
        }
        else {
            if (array.length != 2) {
                ru.i(commandSender, Main.Ax.dR("wrong-command-usage") + ChatColor.YELLOW + " /iacolor <color> [player]. Example: /iacolor #32a852 LoneDev");
                return true;
            }
            if (!a.b(commandSender, "ia.user.ia.categories.others")) {
                return true;
            }
            player = Bukkit.getPlayer(array[1]);
            if (player == null) {
                ru.h(commandSender, "player-offline");
                return true;
            }
        }
        final Color eb = rL.eb(array[0]);
        if (eb == null) {
            ru.i(commandSender, "Invalid hex color.");
            return true;
        }
        final ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        final ItemMeta itemMeta = itemInMainHand.getItemMeta();
        if (itemMeta instanceof PotionMeta) {
            ((PotionMeta)itemMeta).setColor(eb);
        }
        else {
            if (!(itemMeta instanceof LeatherArmorMeta)) {
                ru.h(commandSender, "not-colorable");
                return true;
            }
            ((LeatherArmorMeta)itemMeta).setColor(eb);
        }
        itemInMainHand.setItemMeta(itemMeta);
        ru.h(commandSender, "colored-successfully");
        return true;
    }
}
