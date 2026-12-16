// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public class eW implements eV
{
    private final int vs;
    private final String vt;
    private final String vu;
    private final String vv;
    
    public eW(final int vs, final String vt, final String vu, final String vv) {
        this.vs = vs;
        this.vt = vt;
        this.vu = vu;
        this.vv = vv;
    }
    
    @Override
    public boolean bR() {
        return true;
    }
    
    @Override
    public int bS() {
        return this.vs;
    }
    
    @Override
    public boolean bU() {
        return false;
    }
    
    @Override
    public String b(final boolean b, final boolean b2) {
        return this.vt;
    }
    
    @Override
    public String getModelPath() {
        return this.vt;
    }
    
    @Override
    public String getNamespace() {
        return this.vu;
    }
    
    @Override
    public String getId() {
        return this.vv;
    }
    
    @Override
    public String getNamespacedID() {
        return this.vu + ":" + this.vv;
    }
}
