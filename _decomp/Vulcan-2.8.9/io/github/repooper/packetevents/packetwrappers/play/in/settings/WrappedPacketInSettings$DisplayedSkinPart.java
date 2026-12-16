// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.settings;

import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket$SupportedVersions;

public enum WrappedPacketInSettings$DisplayedSkinPart
{
    public static final WrappedPacketInSettings$DisplayedSkinPart CAPE;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart JACKET;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart LEFT_SLEEVE;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart RIGHT_SLEEVE;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart LEFT_PANTS;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart RIGHT_PANTS;
    @WrappedPacket$SupportedVersions(Vulcan_A = { ServerVersion.v_1_8, ServerVersion.ERROR })
    public static final WrappedPacketInSettings$DisplayedSkinPart HAT;
    final byte maskFlag;
    private static final WrappedPacketInSettings$DisplayedSkinPart[] $VALUES;
    private static boolean Vulcan_p;
    
    private WrappedPacketInSettings$DisplayedSkinPart(final String name, final int ordinal, final int n) {
        this.maskFlag = (byte)n;
    }
    
    static {
        CAPE = new WrappedPacketInSettings$DisplayedSkinPart("CAPE", 0, 1);
        JACKET = new WrappedPacketInSettings$DisplayedSkinPart("JACKET", 1, 2);
        LEFT_SLEEVE = new WrappedPacketInSettings$DisplayedSkinPart("LEFT_SLEEVE", 2, 4);
        final boolean b = true;
        RIGHT_SLEEVE = new WrappedPacketInSettings$DisplayedSkinPart("RIGHT_SLEEVE", 3, 8);
        LEFT_PANTS = new WrappedPacketInSettings$DisplayedSkinPart("LEFT_PANTS", 4, 16);
        RIGHT_PANTS = new WrappedPacketInSettings$DisplayedSkinPart("RIGHT_PANTS", 5, 32);
        Vulcan_i(b);
        HAT = new WrappedPacketInSettings$DisplayedSkinPart("HAT", 6, 64);
        $VALUES = new WrappedPacketInSettings$DisplayedSkinPart[] { WrappedPacketInSettings$DisplayedSkinPart.CAPE, WrappedPacketInSettings$DisplayedSkinPart.JACKET, WrappedPacketInSettings$DisplayedSkinPart.LEFT_SLEEVE, WrappedPacketInSettings$DisplayedSkinPart.RIGHT_SLEEVE, WrappedPacketInSettings$DisplayedSkinPart.LEFT_PANTS, WrappedPacketInSettings$DisplayedSkinPart.RIGHT_PANTS, WrappedPacketInSettings$DisplayedSkinPart.HAT };
    }
    
    public static void Vulcan_i(final boolean vulcan_p) {
        WrappedPacketInSettings$DisplayedSkinPart.Vulcan_p = vulcan_p;
    }
    
    public static boolean Vulcan_z() {
        return WrappedPacketInSettings$DisplayedSkinPart.Vulcan_p;
    }
    
    public static boolean Vulcan_w() {
        final boolean vulcan_z = Vulcan_z();
        try {
            if (!vulcan_z) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
