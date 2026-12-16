// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vulcan_et extends ClassLoader
{
    private Vulcan_sc Vulcan_X;
    private static int Vulcan_u;
    private static final long a;
    
    public Vulcan_et(final ClassLoader parent, final Vulcan_sc vulcan_X) {
        final long n = Vulcan_et.a ^ 0x147D12087339L;
        final int vulcan_U = Vulcan_U();
        super(parent);
        this.Vulcan_X = vulcan_X;
        if (vulcan_U == 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public Class findClass(final String s) {
        final long n = Vulcan_et.a ^ 0x7748E0401DE2L;
        int vulcan_U = Vulcan_U();
        Class<?> class1 = null;
        Label_0120: {
            Label_0119: {
                try {
                    final Vulcan_et vulcan_et = this;
                    if (vulcan_U == 0) {
                        break Label_0120;
                    }
                    if (this.Vulcan_X == null) {
                        break Label_0119;
                    }
                }
                catch (final ClassNotFoundException ex) {
                    throw a(ex);
                }
                final byte[] vulcan_A = this.Vulcan_X.Vulcan_X(new Object[0]).Vulcan_A(new Object[] { this.Vulcan_X.Vulcan_F(new Object[0]), this.Vulcan_X.Vulcan_j(new Object[0]), this.Vulcan_X.Vulcan_D(new Object[0]) });
                this.Vulcan_X = null;
                return this.defineClass(s, vulcan_A, 0, vulcan_A.length);
            }
            final Vulcan_et vulcan_et = this;
            try {
                class1 = vulcan_et.findClass(s);
                if (AbstractCheck.Vulcan_K() != 0) {
                    Vulcan_w(++vulcan_U);
                }
            }
            catch (final ClassNotFoundException ex2) {
                throw a(ex2);
            }
        }
        return class1;
    }
    
    public static void Vulcan_w(final int vulcan_u) {
        Vulcan_et.Vulcan_u = vulcan_u;
    }
    
    public static int Vulcan_U() {
        return Vulcan_et.Vulcan_u;
    }
    
    public static int Vulcan_Z() {
        final int vulcan_U = Vulcan_U();
        try {
            if (vulcan_U == 0) {
                return 64;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(280689121310641089L, -5022410046564848846L, MethodHandles.lookup().lookupClass()).a(197922745775658L);
        if (Vulcan_U() == 0) {
            Vulcan_w(15);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
