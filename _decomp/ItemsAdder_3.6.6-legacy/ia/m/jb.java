// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

class jb
{
    public ja Gs;
    public iZ Gt;
    
    public jb(final ja gs, final iZ gt) {
        this.Gs = gs;
        this.Gt = gt;
    }
    
    public jb(final ja gs) {
        this.Gs = gs;
    }
    
    public String jN() {
        if (this.Gt != null) {
            return this.Gs.text.replace("%s", this.Gt.Gm);
        }
        return this.Gs.text.replace("%s", "");
    }
}
