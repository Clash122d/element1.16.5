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

public final class pK implements Message<pK>
{
    private Map<String, pI> Pk;
    private pS Pl;
    private pS Pm;
    private pS Pn;
    private int Pb;
    public static final Schema<pK> Po;
    
    private pK mg() {
        if (this.Pk == null) {
            this.Pk = new ConcurrentHashMap<String, pI>();
        }
        return this;
    }
    
    public static pK mh() {
        return X(true);
    }
    
    public static pK X(final boolean b) {
        return b ? new pK().mg() : new pK();
    }
    
    public Map<String, pI> mi() {
        return this.Pk;
    }
    
    public pK b(final Map<String, pI> pk) {
        this.Pk = pk;
        return this;
    }
    
    public pK a(final String s, final pI pi) {
        this.Pk.put(s, pi);
        return this;
    }
    
    public int mj() {
        return this.Pk.size();
    }
    
    public boolean bY(final String s) {
        return this.Pk.containsKey(s);
    }
    
    public boolean f(final pI pi) {
        return this.Pk.containsValue(pi);
    }
    
    public pI bZ(final String s) {
        return this.Pk.get(s);
    }
    
    public pI ca(final String s) {
        return this.Pk.remove(s);
    }
    
    public boolean b(final String key, final pI value) {
        return this.Pk.remove(key, value);
    }
    
    public pS mk() {
        if ((this.Pb & 0x2) == 0x0) {
            return null;
        }
        return this.Pl;
    }
    
    public pK a(final pS pl) {
        this.Pl = pl;
        this.Pb |= 0x2;
        return this;
    }
    
    public pK ml() {
        this.Pl = null;
        this.Pb &= 0xFFFFFFFD;
        return this;
    }
    
    public boolean mm() {
        return (this.Pb & 0x2) == 0x2;
    }
    
    public pS mn() {
        if ((this.Pb & 0x4) == 0x0) {
            return null;
        }
        return this.Pm;
    }
    
    public pK b(final pS pm) {
        this.Pm = pm;
        this.Pb |= 0x4;
        return this;
    }
    
    public pK mo() {
        this.Pm = null;
        this.Pb &= 0xFFFFFFFB;
        return this;
    }
    
    public boolean mp() {
        return (this.Pb & 0x4) == 0x4;
    }
    
    public pS mq() {
        if ((this.Pb & 0x8) == 0x0) {
            return null;
        }
        return this.Pn;
    }
    
    public pK c(final pS pn) {
        this.Pn = pn;
        this.Pb |= 0x8;
        return this;
    }
    
    public pK mr() {
        this.Pn = null;
        this.Pb &= 0xFFFFFFF7;
        return this;
    }
    
    public boolean ms() {
        return (this.Pb & 0x8) == 0x8;
    }
    
    @Override
    public Schema<pK> cachedSchema() {
        return pN.Pt;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final pK pk = (pK)o;
        return Objects.equals(this.Pk, pk.Pk) && Objects.equals(this.Pl, pk.Pl) && Objects.equals(this.Pm, pk.Pm) && Objects.equals(this.Pn, pk.Pn);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * 1 + ((this.Pk == null) ? 0 : this.Pk.hashCode())) + ((this.Pl == null) ? 0 : this.Pl.hashCode())) + ((this.Pm == null) ? 0 : this.Pm.hashCode())) + ((this.Pn == null) ? 0 : this.Pn.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (!this.Pk.isEmpty()) {
            elements.add("block=" + this.mi());
        }
        if (this.mm()) {
            elements.add("blocksPalette=" + this.mk());
        }
        if (this.mp()) {
            elements.add("biomesPalette=" + this.mn());
        }
        if (this.ms()) {
            elements.add("cropsSeedsPalette=" + this.mq());
        }
        return "PChunk{" + String.join(", ", elements);
    }
    
    static {
        Po = pN.Pt;
    }
}
