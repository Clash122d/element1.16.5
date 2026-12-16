// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.db.kernel.SellItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class TakeItemProcess extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    @NotNull
    private final User user;
    @NotNull
    private final SellItem sellItem;
    @Nullable
    private String reason;
    
    public TakeItemProcess(@NotNull final User user, @NotNull final SellItem sellItem) {
        this.user = user;
        this.sellItem = sellItem;
    }
    
    public TakeItemProcess(final boolean isAsync, @NotNull final User user, @NotNull final SellItem sellItem) {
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
    
    @Nullable
    public String getReason() {
        return this.reason;
    }
    
    public void setReason(@Nullable final String reason) {
        this.reason = reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return TakeItemProcess.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return TakeItemProcess.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
