// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;

public class WrappedPacketOutEntity$WrappedPacketOutRelEntityMove extends WrappedPacketOutEntity
{
    private static final long d;
    
    public WrappedPacketOutEntity$WrappedPacketOutRelEntityMove(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntity$WrappedPacketOutRelEntityMove(final int n, final double n2, final double n3, final double n4, final boolean b) {
        super(n, n2, n3, n4, 0.0f, 0.0f, b, false);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x0L;
        final int[] vulcan_F = WrappedPacketOutEntity.Vulcan_F();
        super.Vulcan_a(new Object[] { l });
        final int[] array2 = vulcan_F;
        try {
            Label_0144: {
                Label_0073: {
                    try {
                        if (array2 == null) {
                            break Label_0144;
                        }
                        final int n = 0;
                        final Object[] array4;
                        final Object[] array3 = array4 = new Object[n];
                        final long n2 = longValue;
                        final long n3 = 0L;
                        final long n4 = lcmp(n2, n3);
                        if (n4 <= 0) {
                            break Label_0144;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (b) {
                            break Label_0073;
                        }
                        break Label_0144;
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
                            break Label_0144;
                        }
                        final boolean b = WrappedPacketOutEntity.Vulcan_m(array4);
                        if (!b) {
                            break Label_0144;
                        }
                        WrappedPacketOutEntity.Vulcan_r(new Object[] { PacketTypeClasses$Play$Server.REL_ENTITY_MOVE.getConstructor(Integer.TYPE, Short.TYPE, Short.TYPE, Short.TYPE, Boolean.TYPE) });
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array2 == null) {
                            final Object[] array3 = { PacketTypeClasses$Play$Server.REL_ENTITY_MOVE.getConstructor((Class[])new Class[0]) };
                            WrappedPacketOutEntity.Vulcan_r(array3);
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
        final long n = WrappedPacketOutEntity$WrappedPacketOutRelEntityMove.d ^ 0x2F6333B0916L;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x6F0877554F30L;
        final long j = n ^ 0x121FE1B21FC9L;
        final long k = n ^ 0x3E780CA4DA69L;
        final long n2 = n ^ 0x42E6DDD11BD0L;
        final long n3 = n ^ 0x2D3A5D46A34DL;
        final long m = n ^ 0x77617778F50CL;
        final long n4 = n ^ 0x44AE7D30DFL;
        final long n5 = n ^ 0xA3E735D41D2L;
        final long n6 = n ^ 0xCDD29EC7449L;
        final long l2 = n ^ 0x72E6D49DB56DL;
        final int[] vulcan_F = WrappedPacketOutEntity.Vulcan_F();
        Label_0308: {
            short vulcan_m = 0;
            Label_0113: {
                int n7;
                try {
                    n7 = (vulcan_m = (short)(WrappedPacketOutEntity.Vulcan_m(new Object[0]) ? 1 : 0));
                    if (vulcan_F == null) {
                        break Label_0113;
                    }
                    if (n7 != 0) {
                        break Label_0113;
                    }
                    break Label_0308;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    if (n7 == 0) {
                        break Label_0308;
                    }
                    vulcan_m = (short)(this.Vulcan_t(new Object[] { n3 }) * WrappedPacketOutEntity.Vulcan_g(new Object[0]));
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            final Object o = WrappedPacketOutEntity.Vulcan_j(new Object[0]).newInstance(this.Vulcan_M(new Object[] { n2 }), vulcan_m, (short)(this.Vulcan_n(new Object[] { n4 }) * WrappedPacketOutEntity.Vulcan_g(new Object[0])), (short)(this.Vulcan_N(new Object[] { n5 }) * WrappedPacketOutEntity.Vulcan_g(new Object[0])), this.Vulcan__(new Object[] { l2 }));
            if (vulcan_F != null) {
                return o;
            }
        }
        final Object o = WrappedPacketOutEntity.Vulcan_j(new Object[0]).newInstance(new Object[0]);
        final WrappedPacketOutEntity$WrappedPacketOutRelEntityMove wrappedPacketOutEntity$WrappedPacketOutRelEntityMove = new WrappedPacketOutEntity$WrappedPacketOutRelEntityMove(new NMSPacket(o));
        Label_0605: {
            WrappedPacketOutEntity$WrappedPacketOutRelEntityMove wrappedPacketOutEntity$WrappedPacketOutRelEntityMove2;
            try {
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { n2 }), l });
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove.Vulcan_b(new Object[] { this.Vulcan_t(new Object[] { n3 }), j });
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove.Vulcan_h(new Object[] { m, this.Vulcan_n(new Object[] { n4 }) });
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove.Vulcan_V(new Object[] { this.Vulcan_N(new Object[] { n5 }), i });
                final Object o2;
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove2 = (WrappedPacketOutEntity$WrappedPacketOutRelEntityMove)(o2 = wrappedPacketOutEntity$WrappedPacketOutRelEntityMove);
                if (vulcan_F == null) {
                    return o2;
                }
                final WrappedPacketOutEntity$WrappedPacketOutRelEntityMove wrappedPacketOutEntity$WrappedPacketOutRelEntityMove3 = this;
                final long n8 = l2;
                final int n9 = 1;
                final Object[] array = new Object[n9];
                final Long n10 = n8;
                final int n11 = 0;
                array[n11] = n10;
                final boolean b = wrappedPacketOutEntity$WrappedPacketOutRelEntityMove3.Vulcan__(array);
                final long n12 = n6;
                final int n13 = 2;
                final Object[] array2 = new Object[n13];
                final Boolean b2 = b;
                final int n14 = 1;
                array2[n14] = b2;
                final Long n15 = n12;
                final int n16 = 0;
                array2[n16] = n15;
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove2.Vulcan_y(array2);
                final int n17 = 0;
                final Object[] array3 = new Object[n17];
                final boolean b3 = WrappedPacketOutEntity.Vulcan_x(array3);
                if (b3) {
                    break Label_0605;
                }
                return o;
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
            try {
                final WrappedPacketOutEntity$WrappedPacketOutRelEntityMove wrappedPacketOutEntity$WrappedPacketOutRelEntityMove3 = this;
                final long n8 = l2;
                final int n9 = 1;
                final Object[] array = new Object[n9];
                final Long n10 = n8;
                final int n11 = 0;
                array[n11] = n10;
                final boolean b = wrappedPacketOutEntity$WrappedPacketOutRelEntityMove3.Vulcan__(array);
                final long n12 = n6;
                final int n13 = 2;
                final Object[] array2 = new Object[n13];
                final Boolean b2 = b;
                final int n14 = 1;
                array2[n14] = b2;
                final Long n15 = n12;
                final int n16 = 0;
                array2[n16] = n15;
                wrappedPacketOutEntity$WrappedPacketOutRelEntityMove2.Vulcan_y(array2);
                final int n17 = 0;
                final Object[] array3 = new Object[n17];
                final boolean b3 = WrappedPacketOutEntity.Vulcan_x(array3);
                if (b3) {
                    wrappedPacketOutEntity$WrappedPacketOutRelEntityMove.Vulcan_c(new Object[] { k, true });
                }
            }
            catch (final Exception ex4) {
                throw a(ex4);
            }
        }
        return o;
    }
    
    static {
        d = Vulcan_a.a(-6505523696594233189L, -2553707222725433161L, MethodHandles.lookup().lookupClass()).a(47970222636527L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
