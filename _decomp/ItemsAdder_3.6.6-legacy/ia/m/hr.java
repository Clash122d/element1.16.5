// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.function.Function;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.a;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;
import org.bukkit.command.CommandSender;
import java.util.WeakHashMap;

public class hR extends iw
{
    final WeakHashMap<CommandSender, iy> Dv;
    
    public hR() {
        this.Dv = new WeakHashMap<CommandSender, iy>();
        Main.bs("iaconfig").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        this.a(commandSender, s, array);
        return true;
    }
    
    private void a(final CommandSender commandSender, final String s, final String[] array) {
        if (array.length < 3) {
            ru.i(commandSender, Main.Ax.dR("wrong-command-usage"));
            return;
        }
        final String s2 = array[0];
        int n = -1;
        switch (s2.hashCode()) {
            case 3242771: {
                if (s2.equals("item")) {
                    n = 0;
                    break;
                }
                break;
            }
            case 1252218203: {
                if (s2.equals("namespace")) {
                    n = 1;
                    break;
                }
                break;
            }
            case 1082416293: {
                if (s2.equals("recipes")) {
                    n = 2;
                    break;
                }
                break;
            }
        }
        Label_0623: {
            switch (n) {
                case 0: {
                    final String s3 = array[1];
                    switch (s3) {
                        case "delete": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.item.delete")) {
                                return;
                            }
                            this.a(commandSender, s, array, rL.f("&cWARNING: if you delete this item you won't be able to use the command to delete recipes of this item.\nConsider using &6/iaconfig recipes deleteofitem " + array[2] + "&c before."), true, el2 -> {
                                el2.gQ().cH("items." + el2.getId());
                                el2.gQ().fT();
                                ru.i(commandSender2, rL.f("&aDeleted &e" + el2.getNamespacedID() + "&a from file: &e" + el2.gQ().oV()));
                                return Boolean.valueOf(true);
                            });
                            break;
                        }
                        case "disable": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.item.disable")) {
                                return;
                            }
                            this.a(commandSender, s, array, rL.f("&cWARNING: if you disable this item you won't be able to use the command to disable/delete recipes of this item. You will have to re-enable it manually.\nConsider using &6/iaconfig recipes disableofitem " + array[2] + "&c before."), true, el4 -> {
                                el4.gQ().c("items." + el4.getId() + ".enabled", (Object)false);
                                el4.gQ().fT();
                                ru.i(commandSender3, rL.f("&aDisabled &e" + el4.getNamespacedID() + "&a from file: &e" + el4.gQ().oV()));
                                return Boolean.valueOf(true);
                            });
                            break;
                        }
                    }
                    break;
                }
                case 1: {
                    final String s4 = array[1];
                    switch (s4) {
                        case "delete": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.namespace.delete")) {
                                return;
                            }
                            this.b(commandSender, s, array, ChatColor.RED + "WARNING: if you delete this namespace it will delete both items and recipes which use these items!", true, el6 -> {
                                el6.gQ().cH("items." + el6.getId());
                                el6.gQ().fT();
                                ru.i(commandSender4, ChatColor.GREEN + "Deleted " + el6.getNamespacedID() + " from file: " + el6.gQ().oV());
                                final int n5 = 0 + this.a(gc.class, el6, (Function<fN, Object>)this::b) + this.a(fW.class, el6, (Function<fN, Object>)this::b) + this.a(fT.class, el6, (Function<fN, Object>)this::b);
                                if (n5 > 0) {
                                    ru.i(commandSender4, rL.f("&aDeleted &e" + n5 + "&a recipes which use/create item &e" + el6.getNamespacedID()));
                                    return Boolean.valueOf(true);
                                }
                                else {
                                    return Boolean.valueOf(true);
                                }
                            });
                            break;
                        }
                        case "disable": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.namespace.disable")) {
                                return;
                            }
                            this.b(commandSender, s, array, (String)null, false, el8 -> {
                                el8.gQ().c("items." + el8.getId() + ".enabled", (Object)false);
                                el8.gQ().fT();
                                ru.i(commandSender5, rL.f("&aDisabled &e" + el8.getNamespacedID() + "&a from file: &e" + el8.gQ().oV()));
                                final int n6 = 0 + this.a(gc.class, el8, (Function<fN, Object>)this::c) + this.a(fW.class, el8, (Function<fN, Object>)this::c) + this.a(fT.class, el8, (Function<fN, Object>)this::c);
                                if (n6 > 0) {
                                    ru.i(commandSender5, rL.f("&aDisabled &e" + n6 + "&a recipes which use/create item &e" + el8.getNamespacedID()));
                                }
                                return Boolean.valueOf(true);
                            });
                            break;
                        }
                    }
                    break;
                }
                case 2: {
                    final String s5 = array[1];
                    switch (s5) {
                        case "deleteofitem": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.recipes.deleteofitem")) {
                                return;
                            }
                            this.a(commandSender, s, array, (String)null, false, el10 -> {
                                final int n7 = 0 + this.a(gc.class, el10, (Function<fN, Object>)this::b) + this.a(fW.class, el10, (Function<fN, Object>)this::b) + this.a(fT.class, el10, (Function<fN, Object>)this::b);
                                if (n7 > 0) {
                                    ru.i(commandSender6, rL.f("&aDeleted &e" + n7 + "&a recipes which use/create item &e" + el10.getNamespacedID()));
                                    return Boolean.valueOf(true);
                                }
                                else {
                                    return Boolean.valueOf(false);
                                }
                            });
                            break Label_0623;
                        }
                        case "disableofitem": {
                            if (!a.a(commandSender, "ia.admin.iaconfig.recipes.disableofitem")) {
                                return;
                            }
                            this.a(commandSender, s, array, (String)null, false, el12 -> {
                                final int n8 = 0 + this.a(gc.class, el12, (Function<fN, Object>)this::c) + this.a(fW.class, el12, (Function<fN, Object>)this::c) + this.a(fT.class, el12, (Function<fN, Object>)this::c);
                                if (n8 > 0) {
                                    ru.i(commandSender7, rL.f("&aDisabled &e" + n8 + "&a recipes which use/create item &e" + el12.getNamespacedID()));
                                    return Boolean.valueOf(true);
                                }
                                else {
                                    return Boolean.valueOf(false);
                                }
                            });
                            break Label_0623;
                        }
                    }
                    break;
                }
            }
        }
    }
    
    private Function<fN, Object> b(final fN fn) {
        if (fn.ur != null) {
            ru.dT(rL.f("&eDeleted recipe: &2" + fn.xG + "&e from file: &2" + fn.ur.oV()));
            fn.ur.cH(fn.xG);
        }
        return null;
    }
    
    private Function<fN, Object> c(final fN fn) {
        if (fn.ur != null) {
            ru.dT(rL.f("&eDisabled recipe: &2" + fn.xG + "&e from file: &2" + fn.ur.oV()));
            fn.ur.c(fn.xG + ".enabled", (Object)false);
        }
        return null;
    }
    
    private void a(final CommandSender key, final String s, final String[] array, final String s2, final boolean b, final Function<eL, Boolean> function) {
        final String s3 = array[2];
        if (!s3.contains(":")) {
            ru.i(key, rL.f("&eSpecify the complete identifier for the item &2" + s3 + "&e. For example &2myitems:red_sword"));
            return;
        }
        final eL n = G.k().n(s3);
        if (n == null) {
            ru.i(key, ChatColor.YELLOW + "Can't find item " + s3);
            return;
        }
        final iy iy = this.Dv.get(key);
        if (iy == null || !iy.b(s, array)) {
            this.a(key, s, array, s2);
        }
        else if (iy.a(s, array)) {
            if (!function.apply(n)) {
                ru.i(key, rL.f("&eNo operation done for item &2" + n.getNamespacedID() + "&e, failed to find anything to change."));
                return;
            }
            this.a(key, b);
        }
        else {
            this.a(key, s, array, s2);
        }
    }
    
    private void b(final CommandSender key, final String s, final String[] array, final String s2, final boolean b, final Function<eL, Boolean> function) {
        final String s3 = array[2];
        if (s3.contains(":")) {
            ru.i(key, ChatColor.YELLOW + "Specify enter a valid namespace.");
            return;
        }
        if (!G.k().aI.contains(s3)) {
            ru.i(key, ChatColor.YELLOW + "Can't find namespace " + s3);
            return;
        }
        final iy iy = this.Dv.get(key);
        if (iy == null || !iy.b(s, array)) {
            this.a(key, s, array, s2);
        }
        else {
            if (!iy.a(s, array)) {
                this.a(key, s, array, s2);
                return;
            }
            boolean b2 = false;
            final HashMap hashMap = G.k().az.get(s3);
            if (hashMap != null) {
                for (final Map.Entry<String, V> entry : hashMap.entrySet()) {
                    final String s4 = entry.getKey();
                    if (function.apply((eL)entry.getValue())) {
                        b2 = true;
                    }
                }
            }
            if (!b2) {
                ru.i(key, rL.f("&eNo operation done for namespace &2" + s3 + "&e, failed to find anything to change."));
                return;
            }
            this.a(key, b);
        }
    }
    
    private void a(final CommandSender commandSender, final boolean b) {
        if (b) {
            ru.i(commandSender, ChatColor.YELLOW + "WARNING: Textures and models are not automatically deleted from the resource_pack folder to avoid mistakes.");
        }
        ru.i(commandSender, ChatColor.YELLOW + "Reloading the plugin in 5 seconds...");
        rA.b(() -> ik.b(() -> ru.i(commandSender2, ChatColor.GREEN + "Reloaded plugin.")), 100L);
    }
    
    private int a(final Class<? extends fN> clazz, final eL el, final Function<fN, Object> function) {
        int n = 0;
        for (final fN fn : G.k().bC.b(clazz, el)) {
            function.apply(fn);
            if (fn.ur != null) {
                fn.ur.fT();
                ++n;
            }
        }
        return n;
    }
    
    private void a(final CommandSender key, final String s, final String[] array, final String s2) {
        this.Dv.put(key, new iy(key, s, array));
        ru.i(key, rL.f("&bSend the &e/" + s + " &6command again to confirm &7(automatically cancelled in 5 seconds)\n&cWARNING: This command has no automatic rollback. Use it with caution!"));
        if (s2 != null) {
            ru.i(key, s2);
        }
    }
    
    public boolean b(final CommandSender key, final String s, final String[] array) {
        return this.Dv.get(key).a(s, array);
    }
}
