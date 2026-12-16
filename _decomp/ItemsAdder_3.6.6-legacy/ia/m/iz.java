// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Arrays;
import java.util.List;

class iZ
{
    public final String Gm;
    public final List<String> Gn;
    public final int Go;
    public final int Gp;
    public final int Gq;
    public final int Gr;
    
    public iZ(final String gm, final String... a) {
        this.Gm = gm;
        this.Gn = Arrays.asList(a);
        final String[] split = gm.split("\\.");
        this.Gq = Integer.parseInt(split[0]);
        this.Gr = Integer.parseInt(split[1]);
        if (a.length > 0) {
            this.Go = Integer.parseInt(a[a.length - 1]);
            this.Gp = Integer.parseInt(a[0]);
        }
        else {
            this.Go = 0;
            this.Gp = 0;
        }
    }
}
