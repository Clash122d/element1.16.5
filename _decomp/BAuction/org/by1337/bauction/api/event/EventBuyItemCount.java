// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.by1337.bauction.db.kernel.SellItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EventBuyItemCount extends Event
{
    private static final HandlerList handlers;
    @NotNull
    private final User buyer;
    @NotNull
    private final SellItem sellItem;
    private final int count;
    
    public EventBuyItemCount(@NotNull final User buyer, @NotNull final SellItem sellItem, final int count) {
        this.buyer = buyer;
        this.sellItem = sellItem;
        this.count = count;
    }
    
    public EventBuyItemCount(final boolean isAsync, @NotNull final User buyer, @NotNull final SellItem sellItem, final int count) {
        super(isAsync);
        this.buyer = buyer;
        this.sellItem = sellItem;
        this.count = count;
    }
    
    @NotNull
    public User getBuyer() {
        return this.buyer;
    }
    
    @NotNull
    public SellItem getSellItem() {
        return this.sellItem;
    }
    
    public int getCount() {
        return this.count;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return EventBuyItemCount.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EventBuyItemCount.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
