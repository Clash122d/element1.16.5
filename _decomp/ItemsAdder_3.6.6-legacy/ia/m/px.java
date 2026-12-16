// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.command.CommandSender;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import org.bukkit.Material;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import java.util.HashMap;
import java.util.Map;

public class pX
{
    private static pX PN;
    private final G PO;
    public rd PP;
    public rd PQ;
    public rd PR;
    public rd PS;
    public rd PT;
    public rd PU;
    public final Map<Integer, String> PV;
    private int PW;
    private int PX;
    private int PY;
    private int PZ;
    private int Qa;
    
    public pX() {
        this.PV = new HashMap<Integer, String>();
        pX.PN = this;
        this.PO = G.k();
    }
    
    public static pX ne() {
        if (pX.PN == null) {
            pX.PN = new pX();
        }
        return pX.PN;
    }
    
    public void init() {
        final Main iu = Main.iU();
        this.PP = new rd((Plugin)iu, true, "storage/items_ids_cache.yml", false, false, '~');
        this.PQ = new rd((Plugin)iu, true, "storage/real_blocks_ids_cache.yml", false, false);
        this.PR = new rd((Plugin)iu, true, "storage/real_blocks_note_ids_cache.yml", false, false);
        this.PS = new rd((Plugin)iu, true, "storage/real_transparent_blocks_ids_cache.yml", false, false);
        this.PT = new rd((Plugin)iu, true, "storage/real_wire_ids_cache.yml", false, false);
        this.PU = new rd((Plugin)iu, true, "storage/custom_fires_ids_cache.yml", false, false);
    }
    
