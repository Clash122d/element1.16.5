// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.animation;

public enum WrappedPacketOutAnimation$EntityAnimationType
{
    public static final WrappedPacketOutAnimation$EntityAnimationType SWING_MAIN_ARM;
    public static final WrappedPacketOutAnimation$EntityAnimationType TAKE_DAMAGE;
    public static final WrappedPacketOutAnimation$EntityAnimationType LEAVE_BED;
    public static final WrappedPacketOutAnimation$EntityAnimationType SWING_OFFHAND;
    public static final WrappedPacketOutAnimation$EntityAnimationType CRITICAL_EFFECT;
    public static final WrappedPacketOutAnimation$EntityAnimationType MAGIC_CRITICAL_EFFECT;
    private static final WrappedPacketOutAnimation$EntityAnimationType[] $VALUES;
    private static String[] Vulcan_q;
    
    private WrappedPacketOutAnimation$EntityAnimationType(final String name, final int ordinal) {
    }
    
    static {
        final String[] array = null;
        SWING_MAIN_ARM = new WrappedPacketOutAnimation$EntityAnimationType("SWING_MAIN_ARM", 0);
        TAKE_DAMAGE = new WrappedPacketOutAnimation$EntityAnimationType("TAKE_DAMAGE", 1);
        LEAVE_BED = new WrappedPacketOutAnimation$EntityAnimationType("LEAVE_BED", 2);
        SWING_OFFHAND = new WrappedPacketOutAnimation$EntityAnimationType("SWING_OFFHAND", 3);
        CRITICAL_EFFECT = new WrappedPacketOutAnimation$EntityAnimationType("CRITICAL_EFFECT", 4);
        MAGIC_CRITICAL_EFFECT = new WrappedPacketOutAnimation$EntityAnimationType("MAGIC_CRITICAL_EFFECT", 5);
        $VALUES = new WrappedPacketOutAnimation$EntityAnimationType[] { WrappedPacketOutAnimation$EntityAnimationType.SWING_MAIN_ARM, WrappedPacketOutAnimation$EntityAnimationType.TAKE_DAMAGE, WrappedPacketOutAnimation$EntityAnimationType.LEAVE_BED, WrappedPacketOutAnimation$EntityAnimationType.SWING_OFFHAND, WrappedPacketOutAnimation$EntityAnimationType.CRITICAL_EFFECT, WrappedPacketOutAnimation$EntityAnimationType.MAGIC_CRITICAL_EFFECT };
        Vulcan_E(array);
    }
    
    public static void Vulcan_E(final String[] vulcan_q) {
        WrappedPacketOutAnimation$EntityAnimationType.Vulcan_q = vulcan_q;
    }
    
    public static String[] Vulcan_x() {
        return WrappedPacketOutAnimation$EntityAnimationType.Vulcan_q;
    }
}
