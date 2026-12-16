// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;

public abstract class aZ extends aX
{
    public final String lm;
    String ln;
    float lp;
    float lq;
    final float lr;
    final float ls;
    final List<bn> lt;
    final List<bo> lu;
    final List<bd> lv;
    
    public aZ(final String s, final String s2, final String lm, final aS as, final int n, final int n2, final boolean b, final boolean b2, final boolean b3, final boolean b4, final float lp, final float lr, final float ls, final List<String> list) {
        super(s, s2, as, n, n2, b, b2, b3, b4, list);
        this.lt = new ArrayList<bn>();
        this.lu = new ArrayList<bo>();
        this.lv = new ArrayList<bd>();
        this.lm = lm;
        this.lp = lp;
        this.lr = lr;
        this.ls = ls;
    }
    
    public String dD() {
        return this.lm;
    }
    
    public float dp() {
        return this.lp;
    }
    
    public float dE() {
        return this.lr;
    }
    
    public float dF() {
        return this.ls;
    }
    
    public void a(final bn bn) {
        this.lt.add(bn);
    }
    
    public List<bn> dG() {
        return this.lt;
    }
    
    public void b(final Player player, final int n) {
        final Iterator<bn> iterator = this.lt.iterator();
        while (iterator.hasNext()) {
            iterator.next().a(this, player, n);
        }
    }
    
    public void a(final bo bo) {
        this.lu.add(bo);
    }
    
    public List<bo> dH() {
        return this.lu;
    }
    
    public void c(final Player player, final int n) {
        final Iterator<bo> iterator = this.lu.iterator();
        while (iterator.hasNext()) {
            iterator.next().a(this, player, n);
        }
    }
    
    public void a(final bd bd) {
        this.lv.add(bd);
    }
    
    public List<bd> dI() {
        return this.lv;
    }
    
    public float a(float lp, final Player player) {
        if (lp > this.dF()) {
            lp = this.dF();
        }
        if (lp < this.dE()) {
            lp = this.dE();
        }
        this.lp = lp;
        G.k().aV.a(player, this.lm, lp);
        return lp;
    }
    
    @Deprecated
    public void J(final Player player) {
        this.a(G.k().aV.b(player, this.lm, this.dE()), player);
    }
}
