// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ia.sh.io.protostuff.Schema;
import java.util.Map;
import ia.sh.io.protostuff.Message;

public final class pS implements Message<pS>
{
    private Map<Integer, String> PD;
    private int Pb;
    public static final Schema<pS> PE;
    
    private pS mQ() {
        if (this.PD == null) {
            this.PD = new ConcurrentHashMap<Integer, String>();
        }
        return this;
    }
    
    public static pS mR() {
        return ab(true);
    }
    
    public static pS ab(final boolean b) {
        return b ? new pS().mQ() : new pS();
    }
    
    public Map<Integer, String> mS() {
        return this.PD;
    }
    
    public pS c(final Map<Integer, String> pd) {
        this.PD = pd;
        return this;
    }
    
    public pS c(final Integer n, final String s) {
        this.PD.put(n, s);
        return this;
    }
    
    public int mT() {
        return this.PD.size();
    }
    
    public boolean A(final Integer n) {
        return this.PD.containsKey(n);
    }
    
    public boolean ce(final String s) {
        return this.PD.containsValue(s);
    }
    
    public String B(final Integer n) {
        return this.PD.get(n);
    }
    
    public String C(final Integer n) {
        return this.PD.remove(n);
    }
    
    public boolean d(final Integer key, final String value) {
        return this.PD.remove(key, value);
    }
    
    @Override
    public Schema<pS> cachedSchema() {
        return pV.PL;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && Objects.equals(this.PD, ((pS)o).PD));
    }
    
    @Override
    public int hashCode() {
        return 31 * 1 + ((this.PD == null) ? 0 : this.PD.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (!this.PD.isEmpty()) {
            elements.add("data=" + this.mS());
        }
        return "PPalette{" + String.join(", ", elements);
    }
    
    static {
        PE = pV.PL;
    }
}
