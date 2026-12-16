// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public enum Direction
{
    public static final Direction DOWN;
    public static final Direction UP;
    public static final Direction NORTH;
    public static final Direction SOUTH;
    public static final Direction WEST;
    public static final Direction EAST;
    public static final Direction OTHER;
    public static final Direction INVALID;
    final short face;
    private static final long a;
    
    private Direction(final String name, final int ordinal, final short face) {
        this.face = face;
    }
    
    private Direction(final String name, final int ordinal) {
        this.face = (short)this.ordinal();
    }
    
    public static Direction Vulcan_O(final int n) {
        final long n2 = Direction.a ^ 0x97E4B4A4CB6L;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        Label_0058: {
            Label_0039: {
                Label_0030: {
                    try {
                        final int n3 = n;
                        final int n4 = n;
                        if (vulcan_g == null) {
                            break Label_0039;
                        }
                        final int n5 = 255;
                        if (n == n5) {
                            break Label_0030;
                        }
                        break Label_0030;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n5 = 255;
                        if (n == n5) {
                            return Direction.OTHER;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final int n3 = n;
                final int n4 = n;
                try {
                    if (vulcan_g == null) {
                        break Label_0058;
                    }
                    if (n4 < 0) {
                        break Label_0058;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            final int n3 = n;
            try {
                if (n3 > 5) {
                    return Direction.INVALID;
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return values()[n];
    }
    
    public short Vulcan_d() {
        return this.face;
    }
    
    static {
        a = Vulcan_a.a(-1815607296774339827L, -3916460396081573733L, MethodHandles.lookup().lookupClass()).a(250816638153523L);
        DOWN = new Direction("DOWN", 0);
        UP = new Direction("UP", 1);
        NORTH = new Direction("NORTH", 2);
        SOUTH = new Direction("SOUTH", 3);
        WEST = new Direction("WEST", 4);
        EAST = new Direction("EAST", 5);
        OTHER = new Direction("OTHER", 6, (short)255);
        INVALID = new Direction("INVALID", 7);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
