// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards.keys;

import java.util.Objects;
import us.ajg0702.leaderboards.boards.TimedType;

public class BoardType
{
    private final String board;
    private final TimedType type;
    
    public BoardType(final String board, final TimedType type) {
        this.board = board;
        this.type = type;
    }
    
    public String getBoard() {
        return this.board;
    }
    
    public TimedType getType() {
        return this.type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BoardType)) {
            return false;
        }
        final BoardType boardType = (BoardType)o;
        return this.getBoard().equals(boardType.getBoard()) && this.getType() == boardType.getType();
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getBoard(), this.getType());
    }
    
    @Override
    public String toString() {
        return this.board + " " + this.type.lowerName();
    }
}
