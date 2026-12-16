// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;

public class fM<T extends fN>
{
    private final T xD;
    private final String xE;
    private final String xF;
    
    public fM(final T xd, final String xe, final String xf) {
        this.xD = xd;
        this.xE = xe;
        this.xF = xf;
    }
    
    public static void ij() {
        nK.ll().ld();
    }
    
    public void a(final fP<T> fp) {
        fp.a(this.xD, this.xE, this.xF);
    }
    
    public static <K extends fN> void a(final fP<K> fp, final Iterable<fM<K>> iterable) {
        final Iterator<fM<K>> iterator = iterable.iterator();
        while (iterator.hasNext()) {
            iterator.next().a(fp);
        }
    }
}
