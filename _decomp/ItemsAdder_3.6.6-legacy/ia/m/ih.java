// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.ListIterator;
import org.bukkit.Bukkit;
import java.util.Collections;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import fr.mrmicky.fastinv.FastInv;
import org.bukkit.entity.Player;
import java.util.regex.Pattern;
import org.apache.commons.io.FilenameUtils;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import java.util.UUID;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.LinkedList;
import org.bukkit.plugin.Plugin;

public class iH
{
    final Plugin DZ;
    final G Ea;
    static final int Eb = 45;
    final LinkedList<iI> Ec;
    final Map<String, iI> Ed;
    public final LinkedHashMap<String, iJ> Ee;
    String nH;
    final String Ef;
    public static aS Eg;
    final iK Eh;
    public final HashMap<UUID, Integer> Ei;
    int Ej;
    
    public iH(final Plugin dz, final G ea, final iK eh) {
        this.Ec = new LinkedList<iI>();
        this.Ed = new HashMap<String, iI>();
        this.Ee = new LinkedHashMap<String, iJ>();
        this.Ei = new HashMap<UUID, Integer>();
        this.DZ = dz;
        this.Ea = ea;
        this.Eh = eh;
        this.nH = Main.Ax.dR("ia-title-menu-categories");
        this.Ef = eh.EU.cT("settings.category_view.title_color") + Main.Ax.dR("ia-search-results");
        final int cn = eh.EU.cN("settings.categories_view.title_position_pixels");
        final int cn2 = eh.EU.cN("settings.categories_view.font_image.x_position_pixels");
        this.nH = eh.EU.cT("settings.categories_view.title_color") + this.nH;
        if (iH.Eg == null) {
            ru.dU(ChatColor.RED + "GUI error: can't find font_image. Check ia_gui.yml, attribute: " + ChatColor.AQUA + "settings.categories_view.font_image.name");
        }
        else {
            this.nH = ChatColor.WHITE + aW.c(iH.Eg.dg(), cn2) + aW.c(this.nH, -iH.Eg.getWidth() + cn);
        }
    }
    
    public iI bG(final String s) {
        return this.Ed.get(s);
    }
    
    public LinkedList<iI> jp() {
        return this.Ec;
    }
    
    public List<String> jq() {
        return new ArrayList<String>(this.Ed.keySet());
    }
    
    public void jr() {
        for (eL el : this.Ea.aq.values()) {
            if (el == null) {
                if (!Main.Aw.cP("debug.items.log-items-loading")) {
                    continue;
                }
                ru.dT(ChatColor.YELLOW + "Item '" + ChatColor.AQUA + el.getNamespacedID() + ChatColor.YELLOW + " 'not found for ia_gui.yml");
            }
            else {
                if (!el.gQ().a("items." + el.getId() + ".show_in_ia_gui", Boolean.valueOf(true))) {
                    continue;
                }
                this.Ee.put(el.getNamespacedID(), new iJ(this.Eh, this, el, el.gQ().a("items." + el.getId() + ".click_in_ia_gui", Boolean.valueOf(true))));
            }
        }
    }
    
    public void js() {
        final Iterator<Map.Entry<String, iJ>> iterator = this.Ee.entrySet().iterator();
        while (iterator.hasNext()) {
            ((Map.Entry<K, iJ>)iterator.next()).getValue().js();
        }
    }
    
    public void jt() {
        int n = 0;
        for (String s : this.Eh.EU.cI("categories")) {
            final String s2 = "categories." + s;
            if (!this.Eh.EU.a(s2 + ".enabled", Boolean.valueOf(true))) {
                continue;
            }
            final String cm = this.Eh.EU.cM(s2 + ".icon");
            final ItemStack z = this.Ea.z(cm);
            final String c = this.Eh.EU.C(s2 + ".name", "");
            String s3;
            if (G.k().bP.O(c)) {
                s3 = G.k().bP.M(c);
            }
            else {
                s3 = rL.f(c);
            }
            final String c2 = this.Eh.EU.C(s2 + ".title", s3);
            String s4;
            if (G.k().bP.O(s3)) {
                s4 = G.k().bP.M(c2);
            }
            else {
                s4 = rL.f(c2);
            }
            final iI e = new iI(this, z, s3, s4, cm, this.Eh.EU.oV());
            e.az(this.Eh.EU.B(s2 + ".permission", (String)null));
            if (this.Eh.EU.cP(s2 + ".show_all_items")) {
                e.Es.addAll(this.Ee.values());
                e.R(true);
            }
            else {
                for (String s5 : this.Eh.EU.cW(s2 + ".items")) {
                    final eL n2 = this.Ea.n(s5);
                    if (n2 == null) {
                        if (!Main.Aw.cP("debug.items.log-items-loading")) {
                            continue;
                        }
                        ru.dT(ChatColor.YELLOW + "Item '" + ChatColor.AQUA + s5 + ChatColor.YELLOW + " 'not found for ia_gui.yml");
                    }
                    else {
                        e.a(n2.getNamespacedID(), this.Ee.get(n2.getNamespacedID()));
                    }
                }
            }
            if (this.Eh.EU.cG(s2 + ".hide_items")) {
                for (String s6 : this.Eh.EU.cW(s2 + ".hide_items")) {
                    final eL n3 = G.k().n(s6);
                    if (n3 != null) {
                        e.bH(n3.getNamespacedID());
                    }
                    else {
                        if (!Main.Aw.cP("debug.items.log-items-loading")) {
                            continue;
                        }
                        ru.dT(ChatColor.YELLOW + "Item '" + ChatColor.AQUA + s6 + ChatColor.YELLOW + " 'not found for ia_gui.yml");
                    }
                }
            }
            this.Ec.add(e);
            this.Ed.put(s, e);
            ++n;
        }
        if (Main.AC && Main.Aw.cP("debug.categories.log-file-loaded")) {
            ru.dT(ChatColor.GREEN + "Loaded " + n + " categories from (" + this.Eh.EU.oV());
        }
    }
    
