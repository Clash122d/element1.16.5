// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Objects;
import ia.sh.io.protostuff.Schema;
import ia.sh.io.protostuff.Message;

public final class pL implements Message<pL>
{
    private String key;
    private pI Pp;
    private int Pb;
    public static final Schema<pL> Pq;
    
    private pL mt() {
        return this;
    }
    
    public static pL mu() {
        return Y(true);
    }
    
    public static pL Y(final boolean b) {
        return b ? new pL().mt() : new pL();
    }
    
    public String go() {
        if ((this.Pb & 0x1) == 0x0) {
            return null;
        }
        return this.key;
    }
    
    public pL cb(final String key) {
        this.key = key;
        this.Pb |= 0x1;
        return this;
    }
    
    public pL mv() {
        this.key = null;
        this.Pb &= 0xFFFFFFFE;
        return this;
    }
    
    public boolean mw() {
        return (this.Pb & 0x1) == 0x1;
    }
    
    public pI mx() {
        if ((this.Pb & 0x2) == 0x0) {
            return null;
        }
        return this.Pp;
    }
    
    public pL g(final pI pp) {
        this.Pp = pp;
        this.Pb |= 0x2;
        return this;
    }
    
    public pL my() {
        this.Pp = null;
        this.Pb &= 0xFFFFFFFD;
        return this;
    }
    
    public boolean mz() {
        return (this.Pb & 0x2) == 0x2;
    }
    
    @Override
    public Schema<pL> cachedSchema() {
        return pM.Pr;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final pL pl = (pL)o;
        return Objects.equals(this.key, pl.key) && Objects.equals(this.Pp, pl.Pp);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * 1 + ((this.key == null) ? 0 : this.key.hashCode())) + ((this.Pp == null) ? 0 : this.Pp.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (this.mw()) {
            elements.add("key=" + this.go());
        }
        if (this.mz()) {
            elements.add("value=" + this.mx());
        }
        return "BlockEntry{" + String.join(", ", elements);
    }
    
    static {
        Pq = pM.Pr;
    }
}
