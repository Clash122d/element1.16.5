// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.utils;

import java.util.Arrays;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.HashMap;
import org.bukkit.Material;

public class ItemBuilder
{
    public static ItemStack buildItem(final Material material, final int amount, final String name, final HashMap<Enchantment, Integer> enchantments, final ArrayList<String> loreList) {
        final ItemStack item = new ItemStack(material, amount);
        final ItemMeta itemMeta = item.getItemMeta();
        if (itemMeta != null) {
            if (enchantments != null) {
                for (final Enchantment enchantment : enchantments.keySet()) {
                    itemMeta.addEnchant(enchantment, (int)enchantments.get(enchantment), true);
                }
            }
            if (loreList != null) {
                itemMeta.setLore((List)loreList);
            }
            if (name != null) {
                itemMeta.setDisplayName(name);
            }
            item.setItemMeta(itemMeta);
        }
        return item;
    }
    
    public static ArrayList<String> createLoreList(final String... lines) {
        return (ArrayList)Arrays.asList(lines);
    }
}
