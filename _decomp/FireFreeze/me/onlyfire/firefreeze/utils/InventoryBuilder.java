// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import org.bukkit.inventory.Inventory;

public class InventoryBuilder
{
    private Inventory inventory;
    private int rows;
    private String title;
    private Map<ItemStack, Integer> items;
    
    public InventoryBuilder() {
        this.rows = 0;
        this.title = "";
        this.items = new HashMap<ItemStack, Integer>();
    }
    
    public InventoryBuilder setRows(final int rows) {
        this.rows = rows;
        return this;
    }
    
    public InventoryBuilder setTitle(final String title) {
        this.title = ColorUtil.colorize(title);
        return this;
    }
    
    public InventoryBuilder addItem(final ItemStack item, final int pos) {
        this.items.put(item, pos);
        return this;
    }
    
    public InventoryBuilder build() {
        this.inventory = Bukkit.createInventory((InventoryHolder)null, this.rows * 9, this.title);
        for (final Map.Entry<ItemStack, Integer> items : this.items.entrySet()) {
            this.inventory.setItem((int)items.getValue(), (ItemStack)items.getKey());
        }
        return this;
    }
    
    public void send(final Player player) {
        player.openInventory(this.inventory);
    }
}
