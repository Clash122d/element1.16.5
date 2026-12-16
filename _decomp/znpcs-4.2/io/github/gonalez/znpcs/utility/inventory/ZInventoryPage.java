// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.inventory;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.ChatColor;
import io.github.gonalez.znpcs.utility.itemstack.ItemStackBuilder;
import org.bukkit.Material;
import java.util.ArrayList;
import java.util.List;

public abstract class ZInventoryPage
{
    private final ZInventory zInventory;
    private final String pageName;
    private final int rows;
    private final List<ZInventoryItem> inventoryItems;
    
    public ZInventoryPage(final ZInventory zInventory, final String inventoryName, final int rows) {
        this.zInventory = zInventory;
        this.pageName = inventoryName;
        this.rows = rows * 9;
        this.inventoryItems = new ArrayList<ZInventoryItem>();
        if (zInventory.getInventory() != null) {
            final ZInventoryPage zInventoryPage = zInventory.getPage();
            this.addItem(ItemStackBuilder.forMaterial(Material.ARROW).setName(ChatColor.GREEN + "Go back").setLore(ChatColor.GRAY + "click here...").build(), this.rows - 9, true, event -> {
                zInventory.setCurrentPage(zInventoryPage);
                this.openInventory();
                return;
            });
        }
        zInventory.setCurrentPage(this);
    }
    
    public ZInventory getInventory() {
        return this.zInventory;
    }
    
    public String getPageName() {
        return this.pageName;
    }
    
    public int getRows() {
        return this.rows;
    }
    
    public List<ZInventoryItem> getInventoryItems() {
        return this.inventoryItems;
    }
    
    public boolean containsItem(final int slot) {
        return this.inventoryItems.stream().anyMatch(zInventoryItem -> zInventoryItem.getSlot() == slot);
    }
    
    public ZInventoryItem findItem(final int slot) {
        return this.inventoryItems.stream().filter(zInventoryItem -> zInventoryItem.getSlot() == slot).findFirst().orElseThrow(() -> new IllegalStateException("can't find item for slot " + slot));
    }
    
    public void addItem(final ItemStack itemStack, final int slot, final boolean isDefault, final ZInventoryCallback callback) {
        this.inventoryItems.add(new ZInventoryItem(itemStack, slot, isDefault, callback));
    }
    
    public void addItem(final ItemStack itemStack, final int slot, final ZInventoryCallback callback) {
        this.addItem(itemStack, slot, false, callback);
    }
    
    public Player getPlayer() {
        return this.zInventory.getPlayer();
    }
    
    public void openInventory() {
        this.zInventory.getPlayer().openInventory(this.zInventory.build());
    }
    
    public abstract void update();
}
