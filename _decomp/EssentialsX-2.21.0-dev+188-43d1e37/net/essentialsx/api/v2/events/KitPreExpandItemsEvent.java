// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.inventory.ItemStack;
import java.util.List;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class KitPreExpandItemsEvent extends Event
{
    private static final HandlerList handlers;
    private final IUser user;
    private final String kitName;
    private final List<ItemStack> itemStacks;
    
    public KitPreExpandItemsEvent(final IUser user, final String kitName, final List<ItemStack> itemStacks) {
        this.user = user;
        this.kitName = kitName;
        this.itemStacks = itemStacks;
    }
    
    public IUser getUser() {
        return this.user;
    }
    
    public String getKitName() {
        return this.kitName;
    }
    
    public List<ItemStack> getItemStacks() {
        return this.itemStacks;
    }
    
    public HandlerList getHandlers() {
        return KitPreExpandItemsEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KitPreExpandItemsEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
