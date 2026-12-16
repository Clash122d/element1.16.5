// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

class Vulcan_eE
{
    private Object Vulcan_R;
    private int Vulcan_l;
    private static final long a;
    
    static boolean Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eE[] array2 = (Vulcan_eE[])array[1];
        final Object o = array[2];
        final long n = Vulcan_eE.a ^ longValue;
        Vulcan_sA.Vulcan_p();
        final int length = array2.length;
        int n2 = 0;
        boolean b = false;
    Label_0084_Outer:
        while (true) {
            while (true) {
                Label_0089: {
                    if (n2 >= length) {
                        break Label_0089;
                    }
                    try {
                        if (n <= 0L) {
                            break Label_0084;
                        }
                        if (array2[n2].Vulcan_B(new Object[0]) == o) {
                            return true;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    ++n2;
                    if (b) {
                        continue Label_0084_Outer;
                    }
                }
                b = false;
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return b;
    }
    
    Vulcan_eE(final Object vulcan_R) {
        this.Vulcan_R = vulcan_R;
        this.Vulcan_l = 1;
    }
    
    Vulcan_eE(final Object vulcan_R, final int vulcan_l) {
        this.Vulcan_R = vulcan_R;
        this.Vulcan_l = vulcan_l;
    }
    
    void Vulcan_a(final Object[] array) {
        ++this.Vulcan_l;
    }
    
    int Vulcan_e(final Object[] array) {
        return this.Vulcan_l;
    }
    
    Object Vulcan_B(final Object[] array) {
        return this.Vulcan_R;
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_eE.a ^ 0x416F02F38551L;
        final boolean vulcan_p = Vulcan_sA.Vulcan_p();
        boolean b = false;
        Label_0210: {
            try {
                b = (o instanceof Vulcan_eE);
                if (!vulcan_p) {
                    return b;
                }
                if (!b) {
                    break Label_0210;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Vulcan_eE vulcan_eE = (Vulcan_eE)o;
            Label_0192: {
                Object vulcan_R = null;
                Label_0168: {
                    boolean vulcan_l = false;
                    Label_0149: {
                        Label_0126: {
                            int n3 = 0;
                            Label_0111: {
                                Label_0104: {
                                    int n2 = 0;
                                    Label_0075: {
                                        Label_0074: {
                                            try {
                                                final Vulcan_eE vulcan_eE2 = this;
                                                if (!vulcan_p) {
                                                    break Label_0075;
                                                }
                                                final Object o2 = this.Vulcan_R;
                                                final Class<?> clazz = o2.getClass();
                                                final Vulcan_eE vulcan_eE3 = vulcan_eE;
                                                final Object o3 = vulcan_eE3.Vulcan_R;
                                                final Class<?> clazz2 = o3.getClass();
                                                if (clazz != clazz2) {
                                                    return false;
                                                }
                                                break Label_0074;
                                            }
                                            catch (final RuntimeException ex2) {
                                                throw a(ex2);
                                            }
                                            try {
                                                final Object o2 = this.Vulcan_R;
                                                final Class<?> clazz = o2.getClass();
                                                final Vulcan_eE vulcan_eE3 = vulcan_eE;
                                                final Object o3 = vulcan_eE3.Vulcan_R;
                                                final Class<?> clazz2 = o3.getClass();
                                                if (clazz != clazz2) {
                                                    return false;
                                                }
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        final Vulcan_eE vulcan_eE2 = this;
                                        try {
                                            n2 = (n3 = ((vulcan_l = (vulcan_eE2.Vulcan_l != 0)) ? 1 : 0));
                                            if (!vulcan_p) {
                                                break Label_0111;
                                            }
                                            final Vulcan_eE vulcan_eE4 = vulcan_eE;
                                            final int n4 = vulcan_eE4.Vulcan_l;
                                            if (n2 != n4) {
                                                return false;
                                            }
                                            break Label_0104;
                                        }
                                        catch (final RuntimeException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    try {
                                        final Vulcan_eE vulcan_eE4 = vulcan_eE;
                                        final int n4 = vulcan_eE4.Vulcan_l;
                                        if (n2 != n4) {
                                            return false;
                                        }
                                    }
                                    catch (final RuntimeException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                vulcan_l = ((n3 = ((this.Vulcan_R instanceof StringBuffer) ? 1 : 0)) != 0);
                                try {
                                    if (!vulcan_p) {
                                        break Label_0168;
                                    }
                                    if (n3 != 0) {
                                        break Label_0126;
                                    }
                                    break Label_0149;
                                }
                                catch (final RuntimeException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                if (n3 != 0) {
                                    return this.Vulcan_R.toString().equals(vulcan_eE.Vulcan_R.toString());
                                }
                            }
                            catch (final RuntimeException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            vulcan_R = this.Vulcan_R;
                            if (!vulcan_p) {
                                break Label_0192;
                            }
                            vulcan_l = (vulcan_R instanceof Number);
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                    try {
                        if (vulcan_l) {
                            return this.Vulcan_R.equals(vulcan_eE.Vulcan_R);
                        }
                    }
                    catch (final RuntimeException ex9) {
                        throw a(ex9);
                    }
                }
                final Object vulcan_R2 = this.Vulcan_R;
                try {
                    if (vulcan_R == vulcan_eE.Vulcan_R) {
                        return true;
                    }
                }
                catch (final RuntimeException ex10) {
                    throw a(ex10);
                }
            }
            return false;
        }
        return b;
    }
    
    public int hashCode() {
        return this.Vulcan_R.hashCode();
    }
    
    public String toString() {
        return Vulcan_eo.Vulcan_Nm(new Object[] { this.Vulcan_R.toString(), new Long(Vulcan_eE.a ^ 0x18873E4D4ABBL ^ 0x4DBA43408B88L), new Integer(this.Vulcan_l) });
    }
    
    static {
        a = Vulcan_a.a(6196848892976601701L, -4900889624510191248L, null).a(212729461728889L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
