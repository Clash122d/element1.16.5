// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastinv;

import java.util.stream.IntStream;
import java.util.HashSet;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import java.util.function.Predicate;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import java.util.Set;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import java.util.Map;
import org.bukkit.inventory.InventoryHolder;

public class FastInv implements InventoryHolder
{
    private final Map<Integer, Consumer<InventoryClickEvent>> itemHandlers;
    private Set<Consumer<InventoryOpenEvent>> openHandlers;
    private Set<Consumer<InventoryCloseEvent>> closeHandlers;
    private Set<Consumer<InventoryClickEvent>> clickHandlers;
    private Predicate<Player> closeFilter;
    private Inventory inventory;
    
    public FastInv(final int size) {
        this(size, InventoryType.CHEST.getDefaultTitle());
    }
    
    public FastInv(final int size, final String title) {
        this(size, InventoryType.CHEST, title);
    }
    
    public FastInv(final InventoryType type) {
        this(type, type.getDefaultTitle());
    }
    
    public FastInv(final InventoryType type, final String title) {
        this(0, type, title);
    }
    
    private FastInv(final int size, final InventoryType type, final String title) {
        this.itemHandlers = new HashMap<Integer, Consumer<InventoryClickEvent>>();
        if (type == InventoryType.CHEST && size > 0) {
            this.inventory = Bukkit.createInventory((InventoryHolder)this, size, title);
        }
        else {
            this.inventory = Bukkit.createInventory((InventoryHolder)this, (InventoryType)Objects.requireNonNull(type, "type"), title);
        }
        if (this.inventory.getHolder() != this) {
            throw new IllegalStateException("Inventory holder is not FastInv, found: " + this.inventory.getHolder());
        }
    }
    
    protected void onOpen(final InventoryOpenEvent event) {
    }
    
    protected void onClick(final InventoryClickEvent event) {
    }
    
    protected void onClose(final InventoryCloseEvent event) {
    }
    
    public void addItem(final ItemStack item) {
        this.addItem(item, null);
    }
    
    public void addItem(final ItemStack item, final Consumer<InventoryClickEvent> handler) {
        final int slot = this.inventory.firstEmpty();
        if (slot >= 0) {
            this.setItem(slot, item, handler);
        }
    }
    
    public void setItem(final int slot, final ItemStack item) {
        this.setItem(slot, item, null);
    }
    
    public void setItem(final int slot, final ItemStack item, final Consumer<InventoryClickEvent> handler) {
        this.inventory.setItem(slot, item);
        if (handler != null) {
            this.itemHandlers.put(slot, handler);
        }
        else {
            this.itemHandlers.remove(slot);
        }
    }
    
    public void setItems(final int slotFrom, final int slotTo, final ItemStack item) {
        this.setItems(slotFrom, slotTo, item, null);
    }
    
    public void setItems(final int slotFrom, final int slotTo, final ItemStack item, final Consumer<InventoryClickEvent> handler) {
        for (int i = slotFrom; i <= slotTo; ++i) {
            this.setItem(i, item, handler);
        }
    }
    
    public void setItems(final int[] slots, final ItemStack item) {
        this.setItems(slots, item, null);
    }
    
    public void setItems(final int[] slots, final ItemStack item, final Consumer<InventoryClickEvent> handler) {
        for (final int slot : slots) {
            this.setItem(slot, item, handler);
        }
    }
    
    public void removeItem(final int slot) {
        this.inventory.clear(slot);
        this.itemHandlers.remove(slot);
    }
    
    public void removeItems(final int... slots) {
        for (final int slot : slots) {
            this.removeItem(slot);
        }
    }
    
    public void setCloseFilter(final Predicate<Player> closeFilter) {
        this.closeFilter = closeFilter;
    }
    
    public void addOpenHandler(final Consumer<InventoryOpenEvent> openHandler) {
        if (this.openHandlers == null) {
            this.openHandlers = new HashSet<Consumer<InventoryOpenEvent>>();
        }
        this.openHandlers.add(openHandler);
    }
    
    public void addCloseHandler(final Consumer<InventoryCloseEvent> closeHandler) {
        if (this.closeHandlers == null) {
            this.closeHandlers = new HashSet<Consumer<InventoryCloseEvent>>();
        }
        this.closeHandlers.add(closeHandler);
    }
    
    public void addClickHandler(final Consumer<InventoryClickEvent> clickHandler) {
        if (this.clickHandlers == null) {
            this.clickHandlers = new HashSet<Consumer<InventoryClickEvent>>();
        }
        this.clickHandlers.add(clickHandler);
    }
    
    public void open(final Player player) {
        player.openInventory(this.inventory);
    }
    
    public int[] getBorders() {
        final int size = this.inventory.getSize();
        return IntStream.range(0, size).filter(i -> size < 27 || i < 9 || i % 9 == 0 || (i - 8) % 9 == 0 || i > size - 9).toArray();
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    void handleOpen(final InventoryOpenEvent e) {
        this.onOpen(e);
        if (this.openHandlers != null) {
            this.openHandlers.forEach(c -> c.accept(e));
        }
    }
    
    boolean handleClose(final InventoryCloseEvent e) {
        this.onClose(e);
        if (this.closeHandlers != null) {
            this.closeHandlers.forEach(c -> c.accept(e));
        }
        return this.closeFilter != null && this.closeFilter.test((Player)e.getPlayer());
    }
    
    void handleClick(final InventoryClickEvent e) {
        this.onClick(e);
        if (this.clickHandlers != null) {
            this.clickHandlers.forEach(c -> c.accept(e));
        }
        final Consumer<InventoryClickEvent> clickConsumer = this.itemHandlers.get(e.getRawSlot());
        if (clickConsumer != null) {
            clickConsumer.accept(e);
        }
    }
}
