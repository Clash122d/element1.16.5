// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import java.util.Locale;
import java.util.OptionalInt;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.HashMap;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;

public enum Direction
{
    NORTH(Vector3.at(0.0, 0.0, -1.0), Flag.CARDINAL, 3, 1), 
    EAST(Vector3.at(1.0, 0.0, 0.0), Flag.CARDINAL, 0, 2), 
    SOUTH(Vector3.at(0.0, 0.0, 1.0), Flag.CARDINAL, 1, 3), 
    WEST(Vector3.at(-1.0, 0.0, 0.0), Flag.CARDINAL, 2, 0), 
    UP(Vector3.at(0.0, 1.0, 0.0), Flag.UPRIGHT, -1, -1), 
    DOWN(Vector3.at(0.0, -1.0, 0.0), Flag.UPRIGHT, -1, -1), 
    NORTHEAST(Vector3.at(1.0, 0.0, -1.0), Flag.ORDINAL, 7, 8), 
    NORTHWEST(Vector3.at(-1.0, 0.0, -1.0), Flag.ORDINAL, 9, 6), 
    SOUTHEAST(Vector3.at(1.0, 0.0, 1.0), Flag.ORDINAL, 6, 9), 
    SOUTHWEST(Vector3.at(-1.0, 0.0, 1.0), Flag.ORDINAL, 8, 7), 
    WEST_NORTHWEST(Vector3.at(-Math.cos(0.39269908169872414), 0.0, -Math.sin(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 9, 6), 
    WEST_SOUTHWEST(Vector3.at(-Math.cos(0.39269908169872414), 0.0, Math.sin(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 8, 7), 
    NORTH_NORTHWEST(Vector3.at(-Math.sin(0.39269908169872414), 0.0, -Math.cos(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 9, 6), 
    NORTH_NORTHEAST(Vector3.at(Math.sin(0.39269908169872414), 0.0, -Math.cos(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 7, 8), 
    EAST_NORTHEAST(Vector3.at(Math.cos(0.39269908169872414), 0.0, -Math.sin(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 7, 8), 
    EAST_SOUTHEAST(Vector3.at(Math.cos(0.39269908169872414), 0.0, Math.sin(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 6, 9), 
    SOUTH_SOUTHEAST(Vector3.at(Math.sin(0.39269908169872414), 0.0, Math.cos(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 6, 9), 
    SOUTH_SOUTHWEST(Vector3.at(-Math.sin(0.39269908169872414), 0.0, Math.cos(0.39269908169872414)), Flag.SECONDARY_ORDINAL, 8, 7), 
    ASCENDING_NORTH(Vector3.at(0.0, 1.0, -1.0), Flag.ASCENDING_CARDINAL, 21, 19), 
    ASCENDING_EAST(Vector3.at(1.0, 1.0, 0.0), Flag.ASCENDING_CARDINAL, 18, 20), 
    ASCENDING_SOUTH(Vector3.at(0.0, 1.0, 1.0), Flag.ASCENDING_CARDINAL, 19, 21), 
    ASCENDING_WEST(Vector3.at(-1.0, 1.0, 0.0), Flag.ASCENDING_CARDINAL, 20, 18);
    
    private final Vector3 direction;
    private final int flags;
    private final int left;
    private final int right;
    private final BlockVector3 blockPoint;
    private static final HashMap<String, Direction> map;
    
    private Direction(final Vector3 vector, final int flags, final int left, final int right) {
        this.blockPoint = BlockVector3.at(Math.signum(vector.getX()), Math.signum(vector.getY()), Math.signum(vector.getZ()));
        this.direction = vector.normalize();
        this.flags = flags;
        this.left = left;
        this.right = right;
    }
    
    public static Direction get(final CharSequence sequence) {
        return Direction.map.get(sequence);
    }
    
    public Direction getLeft() {
        return (this.left != -1) ? values()[this.left] : null;
    }
    
    public Direction getRight() {
        return (this.right != -1) ? values()[this.right] : null;
    }
    
    public double getX() {
        return this.direction.getX();
    }
    
    public double getY() {
        return this.direction.getY();
    }
    
    public double getZ() {
        return this.direction.getZ();
    }
    
    public int getBlockX() {
        return this.blockPoint.getX();
    }
    
    public int getBlockY() {
        return this.blockPoint.getY();
    }
    
    public int getBlockZ() {
        return this.blockPoint.getZ();
    }
    
    public boolean isCardinal() {
        return (this.flags & Flag.CARDINAL) > 0;
    }
    
    public boolean isOrdinal() {
        return (this.flags & Flag.ORDINAL) > 0;
    }
    
    public boolean isSecondaryOrdinal() {
        return (this.flags & Flag.SECONDARY_ORDINAL) > 0;
    }
    
    public boolean isUpright() {
        return (this.flags & Flag.UPRIGHT) > 0;
    }
    
    public Vector3 toVector() {
        return this.direction;
    }
    
    public BlockVector3 toBlockVector() {
        return this.blockPoint;
    }
    
    @Nullable
    public static Direction findClosest(Vector3 vector, final int flags) {
        if ((flags & Flag.UPRIGHT) == 0x0) {
            vector = vector.withY(0.0);
        }
        vector = vector.normalize();
        Direction closest = null;
        double closestDot = -2.0;
        for (final Direction direction : values()) {
            if ((~flags & direction.flags) <= 0) {
                final double dot = direction.toVector().dot(vector);
                if (dot >= closestDot) {
                    closest = direction;
                    closestDot = dot;
                }
            }
        }
        return closest;
    }
    
    public static List<Direction> valuesOf(final int flags) {
        final List<Direction> directions = new ArrayList<Direction>();
        for (final Direction direction : values()) {
            if ((~flags & direction.flags) == 0x0) {
                directions.add(direction);
            }
        }
        return directions;
    }
    
    public static Optional<Direction> fromRotationIndex(final int rotation) {
        switch (rotation) {
            case 0: {
                return Optional.of(Direction.SOUTH);
            }
            case 1: {
                return Optional.of(Direction.SOUTH_SOUTHWEST);
            }
            case 2: {
                return Optional.of(Direction.SOUTHWEST);
            }
            case 3: {
                return Optional.of(Direction.WEST_SOUTHWEST);
            }
            case 4: {
                return Optional.of(Direction.WEST);
            }
            case 5: {
                return Optional.of(Direction.WEST_NORTHWEST);
            }
            case 6: {
                return Optional.of(Direction.NORTHWEST);
            }
            case 7: {
                return Optional.of(Direction.NORTH_NORTHWEST);
            }
            case 8: {
                return Optional.of(Direction.NORTH);
            }
            case 9: {
                return Optional.of(Direction.NORTH_NORTHEAST);
            }
            case 10: {
                return Optional.of(Direction.NORTHEAST);
            }
            case 11: {
                return Optional.of(Direction.EAST_NORTHEAST);
            }
            case 12: {
                return Optional.of(Direction.EAST);
            }
            case 13: {
                return Optional.of(Direction.EAST_SOUTHEAST);
            }
            case 14: {
                return Optional.of(Direction.SOUTHEAST);
            }
            case 15: {
                return Optional.of(Direction.SOUTH_SOUTHEAST);
            }
            default: {
                return Optional.empty();
            }
        }
    }
    
    public OptionalInt toRotationIndex() {
        switch (this) {
            case SOUTH: {
                return OptionalInt.of(0);
            }
            case SOUTH_SOUTHWEST: {
                return OptionalInt.of(1);
            }
            case SOUTHWEST: {
                return OptionalInt.of(2);
            }
            case WEST_SOUTHWEST: {
                return OptionalInt.of(3);
            }
            case WEST: {
                return OptionalInt.of(4);
            }
            case WEST_NORTHWEST: {
                return OptionalInt.of(5);
            }
            case NORTHWEST: {
                return OptionalInt.of(6);
            }
            case NORTH_NORTHWEST: {
                return OptionalInt.of(7);
            }
            case NORTH: {
                return OptionalInt.of(8);
            }
            case NORTH_NORTHEAST: {
                return OptionalInt.of(9);
            }
            case NORTHEAST: {
                return OptionalInt.of(10);
            }
            case EAST_NORTHEAST: {
                return OptionalInt.of(11);
            }
            case EAST: {
                return OptionalInt.of(12);
            }
            case EAST_SOUTHEAST: {
                return OptionalInt.of(13);
            }
            case SOUTHEAST: {
                return OptionalInt.of(14);
            }
            case SOUTH_SOUTHEAST: {
                return OptionalInt.of(15);
            }
            default: {
                return OptionalInt.empty();
            }
        }
    }
    
    static {
        map = new HashMap<String, Direction>();
        for (final Direction dir : values()) {
            Direction.map.put(dir.name(), dir);
            Direction.map.put(dir.name().toLowerCase(Locale.ROOT), dir);
        }
    }
    
    public static final class Flag
    {
        public static int CARDINAL;
        public static int ORDINAL;
        public static int SECONDARY_ORDINAL;
        public static int UPRIGHT;
        public static int ASCENDING_CARDINAL;
        public static int ALL;
        
        private Flag() {
        }
        
        static {
            Flag.CARDINAL = 1;
            Flag.ORDINAL = 2;
            Flag.SECONDARY_ORDINAL = 4;
            Flag.UPRIGHT = 8;
            Flag.ASCENDING_CARDINAL = 15;
            Flag.ALL = (Flag.CARDINAL | Flag.ORDINAL | Flag.SECONDARY_ORDINAL | Flag.UPRIGHT | Flag.ASCENDING_CARDINAL);
        }
    }
}
