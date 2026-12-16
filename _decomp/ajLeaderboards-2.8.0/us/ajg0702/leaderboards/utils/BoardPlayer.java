// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import java.util.UUID;

public class BoardPlayer
{
    private final String board;
    private final UUID playerId;
    
    public BoardPlayer(final String board, final OfflinePlayer player) {
        this.board = board;
        this.playerId = player.getUniqueId();
    }
    
    public String getBoard() {
        return this.board;
    }
    
    public OfflinePlayer getPlayer() {
        return Bukkit.getOfflinePlayer(this.playerId);
    }
    
    public UUID getPlayerId() {
        return this.playerId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BoardPlayer)) {
            return false;
        }
        final BoardPlayer that = (BoardPlayer)o;
        return this.getBoard().equals(that.getBoard()) && this.getPlayerId().equals(that.getPlayerId());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getBoard(), this.getPlayerId());
    }
}
