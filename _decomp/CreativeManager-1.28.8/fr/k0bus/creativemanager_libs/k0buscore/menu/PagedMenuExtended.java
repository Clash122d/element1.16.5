// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.menu;

import java.util.ArrayList;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class PagedMenuExtended extends MenuExtended
{
    int page;
    int[] slots;
    List<MenuItems> content;
    
    public PagedMenuExtended(final int size, final String name, final JavaPlugin plugin) {
        super(size, name, plugin);
        this.slots = null;
        this.content = new ArrayList<MenuItems>();
    }
    
    public PagedMenuExtended(final String name, final JavaPlugin plugin) {
        super(6, name, plugin);
        this.slots = null;
        this.content = new ArrayList<MenuItems>();
    }
    
    @Override
    public void init() {
        this.getInventory().clear();
    }
    
    public boolean hasNextPage() {
        return this.page < this.getMaxPage();
    }
    
    public boolean hasPreviousPage() {
        return this.page > 0;
    }
    
    public void next() {
        if (this.hasNextPage()) {
            ++this.page;
            this.drawContent();
        }
    }
    
    public void previous() {
        if (this.hasPreviousPage()) {
            --this.page;
            this.drawContent();
        }
    }
    
    public void setSlots(final int[] slots) {
        this.slots = slots;
    }
    
    public void add(final MenuItems menuItems) {
        this.content.add(menuItems);
    }
    
    public void remove(final MenuItems menuItems) {
        this.content.remove(menuItems);
    }
    
    public boolean contains(final MenuItems menuItems) {
        return this.content.contains(menuItems);
    }
    
    public List<MenuItems> getContent() {
        return this.content;
    }
    
    public void clearInventoryContent() {
        for (final int n : this.slots) {
            this.setItem(n, null);
        }
    }
    
    public void clearContent() {
        this.clearInventoryContent();
        this.content = new ArrayList<MenuItems>();
    }
    
    public void drawContent() {
        this.clearInventoryContent();
        int i = this.page * this.slots.length;
        for (final int n : this.slots) {
            if (i < this.content.size()) {
                this.setItem(n, this.content.get(i));
            }
            ++i;
        }
    }
    
    public int getMaxPage() {
        return Math.max((int)Math.ceil(this.content.size() / (double)this.slots.length) - 1, 1);
    }
    
    public int getSlotParPage() {
        return this.slots.length;
    }
    
    public int getPage() {
        return this.page;
    }
    
    public int[] getSlots() {
        return this.slots;
    }
}
