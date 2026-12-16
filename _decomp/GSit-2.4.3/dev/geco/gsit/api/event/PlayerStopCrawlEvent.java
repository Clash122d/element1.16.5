// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import dev.geco.gsit.object.IGCrawl;
import org.bukkit.event.player.PlayerEvent;

public class PlayerStopCrawlEvent extends PlayerEvent
{
    private final IGCrawl crawl;
    private final GStopReason reason;
    private static final HandlerList handlers;
    
    public PlayerStopCrawlEvent(@NotNull final IGCrawl crawl, @NotNull final GStopReason reason) {
        super(crawl.getPlayer());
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
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerStopCrawlEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerStopCrawlEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
