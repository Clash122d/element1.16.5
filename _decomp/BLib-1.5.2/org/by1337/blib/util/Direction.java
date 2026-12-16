// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import org.by1337.blib.configuration.serialization.DefaultCodecs;
import org.by1337.blib.geom.Vec3i;
import blib.com.mojang.serialization.Codec;

public enum Direction
{
    DOWN(0, -1, 0, Axis.NEGATIVE_Y), 
    UP(0, 1, 0, Axis.POSITIVE_Y), 
    NORTH(0, 0, -1, Axis.NEGATIVE_Z), 
    SOUTH(0, 0, 1, Axis.POSITIVE_Z), 
    WEST(-1, 0, 0, Axis.NEGATIVE_X), 
    EAST(1, 0, 0, Axis.POSITIVE_X);
    
    public static final Codec<Direction> CODEC;
    private final Vec3i direction;
    private final Axis axis;
    
    private Direction(final int x, final int y, final int z, final Axis axis) {
        this(new Vec3i(x, y, z), axis);
    }
    
    private Direction(final Vec3i direction, final Axis axis) {
        this.direction = direction;
        this.axis = axis;
    }
    
    public boolean isHorizontal() {
        return this != Direction.DOWN && this != Direction.UP;
    }
    
    public boolean isVertical() {
        return this == Direction.DOWN || this == Direction.UP;
    }
    
    public Vec3i getDirection() {
        return this.direction;
    }
    
    public Axis getAxis() {
        return this.axis;
    }
    
    public Direction getOpposite() {
        return switch (this.ordinal()) {
            default -> throw new IncompatibleClassChangeError();
            case 0 -> Direction.UP;
            case 1 -> Direction.DOWN;
            case 2 -> Direction.SOUTH;
            case 3 -> Direction.NORTH;
            case 4 -> Direction.EAST;
            case 5 -> Direction.WEST;
        };
    }
    
    public Direction getClockWise() {
        return switch (this.ordinal()) {
            case 2 -> Direction.EAST;
            case 5 -> Direction.SOUTH;
            case 3 -> Direction.WEST;
            case 4 -> Direction.NORTH;
            default -> throw new IllegalStateException("Unable to get CW facing of " + String.valueOf(this));
        };
    }
    
    static {
        CODEC = DefaultCodecs.createEnumCodec(Direction.class);
    }
    
    public enum Axis
    {
        NEGATIVE_Y(Direction.DOWN), 
        POSITIVE_Y(Direction.UP), 
        NEGATIVE_X(Direction.WEST), 
        POSITIVE_X(Direction.EAST), 
        NEGATIVE_Z(Direction.NORTH), 
        POSITIVE_Z(Direction.SOUTH);
        
        public static final Codec<Axis> CODEC;
        private final Direction direction;
        
        private Axis(final Direction direction) {
            this.direction = direction;
        }
        
        public Direction getDirection() {
            return this.direction;
        }
        
        static {
            CODEC = DefaultCodecs.createEnumCodec(Axis.class);
        }
    }
}
