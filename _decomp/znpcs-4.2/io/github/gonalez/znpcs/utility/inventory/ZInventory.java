// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.inventory;

import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import io.github.gonalez.znpcs.utility.Utils;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;

public class ZInventory
{
    private static final int MAX_ROWS = 6;
    private final Player player;
    private ZInventoryPage page;
    private Inventory inventory;
    
    public ZInventory(final Player player) {
        this.player = player;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public ZInventoryPage getPage() {
        return this.page;
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public void setCurrentPage(final ZInventoryPage page) {
        this.page = page;
    }
    
    public Inventory build(final ZInventoryPage page) {
        if (page == null) {
            throw new IllegalStateException("page is null");
        }
        if (page.getRows() / 9 > 6) {
            throw new IllegalArgumentException(String.format("Unexpected rows size. Has %d, max %d", page.getRows(), 6));
        }
        this.setCurrentPage(page);
        page.getInventoryItems().removeIf(zInventoryItem -> !zInventoryItem.isDefault());
        page.update();
        this.inventory = Bukkit.createInventory((InventoryHolder)new ZInventoryHolder(this), page.getRows(), Utils.toColor(page.getPageName()));
        page.getInventoryItems().forEach(zInventoryItem -> this.inventory.setItem(zInventoryItem.getSlot(), zInventoryItem.getItemStack()));
        return this.inventory;
    }
    
    public Inventory build() {
        return this.build(this.page);
    }
}
