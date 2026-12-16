// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.clientcommand;

import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket$SupportedVersions;

public enum WrappedPacketInClientCommand$ClientCommand
{
    public static final WrappedPacketInClientCommand$ClientCommand PERFORM_RESPAWN;
    public static final WrappedPacketInClientCommand$ClientCommand REQUEST_STATS;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_7_10, ServerVersion.v_1_15_2 })
    @Deprecated
    public static final WrappedPacketInClientCommand$ClientCommand OPEN_INVENTORY_ACHIEVEMENT;
    private static final WrappedPacketInClientCommand$ClientCommand[] $VALUES;
    
    private WrappedPacketInClientCommand$ClientCommand(final String name, final int ordinal) {
    }
    
    static {
        PERFORM_RESPAWN = new WrappedPacketInClientCommand$ClientCommand("PERFORM_RESPAWN", 0);
        REQUEST_STATS = new WrappedPacketInClientCommand$ClientCommand("REQUEST_STATS", 1);
        OPEN_INVENTORY_ACHIEVEMENT = new WrappedPacketInClientCommand$ClientCommand("OPEN_INVENTORY_ACHIEVEMENT", 2);
        $VALUES = new WrappedPacketInClientCommand$ClientCommand[] { WrappedPacketInClientCommand$ClientCommand.PERFORM_RESPAWN, WrappedPacketInClientCommand$ClientCommand.REQUEST_STATS, WrappedPacketInClientCommand$ClientCommand.OPEN_INVENTORY_ACHIEVEMENT };
    }
}
