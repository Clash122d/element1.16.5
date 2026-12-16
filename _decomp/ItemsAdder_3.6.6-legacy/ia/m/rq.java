// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.Vector;

public class rQ
{
    public int rj;
    public int SP;
    public int rk;
    
    public rQ(final int rj, final int sp, final int rk) {
        this.rj = rj;
        this.SP = sp;
        this.rk = rk;
    }
    
    public Vector pv() {
        return new Vector(this.rj, this.SP, this.rk);
    }
    
    @Override
    public String toString() {
        return "VecF{x=" + this.rj + ", y=" + this.SP + ", z=" + this.rk;
    }
    
    public rQ px() {
        return new rQ(this.rj, this.SP, this.rk);
    }
}
