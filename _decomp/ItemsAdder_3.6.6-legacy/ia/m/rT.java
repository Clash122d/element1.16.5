// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public class rT
{
    long Uw;
    long Ux;
    long Uy;
    
    public rT() {
        this.Uw = System.nanoTime();
        this.Ux = System.nanoTime();
    }
    
    public void init() {
        this.Uw = System.nanoTime();
        this.Ux = System.nanoTime();
    }
    
    public long pB() {
        final long d = this.d(this.Uw);
        this.Ux = System.nanoTime();
        return d;
    }
    
    public long pC() {
        final long d = this.d(this.Ux);
        this.Ux = System.nanoTime();
        return d;
    }
    
    long d(final long n) {
        return (System.nanoTime() - n) / 1000000L;
    }
    
    public static long pD() {
        return System.nanoTime();
    }
    
    public void fT() {
        this.Uy = this.pB();
    }
    
    public long pE() {
        return this.Uy;
    }
}
