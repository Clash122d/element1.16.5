// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import java.util.Iterator;
import java.util.ArrayList;
import me.onlyfire.firefreeze.Firefreeze;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder
{
    private ItemStack item;
    private ItemMeta meta;
    private String path;
    
    public ItemBuilder() {
        this.path = "";
    }
    
    public ItemBuilder setPath(final String path) {
        this.path = path;
        return this;
    }
    
    public ItemBuilder setMaterial(final Material material) {
        this.item = new ItemStack(material);
        this.meta = this.item.getItemMeta();
        return this;
    }
    
    public ItemBuilder setAmount(final int amount) {
        this.item.setAmount(amount);
        return this;
    }
    
    public ItemBuilder setName(final String name) {
        this.meta.setDisplayName(ColorUtil.colorize(name));
        return this;
    }
    
    public ItemBuilder setLore(final List<String> lore) {
        if (Firefreeze.getInstance().getConfigFile().getBoolean(this.path + ".enable_lore")) {
            final List<String> coloredLore = new ArrayList<String>();
            for (final String s : lore) {
                coloredLore.add(ColorUtil.colorize(s));
            }
            this.meta.setLore((List)coloredLore);
        }
        return this;
    }
    
    public ItemStack build() {
        this.item.setItemMeta(this.meta);
        return this.item;
    }
}
