// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public class bS implements Cloneable
{
    public eL nY;
    
    public bS(final eL ny) {
        this.nY = ny;
    }
    
    public bS b(final eL ny) {
        bS bs = null;
        try {
            bs = (bS)super.clone();
            bs.nY = ny;
        }
        catch (final CloneNotSupportedException ex) {
            ex.printStackTrace();
        }
        return bs;
    }
}
