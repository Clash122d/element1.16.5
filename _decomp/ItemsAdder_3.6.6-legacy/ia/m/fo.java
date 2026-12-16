// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class fO
{
    private final LinkedHashMap<String, fN> xN;
    private final HashMap<Integer, LinkedList<NamespacedKey>> xO;
    private final HashMap<Integer, LinkedList<NamespacedKey>> xP;
    private final HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>> xQ;
    private final HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>> xR;
    private final HashMap<Integer, LinkedList<fN>> xS;
    private final HashMap<Integer, LinkedList<fN>> xT;
    private final HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>> xU;
    private final LinkedList<Object> xV;
    private final LinkedList<Object> xW;
    private final LinkedHashMap<eL, gg> xX;
    
    public fO() {
        this.xX = new LinkedHashMap<eL, gg>();
        this.xN = new LinkedHashMap<String, fN>();
        this.xO = new HashMap<Integer, LinkedList<NamespacedKey>>();
        this.xP = new HashMap<Integer, LinkedList<NamespacedKey>>();
        this.xQ = new HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>>();
        this.xR = new HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>>();
        this.xU = new HashMap<Class<?>, HashMap<Integer, LinkedList<fN>>>();
        this.xV = new LinkedList<Object>();
        this.xW = new LinkedList<Object>();
        this.xS = new HashMap<Integer, LinkedList<fN>>();
        this.xT = new HashMap<Integer, LinkedList<fN>>();
    }
    
    public void t() {
        this.xN.forEach((p0, fn) -> Bukkit.removeRecipe(fn.xH));
        this.xN.clear();
        this.xO.clear();
        this.xP.clear();
        this.xQ.clear();
        this.xU.clear();
        this.xV.clear();
        this.xW.clear();
        this.xS.clear();
        this.xT.clear();
    }
    
    public void a(final fN e) {
        this.xN.put(e.xH.getNamespace() + ":" + e.xH.getKey(), e);
        this.xV.add(e.xL);
        this.xW.add(nK.ll().c(e.xH));
        if (e.hK()) {
            this.xU.computeIfAbsent(e.getClass(), p0 -> new HashMap()).computeIfAbsent(Integer.valueOf(e.xJ.uA), p0 -> new LinkedList()).add(e);
            this.xQ.computeIfAbsent(e.getClass(), p0 -> new HashMap()).computeIfAbsent(Integer.valueOf(e.xJ.uA), p0 -> new LinkedList()).add(e);
        }
    }
    
    public void a(final fW fw) {
        if (fw.iw().getItem() instanceof eL) {
            final eL el = (eL)fw.iw().getItem();
            this.xT.computeIfAbsent(el.uA, p0 -> new LinkedList()).add((Object)fw);
            this.xP.computeIfAbsent(el.uA, p0 -> new LinkedList()).add(fw.xH);
            ((LinkedList)this.xR.computeIfAbsent(fw.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)el.uA, p0 -> new LinkedList())).add(fw);
            ((LinkedList)this.xQ.computeIfAbsent(fw.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)el.uA, p0 -> new LinkedList())).add(fw);
            this.xO.computeIfAbsent(el.uA, p0 -> new LinkedList()).add(fw.xH);
        }
        if (fw.hK()) {
            this.xO.computeIfAbsent(Integer.valueOf(((eL)fw.ik()).uA), p0 -> new LinkedList()).add(fw.xH);
            ((LinkedList)this.xQ.computeIfAbsent(fw.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)((eL)fw.ik()).uA, p0 -> new LinkedList())).add(fw);
        }
    }
    
    public void a(final gc gc, final ga ga) {
        if (ga.hd()) {
            final Integer ib = ga.iB();
            this.xO.computeIfAbsent(ib, p0 -> new LinkedList()).add(gc.xH);
            this.xS.computeIfAbsent(ib, p0 -> new LinkedList()).add((Object)gc);
            this.xP.computeIfAbsent(ib, p0 -> new LinkedList()).add(gc.xH);
            this.xT.computeIfAbsent(ib, p0 -> new LinkedList()).add((Object)gc);
            ((LinkedList)this.xR.computeIfAbsent(gc.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)ib, p0 -> new LinkedList())).add(gc);
            ((LinkedList)this.xQ.computeIfAbsent(gc.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)ib, p0 -> new LinkedList())).add(gc);
        }
    }
    
    public void a(final gc gc) {
        if (gc.il() != null) {
            this.xO.computeIfAbsent(Integer.valueOf(gc.il().uA), p0 -> new LinkedList()).add(gc.xH);
        }
    }
    
    public void a(final gv e) {
        this.a(e, e.za);
        this.a(e, e.zb);
        if (e.hK()) {
            this.xO.computeIfAbsent(Integer.valueOf(((eL)e.ik()).uA), p0 -> new LinkedList()).add(e.xH);
            ((LinkedList)this.xQ.computeIfAbsent(e.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)((eL)e.ik()).uA, p0 -> new LinkedList())).add(e);
        }
    }
    
    public void a(final gv e, final gu gu) {
        if (gu.getItem() instanceof eL) {
            final eL el = (eL)gu.getItem();
            this.xT.computeIfAbsent(el.uA, p0 -> new LinkedList()).add((Object)e);
            this.xP.computeIfAbsent(el.uA, p0 -> new LinkedList()).add(e.xH);
            ((LinkedList)this.xR.computeIfAbsent(e.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)el.uA, p0 -> new LinkedList())).add(e);
            ((LinkedList)this.xQ.computeIfAbsent(e.getClass(), p0 -> new HashMap()).computeIfAbsent((Object)el.uA, p0 -> new LinkedList())).add(e);
            this.xO.computeIfAbsent(el.uA, p0 -> new LinkedList()).add(e.xH);
        }
    }
    
    public gg m(final eL el) {
        final gg gg = this.xX.get(el);
        if (gg != null) {
            return gg;
        }
        final gg value = new gg(el);
        this.xX.put(el, value);
        return value;
    }
    
    public boolean bp(final String key) {
        return this.xN.containsKey(key);
    }
    
    public <T extends fN> LinkedList<T> a(final Class<T> key, final eL el) {
        return this.a(key, el, this.xU.get(key));
    }
    
    public <T extends fN> LinkedList<T> b(final Class<T> key, final eL el) {
        return this.a(key, el, this.xQ.get(key));
    }
    
    public <T extends fN> LinkedList<T> c(final Class<T> key, final eL el) {
        return this.a(key, el, this.xR.get(key));
    }
    
    private <T extends fN> LinkedList<T> a(final Class<T> clazz, final eL el, final HashMap<Integer, LinkedList<fN>> hashMap) {
        if (hashMap == null) {
            return new LinkedList<T>();
        }
        final LinkedList list = hashMap.get(el.uA);
        if (list == null) {
            return new LinkedList<T>();
        }
        return list;
    }
    
    public LinkedList<NamespacedKey> n(final eL el) {
        return this.xO.get(el.uA);
    }
    
    public fN bq(final String key) {
        return this.xN.get(key);
    }
    
    public LinkedHashMap<String, fN> iq() {
        return this.xN;
    }
    
    public LinkedList<Object> ir() {
        return this.xW;
    }
    
    public LinkedList<Object> is() {
        return this.xV;
    }
    
    public LinkedList<fN> o(final eL el) {
        return this.xS.get(el.uA);
    }
    
    public LinkedList<fN> p(final eL el) {
        return this.xT.get(el.uA);
    }
}
