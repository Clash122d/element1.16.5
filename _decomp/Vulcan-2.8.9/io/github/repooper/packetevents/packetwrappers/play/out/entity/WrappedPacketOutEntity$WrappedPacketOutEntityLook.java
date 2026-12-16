// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;

public class WrappedPacketOutEntity$WrappedPacketOutEntityLook extends WrappedPacketOutEntity
{
    private static final long d;
    
    public WrappedPacketOutEntity$WrappedPacketOutEntityLook(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntity$WrappedPacketOutEntityLook(final int n, final float n2, final float n3, final boolean b) {
        super(n, 0.0, 0.0, 0.0, n2, n3, b, true);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x0L;
        final int[] vulcan_F = WrappedPacketOutEntity.Vulcan_F();
        super.Vulcan_a(new Object[] { l });
        final int[] array2 = vulcan_F;
        try {
            Label_0138: {
                Label_0073: {
                    try {
                        if (array2 == null) {
                            break Label_0138;
                        }
                        final int n = 0;
                        final Object[] array4;
                        final Object[] array3 = array4 = new Object[n];
                        final long n2 = longValue;
                        final long n3 = 0L;
                        final long n4 = lcmp(n2, n3);
                        if (n4 <= 0) {
                            break Label_0138;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (b) {
                            break Label_0073;
                        }
                        break Label_0138;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n = 0;
                        final Object[] array4;
                        final Object[] array3 = array4 = new Object[n];
                        final long n2 = longValue;
                        final long n3 = 0L;
                        final long n4 = lcmp(n2, n3);
                        if (n4 <= 0) {
                            break Label_0138;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (!b) {
                            break Label_0138;
                        }
                        WrappedPacketOutEntity.Vulcan_S(new Object[] { PacketTypeClasses$Play$Server.ENTITY_LOOK.getConstructor(Integer.TYPE, Byte.TYPE, Byte.TYPE, Boolean.TYPE) });
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue > 0L) {
                        if (array2 == null) {
                            final Object[] array3 = { PacketTypeClasses$Play$Server.ENTITY_LOOK.getConstructor((Class[])new Class[0]) };
                            WrappedPacketOutEntity.Vulcan_S(array3);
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
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntity$WrappedPacketOutEntityLook.d ^ 0x3B71B3CBE137L;
        final long l = n ^ 0x282046D182C0L;
        final long n2 = n ^ 0x7ACA3A3BD0C3L;
        final long i = n ^ 0x599F95E1E94L;
        final long n3 = n ^ 0x42E6DDD11BD0L;
        final long j = n ^ 0x693BD3D9E853L;
        final long k = n ^ 0x9C092B5CDEEL;
        final long n4 = n ^ 0x6C8F0D366421L;
        final long n5 = n ^ 0xCDD29EC7449L;
        final long m = n ^ 0x72E6D49DB56DL;
        final int[] vulcan_F = WrappedPacketOutEntity.Vulcan_F();
        Label_0245: {
            byte vulcan_m = 0;
            Label_0099: {
                int n6;
                try {
                    n6 = (vulcan_m = (byte)(WrappedPacketOutEntity.Vulcan_m(new Object[0]) ? 1 : 0));
                    if (vulcan_F == null) {
                        break Label_0099;
                    }
                    if (n6 != 0) {
                        break Label_0099;
                    }
                    break Label_0245;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    if (n6 == 0) {
                        break Label_0245;
                    }
                    vulcan_m = (byte)(this.Vulcan_K(new Object[] { n4 }) * 0.7111111f);
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            final Object o = WrappedPacketOutEntity.Vulcan_c(new Object[0]).newInstance(this.Vulcan_M(new Object[] { n3 }), vulcan_m, (byte)(this.Vulcan_R(new Object[] { n2 }) * 0.7111111f), this.Vulcan__(new Object[] { m }));
            if (vulcan_F != null) {
                return o;
            }
        }
        final Object o = WrappedPacketOutEntity.Vulcan_c(new Object[0]).newInstance(new Object[0]);
        final WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook = new WrappedPacketOutEntity$WrappedPacketOutEntityLook(new NMSPacket(o));
        Label_0494: {
            WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook2;
            try {
                wrappedPacketOutEntity$WrappedPacketOutEntityLook.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { n3 }), l });
                wrappedPacketOutEntity$WrappedPacketOutEntityLook.Vulcan_o(new Object[] { j, this.Vulcan_K(new Object[] { n4 }) });
                wrappedPacketOutEntity$WrappedPacketOutEntityLook.Vulcan_j(new Object[] { i, this.Vulcan_R(new Object[] { n2 }) });
                final Object o2;
                wrappedPacketOutEntity$WrappedPacketOutEntityLook2 = (WrappedPacketOutEntity$WrappedPacketOutEntityLook)(o2 = wrappedPacketOutEntity$WrappedPacketOutEntityLook);
                if (vulcan_F == null) {
                    return o2;
                }
                final WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook3 = this;
                final long n7 = m;
                final int n8 = 1;
                final Object[] array = new Object[n8];
                final Long n9 = n7;
                final int n10 = 0;
                array[n10] = n9;
                final boolean b = wrappedPacketOutEntity$WrappedPacketOutEntityLook3.Vulcan__(array);
                final long n11 = n5;
                final int n12 = 2;
                final Object[] array2 = new Object[n12];
                final Boolean b2 = b;
                final int n13 = 1;
                array2[n13] = b2;
                final Long n14 = n11;
                final int n15 = 0;
                array2[n15] = n14;
                wrappedPacketOutEntity$WrappedPacketOutEntityLook2.Vulcan_y(array2);
                final int n16 = 0;
                final Object[] array3 = new Object[n16];
                final boolean b3 = WrappedPacketOutEntity.Vulcan_C(array3);
                if (b3) {
                    break Label_0494;
                }
                return o;
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
            try {
                final WrappedPacketOutEntity$WrappedPacketOutEntityLook wrappedPacketOutEntity$WrappedPacketOutEntityLook3 = this;
                final long n7 = m;
                final int n8 = 1;
                final Object[] array = new Object[n8];
                final Long n9 = n7;
                final int n10 = 0;
                array[n10] = n9;
                final boolean b = wrappedPacketOutEntity$WrappedPacketOutEntityLook3.Vulcan__(array);
                final long n11 = n5;
                final int n12 = 2;
                final Object[] array2 = new Object[n12];
                final Boolean b2 = b;
                final int n13 = 1;
                array2[n13] = b2;
                final Long n14 = n11;
                final int n15 = 0;
                array2[n15] = n14;
                wrappedPacketOutEntity$WrappedPacketOutEntityLook2.Vulcan_y(array2);
                final int n16 = 0;
                final Object[] array3 = new Object[n16];
                final boolean b3 = WrappedPacketOutEntity.Vulcan_C(array3);
                if (b3) {
                    wrappedPacketOutEntity$WrappedPacketOutEntityLook.Vulcan_Q(new Object[] { k, true });
                }
            }
            catch (final Exception ex4) {
                throw a(ex4);
            }
        }
        return o;
    }
    
    static {
        d = Vulcan_a.a(-5411201803999546216L, -6593291995795672951L, MethodHandles.lookup().lookupClass()).a(115690206921889L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
