// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.api.event;

import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.db.kernel.UnsoldItem;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class TakeUnsoldItemProcess extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    @NotNull
    private final User user;
    @NotNull
    private final UnsoldItem unsoldItem;
    @Nullable
    private String reason;
    
    public TakeUnsoldItemProcess(@NotNull final User user, @NotNull final UnsoldItem unsoldItem) {
        this.user = user;
        this.unsoldItem = unsoldItem;
    }
    
    public TakeUnsoldItemProcess(final boolean isAsync, @NotNull final User user, @NotNull final UnsoldItem unsoldItem) {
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
        return TakeUnsoldItemProcess.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return TakeUnsoldItemProcess.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
