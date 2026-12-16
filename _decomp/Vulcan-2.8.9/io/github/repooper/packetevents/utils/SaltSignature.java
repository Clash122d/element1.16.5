// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class SaltSignature
{
    private final long salt;
    private final byte[] signature;
    private static String Vulcan_B;
    private static final long a;
    
    public SaltSignature(final long salt, final byte[] signature) {
        final long n = SaltSignature.a ^ 0x15C2AD8DD139L;
        final String vulcan_L = Vulcan_L();
        final String s = vulcan_L;
        this.salt = salt;
        this.signature = signature;
        if (s != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public long Vulcan_J(final Object[] array) {
        return this.salt;
    }
    
    public byte[] Vulcan_e(final Object[] array) {
        return this.signature;
    }
    
    public static void Vulcan_D(final String vulcan_B) {
        SaltSignature.Vulcan_B = vulcan_B;
    }
    
    public static String Vulcan_L() {
        return SaltSignature.Vulcan_B;
    }
    
    static {
        a = Vulcan_a.a(7907856004249785666L, -7038140777036372836L, MethodHandles.lookup().lookupClass()).a(279187664981838L);
        if (Vulcan_L() != null) {
            Vulcan_D("Klvbm");
        }
    }
}