    public void ju() {
        for (rd rd : G.k().p()) {
            if (!rd.cG("categories")) {
                continue;
            }
            int n = 0;
            for (String s : rd.cI("categories")) {
                final String s2 = "categories." + s;
                iI e = null;
                if (!this.Ed.containsKey(s)) {
                    if (!rd.a(s2 + ".enabled", Boolean.valueOf(true))) {
                        continue;
                    }
                    final String b = rd.B(s2 + ".icon", (String)null);
                    final ItemStack z = this.Ea.z(b);
                    final String c = rd.C(s2 + ".name", "");
                    String s3;
                    if (G.k().bP.O(c)) {
                        s3 = G.k().bP.M(c);
                    }
                    else {
                        s3 = rL.f(c);
                    }
                    final String c2 = rd.C(s2 + ".title", s3);
                    String s4;
                    if (G.k().bP.O(s3)) {
                        s4 = G.k().bP.M(c2);
                    }
                    else {
                        s4 = rL.f(c2);
                    }
                    e = new iI(this, z, s3, s4, b, rd.oV());
                    e.az(rd.B(s2 + ".permission", (String)null));
                    e.h(rd.B(s2 + ".font_image.name", (String)null), rd.l(s2 + ".font_image.x_position_pixels", -1));
                    e.B(rd.l(s2 + ".title_position_pixels", -1));
                    this.Ec.add(e);
                    this.Ed.put(s, e);
                    ++n;
                }
                else if (rd.a(s2 + ".skip_if_already", Boolean.valueOf(false))) {
                    if (Main.Aw.cP("debug.categories.log-single-skip")) {
                        ru.dT(ChatColor.YELLOW + "Category '" + s + "' already exists. Skipped because skip_if_already=true (" + rd.oV());
                        continue;
                    }
                    continue;
                }
                else {
                    e = this.Ed.get(s);
                    if (!e.jy()) {
                        e.ac(this.Ea.z(rd.B(s2 + ".icon", (String)null)));
                    }
                    if (Main.Aw.cP("debug.categories.log-single-loaded-overwrite")) {
                        ru.dT(ChatColor.GREEN + "Category '" + s + "' already exists. Adding items to it (" + rd.oV());
                    }
                }
                for (String regex : rd.cW(s2 + ".items")) {
                    if (regex.startsWith("*") || regex.endsWith("*")) {
                        final Iterator<Map.Entry<String, eL>> iterator4 = this.Ea.aq.entrySet().iterator();
                        while (iterator4.hasNext()) {
                            final eL el = ((Map.Entry<K, eL>)iterator4.next()).getValue();
                            if (FilenameUtils.wildcardMatch(el.uz, regex)) {
                                if (e.bI(el.getNamespacedID())) {
                                    continue;
                                }
                                e.a(el.getNamespacedID(), this.Ee.get(el.getNamespacedID()));
                            }
                        }
                    }
                    else if (rL.ek(regex)) {
                        final Pattern compile = Pattern.compile(regex);
                        final Iterator<Map.Entry<String, eL>> iterator5 = this.Ea.aq.entrySet().iterator();
                        while (iterator5.hasNext()) {
                            final eL el2 = ((Map.Entry<K, eL>)iterator5.next()).getValue();
                            if (compile.matcher(el2.uz).matches()) {
                                if (e.bI(el2.getNamespacedID())) {
                                    continue;
                                }
                                e.a(el2.getNamespacedID(), this.Ee.get(el2.getNamespacedID()));
                            }
                        }
                    }
                    else {
                        final eL n2 = this.Ea.n(regex);
                        if (n2 == null) {
                            if (!Main.Aw.cP("debug.items.log-items-loading")) {
                                continue;
                            }
                            ru.dT(ChatColor.YELLOW + "Item '" + ChatColor.AQUA + regex + ChatColor.YELLOW + " 'not found for ia_gui.yml");
                        }
                        else {
                            if (e.bI(n2.getNamespacedID())) {
                                continue;
                            }
                            e.a(n2.getNamespacedID(), this.Ee.get(n2.getNamespacedID()));
                        }
                    }
                }
                if (rd.cG(s2 + ".hide_items")) {
                    final Iterator<String> iterator6 = rd.cW(s2 + ".hide_items").iterator();
                    while (iterator6.hasNext()) {
                        e.bH(iterator6.next());
                    }
                }
                if (Main.Aw.cP("debug.other.log-ia-gui-category-loading")) {
                    ru.dT(ChatColor.GREEN + "Loaded category '" + s + "' (" + rd.oV());
                }
            }
            if (!Main.AC || !Main.Aw.a("debug.categories.log-file-loaded", false)) {
                continue;
            }
            ru.dT(ChatColor.GREEN + "Loaded " + ChatColor.AQUA + n + ChatColor.YELLOW + " categories (" + rd.oV());
        }
        if (Main.Aw.cP("debug.categories.log-icon-failed-load")) {
            for (iI ii : this.Ec) {
                if (!ii.jy()) {
                    ru.dV("Failed to find icon '" + ii.Ex + "' for category '" + ii.hG + "'. File: " + ii.Ey);
                }
                ii.Ex = null;
                ii.Ey = null;
            }
        }
    }
    
