// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import dev.lone.itemsadder.Main;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.Recipe;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import java.util.ArrayList;
import java.util.LinkedList;
import org.bukkit.entity.Player;

public final class nK
{
    private final nH<?, ?> MU;
    private static nK MV;
    
    nK() {
        this.MU = iR.l(nH.class);
    }
    
    public static void a(final Player player, final LinkedList<fN> list) {
        if (list != null && list.size() > 0) {
            final ArrayList list2 = new ArrayList();
            for (final fN fn : list) {
                if (a.a((HumanEntity)player, fn)) {
                    list2.add(fn.xL);
                }
            }
            if (list2.size() > 0) {
                d(player, list2);
            }
        }
    }
    
    public static void d(final Player player, final fN fn) {
        a(player, fn, true);
    }
    
    public static void a(final Player player, final fN fn, final boolean b) {
        if (fn != null && (!b || a.a((HumanEntity)player, fn))) {
            d(player, Collections.singletonList(fn.xL));
        }
    }
    
    public static void br(final Player player) {
        ll().b(player, G.k().bC.is());
    }
    
    public static void d(final Player player, final List<Object> list) {
        ll().b(player, list);
    }
    
    private void register() {
        if (this.MU != null) {
            this.MU.register();
        }
        else {
            ru.dU("Failed to register VanillaRecipebook");
        }
    }
    
    private static nK lk() {
        if (nK.MV == null) {
            nK.MV = new nK();
        }
        return nK.MV;
    }
    
    public static nH<?, ?> ll() {
        return lk().MU;
    }
    
    public static void lm() {
        unregister();
        ln();
        lk().register();
    }
    
    public static void unregister() {
        if (nK.MV != null && nK.MV.MU != null) {
            nK.MV.MU.unregister();
        }
        lo();
    }
    
    public static void a(final Recipe recipe, final NamespacedKey namespacedKey) {
        try {
            Bukkit.addRecipe(recipe);
        }
        catch (final IllegalStateException ex) {
            Bukkit.removeRecipe(namespacedKey);
            Bukkit.addRecipe(recipe);
        }
    }
    
    private static void ln() {
        if (Main.Aw.a("recipes.hide-vanilla-unrecognized-recipe-errors", true)) {
            ((Logger)LogManager.getRootLogger()).addFilter((Filter)new nL());
        }
    }
    
    private static void lo() {
        ((Logger)LogManager.getRootLogger()).getFilters().forEachRemaining(filter -> {
            if (filter.getClass().toString().contains("dev.lone.itemsadder")) {
                logger.get().removeFilter(filter);
            }
        });
    }
}
