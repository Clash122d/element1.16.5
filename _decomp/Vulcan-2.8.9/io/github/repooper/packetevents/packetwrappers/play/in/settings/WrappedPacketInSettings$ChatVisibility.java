// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.settings;

public enum WrappedPacketInSettings$ChatVisibility
{
    public static final WrappedPacketInSettings$ChatVisibility FULL;
    public static final WrappedPacketInSettings$ChatVisibility SYSTEM;
    public static final WrappedPacketInSettings$ChatVisibility HIDDEN;
    private static final WrappedPacketInSettings$ChatVisibility[] $VALUES;
    
    private WrappedPacketInSettings$ChatVisibility(final String name, final int ordinal) {
    }
    
    static {
        FULL = new WrappedPacketInSettings$ChatVisibility("FULL", 0);
        SYSTEM = new WrappedPacketInSettings$ChatVisibility("SYSTEM", 1);
        HIDDEN = new WrappedPacketInSettings$ChatVisibility("HIDDEN", 2);
        $VALUES = new WrappedPacketInSettings$ChatVisibility[] { WrappedPacketInSettings$ChatVisibility.FULL, WrappedPacketInSettings$ChatVisibility.SYSTEM, WrappedPacketInSettings$ChatVisibility.HIDDEN };
    }
}
