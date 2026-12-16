// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.Map;
import java.util.List;
import java.util.HashMap;

public class aY extends aZ
{
    public final HashMap<Integer, aS> li;
    aS lj;
    float lk;
    final int ll = 0;
    
    public aY(final String s, final String s2, final String s3, final HashMap<Integer, aS> li, final int n, final boolean b, final boolean b2, final boolean b3, final boolean b4, final int n2, final int i, final int n3, final List<String> list) {
        super(s, s2, s3, li.get(i), n, 1, b, b2, b3, b4, (float)n2, (float)i, (float)n3, list);
        this.li = li;
    }
    
    @Override
    public String dr() {
        if (this.lh != null && this.lq == this.lp) {
            return this.lh;
        }
        final aS a = this.a(this.lp);
        if (a == null) {
            return "";
        }
        return this.lh = aW.c(aW.c(aW.c(a.dg(), 0), this.kW), this.kT);
    }
    
    @Override
    public String ds() {
        final aS a = this.a(this.lp);
        if (a == null) {
            return "";
        }
        return aW.c(aW.c(aW.c(aW.e("", a.getWidth()), 0), this.kW), this.kT);
    }
    
    public aS a(final float lk) {
        if (this.lj != null && this.lk == lk) {
            return this.lj;
        }
        float n = 0.0f;
        aS lj = null;
        for (final Map.Entry<Integer, V> entry : this.li.entrySet()) {
            final float abs = Math.abs(entry.getKey() - lk);
            if (lj == null || abs < n) {
                lj = (aS)entry.getValue();
                n = abs;
            }
        }
        this.lj = lj;
        this.lk = lk;
        return lj;
    }
}
