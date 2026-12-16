// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entitymetadata;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.ArrayList;
import java.util.List;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutEntityMetadata extends WrappedPacketEntityAbstraction
{
    private static final long c;
    
    public WrappedPacketOutEntityMetadata(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public List Vulcan_z(final Object[] array) {
        final long n = WrappedPacketOutEntityMetadata.c ^ (long)array[0];
        final long l = n ^ 0x19F0AAEB1970L;
        final int[] vulcan_d = WrappedWatchableObject.Vulcan_d();
        final List vulcan_P = this.Vulcan_P(new Object[] { 0, l });
        final int[] array2 = vulcan_d;
        try {
            if (vulcan_P == null) {
                return new ArrayList();
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        final ArrayList list = new ArrayList(vulcan_P.size());
    Label_0104:
        while (true) {
            for (final Object next : vulcan_P) {
                ArrayList list2 = null;
                Label_0178: {
                    try {
                        do {
                            list2 = list;
                            if (n <= 0L || array2 != null) {
                                break Label_0178;
                            }
                            list2.add(new WrappedWatchableObject(new NMSPacket(next)));
                            if (array2 != null) {
                                continue;
                            }
                            continue Label_0104;
                        } while (n < 0L);
                    }
                    catch (final RuntimeException ex2) {
                        throw b(ex2);
                    }
                    break;
                    try {
                        final int vulcan_K = AbstractCheck.Vulcan_K();
                        if (n < 0L || vulcan_K != 0) {
                            WrappedWatchableObject.Vulcan_v(new int[vulcan_K]);
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw b(ex3);
                    }
                }
                return list2;
            }
            continue;
        }
    }
    
    static {
        c = Vulcan_a.a(-8046425661096506318L, -7607550591109520036L, MethodHandles.lookup().lookupClass()).a(37288471748137L);
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
