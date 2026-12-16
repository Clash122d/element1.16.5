// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import com.google.common.collect.Maps;
import java.util.Collections;
import org.bukkit.inventory.Inventory;
import java.util.Map;

public class MenuContext implements SlotSource
{
    private final Map<String, Object> data;
    private final Inventory inventory;
    private final InventoryMenu menu;
    private final InventoryMenuSlot[] slots;
    private String title;
    
    public MenuContext(final InventoryMenu menu, final InventoryMenuSlot[] slots, final Inventory inventory, final String title) {
        this(menu, slots, inventory, title, Collections.emptyMap());
    }
    
    public MenuContext(final InventoryMenu menu, final InventoryMenuSlot[] slots, final Inventory inventory, final String title, final Map<String, Object> data) {
        this.data = Maps.newHashMap();
        this.inventory = inventory;
        this.title = title;
        this.slots = slots;
        this.menu = menu;
        this.data.putAll(data);
    }
    
    public void clearSlots() {
        for (int i = 0; i < this.slots.length; ++i) {
            final InventoryMenuSlot slot = this.slots[i];
            if (slot != null) {
                slot.clear();
            }
            this.slots[i] = null;
        }
    }
    
    public Map<String, Object> data() {
        return this.data;
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public InventoryMenu getMenu() {
        return this.menu;
    }
    
    @Override
    public InventoryMenuSlot getSlot(final int i) {
        if (this.slots[i] == null) {
            return this.slots[i] = new InventoryMenuSlot(this, i);
        }
        return this.slots[i];
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public void setTitle(final String title) {
        this.title = title;
        this.menu.updateTitle(title);
    }
}
