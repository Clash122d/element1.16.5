// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

class Vulcan_sr
{
    private String Vulcan_c;
    private String Vulcan_h;
    private String Vulcan_S;
    final Vulcan_sf Vulcan_r;
    
    private Vulcan_sr(final Vulcan_sf vulcan_r, final String vulcan_c, final String vulcan_h, final String vulcan_S) {
        this.Vulcan_r = vulcan_r;
        this.Vulcan_c = vulcan_c;
        this.Vulcan_h = vulcan_h;
        this.Vulcan_S = vulcan_S;
    }
    
    private String Vulcan_s(final Object[] array) {
        return this.Vulcan_c;
    }
    
    private String Vulcan_X(final Object[] array) {
        return this.Vulcan_h;
    }
    
    private String Vulcan_W(final Object[] array) {
        return this.Vulcan_S;
    }
    
    static String Vulcan_r(final Object[] array) {
        return ((Vulcan_sr)array[0]).Vulcan_s(new Object[0]);
    }
    
    static String Vulcan_b(final Object[] array) {
        return ((Vulcan_sr)array[0]).Vulcan_X(new Object[0]);
    }
    
    static String Vulcan_F(final Object[] array) {
        return ((Vulcan_sr)array[0]).Vulcan_W(new Object[0]);
    }
    
    Vulcan_sr(final Vulcan_sf vulcan_sf, final String s, final String s2, final String s3, final Vulcan_Qv vulcan_Qv) {
        this(vulcan_sf, s, s2, s3);
    }
}
