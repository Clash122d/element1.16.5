// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Keyed;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public abstract class fN
{
    public rd ur;
    public String xG;
    protected NamespacedKey xH;
    String kA;
    protected ItemStack xI;
    protected eL xJ;
    public int xK;
    public Object xL;
    private Recipe xM;
    
    public fN(final rd ur, final String xg, final String ka, final ItemStack xi) {
        this.ur = ur;
        this.xG = xg;
        this.kA = ka;
        this.xI = xi;
        if (xi instanceof eL) {
            this.xJ = (eL)xi;
        }
    }
    
    public fN(final ItemStack xi) {
        this.kA = "";
        this.xI = xi;
    }
    
    public String dj() {
        return this.kA;
    }
    
    public ItemStack ik() {
        return this.xI;
    }
    
    public void V(final ItemStack xi) {
        this.xI = xi;
        if (xi instanceof eL) {
            this.xJ = (eL)xi;
        }
    }
    
    public eL il() {
        return this.xJ;
    }
    
    public boolean hK() {
        return this.xJ != null;
    }
    
    public NamespacedKey im() {
        return this.xH;
    }
    
    public void a(final NamespacedKey xh) {
        this.xH = xh;
    }
    
    public <T extends Recipe & Keyed> void a(final T xm) {
        nK.a(xm, this.xH);
        this.xL = nK.ll().b(this.xH);
        this.xM = xm;
    }
    
    public <T extends Recipe & Keyed> T in() {
        return (T)this.xM;
    }
    
    public abstract boolean io();
    
    public boolean ip() {
        return this instanceof gc || this instanceof fW;
    }
}
