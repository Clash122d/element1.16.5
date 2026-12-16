// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.useentity;

public enum WrappedPacketInUseEntity$EntityUseAction
{
    public static final WrappedPacketInUseEntity$EntityUseAction INTERACT;
    public static final WrappedPacketInUseEntity$EntityUseAction ATTACK;
    public static final WrappedPacketInUseEntity$EntityUseAction INTERACT_AT;
    private static final WrappedPacketInUseEntity$EntityUseAction[] $VALUES;
    
    private WrappedPacketInUseEntity$EntityUseAction(final String name, final int ordinal) {
    }
    
    static {
        INTERACT = new WrappedPacketInUseEntity$EntityUseAction("INTERACT", 0);
        ATTACK = new WrappedPacketInUseEntity$EntityUseAction("ATTACK", 1);
        INTERACT_AT = new WrappedPacketInUseEntity$EntityUseAction("INTERACT_AT", 2);
        $VALUES = new WrappedPacketInUseEntity$EntityUseAction[] { WrappedPacketInUseEntity$EntityUseAction.INTERACT, WrappedPacketInUseEntity$EntityUseAction.ATTACK, WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT };
    }
}
