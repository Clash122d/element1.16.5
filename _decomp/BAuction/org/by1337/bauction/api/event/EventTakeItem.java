// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.by1337.bauction.db.kernel.SellItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EventTakeItem extends Event
{
    private static final HandlerList handlers;
    @NotNull
    private final User user;
    @NotNull
    private final SellItem sellItem;
    
    public EventTakeItem(@NotNull final User user, @NotNull final SellItem sellItem) {
        this.user = user;
        this.sellItem = sellItem;
    }
    
    public EventTakeItem(final boolean isAsync, @NotNull final User user, @NotNull final SellItem sellItem) {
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
        return EventTakeItem.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EventTakeItem.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
