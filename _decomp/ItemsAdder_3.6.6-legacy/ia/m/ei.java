// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public abstract class ei implements ej
{
    public long te;
    public String kA;
    bu tf;
    private String key;
    
    public ei() {
        this.te = -1L;
    }
    
    public void aR(final String key) {
        this.key = key;
    }
    
    public String go() {
        return this.key;
    }
    
    public long gp() {
        return this.te;
    }
    
    public ei o(final int n) {
        this.te = n;
        return this;
    }
    
    public boolean gq() {
        return this.te > 0L;
    }
    
    public ei aS(final String ka) {
        this.kA = ka;
        return this;
    }
    
    public boolean gr() {
        return this.kA != null;
    }
    
    public bu gs() {
        return this.tf;
    }
    
    public ei a(final bu tf) {
        this.tf = tf;
        return this;
    }
}
