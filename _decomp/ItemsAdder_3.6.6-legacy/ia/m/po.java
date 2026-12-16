// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Objects;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import ia.sh.io.protostuff.Schema;
import java.util.List;
import ia.sh.io.protostuff.Message;

public final class pO implements Message<pO>
{
    private List<String> Pv;
    private int Pb;
    public static final Schema<pO> Pw;
    
    private pO mE() {
        if (this.Pv == null) {
            this.Pv = Collections.synchronizedList(new ArrayList<String>());
        }
        return this;
    }
    
    public static pO mF() {
        return Z(true);
    }
    
    public static pO Z(final boolean b) {
        return b ? new pO().mE() : new pO();
    }
    
    public List<String> mG() {
        return this.Pv;
    }
    
    public pO o(final List<String> pv) {
        this.Pv = pv;
        return this;
    }
    
    public pO cc(final String s) {
        this.Pv.add(s);
        return this;
    }
    
    public pO p(final List<String> list) {
        this.Pv.addAll(list);
        return this;
    }
    
    public int mH() {
        return this.Pv.size();
    }
    
    public String Y(final int n) {
        return this.Pv.get(n);
    }
    
    @Override
    public Schema<pO> cachedSchema() {
        return pP.Px;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && Objects.equals(this.Pv, ((pO)o).Pv));
    }
    
    @Override
    public int hashCode() {
        return 31 * 1 + ((this.Pv == null) ? 0 : this.Pv.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (!this.Pv.isEmpty()) {
            elements.add("chunk=" + this.mG());
        }
        return "PFixedGlitchedChunks{" + String.join(", ", elements);
    }
    
    static {
        Pw = pP.Px;
    }
}
