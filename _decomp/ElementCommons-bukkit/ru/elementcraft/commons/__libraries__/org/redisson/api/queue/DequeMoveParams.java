// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.queue;

public class DequeMoveParams implements DequeMoveDestination
{
    private final Direction sourceDirection;
    private Direction destDirection;
    private String destName;
    
    DequeMoveParams(final Direction direction) {
        this.sourceDirection = direction;
    }
    
    @Override
    public DequeMoveArgs addFirstTo(final String name) {
        this.destDirection = Direction.LEFT;
        this.destName = name;
        return this;
    }
    
    @Override
    public DequeMoveArgs addLastTo(final String name) {
        this.destDirection = Direction.RIGHT;
        this.destName = name;
        return this;
    }
    
    public Direction getSourceDirection() {
        return this.sourceDirection;
    }
    
    public Direction getDestDirection() {
        return this.destDirection;
    }
    
    public String getDestName() {
        return this.destName;
    }
    
    public enum Direction
    {
        LEFT, 
        RIGHT;
    }
}
