// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

public class ResourcePackSendEvent extends PlayerEvent
{
    private static final HandlerList HANDLERS_LIST;
    private final String url;
    private final String hash;
    private final boolean isItemsAdderPack;
    
    public ResourcePackSendEvent(final Player player, final String url, final String hash, final boolean isItemsAdderPack) {
        super(player);
        this.player = player;
        this.url = url;
        this.hash = hash;
        this.isItemsAdderPack = isItemsAdderPack;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return ResourcePackSendEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return ResourcePackSendEvent.HANDLERS_LIST;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public boolean isItemsAdderPack() {
        return this.isItemsAdderPack;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
