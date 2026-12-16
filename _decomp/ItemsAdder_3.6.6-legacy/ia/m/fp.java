// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedHashSet;
import dev.lone.LoneLibs.p;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import java.util.Set;
import java.util.List;

public interface fP<T extends fN>
{
    default void a(final T t, final String s, final String s2) {
    }
    
    T q(final eL p0);
    
    List<T> r(final eL p0);
    
    List<T> s(final eL p0);
    
    Set<T> t(final eL p0);
    
    default T b(final Recipe recipe) {
        return null;
    }
    
    default T a(final Recipe recipe, final ItemStack[] array, final p<Boolean> p3) {
        return null;
    }
    
    default Set<fN> d(final eJ key) {
        final LinkedHashSet set = new LinkedHashSet();
        final List list = G.k().aY.xb.get(key);
        if (list != null) {
            final Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                for (final fm fm : ((fy)iterator.next()).hl()) {
                    if (fm.hK() && !key.g(fm.hJ())) {
                        set.addAll(a(fm.hJ(), true));
                    }
                }
            }
        }
        return set;
    }
    
    default Set<fN> a(final eL el, final boolean b) {
        final G k = G.k();
        final ge bd = k.bD;
        final fX be = k.bE;
        final fU bg = k.bG;
        final gw bf = k.bF;
        final LinkedHashSet c = new LinkedHashSet();
        if (bd != null) {
            c.addAll(bd.t(el));
        }
        if (be != null) {
            c.addAll(be.t(el));
        }
        if (bg != null) {
            c.addAll(bg.t(el));
        }
        if (bf != null) {
            c.addAll(bf.t(el));
        }
        if (el instanceof eJ) {
            final eJ ej = (eJ)el;
            if (bd != null) {
                c.addAll(bd.d(ej));
            }
            if (be != null) {
                c.addAll(be.d(ej));
            }
            if (bg != null) {
                c.addAll(bg.d(ej));
            }
            if (bf != null) {
                c.addAll(bf.d(ej));
            }
        }
        if (b) {
            boolean b2 = false;
            final Iterator iterator = c.iterator();
            while (iterator.hasNext()) {
                if (el.g(((fN)iterator.next()).il())) {
                    b2 = false;
                    break;
                }
                b2 = true;
            }
            if (b2 || c.size() == 0) {
                final LinkedHashSet set = new LinkedHashSet();
                final gg m = k.bC.m(el);
                if (!c.contains(m)) {
                    set.add(m);
                }
                set.addAll(c);
                return set;
            }
        }
        return c;
    }
}
