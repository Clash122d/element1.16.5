// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.api.events;

import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.HandlerList;
import us.ajg0702.leaderboards.utils.BoardPlayer;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UpdatePlayerEvent extends Event implements Cancellable
{
    private final BoardPlayer boardPlayer;
    private boolean cancelled;
    private static final HandlerList HANDLERS;
    
    public UpdatePlayerEvent(final BoardPlayer boardPlayer) {
        super(true);
        this.cancelled = false;
        this.boardPlayer = boardPlayer;
    }
    
    public BoardPlayer getBoardPlayer() {
        return this.boardPlayer;
    }
    
    public String getBoard() {
        return this.getBoardPlayer().getBoard();
    }
    
    public OfflinePlayer getPlayer() {
        return this.getBoardPlayer().getPlayer();
    }
    
    public UUID getPlayerId() {
        return this.getBoardPlayer().getPlayerId();
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return UpdatePlayerEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return UpdatePlayerEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
