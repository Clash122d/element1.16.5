// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.List;
import java.util.HashMap;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.bukkit.Location;
import org.bukkit.inventory.EquipmentSlot;

public class aA
{
    public final ag jm;
    public final ko<?, ?, ?> jn;
    public final ao jo;
    aB jp;
    double jq;
    double jr;
    double js;
    double jt;
    double ju;
    double jv;
    private aP jw;
    protected int jx;
    protected Boolean jy;
    long jz;
    boolean jA;
    protected aA jB;
    boolean jC;
    private final EquipmentSlot jD;
    
    public aA(final ag jm, final ao jo) {
        this.jx = -1;
        this.jm = jm;
        this.jo = jo;
        this.jC = jo.ip;
        this.jD = ((jo.ip && jo.ih != aq.HAT) ? EquipmentSlot.HAND : EquipmentSlot.HEAD);
        final Location location = jm.getLocation();
        final float n = this.jC ? 0.3f : 0.0f;
        final Location add = jm.getLocation().clone().add(jo.bO().pv());
        final double[] array = { add.getX() + n, add.getY(), add.getZ() };
        if (jo.ih.bW()) {
            this.a(location, array, jm.aX(), jm.aW());
        }
        else {
            this.a(location, array, 0.0, jm.aV());
        }
        add.setX(array[0]);
        add.setY(array[1]);
        add.setZ(array[2]);
        this.jn = ko.a(add, this.jD, jo.ip, jm.fY);
        if (this.jn == null) {
            System.err.println("Failed to get constructor for the client entity.");
            return;
        }
        this.jn.bR(jm.aH());
        this.jx = jo.bS();
        if (jo.ih != aq.LOCATOR) {
            this.a(this.jq = jm.aW(), 0.0, jo.bQ(), jo.bP(), false);
            this.jn.kk();
            this.cp();
        }
        if (jo.ih == aq.MOUNT) {
            this.jp = new aB(this, jm.gm.size() == 0);
            jm.gm.add(this.jp);
        }
    }
    
    public void d(final ah ah) {
        this.a(ah, true);
    }
    
    public void a(final ah ah, final boolean b) {
        if (b) {
            this.g(ah);
        }
        this.f(ah);
        if (this.jo.ih == aq.MOUNT && this.jp != null) {
            this.jp.cD();
        }
    }
    
    public void aj(final String s) {
        this.jn.bR(s);
        this.cm();
    }
    
    public void cm() {
        if (this.jo.ik) {
            this.jn.kb();
            this.jn.c(this.jm.ay(), this.jx);
        }
    }
    
    public void a(final Location location, final au au, final au au2) {
        if (this.jo.ik) {
            final int a = this.jo.a(au2.iL);
            if ((this.jx != -1 || !au2.iK.nR()) && this.jx != a) {
                this.jx = a;
                if (!this.jC && au2.iK.nR()) {
                    this.jx = -1;
                }
                this.cs();
            }
            if (!this.jA && System.currentTimeMillis() - this.jz > (this.jC ? 20 : 40)) {
                this.jA = true;
                this.cs();
                this.jn.kk();
                if (!this.jm.gF) {
                    this.jm.gF = true;
                    this.jm.aw();
                }
            }
        }
        this.a(location, au2.iH);
        if (this.jm.ga) {
            if (!this.jm.fU && this.jo.ih.bW() && au != null && au2.iH.c(au.iH) > 0.02) {
                this.jm.fU = true;
            }
            if (!this.jm.fV && this.jo.ih == aq.NORMAL && au != null && au2.iH.b(au.iH) > 0.55) {
                this.jm.fV = true;
            }
        }
        this.cn();
        final double[] kc = this.jn.kc();
        if (this.jm.gG && !this.jm.fR.gU.iw) {
            if (this.jm.aC()) {
                final double[] array = kc;
                final int n = 1;
                array[n] += 0.0;
                final double[] array2 = kc;
                final int n2 = 2;
                array2[n2] -= 0.3;
            }
            else if (this.jm.aD()) {
                final double[] array3 = kc;
                final int n3 = 1;
                array3[n3] += 1.3;
                final double[] array4 = kc;
                final int n4 = 2;
                array4[n4] -= 0.05;
            }
            else {
                final double[] array5 = kc;
                final int n5 = 1;
                array5[n5] += 1.2;
            }
        }
        if (this.jo.ij && !au2.iK.nR()) {
            this.a(this.jq, this.jr, au2.iJ, au2.iI, true);
        }
        this.a(location, kc, this.jr, this.jq);
        if (this.jo.ih == aq.MOUNT) {
            final double[] array6 = kc;
            final int n6 = 1;
            array6[n6] -= 0.562;
        }
        this.a(kc);
        if (this.jo.ih == aq.MOUNT && this.jp != null && this.jp.cx()) {
            this.jp.cc();
        }
        this.cq();
        this.js = this.jq;
        this.jt = this.jr;
        if (!this.jm.fV) {
            this.ju = this.jm.aW();
        }
        if (!this.jm.fU) {
            this.jv = this.jm.aW();
        }
    }
    