    public void jv() {
        this.PW = this.ng();
        this.PY = this.ni();
        this.PX = this.nh();
        this.PZ = this.nk();
        this.Qa = this.nj();
        final int cx = this.PO.aT.cX();
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + this.PW + ChatColor.YELLOW + "/" + ChatColor.AQUA + "188" + ChatColor.YELLOW + " REAL block IDs");
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + this.PX + ChatColor.YELLOW + "/" + ChatColor.AQUA + "750" + ChatColor.YELLOW + " REAL_NOTE block IDs");
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + this.PY + ChatColor.YELLOW + "/" + ChatColor.AQUA + "63" + ChatColor.YELLOW + " REAL_TRANSPARENT block IDs");
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + this.PZ + ChatColor.YELLOW + "/" + ChatColor.AQUA + "127" + ChatColor.YELLOW + " REAL_WIRE block IDs");
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + this.Qa + ChatColor.YELLOW + "/" + ChatColor.AQUA + "14" + ChatColor.YELLOW + " FIRE block IDs");
        ru.dT(ChatColor.YELLOW + "Used " + ChatColor.AQUA + cx + ChatColor.YELLOW + "/" + ChatColor.AQUA + this.PO.aT.kf + ChatColor.YELLOW + " font_images");
    }
    
    public void nf() {
        this.PP.fT();
        this.PQ.fT();
        this.PR.fT();
        this.PS.fT();
        this.PT.fT();
        this.PU.fT();
    }
    
    public int a(final Material material, final fk fk, final String s, final String s2) {
        switch (pY.Qb[fk.ordinal()]) {
            case 1: {
                return this.a(material, s, s2);
            }
            case 2: {
                if (this.PQ.cG(s + ":" + s2)) {
                    return this.PQ.cN(s + ":" + s2);
                }
                final Collection<Object> values = this.PQ.cJ("").values();
                int i = 0;
                for (int j = 0; j <= 192; ++j) {
                    if (j != 63 && j != 127) {
                        if (j != 192) {
                            if (!values.contains(j)) {
                                i = j;
                                break;
                            }
                        }
                    }
                }
                if (i > 190) {
                    return -1;
                }
                this.PQ.c(s + ":" + s2, (Object)i);
                return i;
            }
            case 3: {
                if (this.PS.cG(s + ":" + s2)) {
                    return this.PS.cN(s + ":" + s2);
                }
                final Collection<Object> values2 = this.PS.cJ("").values();
                int k = 0;
                for (int l = 193; l <= 255; ++l) {
                    if (!values2.contains(l)) {
                        k = l;
                        break;
                    }
                }
                if (k == 255) {
                    ++k;
                }
                if (k > 255) {
                    return -1;
                }
                this.PS.c(s + ":" + s2, (Object)k);
                return k;
            }
            case 4: {
                if (this.PR.cG(s + ":" + s2)) {
                    final int cn = this.PR.cN(s + ":" + s2);
                    if (this.PV.containsKey(cn)) {
                        ru.dV("Warning: block id '" + cn + "'for type '" + fk + " of block '" + s + ":" + s2 + "' is already used by your customized blockstates " + Arrays.toString(fk.hE()) + " file. Entry: '" + (String)this.PV.get(cn));
                        this.PR.cH(s + ":" + s2);
                    }
                }
                if (this.PR.cG(s + ":" + s2)) {
                    return this.PR.cN(s + ":" + s2);
                }
                final ArrayList list = new ArrayList(this.PR.cJ("").values());
                list.addAll(this.PV.keySet());
                int m = 0;
                for (int i2 = 256; i2 < 1006; ++i2) {
                    if (!list.contains(i2)) {
                        m = i2;
                        break;
                    }
                }
                if (m > 1006) {
                    return -1;
                }
                this.PR.c(s + ":" + s2, (Object)m);
                return m;
            }
            case 5: {
                if (this.PU.cG(s + ":" + s2)) {
                    return this.PU.cN(s + ":" + s2);
                }
                final Collection<Object> values3 = this.PU.cJ("").values();
                int i3 = 1;
                for (int i4 = 1; i4 <= 15; ++i4) {
                    if (!values3.contains(i4)) {
                        i3 = i4;
                        break;
                    }
                }
                if (i3 > 15) {
                    return -1;
                }
                this.PU.c(s + ":" + s2, (Object)i3);
                return i3;
            }
            case 6: {
                if (this.PT.cG(s + ":" + s2)) {
                    return this.PT.cN(s + ":" + s2);
                }
                final Collection<Object> values4 = this.PT.cJ("").values();
                int i5 = 0;
                for (int i6 = 1008; i6 < 1136; ++i6) {
                    if (!values4.contains(i6)) {
                        i5 = i6;
                        break;
                    }
                }
                if (i5 > 1136) {
                    return -1;
                }
                this.PT.c(s + ":" + s2, (Object)i5);
                return i5;
            }
            default: {
                return -1;
            }
        }
    }
    
    public int a(final Material material, final String s, final String s2) {
        final String string = material.toString();
        final int h = this.H(material);
        final String s3 = string + this.PP.oY() + s + ":" + s2;
        if (!this.PP.cG(string)) {
            this.PP.c(s3, h);
            return h;
        }
        if (this.PP.cG(s3)) {
            return this.PP.cN(s3);
        }
        final List<Integer> cl = this.PP.cL(string);
        if (cl == null || cl.size() == 0) {
            this.PP.c(s3, h);
            return h;
        }
        Collections.sort((List<Comparable>)cl);
        int n = 0;
        int i = cl.get(n);
        if (i < h) {
            for (int j = 0; j < cl.size(); ++j) {
                final Integer n2 = cl.get(j);
                if (n2 > h) {
                    i = n2;
                    n = j;
                    break;
                }
            }
        }
        while (n < cl.size() && cl.get(n) == i) {
            ++i;
            ++n;
        }
        this.PP.c(s3, i);
        return i;
    }
    
    private int H(final Material material) {
        return Main.Aw.l("resource-pack.items.CustomModelData-starting-value." + material, Main.Aw.l("resource-pack.items.CustomModelData-starting-value.ALL", 100000));
    }
    
    public int a(final Material material, final String s, final String s2, final int n) {
        final String s3 = material.toString() + this.PP.oY() + s + ":" + s2;
        if (this.PP.cG(material.toString())) {
            if (this.PP.cG(s3)) {
                return this.PP.cN(s3);
            }
            final Map map = this.PP.cJ(material.toString()).entrySet().stream().sorted((Comparator<? super Object>)Map.Entry.comparingByValue(Collections.reverseOrder())).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue, (o, p1) -> o, LinkedHashMap::new));
            if (map.containsValue(n)) {
                ru.dU("Cannot set model_id for item " + ChatColor.AQUA + s + ":" + s2 + " " + ChatColor.RED + "Another item is already using model_id " + ChatColor.AQUA + n + " " + ChatColor.YELLOW + rL.a((Map<Object, Integer>)map, n));
                ru.dU("If '" + rL.a((Map<Object, Integer>)map, n) + "' doesn't exists anymore you can run '/iacleancache items' command and then '/iareload'.");
                return -1;
            }
        }
        this.PP.c(s3, n);
        this.PP.fT();
        return n;
    }
    
    public int ng() {
        return this.PQ.oX().size();
    }
    
    public int nh() {
        return this.PR.oX().size();
    }
    
    public int ni() {
        return this.PS.oX().size();
    }
    
    public int nj() {
        return this.PU.oX().size();
    }
    
    public int nk() {
        return this.PT.oX().size();
    }
    
    public int nl() {
        return this.PW;
    }
    
    public int nm() {
        return this.PX;
    }
    
    public int nn() {
        return this.PY;
    }
    
    public int no() {
        return this.PZ;
    }
    
    public int np() {
        return this.Qa;
    }
    
    public int j(final CommandSender commandSender) {
        final rd pp = this.PP;
        int n = 0;
        int n2 = 0;
        final HashMap hashMap = new HashMap();
        for (String s : pp.oX()) {
            for (String s2 : pp.cI(s)) {
                final String s3 = s + pp.oY() + s2;
                final eL n3 = G.k().n(s2);
                if (n3 == null) {
                    hashMap.computeIfAbsent(s.toLowerCase(), p0 -> new ArrayList()).add(pp.cM(s3));
                    ru.dT(ChatColor.YELLOW + "Removed unused item " + s2 + " (" + s + ") with id " + pp.cN(s3) + " from " + pp.oV());
                    pp.c(s3, null);
                    if (s2.startsWith("__manually_handled")) {
                        continue;
                    }
                    ++n;
                }
                else {
                    final int cn = n3.gQ().cN("items." + n3.getId() + ".resource.model_id");
                    if (cn == 0 || cn == pp.cN(s3)) {
                        continue;
                    }
                    hashMap.computeIfAbsent(s.toLowerCase(), p0 -> new ArrayList()).add(pp.cM(s3));
                    ru.dT(ChatColor.YELLOW + "Updated outdated item " + s2 + " (" + s + ") with id in cache " + pp.cN(s3) + " (model_id in config " + cn + ") from " + pp.oV());
                    pp.c(s3, null);
                    ++n2;
                }
            }
        }
        pp.fT();
        ru.i(commandSender, "Removed " + n + " unused items from cache. Check console for more info.");
        ru.i(commandSender, "Updated " + n2 + " outdated items from cache. Check console for more info.");
        return n + n2;
    }
    
    public int nq() {
        return 0 + a(this.PQ, fk.REAL) + a(this.PR, fk.REAL_NOTE) + a(this.PS, fk.REAL_TRANSPARENT) + a(this.PT, fk.REAL_WIRE);
    }
    
    private static int a(final rd rd, final fk fk) {
        int n = 0;
        for (String s : rd.oX()) {
            final eL n2 = G.k().n(s);
            if (n2 != null && n2 instanceof eJ && ((eJ)n2).vw == fk) {
                continue;
            }
            ru.dT(ChatColor.YELLOW + "Removed unused block " + s + " with id " + rd.cN(s) + " from " + rd.oV());
            rd.c(s, null);
            ++n;
        }
        rd.fT();
        return n;
    }
    
    public void e(final Integer n, final String s) {
        this.PV.put(n, s);
    }
    
    public void nr() {
        this.PV.clear();
    }
}
