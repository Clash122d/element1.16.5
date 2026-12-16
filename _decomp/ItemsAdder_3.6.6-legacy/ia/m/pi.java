// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Objects;
import ia.sh.io.protostuff.Schema;
import ia.sh.io.protostuff.Message;

public final class pI implements Message<pI>
{
    private int Pf;
    private pG Pg;
    private int Pb;
    public static final Schema<pI> Ph;
    
    private pI lW() {
        return this;
    }
    
    public static pI lX() {
        return W(true);
    }
    
    public static pI W(final boolean b) {
        return b ? new pI().lW() : new pI();
    }
    
    public int lY() {
        if ((this.Pb & 0x1) == 0x0) {
            return 0;
        }
        return this.Pf;
    }
    
    public pI X(final int pf) {
        this.Pf = pf;
        this.Pb |= 0x1;
        return this;
    }
    
    public pI lZ() {
        this.Pf = 0;
        this.Pb &= 0xFFFFFFFE;
        return this;
    }
    
    public boolean ma() {
        return (this.Pb & 0x1) == 0x1;
    }
    
    public pG mb() {
        if ((this.Pb & 0x2) == 0x0) {
            return null;
        }
        return this.Pg;
    }
    
    public pI l(final pG pg) {
        this.Pg = pg;
        this.Pb |= 0x2;
        return this;
    }
    
    public pI mc() {
        this.Pg = null;
        this.Pb &= 0xFFFFFFFD;
        return this;
    }
    
    public boolean md() {
        return (this.Pb & 0x2) == 0x2;
    }
    
    @Override
    public Schema<pI> cachedSchema() {
        return pJ.Pi;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final pI pi = (pI)o;
        return Objects.equals(this.Pf, pi.Pf) && Objects.equals(this.Pg, pi.Pg);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * 1 + Integer.hashCode(this.Pf)) + ((this.Pg == null) ? 0 : this.Pg.hashCode());
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (this.ma()) {
            elements.add("blockId=" + this.lY());
        }
        if (this.md()) {
            elements.add("additionalProperties=" + this.mb());
        }
        return "PBlock{" + String.join(", ", elements);
    }
    
    static {
        Ph = pJ.Pi;
    }
}
