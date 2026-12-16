// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.pair;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class MojangPairUtils
{
    private static final long a;
    
    public static Pair Vulcan_v(final Object[] array) {
        final Object o = array[0];
        final long n = MojangPairUtils.a ^ (long)array[1];
        Pair.Vulcan_L();
        final com.mojang.datafixers.util.Pair pair = (com.mojang.datafixers.util.Pair)o;
        Pair vulcan_i;
        try {
            vulcan_i = Pair.Vulcan_i(new Object[] { pair.getFirst(), pair.getSecond() });
            if (AbstractCheck.Vulcan_K() != 0) {
                Pair.Vulcan_S(new int[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return vulcan_i;
    }
    
    public static Object Vulcan_p(final Object[] array) {
        return new com.mojang.datafixers.util.Pair((Object)array[0], (Object)array[1]);
    }
    
    public static Object Vulcan_u(final Object[] array) {
        final Pair pair = (Pair)array[0];
        return Vulcan_p(new Object[] { pair.Vulcan_y(new Object[0]), pair.Vulcan_Z(new Object[0]) });
    }
    
    static {
        a = Vulcan_a.a(8249690810355127249L, -1026859159440967147L, MethodHandles.lookup().lookupClass()).a(88369166747730L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
