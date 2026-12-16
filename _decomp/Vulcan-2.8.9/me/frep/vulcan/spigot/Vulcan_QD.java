// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;

class Vulcan_QD
{
    private final Object Vulcan_c;
    private final Object Vulcan_S;
    private static final long a;
    
    Vulcan_QD(final Object vulcan_c, final Object vulcan_S) {
        this.Vulcan_c = vulcan_c;
        this.Vulcan_S = vulcan_S;
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = Vulcan_QD.a ^ 0x10BDE791B45EL;
        final boolean vulcan_T = Vulcan__6.Vulcan_T();
        Label_0089: {
            boolean equals2 = false;
            boolean equals = false;
            Label_0068: {
                boolean b2 = false;
                Label_0053: {
                    Label_0032: {
                        boolean b;
                        try {
                            b = (b2 = (equals = (equals2 = (o instanceof Vulcan_QD))));
                            if (vulcan_T) {
                                break Label_0053;
                            }
                            if (b) {
                                break Label_0032;
                            }
                            return false;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (!b) {
                                return false;
                            }
                            equals = (b2 = (equals2 = this.Vulcan_c.equals(((Vulcan_QD)o).Vulcan_c)));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (vulcan_T) {
                            break Label_0089;
                        }
                        if (b2) {
                            break Label_0068;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (!b2) {
                        return false;
                    }
                    equals2 = (equals = this.Vulcan_S.equals(((Vulcan_QD)o).Vulcan_S));
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (vulcan_T) {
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
    
    @Override
    public int hashCode() {
        return this.Vulcan_c.hashCode();
    }
    
    static Object Vulcan_P(final Object[] array) {
        return ((Vulcan_QD)array[0]).Vulcan_c;
    }
    
    static Object Vulcan_B(final Object[] array) {
        return ((Vulcan_QD)array[0]).Vulcan_S;
    }
    
    static {
        a = Vulcan_a.a(5855256159706734414L, -5963477801785089878L, MethodHandles.lookup().lookupClass()).a(278389779868622L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
