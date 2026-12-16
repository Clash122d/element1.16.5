// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.OutputStream;
import java.io.FilterOutputStream;

class ss extends FilterOutputStream
{
    private final st Vf;
    private long Vg;
    
    ss(final OutputStream out, final st vf) {
        super(out);
        this.Vf = vf;
        this.Vg = 0L;
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) {
        this.out.write(b, off, len);
        this.Vg += len;
        this.Vf.step(this.Vg);
    }
    
    @Override
    public void write(final int n) {
        this.out.write(n);
        ++this.Vg;
        this.Vf.step(this.Vg);
    }
}