    private void a(final Location location, final double[] array, final double n, final double n2) {
        if (this.jD != EquipmentSlot.HEAD) {
            ri.a(array, location.getX() + 0.30000001192092896, array[1], location.getZ(), n, n2);
        }
        else if (this.jm.gG && !this.jm.fR.gU.iw) {
            ri.a(array, location.getX(), location.getY() - 1.413 - 0.4, location.getZ(), n, n2);
        }
        else {
            ri.a(array, location.getX(), array[1], location.getZ(), n, n2);
        }
    }
    
    void cn() {
        if (this.jm.gG && !this.jm.fR.gU.iw && (this.jm.aC() || this.jm.aD())) {
            this.jr = this.jm.aX() + Math.toRadians(90.0);
            this.jq = this.jm.aV();
            return;
        }
        if (this.jo.ih.bW()) {
            if (this.jm.fV) {
                this.jq = this.jv;
            }
            else {
                this.jq = this.jm.aW();
            }
            if (this.jm.fV && this.jm.fU) {
                this.jq = this.jv;
            }
            else if (this.jm.fU) {
                this.jq = this.ju;
            }
            this.jr = ((this.jm.fU || this.jm.fV) ? 0.0 : this.jm.aX());
        }
        else {
            if (this.jm.fU) {
                if (this.jm.fV) {
                    this.jq = this.jv;
                }
                else {
                    this.jq = this.jm.aW();
                }
            }
            else if (this.jm.fV) {
                this.jq = this.ju;
            }
            else {
                this.jq = this.jm.aV();
            }
            this.jr = 0.0;
        }
    }
    
    void a(final double angrad, final double angrad2, final aP ap, final rl rl, final boolean b) {
        if (this.jm.fR.gU.iC == ap.PRECISE) {
            if (this.jw == null || this.js != angrad || this.jt != angrad2) {
                this.a(angrad2, angrad);
            }
            final double[] a = ap.a(this.jw).a(RotationOrder.YXZ, RotationConvention.VECTOR_OPERATOR);
            this.b(a[0], a[1], a[2]);
        }
        else {
            this.b(kc.h((float)(rl.Uq + Math.toDegrees(angrad2))), rl.Ur, rl.Us);
            this.jn.j((float)Math.toDegrees(angrad));
        }
        if (b) {
            this.cr();
        }
    }
    
    void co() {
        float n;
        float ax;
        if (this.jo.ih.bW()) {
            n = this.jm.aW();
            ax = this.jm.aX();
        }
        else {
            n = this.jm.aV();
            ax = 0.0f;
        }
        this.jw = new aP(RotationOrder.YXZ, RotationConvention.VECTOR_OPERATOR, ax, n, 0.0);
    }
    
    private void a(final double n, final double n2) {
        this.jw = new aP(RotationOrder.YXZ, RotationConvention.VECTOR_OPERATOR, n, n2, 0.0);
    }
    
