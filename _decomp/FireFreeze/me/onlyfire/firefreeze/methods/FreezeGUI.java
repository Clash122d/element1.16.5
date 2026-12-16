// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.methods;

import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.Material;
import me.onlyfire.firefreeze.utils.ItemBuilder;
import me.onlyfire.firefreeze.utils.InventoryBuilder;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.entity.Player;

public class FreezeGUI
{
    public void add(final Player player) {
        final Firefreeze plugin = Firefreeze.getInstance();
        final InventoryBuilder builder = new InventoryBuilder().setTitle(plugin.getConfigFile().getString("freeze_methods.gui.name")).setRows(plugin.getConfigFile().getInt("freeze_methods.gui.rows"));
        for (String sec : plugin.getConfigFile().getSection("freeze_methods.gui.items").getKeys(false)) {
            final String path = "freeze_methods.gui.items." + sec;
            final ItemStack item = new ItemBuilder().setPath(path).setMaterial(Material.getMaterial(plugin.getConfigFile().getString(path + ".material"))).setAmount(1).setName(plugin.getConfigFile().getString(path + ".name")).setLore(plugin.getConfigFile().getStringList(path + ".lore")).build();
            builder.addItem(item, plugin.getConfigFile().getInt(path + ".slot"));
        }
        builder.build().send(player);
    }
}
