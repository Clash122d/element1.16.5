// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

class Vulcan_sv
{
    private String Vulcan_F;
    private String Vulcan_Q;
    final Vulcan_sf Vulcan_D;
    
    private Vulcan_sv(final Vulcan_sf vulcan_D, final String vulcan_F, final String vulcan_Q) {
        this.Vulcan_D = vulcan_D;
        this.Vulcan_F = vulcan_F;
        this.Vulcan_Q = vulcan_Q;
    }
    
    private String Vulcan_r(final Object[] array) {
        return this.Vulcan_F;
    }
    
    private String Vulcan_S(final Object[] array) {
        return this.Vulcan_Q;
    }
    
    static String Vulcan_J(final Object[] array) {
        return ((Vulcan_sv)array[0]).Vulcan_r(new Object[0]);
    }
    
    static String Vulcan_A(final Object[] array) {
        return ((Vulcan_sv)array[0]).Vulcan_S(new Object[0]);
    }
    
    Vulcan_sv(final Vulcan_sf vulcan_sf, final String s, final String s2, final Vulcan_Qv vulcan_Qv) {
        this(vulcan_sf, s, s2);
    }
}
