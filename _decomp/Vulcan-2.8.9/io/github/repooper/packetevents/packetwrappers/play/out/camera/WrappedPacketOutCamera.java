// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.camera;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutCamera extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static int[] Vulcan_A;
    private static final long c;
    
    public WrappedPacketOutCamera(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutCamera(final int i) {
        final long l = WrappedPacketOutCamera.c ^ 0x42CF9DC372E9L ^ 0x34D1D3B2609L;
        Vulcan_C();
        this.Vulcan_p(new Object[] { i, l });
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_V(new int[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] vulcan_C = Vulcan_C();
        WrappedPacketOutCamera.v_1_17 = WrappedPacketOutCamera.version.Vulcan_i(ServerVersion.v_1_17);
        final int[] array2 = vulcan_C;
        try {
            Label_0090: {
                int[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue <= 0L) {
                            break Label_0090;
                        }
                        if (array3 != null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutCamera.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutCamera.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutCamera.packetConstructor = PacketTypeClasses$Play$Server.CAMERA.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array3 != null) {
                            WrappedPacketOutCamera.packetConstructor = PacketTypeClasses$Play$Server.CAMERA.getConstructor((Class[])new Class[0]);
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    @Deprecated
    public int Vulcan_f(final Object[] array) {
        return this.Vulcan_M(new Object[] { WrappedPacketOutCamera.c ^ (long)array[0] ^ 0x4C5CD82CEF0EL });
    }
    
    @Deprecated
    public void Vulcan_d(final Object[] array) {
        this.Vulcan_p(new Object[] { (int)array[0], WrappedPacketOutCamera.c ^ (long)array[1] ^ 0x105A52DFC6DAL });
    }
    
    @Override
    public Object asNMSPacket() {
        final long l = WrappedPacketOutCamera.c ^ 0x69A2C629D620L ^ 0x42E6DDD11BD0L;
        final int[] vulcan_C = Vulcan_C();
        Object o = null;
        Label_0119: {
            if (WrappedPacketOutCamera.v_1_17) {
                o = WrappedPacketOutCamera.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 1 } }) }));
                if (vulcan_C == null) {
                    break Label_0119;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = WrappedPacketOutCamera.packetConstructor.newInstance(new Object[0]);
        }
        new WrappedPacket(new NMSPacket(o)).writeInt(0, this.Vulcan_M(new Object[] { l }));
        return o;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutCamera.version.Vulcan_E(ServerVersion.v_1_7_10);
    }
    
    public static void Vulcan_V(final int[] vulcan_A) {
        WrappedPacketOutCamera.Vulcan_A = vulcan_A;
    }
    
    public static int[] Vulcan_C() {
        return WrappedPacketOutCamera.Vulcan_A;
    }
    
    static {
        c = Vulcan_a.a(261898693395402509L, -4230978818658620954L, MethodHandles.lookup().lookupClass()).a(239166033879490L);
        if (Vulcan_C() != null) {
            Vulcan_V(new int[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
