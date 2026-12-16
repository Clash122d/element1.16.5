// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.md_5.bungee.api.chat.TranslatableComponent;
import net.md_5.bungee.api.chat.TextComponent;
import java.util.Optional;
import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import java.util.Set;
import java.util.ArrayList;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.List;

public class iO
{
    final G Fq;
    final eL Fr;
    public final List<String> Fs;
    public final List<String> Ft;
    public final List<String> Fu;
    public final List<String> Fv;
    public final List<String> Fw;
    public final List<BaseComponent[]> Fx;
    public final List<String> Fy;
    public final List<BaseComponent[]> Fz;
    public final List<String> FA;
    public final List<String> FB;
    static final /* synthetic */ boolean FC;
    
    public iO(final G fq, final eL fr) {
        this.Fq = fq;
        this.Fr = fr;
        this.Fs = new ArrayList<String>();
        this.Ft = new ArrayList<String>();
        this.Fu = new ArrayList<String>();
        this.Fv = new ArrayList<String>();
        this.Fw = new ArrayList<String>();
        this.Fx = new ArrayList<BaseComponent[]>();
        this.Fy = new ArrayList<String>();
        this.Fz = new ArrayList<BaseComponent[]>();
        this.FA = new ArrayList<String>();
        this.FB = new ArrayList<String>();
        this.jG();
    }
    
    private static String[] i(final String s, int n) {
        --n;
        return s.replaceAll("((?:\\w+\\s){" + n + "}\\w+)(\\s)", "$1\n").split("\n");
    }
    
    private String[] a(final Set set, final int n) {
        final String[] i = i(set.toString().replace("[", "").replace("]", "").replace(",", ""), n);
        for (int j = 0; j < i.length; ++j) {
            i[j] = i[j].replace(" ", ", ");
        }
        return i;
    }
    
