// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.Vector;

public class rP
{
    public float Uq;
    public float Ur;
    public float Us;
    
    public rP(final float uq, final float ur, final float us) {
        this.Uq = uq;
        this.Ur = ur;
        this.Us = us;
    }
    
    public Vector pv() {
        return new Vector(this.Uq, this.Ur, this.Us);
    }
    
    @Override
    public String toString() {
        return "VecF{x=" + this.Uq + ", y=" + this.Ur + ", z=" + this.Us;
    }
    
    public rP pg() {
        return new rP(this.Uq, this.Ur, this.Us);
    }
    
    @Override
    public int hashCode() {
        return 79 * (79 * (79 * 7 + (int)(Double.doubleToLongBits(this.Uq) ^ Double.doubleToLongBits(this.Uq) >>> 32)) + (int)(Double.doubleToLongBits(this.Ur) ^ Double.doubleToLongBits(this.Ur) >>> 32)) + (int)(Double.doubleToLongBits(this.Us) ^ Double.doubleToLongBits(this.Us) >>> 32);
    }
}
