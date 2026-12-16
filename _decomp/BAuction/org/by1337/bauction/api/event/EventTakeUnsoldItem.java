// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.by1337.bauction.db.kernel.UnsoldItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EventTakeUnsoldItem extends Event
{
    private static final HandlerList handlers;
    @NotNull
    private final User user;
    @NotNull
    private final UnsoldItem unsoldItem;
    
    public EventTakeUnsoldItem(@NotNull final User user, @NotNull final UnsoldItem unsoldItem) {
        this.user = user;
        this.unsoldItem = unsoldItem;
    }
    
    public EventTakeUnsoldItem(final boolean isAsync, @NotNull final User user, @NotNull final UnsoldItem unsoldItem) {
        super(isAsync);
        this.user = user;
        this.unsoldItem = unsoldItem;
    }
    
    @NotNull
    public User getUser() {
        return this.user;
    }
    
    @NotNull
    public UnsoldItem getUnsoldItem() {
        return this.unsoldItem;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return EventTakeUnsoldItem.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EventTakeUnsoldItem.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
