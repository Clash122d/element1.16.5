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

public final class pQ implements Message<pQ>
{
    private List<String> Pz;
    private int Pb;
    public static final Schema<pQ> PA;
    
    private pQ mK() {
        if (this.Pz == null) {
            this.Pz = Collections.synchronizedList(new ArrayList<String>());
        }
        return this;
    }
    
    public static pQ mL() {
        return aa(true);
    }
    
    public static pQ aa(final boolean b) {
        return b ? new pQ().mK() : new pQ();
    }
    
    public List<String> mM() {
        return this.Pz;
    }
    
    public pQ q(final List<String> pz) {
        this.Pz = pz;
        return this;
    }
    
    public pQ cd(final String s) {
        this.Pz.add(s);
        return this;
    }
    
    public pQ r(final List<String> list) {
        this.Pz.addAll(list);
        return this;
    }
    
    public int mN() {
        return this.Pz.size();
    }
    
    public String Z(final int n) {
        return this.Pz.get(n);
    }
    
    @Override
    public Schema<pQ> cachedSchema() {
        return pR.PB;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && Objects.equals(this.Pz, ((pQ)o).Pz));
    }
    
    @Override
    public int hashCode() {
        return 31 * 1 + ((this.Pz == null) ? 0 : this.Pz.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (!this.Pz.isEmpty()) {
            elements.add("item=" + this.mM());
        }
        return "PInventory{" + String.join(", ", elements);
    }
    
    static {
        PA = pR.PB;
    }
}
