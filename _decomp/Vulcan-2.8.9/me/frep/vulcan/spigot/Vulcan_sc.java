// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vulcan_sc
{
    private final Vulcan_ey Vulcan_e;
    private final byte[] Vulcan_a;
    private final byte[] Vulcan_N;
    private final byte[] Vulcan_U;
    private static int[] Vulcan_v;
    private static final long a;
    
    public Vulcan_sc(final Vulcan_ey vulcan_e, final byte[] vulcan_a, final byte[] vulcan_N, final byte[] vulcan_U) {
        final long n = Vulcan_sc.a ^ 0xE554BD3ADE0L;
        this.Vulcan_e = vulcan_e;
        this.Vulcan_a = vulcan_a;
        final int[] vulcan_L = Vulcan_L();
        this.Vulcan_N = vulcan_N;
        final int[] array = vulcan_L;
        this.Vulcan_U = vulcan_U;
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public byte[] Vulcan_j(final Object[] array) {
        return this.Vulcan_N;
    }
    
    public byte[] Vulcan_D(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public Vulcan_ey Vulcan_X(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public byte[] Vulcan_F(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public static void Vulcan_F(final int[] vulcan_v) {
        Vulcan_sc.Vulcan_v = vulcan_v;
    }
    
    public static int[] Vulcan_L() {
        return Vulcan_sc.Vulcan_v;
    }
    
    static {
        a = Vulcan_a.a(-8964902530807193615L, -1325832838525332341L, MethodHandles.lookup().lookupClass()).a(119684658033295L);
        if (Vulcan_L() != null) {
            Vulcan_F(new int[2]);
        }
    }
}
