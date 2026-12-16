// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.IGCrawl;
import org.bukkit.event.player.PlayerEvent;

public class PlayerCrawlEvent extends PlayerEvent
{
    private final IGCrawl crawl;
    private static final HandlerList handlers;
    
    public PlayerCrawlEvent(@NotNull final IGCrawl crawl) {
        super(crawl.getPlayer());
        this.crawl = crawl;
    }
    
    @NotNull
    public IGCrawl getCrawl() {
        return this.crawl;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerCrawlEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerCrawlEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
