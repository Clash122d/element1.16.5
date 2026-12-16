// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.events;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import main.java.me.dniym.enums.Protections;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class IllegalStackActionEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    private Protections protection;
    private Entity cause;
    private Block block;
    private ItemStack item;
    private Entity mount;
    private Inventory affectedInventory;
    
    public IllegalStackActionEvent(final Protections protections, final Entity entity, final Block block, final ItemStack itemStack, final Entity entity1, final Inventory inventory) {
        this.cancelled = false;
        this.protection = protections;
        this.setCause(entity);
        this.block = block;
        this.item = itemStack;
        this.setMount(entity1);
        this.affectedInventory = inventory;
    }
    
    public static HandlerList getHandlerList() {
        return IllegalStackActionEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public HandlerList getHandlers() {
        return IllegalStackActionEvent.handlers;
    }
    
    public Protections getProtection() {
        return this.protection;
    }
    
    public void setProtection(final Protections protection) {
        this.protection = protection;
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public void setItem(final ItemStack item) {
        this.item = item;
    }
    
    public Entity getMount() {
        return this.mount;
    }
    
    public void setMount(final Entity mount) {
        this.mount = mount;
    }
    
    public Entity getCause() {
        return this.cause;
    }
    
    public void setCause(final Entity cause) {
        this.cause = cause;
    }
    
    public Inventory getAffectedInventory() {
        return this.affectedInventory;
    }
    
    public void setAffectedInventory(final Inventory affectedInventory) {
        this.affectedInventory = affectedInventory;
    }
    
    static {
        handlers = new HandlerList();
    }
}
