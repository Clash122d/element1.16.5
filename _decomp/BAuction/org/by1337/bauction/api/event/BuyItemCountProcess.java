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

public class BuyItemCountProcess extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    @NotNull
    private final User buyer;
    @NotNull
    private final SellItem item;
    @Nullable
    private String reason;
    private final int count;
    
    public BuyItemCountProcess(@NotNull final User buyer, @NotNull final SellItem item, final int count) {
        this.buyer = buyer;
        this.item = item;
        this.count = count;
    }
    
    public BuyItemCountProcess(final boolean isAsync, @NotNull final User buyer, @NotNull final SellItem item, final int count) {
        super(isAsync);
        this.buyer = buyer;
        this.item = item;
        this.count = count;
    }
    
    @NotNull
    public User getBuyer() {
        return this.buyer;
    }
    
    public int getCount() {
        return this.count;
    }
    
    @NotNull
    public SellItem getItem() {
        return this.item;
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
        return BuyItemCountProcess.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return BuyItemCountProcess.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
