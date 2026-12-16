// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import dev.lone.itemsadder.api.CustomStack;
import org.bukkit.Bukkit;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import java.util.List;
import org.bukkit.OfflinePlayer;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import javax.annotation.Nullable;
import org.bukkit.configuration.ConfigurationSection;

public class ItemsUtils
{
    public static ItemStack fromConfiguration(@Nullable final ConfigurationSection cs, final Player player) {
        if (cs == null) {
            return new ItemStack(Material.AIR);
        }
        ItemStack itemStack = fromItemsAdder(cs.getString("items-adder"));
        if (itemStack == null) {
            Material material = Material.PAPER;
            int stackSize = 1;
            if (cs.isString("material")) {
                final String str = cs.getString("material");
                if (str != null) {
                    material = Material.getMaterial(str);
                }
                if (material == null) {
                    material = Material.PAPER;
                }
            }
            if (cs.isInt("stack-size")) {
                stackSize = cs.getInt("stack-size");
                if (stackSize <= 0) {
                    stackSize = 1;
                }
            }
            itemStack = new ItemStack(material, stackSize);
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            String name = null;
            final List<String> finalLore = new ArrayList<String>();
            int model = 0;
            if (cs.isString("name")) {
                name = Utils.PAPIParse(StringUtils.translateColor(cs.getString("name")), (OfflinePlayer)player);
            }
            if (cs.isList("lore")) {
                final List<String> lore = cs.getStringList("lore");
                for (final String s : lore) {
                    finalLore.add(Utils.PAPIParse(StringUtils.translateColor(s), null));
                }
            }
            if (cs.isInt("model-data")) {
                model = cs.getInt("model-data");
            }
            if (name != null) {
                itemMeta.setDisplayName(name);
            }
            if (model > 0) {
                itemMeta.setCustomModelData(Integer.valueOf(model));
            }
            if (finalLore.size() > 0) {
                itemMeta.setLore((List)finalLore);
            }
            itemStack.setItemMeta(itemMeta);
        }
        if (cs.isConfigurationSection("leather-color") && itemStack.getItemMeta() instanceof LeatherArmorMeta) {
            final ConfigurationSection csColor = cs.getConfigurationSection("leather-color");
            if (csColor != null) {
                final LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)itemStack.getItemMeta();
                leatherArmorMeta.setColor(Color.fromRGB(csColor.getInt("red"), csColor.getInt("green"), csColor.getInt("blue")));
                itemStack.setItemMeta((ItemMeta)leatherArmorMeta);
            }
        }
        return itemStack;
    }
    
    public ItemStack fromConfiguration(final ConfigurationSection cs) {
        return fromConfiguration(cs, null);
    }
    
    public static ItemStack fromItemsAdder(final String str) {
        if (str != null && Bukkit.getServer().getPluginManager().isPluginEnabled("ItemsAdder")) {
            final CustomStack customStack = CustomStack.getInstance(str);
            if (customStack != null) {
                return customStack.getItemStack();
            }
        }
        return null;
    }
}
