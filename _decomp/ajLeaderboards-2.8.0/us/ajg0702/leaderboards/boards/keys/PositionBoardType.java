// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards.keys;

import java.util.Objects;
import us.ajg0702.leaderboards.boards.TimedType;

public class PositionBoardType
{
    private final int position;
    private final String board;
    private final TimedType type;
    
    public PositionBoardType(final int position, final String board, final TimedType type) {
        this.position = position;
        this.board = board;
        this.type = type;
    }
    
    public int getPosition() {
        return this.position;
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
        if (!(o instanceof PositionBoardType)) {
            return false;
        }
        final PositionBoardType that = (PositionBoardType)o;
        return this.getPosition() == that.getPosition() && this.getBoard().equals(that.getBoard()) && this.getType() == that.getType();
    }
    
    @Override
    public String toString() {
        return this.position + ":" + this.board + ":" + this.type;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getPosition(), this.getBoard(), this.getType());
    }
}
