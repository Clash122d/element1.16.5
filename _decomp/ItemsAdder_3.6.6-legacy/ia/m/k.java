// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public class K
{
    public String cb;
    public String cc;
    
    public K(final String cb, final String cc) {
        this.cb = cb;
        this.cc = cc;
    }
    
    public String getNamespacedID() {
        return this.cb + ":" + this.cc;
    }
    
    public String getNamespace() {
        return this.cb;
    }
    
    public void G(final String cb) {
        this.cb = cb;
    }
    
    public String getId() {
        return this.cc;
    }
    
    public void H(final String cc) {
        this.cc = cc;
    }
}
