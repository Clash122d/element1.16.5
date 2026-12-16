// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class aV extends aZ
{
    public List<aS> kK;
    final int kL = 0;
    
    public aV(final String s, final String s2, final String s3, final int n, final boolean b, final boolean b2, final boolean b3, final boolean b4, final int n2, final int n3, final int n4, final List<String> list) {
        super(s, s2, s3, null, n, 1, b, b2, b3, b4, (float)n2, (float)n3, (float)n4, list);
        this.kK = Collections.synchronizedList(new ArrayList<aS>());
    }
    
    public aV do() {
        final aV av = (aV)super.dt();
        av.kK = Collections.synchronizedList(new ArrayList<aS>());
        return av;
    }
    
    @Override
    public float a(final float lp, final Player player) {
        return this.lp = lp;
    }
    
    @Override
    public float dp() {
        return this.lp;
    }
    
    @Override
    public int dq() {
        int n = 0;
        for (int i = 0; i < this.kK.size(); ++i) {
            n += this.kK.get(i).getWidth();
        }
        return n;
    }
    
    @Override
    public String dr() {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.kK.size(); ++i) {
            sb.append(this.kK.get(i).dg());
        }
        return new StringBuilder(aW.c(new StringBuilder(aW.c(new StringBuilder(aW.c(sb.toString(), 0)).toString(), this.kW)).toString(), this.kT)).toString();
    }
    
    @Override
    public String ds() {
        int i = 0;
        for (int j = 0; j < this.kK.size(); ++j) {
            i += this.kK.get(j).getWidth();
        }
        return aW.c(aW.c(aW.c(aW.kM.get(i), 0), this.kW), this.kT);
    }
}
