// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import dev.geco.gsit.object.IGCrawl;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerStopCrawlEvent extends PlayerEvent implements Cancellable
{
    private final IGCrawl crawl;
    private final GStopReason reason;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerStopCrawlEvent(@NotNull final IGCrawl crawl, @NotNull final GStopReason reason) {
        super(crawl.getPlayer());
        this.cancel = false;
        this.crawl = crawl;
        this.reason = reason;
    }
    
    @NotNull
    public IGCrawl getCrawl() {
        return this.crawl;
    }
    
    @NotNull
    public GStopReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerStopCrawlEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerStopCrawlEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
