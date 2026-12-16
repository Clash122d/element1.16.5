// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

class Vulcan_ss
{
    private String Vulcan_j;
    private String Vulcan_i;
    private boolean Vulcan_d;
    final Vulcan_sf Vulcan_z;
    
    private Vulcan_ss(final Vulcan_sf vulcan_z, final String vulcan_j, final String vulcan_i, final boolean vulcan_d) {
        this.Vulcan_z = vulcan_z;
        this.Vulcan_j = vulcan_j;
        this.Vulcan_i = vulcan_i;
        this.Vulcan_d = vulcan_d;
    }
    
    private String Vulcan_G(final Object[] array) {
        return this.Vulcan_j;
    }
    
    private String Vulcan_Y(final Object[] array) {
        return this.Vulcan_i;
    }
    
    private boolean Vulcan_P(final Object[] array) {
        return this.Vulcan_d;
    }
    
    static String Vulcan_S(final Object[] array) {
        return ((Vulcan_ss)array[0]).Vulcan_G(new Object[0]);
    }
    
    static String Vulcan_d(final Object[] array) {
        return ((Vulcan_ss)array[0]).Vulcan_Y(new Object[0]);
    }
    
    static boolean Vulcan_I(final Object[] array) {
        return ((Vulcan_ss)array[0]).Vulcan_P(new Object[0]);
    }
    
    Vulcan_ss(final Vulcan_sf vulcan_sf, final String s, final String s2, final boolean b, final Vulcan_Qv vulcan_Qv) {
        this(vulcan_sf, s, s2, b);
    }
}
