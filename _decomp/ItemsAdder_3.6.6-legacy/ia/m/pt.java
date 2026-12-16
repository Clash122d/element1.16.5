// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Objects;
import ia.sh.io.protostuff.Schema;
import ia.sh.io.protostuff.Message;

public final class pT implements Message<pT>
{
    private int PF;
    private String PG;
    private int Pb;
    public static final Schema<pT> PH;
    
    private pT mU() {
        return this;
    }
    
    public static pT mV() {
        return ac(true);
    }
    
    public static pT ac(final boolean b) {
        return b ? new pT().mU() : new pT();
    }
    
    public int mW() {
        if ((this.Pb & 0x1) == 0x0) {
            return 0;
        }
        return this.PF;
    }
    
    public pT aa(final int pf) {
        this.PF = pf;
        this.Pb |= 0x1;
        return this;
    }
    
    public pT mX() {
        this.PF = 0;
        this.Pb &= 0xFFFFFFFE;
        return this;
    }
    
    public boolean mw() {
        return (this.Pb & 0x1) == 0x1;
    }
    
    public String mY() {
        if ((this.Pb & 0x2) == 0x0) {
            return null;
        }
        return this.PG;
    }
    
    public pT cf(final String pg) {
        this.PG = pg;
        this.Pb |= 0x2;
        return this;
    }
    
    public pT mZ() {
        this.PG = null;
        this.Pb &= 0xFFFFFFFD;
        return this;
    }
    
    public boolean mz() {
        return (this.Pb & 0x2) == 0x2;
    }
    
    @Override
    public Schema<pT> cachedSchema() {
        return pU.PJ;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final pT pt = (pT)o;
        return Objects.equals(this.PF, pt.PF) && Objects.equals(this.PG, pt.PG);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * 1 + Integer.hashCode(this.PF)) + ((this.PG == null) ? 0 : this.PG.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (this.mw()) {
            elements.add("key=" + this.mW());
        }
        if (this.mz()) {
            elements.add("value=" + this.mY());
        }
        return "DataEntry{" + String.join(", ", elements);
    }
    
    static {
        PH = pU.PJ;
    }
}
