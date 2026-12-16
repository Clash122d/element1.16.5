// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.by1337.bauction.db.kernel.SellItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EventSellItem extends Event
{
    private static final HandlerList handlers;
    @NotNull
    private final User user;
    @NotNull
    private final SellItem sellItem;
    
    public EventSellItem(@NotNull final User user, @NotNull final SellItem sellItem) {
        this.user = user;
        this.sellItem = sellItem;
    }
    
    public EventSellItem(final boolean isAsync, @NotNull final User user, @NotNull final SellItem sellItem) {
        super(isAsync);
        this.user = user;
        this.sellItem = sellItem;
    }
    
    @NotNull
    public User getUser() {
        return this.user;
    }
    
    @NotNull
    public SellItem getSellItem() {
        return this.sellItem;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return EventSellItem.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EventSellItem.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