    public void jG() {
        int n = 0;
        for (gI gi : this.Fq.bK) {
            final List list = gi.zR.get(this.Fr.uA);
            if (list == null) {
                continue;
            }
            for (gJ gj : list) {
                if (n == 0) {
                    this.Fs.add(Main.Ax.dR("worlds"));
                }
                n = 1;
                this.Fs.add(ChatColor.AQUA + gi.zk.getName());
                this.Fs.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + gj.zz));
                this.Fs.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + gj.zw));
                this.Fs.add(Main.Ax.dR("min-height").replace((CharSequence)"{value}", "" + gj.zy));
                this.Fs.add(Main.Ax.dR("max-height").replace((CharSequence)"{value}", "" + gj.zx));
                if (!gj.zA.isEmpty()) {
                    this.Fs.add(Main.Ax.dR("biome"));
                    final String[] a = this.a(gj.zA, 3);
                    for (int length = a.length, i = 0; i < length; ++i) {
                        this.Fs.add(ChatColor.GRAY + "     " + a[i]);
                    }
                }
            }
        }
        for (gE ge : this.Fq.bM) {
            final List list2 = ge.zG.get(this.Fr.uA);
            if (list2 == null) {
                continue;
            }
            for (gF gf : list2) {
                if (n == 0) {
                    this.Ft.add(Main.Ax.dR("worlds"));
                }
                n = 1;
                this.Ft.add(ChatColor.AQUA + ge.zE.getName());
                this.Ft.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + gf.zz));
                this.Ft.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + gf.zw));
                this.Ft.add(Main.Ax.dR("min-height").replace((CharSequence)"{value}", "" + gf.zy));
                this.Ft.add(Main.Ax.dR("max-height").replace((CharSequence)"{value}", "" + gf.zx));
                if (!gf.zA.isEmpty()) {
                    this.Ft.add(Main.Ax.dR("biome"));
                    final String[] a2 = this.a(gf.zA, 3);
                    for (int length2 = a2.length, j = 0; j < length2; ++j) {
                        this.Ft.add(ChatColor.GRAY + "     " + a2[j]);
                    }
                }
            }
        }
        for (gG gg : this.Fq.bL) {
            for (gH gh : gg.zl) {
                if (this.Fr.g(gh.zN) || this.Fr.g(gh.zO)) {
                    if (n == 0) {
                        this.Fu.add(Main.Ax.dR("worlds"));
                    }
                    n = 1;
                    this.Fu.add(ChatColor.AQUA + gg.zk.getName());
                    this.Fu.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + gh.zz));
                    this.Fu.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + gh.zw));
                    this.Fu.add(Main.Ax.dR("min-height").replace((CharSequence)"{value}", "" + gh.zy));
                    this.Fu.add(Main.Ax.dR("max-height").replace((CharSequence)"{value}", "" + gh.zx));
                    if (gh.zA.size() <= 0) {
                        continue;
                    }
                    this.Fu.add(Main.Ax.dR("biome"));
                    final String[] a3 = this.a(gh.zA, 3);
                    for (int length3 = a3.length, k = 0; k < length3; ++k) {
                        this.Fu.add(ChatColor.GRAY + "     " + a3[k]);
                    }
                }
            }
        }
        for (eZ ez : this.Fq.aw.values()) {
            for (fm fm : ez.vy) {
                if (fm.hK() && this.Fr.g(fm.hJ())) {
                    this.Fv.add(ChatColor.AQUA + ez.getItemMeta().getDisplayName());
                    this.Fv.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + fm.hI()));
                    if (fm.hG() == fm.hH()) {
                        this.Fv.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + fm.hG()));
                    }
                    else {
                        this.Fv.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", fm.hG() + "-" + fm.hH()));
                    }
                }
            }
        }
        final Iterator<Map.Entry<Material, List<fH>>> iterator9 = this.Fq.aY.xa.entrySet().iterator();
        while (iterator9.hasNext()) {
            for (fH fh : ((Map.Entry<K, List>)iterator9.next()).getValue()) {
                for (fm fm2 : fh.hl()) {
                    if (fm2.hK() && this.Fr.g(fm2.hJ())) {
                        if (iY.FY) {
                            this.Fy.add(ChatColor.AQUA + "TRANSLATE_" + rm.af(fh.ig()));
                        }
                        else {
                            this.Fy.add(ChatColor.AQUA + rm.ae(fh.ig()));
                        }
                        if (fh.hV().size() > 0) {
                            this.Fy.add(Main.Ax.dR("biome"));
                            final String[] a4 = this.a(fh.hV(), 3);
                            for (int length4 = a4.length, l = 0; l < length4; ++l) {
                                this.Fy.add(ChatColor.GRAY + "     " + a4[l]);
                            }
                        }
                        this.Fy.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + fm2.hI()));
                        if (fm2.hG() == fm2.hH()) {
                            this.Fy.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + fm2.hG()));
                        }
                        else {
                            this.Fy.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", fm2.hG() + "-" + fm2.hH()));
                        }
                    }
                }
            }
        }
        final Iterator<Map.Entry<eJ, List<fy>>> iterator12 = this.Fq.aY.xb.entrySet().iterator();
        while (iterator12.hasNext()) {
            for (fy fy : ((Map.Entry<K, List>)iterator12.next()).getValue()) {
                for (fm fm3 : fy.hl()) {
                    if (fm3.hK() && this.Fr.g(fm3.hJ())) {
                        this.Fy.add(ChatColor.AQUA + fy.eW().getItemMeta().getDisplayName());
                        if (fy.hV().size() > 0) {
                            this.Fy.add(Main.Ax.dR("biome"));
                            final String[] a5 = this.a(fy.hV(), 3);
                            for (int length5 = a5.length, n2 = 0; n2 < length5; ++n2) {
                                this.Fy.add(ChatColor.GRAY + "     " + a5[n2]);
                            }
                        }
                        this.Fy.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + fm3.hI()));
                        if (fm3.hG() == fm3.hH()) {
                            this.Fy.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", "" + fm3.hG()));
                        }
                        else {
                            this.Fy.add(Main.Ax.dR("amount").replace((CharSequence)"{value}", fm3.hG() + "-" + fm3.hH()));
                        }
                    }
                }
            }
        }
        for (fz fz : this.Fq.aY.xc) {
            for (fm fm4 : fz.hl()) {
                if (fm4.hK() && this.Fr.g(fm4.hJ())) {
                    if (fz.hV().size() > 0) {
                        this.FA.add(Main.Ax.dR("biome"));
                        final String[] a6 = this.a(fz.hV(), 3);
                        for (int length6 = a6.length, n3 = 0; n3 < length6; ++n3) {
                            this.FA.add(ChatColor.GRAY + "     " + a6[n3]);
                        }
                    }
                    this.FA.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + fm4.hI()));
                }
            }
        }
        final Iterator<Map.Entry<EntityType, List<fD>>> iterator17 = this.Fq.aY.xd.entrySet().iterator();
        while (iterator17.hasNext()) {
            for (fD fd : ((Map.Entry<K, List>)iterator17.next()).getValue()) {
                for (fm fm5 : fd.hl()) {
                    if (fm5.hK() && this.Fr.g(fm5.hJ())) {
                        final Optional<fC> bo = fd.bo("ItemsAdderMob");
                        final Optional<fC> bo2 = fd.bo("ItemsAdderEntity");
                        boolean b = false;
                        if (bo.isPresent()) {
                            final eL n4 = G.k().n((String)bo.get().hW());
                            if (n4 != null) {
                                this.Fw.add(ChatColor.AQUA + ChatColor.stripColor(n4.getDisplayName()));
                                b = true;
                            }
                        }
                        else if (bo2.isPresent() && ad.X()) {
                            final ai p = ad.Y().P((String)bo2.get().hW());
                            if (p != null) {
                                this.Fw.add(ChatColor.AQUA + ChatColor.stripColor(p.getDisplayName()));
                                b = true;
                            }
                        }
                        if (!b) {
                            this.a(fd);
                        }
                        if (fd.hV().size() > 0) {
                            this.Fw.add(Main.Ax.dR("biome"));
                            final String[] a7 = this.a(fd.hV(), 3);
                            for (int length7 = a7.length, n5 = 0; n5 < length7; ++n5) {
                                this.Fw.add(ChatColor.GRAY + "     " + a7[n5]);
                            }
                        }
                        this.Fw.add(Main.Ax.dR("chance").replace((CharSequence)"{value}", "" + fm5.hI()));
                        for (fF ff : fd.ic()) {
                            this.Fw.add(Main.Ax.dR("nbt-rule").replace((CharSequence)"{rule}", ff.ie()).replace((CharSequence)"{value}", "" + ff.if()));
                        }
                    }
                }
            }
        }
        if (this.Fr.uu.aJ("vehicle")) {
            final bR br = (bR)this.Fr.uu.aK("vehicle");
            if (!iO.FC && br == null) {
                throw new AssertionError();
            }
            for (da da : br.nV) {
                if (da.itemStack.hasItemMeta()) {
                    this.FB.add(Main.Ax.dR("fuel-item").replace("{type}", ChatColor.stripColor(da.itemStack.getItemMeta().getDisplayName())).replace((CharSequence)"{amount}", "" + da.qI));
                }
                else {
                    this.FB.add(Main.Ax.dR("fuel-item").replace("{type}", rm.a(da.itemStack, ChatColor.GRAY)).replace((CharSequence)"{amount}", "" + da.qI));
                }
            }
        }
        if (iY.FY) {
            this.a(this.Fy, this.Fz);
            this.a(this.Fw, this.Fx);
        }
    }
    
    private void a(final fD fd) {
        if (iY.FY) {
            this.Fw.add(ChatColor.AQUA + "TRANSLATE_" + rf.g(fd.getType()));
        }
        else {
            this.Fw.add(ChatColor.AQUA + rf.f(fd.getType()));
        }
    }
    
    private void a(final List<String> list, final List<BaseComponent[]> list2) {
        for (final String s : list) {
            if (s.contains("TRANSLATE_")) {
                final String replace = ChatColor.stripColor(s).replace("TRANSLATE_", "");
                final BaseComponent[] fromLegacyText = TextComponent.fromLegacyText(s);
                (fromLegacyText[0] = (BaseComponent)new TranslatableComponent(replace, new Object[0])).setColor(fromLegacyText[0].getColor());
                fromLegacyText[0].setItalic(Boolean.valueOf(false));
                list2.add(fromLegacyText);
            }
            else {
                final BaseComponent[] fromLegacyText2 = TextComponent.fromLegacyText(s);
                for (int i = 0; i < fromLegacyText2.length; ++i) {
                    fromLegacyText2[i].setItalic(Boolean.valueOf(false));
                }
                list2.add(fromLegacyText2);
            }
        }
        if (list.size() > 0) {
            list.clear();
            list.add("dummy");
        }
    }
    
    static {
        FC = !iO.class.desiredAssertionStatus();
    }
}
