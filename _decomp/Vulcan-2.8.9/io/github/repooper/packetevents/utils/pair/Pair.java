// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.pair;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Objects;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Pair
{
    private final Object first;
    private final Object second;
    private static int[] Vulcan_L;
    private static final long a;
    
    public Pair(final Object first, final Object second) {
        final long n = Pair.a ^ 0x22286D90B666L;
        final int[] vulcan_L = Vulcan_L();
        this.first = first;
        this.second = second;
        if (vulcan_L == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public static Pair Vulcan_i(final Object[] array) {
        return new Pair(array[0], array[1]);
    }
    
    public Object Vulcan_y(final Object[] array) {
        return this.first;
    }
    
    public Object Vulcan_Z(final Object[] array) {
        return this.second;
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = Pair.a ^ 0x695F4FDEC5DL;
        final int[] vulcan_L = Vulcan_L();
        Object o2 = null;
        Label_0039: {
            Label_0038: {
                try {
                    o2 = o;
                    if (vulcan_L == null) {
                        break Label_0039;
                    }
                    final boolean b = o instanceof Pair;
                    if (!b) {
                        return false;
                    }
                    break Label_0038;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = o instanceof Pair;
                    if (!b) {
                        return false;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            o2 = o;
        }
        final Pair pair = (Pair)o2;
        Label_0090: {
            boolean equals2 = false;
            boolean equals = false;
            Label_0071: {
                boolean b2;
                try {
                    b2 = (equals = (equals2 = Objects.equals(this.first, pair.first)));
                    if (vulcan_L == null) {
                        break Label_0090;
                    }
                    if (b2) {
                        break Label_0071;
                    }
                    return false;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    equals2 = (equals = Objects.equals(this.second, pair.second));
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (vulcan_L == null) {
                    return equals2;
                }
                if (!equals) {
                    return false;
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return true;
        equals2 = false;
        return equals2;
    }
    
    public static void Vulcan_S(final int[] vulcan_L) {
        Pair.Vulcan_L = vulcan_L;
    }
    
    public static int[] Vulcan_L() {
        return Pair.Vulcan_L;
    }
    
    static {
        a = Vulcan_a.a(-8804819437527348339L, 5224184677890966827L, MethodHandles.lookup().lookupClass()).a(98505569414246L);
        if (Vulcan_L() == null) {
            Vulcan_S(new int[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
