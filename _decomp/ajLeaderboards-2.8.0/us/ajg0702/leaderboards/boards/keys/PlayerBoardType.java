// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards.keys;

import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.UUID;

public class PlayerBoardType
{
    private final UUID playerId;
    private final String board;
    private final TimedType type;
    
    public PlayerBoardType(final OfflinePlayer player, final String board, final TimedType type) {
        this.playerId = player.getUniqueId();
        this.board = board;
        this.type = type;
    }
    
    public OfflinePlayer getPlayer() {
        return Bukkit.getOfflinePlayer(this.playerId);
    }
    
    public UUID getPlayerId() {
        return this.playerId;
    }
    
    public String getBoard() {
        return this.board;
    }
    
    public TimedType getType() {
        return this.type;
    }
    
    public BoardType getBoardType() {
        return new BoardType(this.board, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlayerBoardType)) {
            return false;
        }
        final PlayerBoardType that = (PlayerBoardType)o;
        return this.getPlayerId().equals(that.getPlayerId()) && this.getBoard().equals(that.getBoard()) && this.getType() == that.getType();
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getPlayerId(), this.getBoard(), this.getType());
    }
    
    @Override
    public String toString() {
        return "PlayerBoardType{playerId=" + this.playerId + ", board='" + this.board + "', type=" + this.type;
    }
}
