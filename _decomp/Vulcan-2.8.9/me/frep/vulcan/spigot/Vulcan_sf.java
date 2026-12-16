// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

public class Vulcan_sf
{
    private String Vulcan_P;
    private String Vulcan_M;
    private String Vulcan_Y;
    private Color Vulcan_f;
    private Vulcan_sv Vulcan_n;
    private Vulcan_Qa Vulcan_R;
    private Vulcan_K Vulcan_s;
    private Vulcan_sr Vulcan_p;
    private List Vulcan_a;
    
    public Vulcan_sf() {
        this.Vulcan_a = new ArrayList();
    }
    
    public String Vulcan_h(final Object[] array) {
        return this.Vulcan_P;
    }
    
    public String Vulcan_m(final Object[] array) {
        return this.Vulcan_M;
    }
    
    public String Vulcan_w(final Object[] array) {
        return this.Vulcan_Y;
    }
    
    public Color Vulcan_G(final Object[] array) {
        return this.Vulcan_f;
    }
    
    public Vulcan_sv Vulcan_V(final Object[] array) {
        return this.Vulcan_n;
    }
    
    public Vulcan_Qa Vulcan_M(final Object[] array) {
        return this.Vulcan_R;
    }
    
    public Vulcan_K Vulcan_g(final Object[] array) {
        return this.Vulcan_s;
    }
    
    public Vulcan_sr Vulcan_Y(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public List Vulcan_v(final Object[] array) {
        return this.Vulcan_a;
    }
    
    public Vulcan_sf Vulcan_g(final Object[] array) {
        this.Vulcan_P = (String)array[0];
        return this;
    }
    
    public Vulcan_sf Vulcan_O(final Object[] array) {
        this.Vulcan_M = (String)array[0];
        return this;
    }
    
    public Vulcan_sf Vulcan_Z(final Object[] array) {
        this.Vulcan_Y = (String)array[0];
        return this;
    }
    
    public Vulcan_sf Vulcan_l(final Object[] array) {
        this.Vulcan_f = (Color)array[0];
        return this;
    }
    
    public Vulcan_sf Vulcan_w(final Object[] array) {
        this.Vulcan_n = new Vulcan_sv(this, (String)array[0], (String)array[1], null);
        return this;
    }
    
    public Vulcan_sf Vulcan_Y(final Object[] array) {
        this.Vulcan_R = new Vulcan_Qa(this, (String)array[0], null);
        return this;
    }
    
    public Vulcan_sf Vulcan_D(final Object[] array) {
        this.Vulcan_s = new Vulcan_K(this, (String)array[0], null);
        return this;
    }
    
    public Vulcan_sf Vulcan_k(final Object[] array) {
        this.Vulcan_p = new Vulcan_sr(this, (String)array[0], (String)array[1], (String)array[2], null);
        return this;
    }
    
    public Vulcan_sf Vulcan_q(final Object[] array) {
        this.Vulcan_a.add(new Vulcan_ss(this, (String)array[0], (String)array[1], (boolean)array[2], null));
        return this;
    }
}
