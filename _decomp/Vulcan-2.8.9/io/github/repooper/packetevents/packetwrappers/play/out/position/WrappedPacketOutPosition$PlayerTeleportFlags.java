// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.position;

public enum WrappedPacketOutPosition$PlayerTeleportFlags
{
    public static final WrappedPacketOutPosition$PlayerTeleportFlags X;
    public static final WrappedPacketOutPosition$PlayerTeleportFlags Y;
    public static final WrappedPacketOutPosition$PlayerTeleportFlags Z;
    public static final WrappedPacketOutPosition$PlayerTeleportFlags Y_ROT;
    public static final WrappedPacketOutPosition$PlayerTeleportFlags X_ROT;
    final byte maskFlag;
    private static final WrappedPacketOutPosition$PlayerTeleportFlags[] $VALUES;
    
    private WrappedPacketOutPosition$PlayerTeleportFlags(final String name, final int ordinal, final int n) {
        this.maskFlag = (byte)n;
    }
    
    static {
        X = new WrappedPacketOutPosition$PlayerTeleportFlags("X", 0, 1);
        Y = new WrappedPacketOutPosition$PlayerTeleportFlags("Y", 1, 2);
        Z = new WrappedPacketOutPosition$PlayerTeleportFlags("Z", 2, 4);
        Y_ROT = new WrappedPacketOutPosition$PlayerTeleportFlags("Y_ROT", 3, 8);
        X_ROT = new WrappedPacketOutPosition$PlayerTeleportFlags("X_ROT", 4, 16);
        $VALUES = new WrappedPacketOutPosition$PlayerTeleportFlags[] { WrappedPacketOutPosition$PlayerTeleportFlags.X, WrappedPacketOutPosition$PlayerTeleportFlags.Y, WrappedPacketOutPosition$PlayerTeleportFlags.Z, WrappedPacketOutPosition$PlayerTeleportFlags.Y_ROT, WrappedPacketOutPosition$PlayerTeleportFlags.X_ROT };
    }
}
