// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

final class Vulcan_eN
{
    private final Object Vulcan_s;
    private final int Vulcan_r;
    private static final long a;
    
    public Vulcan_eN(final Object vulcan_s) {
        this.Vulcan_r = System.identityHashCode(vulcan_s);
        this.Vulcan_s = vulcan_s;
    }
    
    public int hashCode() {
        return this.Vulcan_r;
    }
    
    public boolean equals(final Object o) {
        final long n = Vulcan_eN.a ^ 0x472F46F30946L;
        final int vulcan_p = Vulcan_s1.Vulcan_p();
        Object o2 = null;
        Label_0039: {
            Label_0038: {
                try {
                    o2 = o;
                    if (vulcan_p == 0) {
                        break Label_0039;
                    }
                    final boolean b = o instanceof Vulcan_eN;
                    if (!b) {
                        return false;
                    }
                    break Label_0038;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = o instanceof Vulcan_eN;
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
        final Vulcan_eN vulcan_eN = (Vulcan_eN)o2;
        Label_0078: {
            Label_0074: {
                try {
                    final Object vulcan_s = this;
                    if (vulcan_p == 0) {
                        break Label_0078;
                    }
                    final int n2 = this.Vulcan_r;
                    final Vulcan_eN vulcan_eN2 = vulcan_eN;
                    final int n3 = vulcan_eN2.Vulcan_r;
                    if (n2 != n3) {
                        return false;
                    }
                    break Label_0074;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                try {
                    final int n2 = this.Vulcan_r;
                    final Vulcan_eN vulcan_eN2 = vulcan_eN;
                    final int n3 = vulcan_eN2.Vulcan_r;
                    if (n2 != n3) {
                        return false;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            final Object vulcan_s = this.Vulcan_s;
            try {
                if (vulcan_s == vulcan_eN.Vulcan_s) {
                    return true;
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-5640294037028880361L, 8738136599829392197L, null).a(124448406967079L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
