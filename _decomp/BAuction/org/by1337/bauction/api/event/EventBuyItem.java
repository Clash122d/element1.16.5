// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.by1337.bauction.db.kernel.SellItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EventBuyItem extends Event
{
    private static final HandlerList handlers;
    @NotNull
    private final User buyer;
    @NotNull
    private final SellItem sellItem;
    
    public EventBuyItem(@NotNull final User buyer, @NotNull final SellItem sellItem) {
        this.buyer = buyer;
        this.sellItem = sellItem;
    }
    
    public EventBuyItem(final boolean isAsync, @NotNull final User buyer, @NotNull final SellItem sellItem) {
        super(isAsync);
        this.buyer = buyer;
        this.sellItem = sellItem;
    }
    
    @NotNull
    public User getBuyer() {
        return this.buyer;
    }
    
    @NotNull
    public SellItem getSellItem() {
        return this.sellItem;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return EventBuyItem.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EventBuyItem.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
