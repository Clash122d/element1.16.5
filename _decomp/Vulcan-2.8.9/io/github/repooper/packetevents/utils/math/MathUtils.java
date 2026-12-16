// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.math;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class MathUtils
{
    private static AbstractCheck[] Vulcan_m;
    private static final long a;
    
    public static int Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = MathUtils.a ^ longValue;
        final AbstractCheck[] vulcan_T = Vulcan_T();
        final int n2 = (int)doubleValue;
        final AbstractCheck[] array2 = vulcan_T;
        double n4 = 0.0;
        Label_0073: {
            Label_0071: {
                Label_0057: {
                    double n3;
                    try {
                        n3 = (n4 = dcmpg(doubleValue, (double)n2));
                        if (array2 != null) {
                            break Label_0057;
                        }
                        if (n3 < 0) {
                            break Label_0057;
                        }
                        break Label_0071;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 >= 0) {
                            break Label_0071;
                        }
                        n4 = n2 - 1;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0073;
            }
            n4 = n2;
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n < 0L || vulcan_U == 0) {
                    Vulcan_P(new AbstractCheck[vulcan_U]);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return (int)n4;
    }
    
    public static int Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = MathUtils.a ^ longValue;
        final AbstractCheck[] vulcan_T = Vulcan_T();
        final int n2 = (int)floatValue;
        final AbstractCheck[] array2 = vulcan_T;
        float n4 = 0.0f;
        Label_0073: {
            Label_0071: {
                Label_0057: {
                    float n3;
                    try {
                        n3 = (n4 = fcmpg(floatValue, (float)n2));
                        if (array2 != null) {
                            break Label_0057;
                        }
                        if (n3 < 0) {
                            break Label_0057;
                        }
                        break Label_0071;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 >= 0) {
                            break Label_0071;
                        }
                        n4 = n2 - 1;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                break Label_0073;
            }
            n4 = n2;
        }
        if (array2 != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return (int)n4;
    }
    
    public static void Vulcan_P(final AbstractCheck[] vulcan_m) {
        MathUtils.Vulcan_m = vulcan_m;
    }
    
    public static AbstractCheck[] Vulcan_T() {
        return MathUtils.Vulcan_m;
    }
    
    static {
        a = Vulcan_a.a(-8863128202124889679L, -3185111320079385974L, MethodHandles.lookup().lookupClass()).a(205334710956745L);
        if (Vulcan_T() != null) {
            Vulcan_P(new AbstractCheck[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
