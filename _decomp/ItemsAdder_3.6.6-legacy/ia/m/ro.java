// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.Vector;

public class rO
{
    public double Uo;
    public double Up;
    public double z;
    
    public rO(final double uo, final double up, final double z) {
        this.Uo = uo;
        this.Up = up;
        this.z = z;
    }
    
    public rO() {
    }
    
    public Vector pv() {
        return new Vector(this.Uo, this.Up, this.z);
    }
    
    public void g(final double uo, final double up, final double z) {
        this.Uo = uo;
        this.Up = up;
        this.z = z;
    }
    
    @Override
    public String toString() {
        return "VecF{x=" + this.Uo + ", y=" + this.Up + ", z=" + this.z;
    }
    
    public rO pw() {
        return new rO(this.Uo, this.Up, this.z);
    }
}
