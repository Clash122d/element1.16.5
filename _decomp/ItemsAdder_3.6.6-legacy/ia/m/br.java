// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.entity.EntityType;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.NamespacedKey;

public class bR extends bx
{
    public static final NamespacedKey nL;
    public static final String nM = "vehicle";
    final float nN;
    final float nO;
    float nP;
    float nQ;
    float nR;
    Vector nS;
    int nT;
    int nU;
    public final List<da> nV;
    int nW;
    Vector nX;
    
    public bR(final eL el, final boolean b, final boolean b2, final float nn, final float no, final float np, final float nq, final float nr, final int nt, final int nu) {
        super(el, EntityType.ARMOR_STAND, b, b2);
        this.nP = 0.0f;
        this.nQ = 0.0f;
        this.nR = 0.0f;
        this.nT = 60;
        this.nU = 300;
        this.nV = new ArrayList<da>();
        this.nN = nn;
        this.nO = no;
        this.nP = np;
        this.nQ = nq;
        this.nR = nr;
        this.nT = nt;
        this.nU = nu;
        this.nS = new Vector(0.5, 0.5, 0.5);
    }
    
    public void a(final int nw, final double n, final double n2, final double n3) {
        this.nW = nw;
        this.nX = new Vector(n, n2, n3);
    }
    
    public Vector eC() {
        return this.nX;
    }
    
    public int eD() {
        return this.nW;
    }
    
    public float eE() {
        return this.nN;
    }
    
    public float eF() {
        return this.nO;
    }
    
    public float eG() {
        return this.nP;
    }
    
    public float eH() {
        return this.nQ;
    }
    
    public float eI() {
        return this.nR;
    }
    
    public int eJ() {
        return this.nT;
    }
    
    public int eK() {
        return this.nU;
    }
    
    public da a(final da da) {
        this.nV.add(da);
        return da;
    }
    
    public List<da> eL() {
        return this.nV;
    }
    
    public boolean i(final ItemStack itemStack) {
        final Iterator<da> iterator = this.nV.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().itemStack.isSimilar(itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    public int j(final ItemStack itemStack) {
        for (final da da : this.nV) {
            if (da.itemStack.isSimilar(itemStack)) {
                return da.qI;
            }
        }
        return 0;
    }
    
    public ItemStack k(final ItemStack itemStack) {
        for (final da da : this.nV) {
            if (da.itemStack.isSimilar(itemStack)) {
                return da.qH;
            }
        }
        return null;
    }
    
    public static void v(final Entity entity) {
        final bR br = (bR)bx.c(entity, "vehicle");
        if (br != null) {
            br.m(entity);
        }
    }
    
    @Override
    public void m(final Entity entity) {
        kL.b(entity, this.nN);
        kL.ks().a(entity, this.mv, this.mw);
    }
    
    @Override
    public void a(final Entity entity, final eL el) {
        super.a(entity, el);
        entity.getPersistentDataContainer().set(bR.mp, PersistentDataType.STRING, (Object)"vehicle");
        entity.setCustomName("ItemsAdder_vehicle");
        entity.setCustomNameVisible(false);
    }
    
    public static boolean w(final Entity entity) {
        final String s = (String)entity.getPersistentDataContainer().get(bR.mp, PersistentDataType.STRING);
        return s != null && s.equals("vehicle");
    }
    
    static {
        nL = new NamespacedKey("itemsadder", "vehicle");
    }
}
