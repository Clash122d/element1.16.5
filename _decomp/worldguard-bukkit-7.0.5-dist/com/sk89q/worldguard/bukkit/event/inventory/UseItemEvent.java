// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.inventory;

import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.World;
import org.bukkit.event.HandlerList;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;

public class UseItemEvent extends DelegateEvent
{
    private static final HandlerList handlers;
    private final World world;
    private final ItemStack itemStack;
    
    public UseItemEvent(@Nullable final Event originalEvent, final Cause cause, final World world, final ItemStack itemStack) {
        super(originalEvent, cause);
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)itemStack);
        this.world = world;
        this.itemStack = itemStack;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public HandlerList getHandlers() {
        return UseItemEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return UseItemEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
