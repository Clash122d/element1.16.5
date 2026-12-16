// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.resourcepackstatus;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInResourcePackStatus extends WrappedPacket
{
    private static Class enumResourcePackStatusClass;
    private static final long b;
    
    public WrappedPacketInResourcePackStatus(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        WrappedPacketInResourcePackStatus.enumResourcePackStatusClass = SubclassUtil.Vulcan_e(new Object[] { (long)array[0] ^ 0xD3684CF7602L, PacketTypeClasses$Play$Client.RESOURCE_PACK_STATUS, "EnumResourcePackStatus" });
    }
    
    public WrappedPacketInResourcePackStatus$ResourcePackStatus Vulcan_N(final Object[] array) {
        final long n = WrappedPacketInResourcePackStatus.b ^ (long)array[0];
        WrappedPacketInResourcePackStatus$ResourcePackStatus.Vulcan_E();
        final Enum enumConstant = this.readEnumConstant(0, WrappedPacketInResourcePackStatus.enumResourcePackStatusClass);
        WrappedPacketInResourcePackStatus$ResourcePackStatus wrappedPacketInResourcePackStatus$ResourcePackStatus;
        try {
            wrappedPacketInResourcePackStatus$ResourcePackStatus = WrappedPacketInResourcePackStatus$ResourcePackStatus.values()[enumConstant.ordinal()];
            if (AbstractCheck.Vulcan_U() == 0) {
                WrappedPacketInResourcePackStatus$ResourcePackStatus.Vulcan_v("fPrNV");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return wrappedPacketInResourcePackStatus$ResourcePackStatus;
    }
    
    public void Vulcan_V(final Object[] array) {
        final WrappedPacketInResourcePackStatus$ResourcePackStatus wrappedPacketInResourcePackStatus$ResourcePackStatus = (WrappedPacketInResourcePackStatus$ResourcePackStatus)array[0];
        final long n = WrappedPacketInResourcePackStatus.b ^ (long)array[1];
        final String vulcan_E = WrappedPacketInResourcePackStatus$ResourcePackStatus.Vulcan_E();
        final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { WrappedPacketInResourcePackStatus.enumResourcePackStatusClass, wrappedPacketInResourcePackStatus$ResourcePackStatus.ordinal() });
        final String s = vulcan_E;
        this.writeEnumConstant(0, vulcan_d);
        if (s == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketInResourcePackStatus.version.Vulcan_E(ServerVersion.v_1_7_10);
    }
    
    static {
        b = Vulcan_a.a(998066156756366703L, 1071929945692911361L, MethodHandles.lookup().lookupClass()).a(279293460227186L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
