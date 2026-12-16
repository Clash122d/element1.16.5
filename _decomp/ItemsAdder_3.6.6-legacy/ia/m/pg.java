// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Objects;
import ia.sh.io.protostuff.Schema;
import ia.sh.io.protostuff.Message;

public final class pG implements Message<pG>
{
    private pQ OT;
    private int OU;
    private boolean OV;
    private int OW;
    private String OX;
    private int OY;
    private int OZ;
    private boolean Pa;
    private int Pb;
    public static final Schema<pG> Pc;
    
    private pG lu() {
        return this;
    }
    
    public static pG lv() {
        return T(true);
    }
    
    public static pG T(final boolean b) {
        return b ? new pG().lu() : new pG();
    }
    
    public pQ lw() {
        if ((this.Pb & 0x1) == 0x0) {
            return null;
        }
        return this.OT;
    }
    
    public pG a(final pQ ot) {
        this.OT = ot;
        this.Pb |= 0x1;
        return this;
    }
    
    public pG lx() {
        this.OT = null;
        this.Pb &= 0xFFFFFFFE;
        return this;
    }
    
    public boolean ly() {
        return (this.Pb & 0x1) == 0x1;
    }
    
    public int lz() {
        if ((this.Pb & 0x2) == 0x0) {
            return 0;
        }
        return this.OU;
    }
    
    public pG T(final int ou) {
        this.OU = ou;
        this.Pb |= 0x2;
        return this;
    }
    
    public pG lA() {
        this.OU = 0;
        this.Pb &= 0xFFFFFFFD;
        return this;
    }
    
    public boolean lB() {
        return (this.Pb & 0x2) == 0x2;
    }
    
    public boolean lC() {
        return (this.Pb & 0x4) != 0x0 && this.OV;
    }
    
    public pG U(final boolean ov) {
        this.OV = ov;
        this.Pb |= 0x4;
        return this;
    }
    
    public pG lD() {
        this.OV = false;
        this.Pb &= 0xFFFFFFFB;
        return this;
    }
    
    public boolean lE() {
        return (this.Pb & 0x4) == 0x4;
    }
    
    public int lF() {
        if ((this.Pb & 0x8) == 0x0) {
            return 0;
        }
        return this.OW;
    }
    
    public pG U(final int ow) {
        this.OW = ow;
        this.Pb |= 0x8;
        return this;
    }
    
    public pG lG() {
        this.OW = 0;
        this.Pb &= 0xFFFFFFF7;
        return this;
    }
    
    public boolean lH() {
        return (this.Pb & 0x8) == 0x8;
    }
    
    public String lI() {
        if ((this.Pb & 0x10) == 0x0) {
            return null;
        }
        return this.OX;
    }
    
    public pG bX(final String ox) {
        this.OX = ox;
        this.Pb |= 0x10;
        return this;
    }
    
    public pG lJ() {
        this.OX = null;
        this.Pb &= 0xFFFFFFEF;
        return this;
    }
    
    public boolean lK() {
        return (this.Pb & 0x10) == 0x10;
    }
    
    public int lL() {
        if ((this.Pb & 0x20) == 0x0) {
            return 0;
        }
        return this.OY;
    }
    
    public pG V(final int oy) {
        this.OY = oy;
        this.Pb |= 0x20;
        return this;
    }
    
    public pG lM() {
        this.OY = 0;
        this.Pb &= 0xFFFFFFDF;
        return this;
    }
    
    public boolean lN() {
        return (this.Pb & 0x20) == 0x20;
    }
    
    public int lO() {
        if ((this.Pb & 0x40) == 0x0) {
            return 0;
        }
        return this.OZ;
    }
    
    public pG W(final int oz) {
        this.OZ = oz;
        this.Pb |= 0x40;
        return this;
    }
    
    public pG lP() {
        this.OZ = 0;
        this.Pb &= 0xFFFFFFBF;
        return this;
    }
    
    public boolean lQ() {
        return (this.Pb & 0x40) == 0x40;
    }
    
    public boolean lR() {
        return (this.Pb & 0x80) != 0x0 && this.Pa;
    }
    
    public pG V(final boolean pa) {
        this.Pa = pa;
        this.Pb |= 0x80;
        return this;
    }
    
    public pG lS() {
        this.Pa = false;
        this.Pb &= 0xFFFFFF7F;
        return this;
    }
    
    public boolean lT() {
        return (this.Pb & 0x80) == 0x80;
    }
    
    @Override
    public Schema<pG> cachedSchema() {
        return pH.Pd;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final pG pg = (pG)o;
        return Objects.equals(this.OT, pg.OT) && Objects.equals(this.OU, pg.OU) && Objects.equals(this.OV, pg.OV) && Objects.equals(this.OW, pg.OW) && Objects.equals(this.OX, pg.OX) && Objects.equals(this.OY, pg.OY) && Objects.equals(this.OZ, pg.OZ) && Objects.equals(this.Pa, pg.Pa);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * 1 + ((this.OT == null) ? 0 : this.OT.hashCode())) + Integer.hashCode(this.OU)) + Boolean.hashCode(this.OV)) + Integer.hashCode(this.OW)) + ((this.OX == null) ? 0 : this.OX.hashCode())) + Integer.hashCode(this.OY)) + Integer.hashCode(this.OZ)) + Boolean.hashCode(this.Pa);
    }
    
    @Override
    public String toString() {
        final ArrayList elements = new ArrayList();
        if (this.ly()) {
            elements.add("inventory=" + this.lw());
        }
        if (this.lB()) {
            elements.add("cropSeedId=" + this.lz());
        }
        if (this.lE()) {
            elements.add("isLiquid=" + this.lC());
        }
        if (this.lH()) {
            elements.add("realBiomeId=" + this.lF());
        }
        if (this.lK()) {
            elements.add("song=" + this.lI());
        }
        if (this.lN()) {
            elements.add("instrument=" + this.lL());
        }
        if (this.lQ()) {
            elements.add("fireAge=" + this.lO());
        }
        if (this.lT()) {
            elements.add("isOtherPluginCustomBlock=" + this.lR());
        }
        return "PAdditionalAttributes{" + String.join(", ", elements);
    }
    
    static {
        Pc = pH.Pd;
    }
}