    public void a(final ItemStack itemStack, final EquipmentSlot equipmentSlot) {
        if (!this.jm.gv.bD()) {
            return;
        }
        if (this.jo.ih == aq.LEFT_HAND && equipmentSlot != EquipmentSlot.OFF_HAND) {
            return;
        }
        if (this.jo.ih == aq.RIGHT_HAND && equipmentSlot != EquipmentSlot.HAND) {
            return;
        }
        if (this.jo.ih == aq.HAT && equipmentSlot != EquipmentSlot.HEAD) {
            return;
        }
        this.jy = (itemStack != null && itemStack.getType() != Material.AIR);
        this.jn.a((this.jm.aF() instanceof Player) ? this.jm.aF() : null, this.jm.ay(), itemStack);
        this.jn.kk();
    }
    
    public void a(final HashMap<String, aA> hashMap) {
        if (this.jo.ih.bW()) {
            final String[] ig = this.jo.ig;
            for (int length = ig.length, i = 0; i < length; ++i) {
                final aA jb = hashMap.get(ig[i]);
                if (jb != null && jb.jo.ih.bW()) {
                    this.jB = jb;
                }
            }
            if (this.jB == null) {
                this.jB = this;
            }
        }
    }
    
    public void b(final double n, final double n2, final double n3) {
        this.jn.d((float)n, (float)n2, (float)n3);
    }
    
    public void a(final Location location, final rP rp) {
        if (this.jn.IX != EquipmentSlot.HEAD) {
            this.jn.a(location.getX() + 0.30000001192092896, location.getY(), location.getZ(), rp);
        }
        else {
            this.jn.a(location.getX(), location.getY(), location.getZ(), rp);
        }
    }
    
    public void a(final double[] array) {
        this.jn.c(array[0], array[1], array[2]);
    }
    
    public void e(final ah ah) {
        if (this.jo.ih != aq.LOCATOR) {
            this.jn.e(ah);
        }
        this.h(ah);
        this.jz = System.currentTimeMillis();
    }
    
    public void cp() {
        if (this.jo.ih != aq.LOCATOR) {
            this.jn.h(this.jm.ay());
        }
        this.cs();
        this.jz = System.currentTimeMillis();
    }
    
    public void f(final ah ah) {
        if (this.jo.ih != aq.LOCATOR) {
            this.jn.e(ah);
        }
        this.h(ah);
        this.jz = System.currentTimeMillis();
    }
    
    void g(final ah ah) {
        if (this.jo.ih != aq.LOCATOR) {
            this.jn.g(ah);
        }
    }
    
    public void cq() {
        if (this.jo.ih != aq.LOCATOR) {
            this.jn.a(this.jm.gG && !this.jm.bo(), this.jm.aF(), this.jm.ay());
        }
    }
    
    public void cr() {
        if (this.jo.ih != aq.MOUNT && this.jo.ih != aq.LOCATOR && (this.jy == null || this.jy)) {
            this.jn.i(this.jm.ay());
        }
    }
    
    public void h(final ah ah) {
        if (this.jo.ik) {
            this.jn.a(ah, this.jx);
        }
    }
    
    public void cs() {
        if (this.jo.ik) {
            this.jn.c(this.jm.ay(), this.jx);
        }
    }
    
    public void c(final List<ah> list) {
        if (this.jo.ik) {
            this.jn.a(list, this.jx);
        }
    }
    
    public void d(final List<ah> list) {
        if (this.jo.ik) {
            this.jn.b(list, this.jx);
        }
    }
    
    public Location ct() {
        return this.jn.ke();
    }
    
    public aB cu() {
        return this.jp;
    }
    
    public void a(final List<ah> list, final boolean b) {
        if (b) {
            this.cw();
        }
        else {
            this.cv();
        }
    }
    
    public void cv() {
        final List<ah> ay = this.jm.ay();
        for (int i = 0; i < ay.size(); ++i) {
            this.jn.g((ah)ay.get(i));
        }
    }
    
    public void cw() {
        this.cp();
    }
    
    public void setEnchanted(final boolean b) {
        this.jn.a(b, this.jm.ay());
    }
    
    public void setColor(final int n) {
        this.jn.a(n, this.jm.ay());
    }
}
