// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.armanimation;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.player.Hand;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInArmAnimation extends WrappedPacket
{
    private static boolean v_1_9;
    private static int Vulcan_f;
    private static final long b;
    
    public WrappedPacketInArmAnimation(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketInArmAnimation.v_1_9 = WrappedPacketInArmAnimation.version.Vulcan_i(ServerVersion.v_1_9);
    }
    
    public Hand Vulcan_P(final Object[] array) {
        final long n = WrappedPacketInArmAnimation.b ^ (long)array[0];
        if (WrappedPacketInArmAnimation.v_1_9) {
            return Hand.values()[this.readEnumConstant(0, NMSUtils.enumHandClass).ordinal()];
        }
        return Hand.MAIN_HAND;
    }
    
    public void Vulcan_D(final Object[] array) {
        final Hand hand = (Hand)array[0];
        final long n = WrappedPacketInArmAnimation.b ^ (long)array[1];
        if (WrappedPacketInArmAnimation.v_1_9) {
            this.writeEnumConstant(0, EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumHandClass, hand.ordinal() }));
        }
    }
    
    public static void Vulcan_c(final int vulcan_f) {
        WrappedPacketInArmAnimation.Vulcan_f = vulcan_f;
    }
    
    public static int Vulcan_v() {
        return WrappedPacketInArmAnimation.Vulcan_f;
    }
    
    public static int Vulcan_d() {
        final int vulcan_v = Vulcan_v();
        try {
            if (vulcan_v == 0) {
                return 43;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(8187439845835720821L, 8872733252082427876L, MethodHandles.lookup().lookupClass()).a(141290389507688L);
        if (Vulcan_d() != 0) {
            Vulcan_c(121);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
