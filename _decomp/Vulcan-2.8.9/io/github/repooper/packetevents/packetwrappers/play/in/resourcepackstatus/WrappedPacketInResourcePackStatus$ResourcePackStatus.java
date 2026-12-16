// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.resourcepackstatus;

public enum WrappedPacketInResourcePackStatus$ResourcePackStatus
{
    public static final WrappedPacketInResourcePackStatus$ResourcePackStatus SUCCESSFULLY_LOADED;
    public static final WrappedPacketInResourcePackStatus$ResourcePackStatus DECLINED;
    public static final WrappedPacketInResourcePackStatus$ResourcePackStatus FAILED_DOWNLOAD;
    public static final WrappedPacketInResourcePackStatus$ResourcePackStatus ACCEPTED;
    private static final WrappedPacketInResourcePackStatus$ResourcePackStatus[] $VALUES;
    private static String Vulcan_L;
    
    private WrappedPacketInResourcePackStatus$ResourcePackStatus(final String name, final int ordinal) {
    }
    
    static {
        final String s = "iMy4x";
        SUCCESSFULLY_LOADED = new WrappedPacketInResourcePackStatus$ResourcePackStatus("SUCCESSFULLY_LOADED", 0);
        DECLINED = new WrappedPacketInResourcePackStatus$ResourcePackStatus("DECLINED", 1);
        Vulcan_v(s);
        FAILED_DOWNLOAD = new WrappedPacketInResourcePackStatus$ResourcePackStatus("FAILED_DOWNLOAD", 2);
        ACCEPTED = new WrappedPacketInResourcePackStatus$ResourcePackStatus("ACCEPTED", 3);
        $VALUES = new WrappedPacketInResourcePackStatus$ResourcePackStatus[] { WrappedPacketInResourcePackStatus$ResourcePackStatus.SUCCESSFULLY_LOADED, WrappedPacketInResourcePackStatus$ResourcePackStatus.DECLINED, WrappedPacketInResourcePackStatus$ResourcePackStatus.FAILED_DOWNLOAD, WrappedPacketInResourcePackStatus$ResourcePackStatus.ACCEPTED };
    }
    
    public static void Vulcan_v(final String vulcan_L) {
        WrappedPacketInResourcePackStatus$ResourcePackStatus.Vulcan_L = vulcan_L;
    }
    
    public static String Vulcan_E() {
        return WrappedPacketInResourcePackStatus$ResourcePackStatus.Vulcan_L;
    }
}