    public void jv() {
        if (Main.Aw.a("debug.categories.log-total-loaded", false)) {
            ru.dT(ChatColor.GREEN + "[Init] Loaded " + ChatColor.AQUA + this.Ec.size() + ChatColor.YELLOW + " categories");
        }
    }
    
    public void aG(final Player player) {
        int intValue;
        if (!this.Ei.containsKey(player.getUniqueId())) {
            this.Ei.put(player.getUniqueId(), 0);
            intValue = 0;
        }
        else {
            intValue = this.Ei.get(player.getUniqueId());
        }
        final int n = intValue * 45;
        this.Ej = rL.b((float)this.Ec.size(), 45.0f);
        final FastInv fastInv = new FastInv(54, this.nH);
        for (int n2 = n; n2 < n + 45 && n2 < this.Ec.size(); ++n2) {
            if (this.Ec.get(n2).getPermission() == null || player.hasPermission(this.Ec.get(n2).getPermission())) {
                this.Ec.get(n2).jz();
                fastInv.addItem(this.Ec.get(n2).jB(), inventoryClickEvent -> this.Ec.get(index).h((Player)inventoryClickEvent.getWhoClicked(), (boolean)(0 != 0)));
            }
        }
        if (a.as(player)) {
            fastInv.setItem(49, iK.Fb, p1 -> this.aJ(player2));
        }
        if (intValue > 0) {
            fastInv.setItem(52, iK.EZ, p1 -> {
                this.aH(player3);
                this.aG(player3);
                return;
            });
        }
        if (intValue + 1 < this.Ej) {
            fastInv.setItem(53, iK.Fa, p1 -> {
                this.aI(player4);
                this.aG(player4);
                return;
            });
        }
        fastInv.open(player);
    }
    
    void aH(final Player player) {
        if (this.Ei.containsKey(player.getUniqueId())) {
            final int intValue = this.Ei.get(player.getUniqueId());
            if (intValue - 1 >= 0) {
                this.Ei.put(player.getUniqueId(), intValue - 1);
            }
        }
        else {
            this.Ei.put(player.getUniqueId(), 0);
        }
    }
    
    void aI(final Player player) {
        if (this.Ei.containsKey(player.getUniqueId())) {
            final int intValue = this.Ei.get(player.getUniqueId());
            if (intValue * 45 < this.Ec.size() - 1) {
                this.Ei.put(player.getUniqueId(), intValue + 1);
            }
        }
        else {
            this.Ei.put(player.getUniqueId(), 0);
        }
    }
    
    public List<iJ> b(String lowerCase, final Player player) {
        lowerCase = lowerCase.toLowerCase();
        final boolean at = a.at(player);
        final ArrayList list = new ArrayList();
        for (final Map.Entry<K, iJ> entry : this.Ee.entrySet()) {
            try {
                final eL jd = entry.getValue().jD();
                if (!jd.getNamespacedID().toLowerCase().contains(lowerCase) && !ChatColor.stripColor(jd.getItemMeta().getDisplayName().toLowerCase()).contains(lowerCase)) {
                    continue;
                }
                final String gu = jd.gU();
                if ((gu != null || !at) && !a.a((HumanEntity)player, gu)) {
                    continue;
                }
                list.add(entry.getValue());
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        return list;
    }
    
    public void aJ(final Player player) {
        Main.iU().Az.a(player, Collections.singletonList("")).jE().a((player2, array) -> {
            final StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                sb.append(array[i]);
            }
            final iI ii = new iI(this, null, this.Ef, this.Ef, null, null);
            ii.az(null);
            ii.Es.addAll(this.b(sb.toString(), player2));
            Bukkit.getScheduler().runTaskLater(this.DZ, () -> ii2.h(player3, false), 0L);
            return true;
        }).jF();
    }
    
    public void jw() {
        final ArrayList c = new ArrayList();
        final ListIterator<Object> listIterator = this.Ec.listIterator();
        while (listIterator.hasNext()) {
            final iI ii = listIterator.next();
            if (ii.jA()) {
                c.add(ii);
                listIterator.remove();
            }
        }
        this.Ec.addAll(c);
    }
}
