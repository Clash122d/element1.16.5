// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.List;

public class fE extends fB
{
    final List<fF> xt;
    
    public fE() {
        this.xt = new ArrayList<fF>();
    }
    
    public void a(final fF ff) {
        this.xt.add(ff);
    }
    
    public List<fF> ic() {
        return this.xt;
    }
    
    public boolean id() {
        return this.xt.size() > 0;
    }
}
