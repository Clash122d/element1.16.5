// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.nio.file.Path;
import java.util.stream.Stream;
import java.io.IOException;
import org.apache.commons.io.FilenameUtils;
import java.nio.file.Files;
import java.nio.file.FileVisitOption;
import java.util.Collections;
import org.apache.commons.io.FileUtils;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.Chunk;
import dev.lone.itemsadder.Core.OtherPlugins.mmoitems.MmoItemsHook;
import java.util.LinkedList;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.BlockFace;
import java.util.function.Consumer;
import java.util.Set;
import dev.lone.itemsadder.api.Events.ItemsAdderPackCompressedEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Color;
import org.bukkit.configuration.ConfigurationSection;
import java.util.logging.Level;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.ItemsAdderFirstLoadEvent;
import dev.lone.LoneLibs.Metrics$CustomChart;
import dev.lone.LoneLibs.Metrics$SimplePie;
import org.apache.commons.lang.reflect.FieldUtils;
import dev.lone.LoneLibs.Metrics;
import org.bukkit.ChatColor;
import lonelibs.dev.lone.fastnbt.nms.Version;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import java.util.Iterator;
import fr.mrmicky.fastinv.FastInvManager;
import java.util.Map;
import java.util.Collection;
import dev.lone.itemsadder.Main;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.google.gson.GsonBuilder;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.ArrayList;
import com.google.common.cache.Cache;
import dev.lone.itemsadder.api.ItemsAdder$Advanced$InjectedItemModifier;
import java.util.HashSet;
import java.util.LinkedHashSet;
import org.bukkit.Material;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.io.File;
import java.util.List;
import org.bukkit.plugin.Plugin;
import com.google.gson.Gson;

public class G
{
    @Deprecated
    public static Gson W;
    static G X;
    final Plugin Y;
    public static final String Z;
    public static final String aa;
    public static final String ab = "generated.zip";
    public static final String ac;
    public static final String ad;
    public static final String ae;
    public static final String af;
    public static final String ag;
    public static final String ah;
    public static final String ai = "__manually_handled";
    public static final char aj = '~';
    public volatile boolean ak;
    public volatile boolean al;
    public List<File> am;
    public List<File> an;
    public List<File> ao;
    public boolean ap;
    public LinkedHashMap<String, eL> aq;
    public LinkedHashMap<Integer, eL> ar;
    public LinkedHashMap<String, eL> as;
    public LinkedHashMap<String, eL> at;
    public LinkedHashMap<String, eL> au;
    public LinkedHashMap<eQ, HashMap<Integer, eL>> av;
    public LinkedHashMap<String, eZ> aw;
    public HashMap<Integer, fa> ax;
    public HashMap<String, fa> ay;
    public HashMap<String, HashMap<String, eL>> az;
    public HashMap<Material, List<eL>> aA;
    public HashMap<Material, HashMap<String, eL>> aB;
    public HashMap<String, HashMap<String, eL>> aC;
    public HashMap<String, List<String>> aD;
    public HashMap<String, List<String>> aE;
    public final LinkedHashSet<eJ> aF;
    public LinkedHashMap<String, eJ> aG;
    public LinkedHashMap<Integer, eJ> aH;
    public final HashSet<String> aI;
    public List<eJ> aJ;
    public HashMap<String, fo> aK;
    public HashMap<String, fo> aL;
    public HashMap<String, fo> aM;
    public HashMap<String, List<ItemsAdder$Advanced$InjectedItemModifier>> aN;
    public List<ItemsAdder$Advanced$InjectedItemModifier> aO;
    private static int aP;
    private static int aQ;
    private static int aR;
    private final Cache<String, rd> aS;
    public aR aT;
    public aU aU;
    public N aV;
    public bp aW;
    public cY aX;
    public fv aY;
    public dt aZ;
    public qf ba;
    public es bb;
    public et bc;
    public eu bd;
    public ew be;
    public ex bf;
    public er bg;
    public eA bh;
    public cf bi;
    public cv bj;
    public bV bk;
    public bW bl;
    public bX bm;
    public bY bn;
    public cc bo;
    public cl bp;
    public co bq;
    public bU br;
    public cp bs;
    public cb bt;
    public cn bu;
    public ca bv;
    public bZ bw;
    public ck bx;
    public cQ by;
    public J bz;
    public cC bA;
    public cF bB;
    public fO bC;
    public ge bD;
    public fX bE;
    public gw bF;
    public fU bG;
    public gm bH;
    public gq bI;
    public iB bJ;
    public ArrayList<gI> bK;
    public ArrayList<gG> bL;
    public ArrayList<gE> bM;
    public ArrayList<gy> bN;
    public final HashMap<String, String> bO;
    public final ab bP;
    public final fJ bQ;
    public iK bR;
    public hE bS;
    public hF bT;
    public hK bU;
    public hx bV;
    fK bW;
    W bX;
    
    private G(final Plugin y) {
        this.am = new ArrayList<File>();
        this.an = new ArrayList<File>();
        this.ao = new ArrayList<File>();
        this.aq = new LinkedHashMap<String, eL>();
        this.ar = new LinkedHashMap<Integer, eL>();
        this.as = new LinkedHashMap<String, eL>();
        this.at = new LinkedHashMap<String, eL>();
        this.au = new LinkedHashMap<String, eL>();
        this.av = new LinkedHashMap<eQ, HashMap<Integer, eL>>();
        this.aw = new LinkedHashMap<String, eZ>();
        this.ax = new HashMap<Integer, fa>();
        this.ay = new HashMap<String, fa>();
        this.az = new HashMap<String, HashMap<String, eL>>();
        this.aA = new HashMap<Material, List<eL>>();
        this.aB = new HashMap<Material, HashMap<String, eL>>();
        this.aC = new HashMap<String, HashMap<String, eL>>();
        this.aD = new HashMap<String, List<String>>();
        this.aE = new HashMap<String, List<String>>();
        this.aF = new LinkedHashSet<eJ>();
        this.aG = new LinkedHashMap<String, eJ>();
        this.aH = new LinkedHashMap<Integer, eJ>();
        this.aI = new HashSet<String>();
        this.aJ = new ArrayList<eJ>();
        this.aK = new HashMap<String, fo>();
        this.aL = new HashMap<String, fo>();
        this.aM = new HashMap<String, fo>();
        this.aN = new HashMap<String, List<ItemsAdder$Advanced$InjectedItemModifier>>();
        this.aO = new ArrayList<ItemsAdder$Advanced$InjectedItemModifier>();
        this.bK = new ArrayList<gI>();
        this.bL = new ArrayList<gG>();
        this.bM = new ArrayList<gE>();
        this.bN = new ArrayList<gy>();
        this.bO = new HashMap<String, String>();
        this.bP = new ab();
        this.bQ = new fJ();
        G.X = this;
        this.Y = y;
        this.aS = (Cache<String, rd>)CacheBuilder.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
        if (!R.cT) {
            G.W = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();
        }
        else {
            G.W = new GsonBuilder().disableHtmlEscaping().create();
        }
        this.a(() -> this.ba.QO.a(null, (CommandSender)Bukkit.getConsoleSender()), false);
        iC.init();
    }
    
    public static G k() {
        return G.X;
    }
    
    public static G a(final Plugin plugin) {
        if (G.X != null) {
            plugin.getLogger().severe("Core already initialized. Use the Core.inst() method instead of Core.inst(plugin).");
            return G.X;
        }
        return G.X = new G(plugin);
    }
    
    public static boolean a(final Block block) {
        final di b = k().b(block);
        if (!b.isCustomBlock(block)) {
            return false;
        }
        final eY ey = (eY)k().n(b.W(block));
        return ey != null && ey.uu.aJ("block_trade_machine");
    }
    
    public static File l() {
        return new File(Main.iU().getDataFolder(), "output");
    }
    
    public static boolean a(final String s, final rd rd) {
        if (s == null) {
            ru.dU("Missing namespace in file: " + rd.oV());
            return false;
        }
        final List<Character> co = pZ.co(s);
        if (co != null) {
            ru.dU("Invalid namespace characters: '" + rL.s(co));
            ru.dU("Do not use special or UPPERCASE characters. File: " + rd.oV());
            pZ.nt();
            return false;
        }
        return true;
    }
    
    public boolean m() {
        return this.ak;
    }
    
    public boolean n() {
        return this.al;
    }
    
    public static Material o() {
        return Material.BARRIER;
    }
    
    public Collection<rd> p() {
        return this.aS.asMap().values();
    }
    
    public Map<String, rd> r() {
        return this.aS.asMap();
    }
    
    public void s() {
        this.a(true);
    }
    
    public void a(final boolean b) {
        rA.m(this.getClass());
        final Iterator<gy> iterator = this.bN.iterator();
        while (iterator.hasNext()) {
            iterator.next().unregister();
        }
        FastInvManager.closeAll();
        if (this.ba != null) {
            this.ba.nJ();
        }
        if (this.aX != null) {
            this.aX.A(b);
        }
        if (this.aV != null) {
            this.aV.g(b);
        }
        if (this.aW != null) {
            this.aW.dS();
        }
        U.a(this.aZ);
        U.a(this.bg);
        U.a(this.bf);
        U.a(this.be);
        U.a(this.bc);
        U.a(this.bb);
        U.a(this.bd);
        U.a(this.bh);
        U.a(this.bj);
        U.a(this.bp);
        U.a(this.bl);
        U.a(this.bm);
        U.a(this.bn);
        U.a(this.bo);
        U.a(this.bs);
        U.a(this.bi);
        U.a(this.bk);
        U.a(this.bq);
        U.a(this.br);
        U.a(this.bt);
        U.a(this.bu);
        U.a(this.bv);
        U.a(this.bw);
        U.a(this.bx);
        if (this.by != null) {
            this.by.unregister();
        }
        U.a(this.bz);
        U.a(this.bA);
        U.a(this.bB);
        U.a(this.bD);
        U.a(this.bE);
        U.a(this.bF);
        U.a(this.bG);
        if (this.aV instanceof U) {
            U.a((U)this.aV);
        }
        U.a(this.aW);
        if (this.aY != null) {
            U.a(this.aY.xe);
        }
        U.a(this.bT);
        U.a(this.bU);
        U.a(this.bV);
    }
    
    public void t() {
        do.rC = false;
        jd.jO().gj();
        this.aq.clear();
        this.as.clear();
        this.ar.clear();
        this.at.clear();
        this.au.clear();
        this.av.clear();
        this.aw.clear();
        this.ax.clear();
        this.ay.clear();
        this.az.clear();
        this.aA.clear();
        this.aB.clear();
        this.aC.clear();
        this.aD.clear();
        this.aE.clear();
        if (this.aT != null) {
            this.aT.t();
        }
        this.aF.clear();
        this.aG.clear();
        this.aI.clear();
        this.aJ.clear();
        this.aK.clear();
        this.aL.clear();
        this.aM.clear();
        if (this.bC != null) {
            this.bC.t();
        }
        if (ia.m.ad.X()) {
            ia.m.ad.Y().ac();
        }
        fh.gj();
        cK.fp().unregister();
    }
    
    public boolean u() {
        return this.aN != null && this.aN.size() > 0;
    }
    
    public void v() {
        this.aO.clear();
        this.aN.clear();
    }
    
    public void b(final Plugin plugin) {
        this.aN.forEach((p1, list) -> list.removeIf(itemsAdder$Advanced$InjectedItemModifier -> plugin2.getName().equals(itemsAdder$Advanced$InjectedItemModifier.owner)));
        this.aO.removeIf(itemsAdder$Advanced$InjectedItemModifier2 -> plugin3.getName().equals(itemsAdder$Advanced$InjectedItemModifier2.owner));
    }
    
    public void a(final Runnable runnable, final boolean b) {
        this.t();
        this.d(false);
        pX.ne().init();
        R.Q();
        if (this.aX == null) {
            this.aX = new cY(this.Y, "/region/");
        }
        if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R2.getVersionId() && !Main.Aw.a("liquids.enabled", true)) {
            ru.dV("(Liquids disabled. If you want to use liquids enable them in config.yml please)");
        }
        this.ba = new qf(this.Y);
        this.aZ = new dt(this.Y, this);
        this.bg = new er(this.Y, this);
        this.bf = new ex(this.Y, this);
        this.be = new ew(this.Y, this);
        this.bc = new et(this.Y, this);
        this.bb = new es(this.Y, this);
        this.bd = new eu(this.Y, this);
        this.bh = new eA(this.Y, this);
        this.bj = new cv(this.Y, this);
        this.bp = new cl(this.Y, this);
        this.bl = new bW(this.Y, this);
        this.bm = new bX(this.Y, this);
        this.bn = new bY(this.Y, this);
        this.bo = new cc(this.Y);
        this.bs = new cp(this.Y, this);
        this.bi = new cf(this.Y);
        this.bk = new bV(this.Y);
        this.bq = new co(this.Y, this);
        this.br = new bU(this.Y, this);
        if (Main.Ab && R.cH) {
            try {
                this.bt = new cb(this.Y);
                this.bu = new cn(this.Y, this);
            }
            catch (final NoClassDefFoundError noClassDefFoundError) {}
        }
        this.bx = new ck(this.Y, this);
        this.by = cQ.fr();
        this.bz = new J(this.Y);
        this.bA = new cC(this.Y, this);
        this.bB = new cF(this.Y, this);
        this.bC = new fO();
        if (R.ef) {
            this.bD = new ge(this.Y, this);
        }
        if (R.eg) {
            this.bE = new fX(this.Y, this);
        }
        if (iY.Gg && R.ei) {
            this.bF = new gw(this.Y, this);
        }
        if (R.eh) {
            this.bG = new fU(this.Y);
        }
        nK.lm();
        if (this.bH == null) {
            this.bH = new gm(this.Y);
        }
        if (this.bI == null) {
            this.bI = new gq(this.Y);
        }
        this.bJ = new iB(this.Y);
        if (R.eD) {
            this.aV = new O(this.Y, this);
        }
        else {
            this.aV = new P(this.Y, this);
        }
        this.aT = new aR(this.Y, this);
        this.aU = new aU(this.Y, this);
        if (this.aW == null) {
            this.aW = new bp(this.Y, this);
        }
        this.aY = new fv(this.Y, this);
        if (Version.isAtLeast(Version.v1_20_4)) {
            if (this.bW == null) {
                this.bW = new fK();
            }
            this.bW.unregister();
            if (R.eA) {
                this.bW.register();
            }
        }
        if (R.eE) {
            if (this.bX == null) {
                (this.bX = new W()).register();
            }
        }
        else if (this.bX != null) {
            this.bX.unregister();
            this.bX = null;
        }
        rA.d(() -> {
            this.al = false;
            try {
                this.b(runnable2, b2);
            }
            catch (final Throwable t) {
                ru.dU("Error loading the plugin, something is not configured right or an exception occured. More detail:");
                t.printStackTrace();
                this.al = true;
            }
        });
    }
    
    public static void a(final Runnable runnable) {
        if (R.cA) {
            runnable.run();
        }
        else {
            rA.c(runnable);
        }
    }
    
    private void b(final Runnable runnable, final boolean b) {
        this.ak = false;
        final rT rt = new rT();
        final I i = new I();
        i.D("extract-internal-files");
        if (R.dD) {
            qd.nu();
        }
        if (R.df) {
            ru.dT(ChatColor.AQUA + "[Init] Loading content...");
        }
        i.D("contents-cache");
        this.d(true);
        i.D("find-files");
        if (R.df) {
            ru.dT(ChatColor.AQUA + "[Init] Loading YML files...");
        }
        this.c(b);
        i.D("font-images");
        this.aT.cV();
        if (Main.Aw.cP("huds.enabled")) {
            i.D("huds");
            this.aU.dn();
        }
        else {
            this.aU.s(false);
        }
        i.D("langs");
        this.bQ.clear();
        for (final rd rd : this.p()) {
            this.a(rd);
            this.b(rd);
        }
        i.D("armors");
        for (rd rd2 : this.p()) {
            if (!rd2.cG("armors_rendering")) {
                continue;
            }
            boolean b2 = false;
            final String b3 = rd2.B("info.namespace", null);
            final ConfigurationSection cy = rd2.cY("armors_rendering");
            for (String s : cy.getKeys(false)) {
                Color color = rL.eb(cy.getString(s + ".color", (String)null));
                if (color == null) {
                    ru.dU(ChatColor.RED + "'color' property missing for armors_rendering '" + s + "'. File: " + rd2.oV());
                }
                else {
                    int j = color.asRGB();
                    if (this.ax.containsKey(j)) {
                        ru.dV(ChatColor.YELLOW + "armors_rendering '" + s + "' is using the same color as another render '" + this.ax.get(j).getNamespacedID() + "'. Trying to generate a new similar color...");
                        final Integer b4 = qn.b(j, this.ax);
                        if (b4 == null) {
                            ru.dU(ChatColor.RED + "Failed to find a proper color for armors_rendering '" + s + "'. Decide another color. File: " + rd2.oV());
                        }
                        else {
                            ru.dU(ChatColor.GREEN + "Fixed color for armors_render '" + s + "'. ");
                            j = b4;
                            color = rL.aC(j);
                            rd2.c("armors_rendering." + s + ".color", (Object)rL.aB(j));
                            b2 = true;
                        }
                    }
                    final fa fa = new fa(rd2, b3, s, color, cy.getString(s + ".layer_1", (String)null), cy.getString(s + ".layer_2", (String)null), cy.getString(s + ".emissive_1", (String)null), cy.getString(s + ".emissive_2", (String)null), cy.getBoolean(s + ".use_color", false), cy.getInt(s + ".animation.speed", 24), cy.getBoolean(s + ".animation.interpolation", false), cy.getInt(s + ".emissive_type", 1));
                    this.ax.put(j, fa);
                    this.ay.put(fa.getNamespacedID(), fa);
                    if (!R.cX) {
                        continue;
                    }
                    ru.dT(ChatColor.AQUA + "Registered armors_rendering '" + s + "', color " + fa.vA);
                }
            }
            if (!b2) {
                continue;
            }
            rd2.fT();
            rd2.reload();
        }
        i.D("items");
        new fq(this).hR();
        this.aZ.gl();
        if (R.di) {
            i.D("entities");
            if (R.dm) {
                ru.dV("Custom entities 'delay_packets' is enabled. This might cause stuttering animations. More info: https://a.devs.beer/ia-delaypackets");
            }
            if (!R.dk) {
                ru.dV("Custom entities 'fast_packets_creation' is disabled. This might cause stuttering animations. More info: https://a.devs.beer/ia-delaypackets");
            }
            new fp().d(this);
        }
        if (G.aP > 0 || G.aQ > 0 || G.aR > 0) {
            kz.kq();
            ru.dU("IMPORTANT: if you add new liquids PLEASE RESTART THE SERVER or you won't see them.");
        }
        G.aP = this.aK.size();
        G.aQ = this.aL.size();
        G.aR = this.aM.size();
        if (this.aK.size() > 0) {
            U.a(this.bv);
            U.a(this.bw);
            if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R2.getVersionId() && Main.Aw.a("liquids.enabled", true)) {
                this.bv = new ca(this.Y, this);
                this.bw = new bZ(this.Y, this);
            }
        }
        this.ak = true;
        a(() -> {
            k.D("recipes");
            final fs fs = new fs();
            fs.a(this, this.r(), this.bG);
            k.D("various");
            new ft().d(this);
            fq.hS();
            if (R.dj) {
                k.D("emotes");
                ia.m.ad.Y().ae();
                ia.m.ad.Y().ad();
                ia.m.ad.Y().al();
                this.p().iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    ia.m.ad.Y().d(iterator4.next());
                }
            }
            k.D("stats");
            ru.dT(ChatColor.YELLOW + "Loaded " + ChatColor.AQUA + this.aq.size() + ChatColor.YELLOW + " items");
            pX.ne().jv();
            k.D("cache");
            pX.ne().nf();
            if (Main.Aw.cP("huds.enabled") && this.aU.kH.size() > 0) {
                k.D("huds");
                this.aW.init();
            }
            k.D("loots");
            this.aY.a(this.p());
            if (!Main.Ay && Main.Aw.a("metrics", true)) {
                Bukkit.getScheduler().runTaskAsynchronously(this.Y, () -> {
                    Main.Ay = true;
                    final Metrics metrics = new Metrics(this.Y, 7023);
                    metrics.addCustomChart((Metrics$CustomChart)new Metrics$SimplePie("activations", () -> (FieldUtils.getDeclaredField((Class)Main.class, new H(this).toString(), true) != null) ? "Yes" : "No"));
                    metrics.addCustomChart((Metrics$CustomChart)new Metrics$SimplePie("servers_using_custom_entities", () -> {
                        if (!R.di || !ia.m.ad.X()) {
                            return "0";
                        }
                        else {
                            ia.m.ad.Y().fy.size();
                            final int n;
                            if (n >= 1 && n <= 5) {
                                return "1-5";
                            }
                            else if (n >= 6 && n <= 10) {
                                return "6-10";
                            }
                            else if (n >= 11 && n <= 15) {
                                return "11-15";
                            }
                            else if (n >= 16 && n <= 20) {
                                return "16-20";
                            }
                            else if (n >= 21 && n <= 30) {
                                return "21-30";
                            }
                            else if (n >= 31 && n <= 50) {
                                return "31-50";
                            }
                            else {
                                return "50+";
                            }
                        }
                    }));
                    metrics.addCustomChart((Metrics$CustomChart)new Metrics$SimplePie("servers_using_emotes", () -> R.dj ? "true" : "false"));
                    metrics.addCustomChart((Metrics$CustomChart)new Metrics$SimplePie("pack_hosting_method", () -> this.ba.QO.getName()));
                    return;
                });
            }
            this.ba.QO.oz();
            this.bR = new iK(this.Y, this);
            rA.d(() -> {
                l.D("recipes-2");
                fs2.a(this.bD, this.bE, this.bF);
                this.bR.EX.js();
                rA.d(() -> {
                    sf.a(new ItemsAdderFirstLoadEvent());
                    sf.a(new ItemsAdderLoadDataEvent(b6));
                });
                return;
            });
            k.D("chat-packet-handler");
            this.bV = new hx(this.Y);
            k.D("font-images-book");
            this.bS = new hE();
            k.D("text-replace-handlers");
            this.bT = new hF(this.Y, this, this.bV);
            this.bU = new hK(this.Y, this.bV);
            k.L();
            if (Main.Aw.cP("debug.performance.loading-ms")) {
                if (b5) {
                    ru.a(String.format("&a[Init] Loaded successfully in &b%dms", rt2.pB()), Level.INFO);
                    k.M();
                }
                else {
                    ru.dT("&a[Init] Loaded successfully.");
                }
            }
            this.bf.gx();
            this.al = true;
            if (runnable2 != null) {
                runnable2.run();
            }
            this.ba.QN.Qy = true;
            this.ba.QN.Qx = false;
            if (R.cH && !Main.Ab && this.l("mob") != null && Main.AC) {
                ru.dU("LibsDisguises not installed, please install it to make (legacy) custom mobs working: " + ChatColor.AQUA + "ci.md-5.net/job/LibsDisguises/");
            }
        });
    }
    
    public void a(final Plugin plugin, final eL el) {
        ItemsAdder$Advanced$InjectedItemModifier itemsAdder$Advanced$InjectedItemModifier = null;
        try {
            final List list = this.aN.get(el.getNamespacedID());
            if (list != null) {
                for (final ItemsAdder$Advanced$InjectedItemModifier itemsAdder$Advanced$InjectedItemModifier2 : list) {
                    if (plugin != null && !itemsAdder$Advanced$InjectedItemModifier2.owner.equals(plugin.getName())) {
                        continue;
                    }
                    itemsAdder$Advanced$InjectedItemModifier = itemsAdder$Advanced$InjectedItemModifier2;
                    itemsAdder$Advanced$InjectedItemModifier2.call(el.getNamespacedID(), el);
                }
            }
            for (final ItemsAdder$Advanced$InjectedItemModifier itemsAdder$Advanced$InjectedItemModifier3 : this.aO) {
                if (plugin != null && !itemsAdder$Advanced$InjectedItemModifier3.owner.equals(plugin.getName())) {
                    continue;
                }
                itemsAdder$Advanced$InjectedItemModifier = itemsAdder$Advanced$InjectedItemModifier3;
                itemsAdder$Advanced$InjectedItemModifier3.call(el.getNamespacedID(), el);
            }
        }
        catch (final Exception ex) {
            if (itemsAdder$Advanced$InjectedItemModifier != null) {
                if (itemsAdder$Advanced$InjectedItemModifier.item != null) {
                    ru.dU("Error calling injected item modifier of plugin " + itemsAdder$Advanced$InjectedItemModifier.owner + " for item " + itemsAdder$Advanced$InjectedItemModifier.item);
                }
                else {
                    ru.dU("Error calling injected items modifier of plugin " + itemsAdder$Advanced$InjectedItemModifier.owner);
                }
            }
            else {
                ru.dU("Error calling injected item modifiers");
            }
            ex.printStackTrace();
        }
    }
    
    private void a(final rd rd) {
        final ConfigurationSection cy = rd.cY("dictionary");
        if (cy == null) {
            if (Main.Aw.cP("debug.other.log-dictionaries-loading")) {
                ru.dT(ChatColor.YELLOW + "    No dictionary found in file " + rd.oV());
            }
            return;
        }
        if (!rd.cG("info.dictionary-lang")) {
            if (Main.Aw.cP("debug.other.log-dictionaries-loading")) {
                ru.dT(ChatColor.YELLOW + "    No 'dictionary-lang' attribute found in file " + rd.oV());
            }
            return;
        }
        final String cm = rd.cM("info.dictionary-lang");
        if (cm.equals("en")) {
            for (final String s : cy.getKeys(true)) {
                if (cy.get(s) instanceof String) {
                    this.bP.g(s, cy.getString(s));
                }
            }
        }
        else if (cm.equals(R.cB)) {
            for (final String s2 : cy.getKeys(true)) {
                if (cy.get(s2) instanceof String) {
                    this.bP.f(s2, cy.getString(s2));
                }
            }
        }
    }
    
    private void b(final rd rd) {
        final ConfigurationSection cy = rd.cY("minecraft_lang_overwrite");
        if (cy == null) {
            if (Main.Aw.cP("debug.other.log-minecraft_lang_overwrite-loading")) {
                ru.dT(ChatColor.YELLOW + "    No 'minecraft_lang_overwrite' found in file " + rd.oU());
            }
            return;
        }
        final Iterator iterator = cy.getKeys(false).iterator();
        while (iterator.hasNext()) {
            final ConfigurationSection configurationSection = cy.getConfigurationSection((String)iterator.next());
            if (configurationSection != null) {
                if (!configurationSection.getBoolean("enabled", true)) {
                    continue;
                }
                List<String> list;
                if (configurationSection.getStringList("languages").contains("ALL")) {
                    list = fJ.xA;
                }
                else {
                    list = configurationSection.getStringList("languages");
                }
                for (final String s : list) {
                    final ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection("entries");
                    if (configurationSection2 != null) {
                        for (final String s2 : configurationSection2.getKeys(true)) {
                            if (configurationSection2.get(s2) instanceof String) {
                                this.bQ.b(s, s2, rL.f(hF.replaceFontImages(configurationSection2.getString(s2))));
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void a(final Runnable runnable, final Runnable runnable2, final rz rz, final Player player) {
        if (this.ba.QN.Qx) {
            return;
        }
        if (!this.ba.QO.k((CommandSender)player)) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        ru.dT(" ");
        ru.dT(" ");
        ru.f((CommandSender)player, ChatColor.GREEN + "[Pack] Started generation");
        final HashMap hashMap = new HashMap();
        this.aA.forEach((key, c) -> hashMap2.put(key, new ArrayList(c)));
        ia.m.ad.Y().fy.forEach((p1, ai) -> ai.gU.iv.forEach((p1, ao) -> {
            if (!(!ao.ik)) {
                final Material key2 = ao.ip ? Material.PLAYER_HEAD : Material.POTION;
                if (!hashMap3.containsKey(key2)) {
                    hashMap3.put(key2, new ArrayList());
                }
                final List list = hashMap3.get(key2);
                if (ao.ip) {
                    list.add(new eW(ao.bS(), "_iainternal:entity/player/" + ao.getId(), "_iainternal", ao.getId()));
                }
                else {
                    list.add(ao);
                }
                ao.bT().forEach((s, n) -> {
                    if (!s.equals("1-1-1")) {
                        if (ao2.ip || !s.equals("0-0-0")) {
                            list2.add(new eW((int)n, ao2.getModelPath() + "_" + s, ao2.getNamespace(), ao2.getId() + "_" + s.replace(".", ",")));
                        }
                    }
                });
            }
        }));
        this.ba.QN.e(hashMap);
        this.ba.QN.b(this.aq);
        this.ba.QN.c(this.aq);
        this.ba.QN.d(this.aT.ki);
        this.ba.QN.nD();
        this.ba.QN.QE = this.bQ.ii();
        if (R.cS) {
            this.ba.QN.nG();
        }
        this.ba.QN.nF();
        this.ba.QN.nH();
        ru.dT(" ");
        ru.f((CommandSender)player, ChatColor.GREEN + "[Pack] Generated resourcepack");
        this.ba.QN.a(() -> {
            System.currentTimeMillis();
            this.ba.QO.bz(player2);
            this.ba.QO.oz();
            ru.f((CommandSender)player2, ChatColor.GREEN + "[Pack] Compressed in " + (System.currentTimeMillis() - n2) + "ms");
            if (runnable3 != null) {
                runnable3.run();
            }
            sf.a(new ItemsAdderPackCompressedEvent());
        }, rz);
    }
    
    @Deprecated
    public void a(final eL el) {
        final List value = this.aA.get(el.getType());
        value.remove(el);
        this.aA.put(el.getType(), value);
        final HashMap value2 = this.az.get(el.getNamespace());
        value2.remove(el.getId());
        this.az.put(el.getNamespace(), value2);
        this.aq.remove(el.getNamespacedID());
        this.aw.remove(el.getNamespacedID());
        this.as.remove(el.getNamespacedID());
        this.ar.remove(el.uA);
    }
    
    public Collection<eL> l(final String key) {
        final HashMap hashMap = this.aC.get(key);
        if (hashMap == null) {
            return null;
        }
        return hashMap.values();
    }
    
    public Set<String> m(final String key) {
        final HashMap hashMap = this.aC.get(key);
        if (hashMap == null) {
            return null;
        }
        return hashMap.keySet();
    }
    
    public bS a(final String s, final String s2) {
        final eL n = this.n(s2);
        if (n == null) {
            return null;
        }
        return n.uu.aK(s);
    }
    
    public eL b(final int i) {
        return this.ar.get(i);
    }
    
    public eL a(final ItemStack itemStack, final boolean b) {
        if (!eL.isCustomItem(itemStack)) {
            if (b) {
                ru.dU("Warning, ITEM " + itemStack.getType() + " is not a custom item.");
            }
            return null;
        }
        final String r = eL.r(itemStack);
        final eL el = this.aq.get(eL.r(itemStack));
        if (el == null) {
            if (!b) {
                return null;
            }
            ru.dU("ERROR, ITEM " + r + " not found in configs! Maybe an old item?");
        }
        return el;
    }
    
    public eT b(final ItemStack itemStack) {
        final eL a = this.a(itemStack, false);
        if (a instanceof eT) {
            return (eT)a;
        }
        return null;
    }
    
    public eL c(final ItemStack itemStack) {
        return this.a(itemStack, false);
    }
    
    public eL a(final String s, final boolean b) {
        if (s == null) {
            if (b) {
                ru.dU("ERROR, ITEM is null. Maybe an old item?");
            }
            return null;
        }
        eL el;
        if (s.contains(":")) {
            el = this.aq.get(s);
        }
        else {
            el = this.as.get(s);
            if (el != null && Main.Aw.cP("debug.items.log-warnings")) {
                ru.dT(ChatColor.YELLOW + "Guessed item namespace for item '" + s + "' -> " + el.getNamespacedID());
            }
        }
        if (el == null) {
            if (!b) {
                return null;
            }
            ru.dU("ERROR, ITEM " + s + " not found in configs! Maybe an old item?");
        }
        return el;
    }
    
    public eL b(final String s, final boolean b) {
        eL el;
        if (s.contains(":")) {
            el = this.at.get(s);
        }
        else {
            el = this.au.get(s);
            if (Main.Aw.cP("debug.items.log-warnings")) {
                ru.dT(ChatColor.YELLOW + "Guessed item namespace for item '" + s + "' -> " + el.getNamespacedID());
            }
        }
        if (el == null) {
            if (!b) {
                return null;
            }
            ru.dU("ERROR, VARIANT " + s + " not found in configs! Maybe an old item?");
        }
        return el;
    }
    
    public <T> T a(final Class<T> clazz, final String s) {
        final eL n = this.n(s);
        if (clazz.isInstance(n)) {
            return (T)n;
        }
        return null;
    }
    
    public eL n(final String s) {
        return this.a(s, false);
    }
    
    public boolean o(final String s) {
        return this.n(s) != null;
    }
    
    public boolean isCustomItem(final ItemStack itemStack) {
        return this.c(itemStack) != null;
    }
    
    public boolean d(final ItemStack itemStack) {
        final eL c = this.c(itemStack);
        return c != null && c instanceof eJ;
    }
    
    public boolean a(final eJ ej) {
        return this.aJ.contains(ej);
    }
    
    public boolean q(final String s) {
        if (s.contains(":")) {
            return this.aq.containsKey(s);
        }
        return this.as.containsKey(s);
    }
    
    public eJ e(final ItemStack itemStack) {
        final eL c = this.c(itemStack);
        if (!(c instanceof eJ)) {
            return null;
        }
        return (eJ)c;
    }
    
    public eJ r(final String s) {
        final eL n = this.n(s);
        if (!(n instanceof eJ)) {
            return null;
        }
        return (eJ)n;
    }
    
    public boolean a(final Block block, final Consumer<eJ> consumer) {
        final di b = k().b(block);
        if (!b.isCustomBlock(block)) {
            return false;
        }
        final eJ r = k().r(b.W(block));
        if (r == null) {
            return false;
        }
        consumer.accept(r);
        return true;
    }
    
    public boolean b(final ItemStack itemStack, final String s) {
        final eL c = this.c(itemStack);
        return c != null && c.uu.aJ(s);
    }
    
    public eL a(final Material key, final int n) {
        final List list = this.aA.get(key);
        if (list == null) {
            return null;
        }
        for (final eL el : list) {
            if (el.bS() == n) {
                return el;
            }
        }
        return null;
    }
    
    @Deprecated
    public eJ a(final Material material, final HashMap<BlockFace, Boolean> hashMap) {
        for (final eJ ej : this.aF) {
            if (!material.equals((Object)ej.uc.hC())) {
                continue;
            }
            if (hashMap.equals(ej.uc.hA())) {
                return ej;
            }
        }
        return null;
    }
    
    public static eJ a(final BlockData blockData) {
        for (final eJ ej : k().aF) {
            if (blockData.matches(ej.uc.hB())) {
                return ej;
            }
        }
        return null;
    }
    
    public boolean f(final ItemStack itemStack) {
        return this.c(itemStack) instanceof eZ;
    }
    
    public List<String> s(final String s) {
        if (s == null || s.isEmpty() || s.equals(" ")) {
            return new LinkedList<String>(this.aq.keySet());
        }
        final LinkedList list = new LinkedList();
        for (final String s2 : this.aq.keySet()) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        return list;
    }
    
    public List<String> b(final String s, final String key) {
        if (s == null || s.isEmpty() || s.equals(" ")) {
            return this.aD.get(key);
        }
        if (!this.aD.containsKey(key)) {
            return null;
        }
        final LinkedList list = new LinkedList();
        for (final String s2 : this.aD.get(key)) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        return list;
    }
    
    public List<String> t(final String s) {
        if (s == null || s.isEmpty() || s.equals(" ")) {
            return new ArrayList<String>(gH.zK.keySet());
        }
        final ArrayList list = new ArrayList();
        for (final String s2 : gH.zK.keySet()) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        return list;
    }
    
    public List<String> a(final Material key, final String s) {
        if (!this.aB.containsKey(key)) {
            return new ArrayList<String>();
        }
        if (s == null || s.isEmpty() || s.equals(" ")) {
            return new ArrayList<String>(this.aB.get(key).keySet());
        }
        final ArrayList list = new ArrayList();
        for (final String s2 : this.aB.get(key).keySet()) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        return list;
    }
    
    public List<String> u(final String s) {
        if (s == null || s.isEmpty() || s.equals(" ")) {
            return this.aU.kJ;
        }
        final LinkedList list = new LinkedList();
        for (final String s2 : this.aU.kJ) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        return list;
    }
    
    public boolean v(final String s) {
        if (!this.aD.containsKey("mob")) {
            return false;
        }
        if (s.contains(":")) {
            return this.aD.get("mob").contains(s);
        }
        return this.aE.get("mob").contains(s);
    }
    
    public List<eL> w(final String s) {
        final ArrayList list = new ArrayList();
        for (final Map.Entry<String, V> entry : this.aq.entrySet()) {
            if (entry.getKey().contains(s) || ((eL)entry.getValue()).getItemMeta().getDisplayName().contains(s)) {
                list.add(entry.getValue());
            }
        }
        return list;
    }
    
    public ItemStack x(final String s) {
        if (s == null || !this.o(s)) {
            return null;
        }
        final eL n = this.n(s);
        if (n == null) {
            return null;
        }
        final ItemStack clone = n.clone();
        MmoItemsHook.injectMmoItem(clone);
        return clone;
    }
    
    @Deprecated
    public Object c(final String s, final String s2) {
        if (s != null) {
            if (Material.matchMaterial(s.toUpperCase()) != null) {
                return Material.valueOf(s.toUpperCase());
            }
            if (this.o(s)) {
                return this.n(s).clone();
            }
        }
        if (s2 != null && R.dv) {
            ru.dV("Can't find item '" + s + "' to load some settings. File '" + s2);
            return o();
        }
        return null;
    }
    
    public gh d(final String s, final String s2) {
        if (s != null) {
            if (Material.matchMaterial(s.toUpperCase()) != null) {
                return new gh(Material.valueOf(s.toUpperCase()));
            }
            if (this.o(s)) {
                return new gh(this.n(s).clone(), true);
            }
        }
        if (s2 != null && R.dv) {
            ru.dV("Can't find item '" + s + "' to load some settings. File '" + s2);
            return new gh(o());
        }
        return null;
    }
    
    public gh y(final String s) {
        return this.d(s, null);
    }
    
    public ItemStack e(final String s, final String s2) {
        final Object c = this.c(s, s2);
        if (c instanceof Material) {
            return new ItemStack((Material)c);
        }
        return (ItemStack)c;
    }
    
    public ItemStack z(final String s) {
        return this.e(s, null);
    }
    
    public ItemStack a(final Player player, final Material material) {
        final ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
        if (itemInMainHand.getType() == material) {
            if (eL.isCustomItem(itemInMainHand)) {
                return itemInMainHand;
            }
            if (itemInOffHand.getType() == material && eL.isCustomItem(itemInOffHand)) {
                return itemInOffHand;
            }
        }
        return null;
    }
    
    public cY w() {
        return this.aX;
    }
    
    public di a(final Chunk chunk) {
        return this.aX.b(chunk);
    }
    
    public di b(final Block block) {
        return this.aX.b(block);
    }
    
    public di a(final Location location) {
        return this.aX.m(location);
    }
    
    public di a(final World world, final int n, final int n2) {
        return this.aX.a(world, n, n2);
    }
    
    public static boolean isCustomBlock(final Block block) {
        return G.X.b(block).isCustomBlock(block);
    }
    
    public static boolean b(final Location location) {
        return G.X.a(location.getChunk()).b(location);
    }
    
    public static boolean c(final Block block) {
        return G.X.b(block).Y(block) != null;
    }
    
    public static boolean c(final Location location) {
        return cK.fp().c(location);
    }
    
    public static String a(final List<eV> list, final int n, final String str) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            final eV ev = list.get(i);
            if (i > n) {
                sb.setLength();
                sb.append(str);
                return sb.toString();
            }
            sb.append(ev.getNamespacedID()).append(", ");
        }
        return sb.toString();
    }
    
    public boolean y() {
        final Iterator<Map.Entry<String, eL>> iterator = this.aq.entrySet().iterator();
        while (iterator.hasNext()) {
            final eL el = ((Map.Entry<K, eL>)iterator.next()).getValue();
            if (el.gJ() && el.gY() != fg.HIDDEN) {
                return true;
            }
        }
        return false;
    }
    
    public static List<File> b(final boolean b) {
        final ArrayList list = new ArrayList();
        final Iterator<File> iterator = C().iterator();
        while (iterator.hasNext()) {
            list.addAll(FileUtils.listFiles((File)iterator.next(), new String[] { "yml" }, true));
        }
        if (b) {
            Collections.sort((List<Comparable>)list);
        }
        return list;
    }
    
    private static List<File> A() {
        final ArrayList list = new ArrayList();
        final List<File> c = C();
        final File parent = new File(Main.iV().getDataFolder().getParentFile().getAbsolutePath());
        final Iterator<String> iterator = R.dC.iterator();
        while (iterator.hasNext()) {
            final File file = new File(parent, rL.F(iterator.next(), "plugins/"));
            if (file.exists()) {
                c.add(file);
            }
        }
        for (final File parent2 : c) {
            if (rL.s(parent2) > 0) {
                File file2 = new File(parent2, "resourcepack/assets/");
                if (!file2.exists()) {
                    file2 = new File(parent2, "resourcepack/");
                }
                if (!file2.exists()) {
                    file2 = new File(parent2, "resource_pack/assets/");
                }
                if (!file2.exists()) {
                    file2 = new File(parent2, "resource_pack/");
                }
                if (!file2.exists()) {
                    file2 = new File(parent2, "assets/");
                }
                if (!file2.exists()) {
                    file2 = new File(parent2, parent2.getName());
                }
                if (!file2.exists()) {
                    final Iterator<String> iterator3 = iX.FK.iterator();
                    while (iterator3.hasNext()) {
                        if (new File(parent2, iterator3.next()).exists()) {
                            file2 = parent2;
                            break;
                        }
                    }
                }
                if (!file2.exists() || rL.s(file2) <= 0) {
                    continue;
                }
                list.add(file2);
            }
        }
        final File file3 = new File(G.ag);
        if (file3.exists()) {
            list.add(file3);
        }
        return list;
    }
    
    private static List<File> B() {
        final ArrayList list = new ArrayList();
        for (final File file : C()) {
            final File file2 = new File(file, "resourcepack/");
            if (file2.exists() && rL.s(file2) > 0) {
                list.add(file2);
            }
            else {
                final File file3 = new File(file, "resource_pack/");
                if (!file3.exists() || rL.s(file3) <= 0) {
                    continue;
                }
                list.add(file3);
            }
        }
        final File file4 = new File(G.af);
        if (file4.exists()) {
            list.add(0, file4);
        }
        return list;
    }
    
    private void c(final boolean b) {
        final List<String> c = this.c(G.ad, b);
        if (this.ap) {
            c.addAll(this.c(G.ah, b));
        }
        if (b) {
            this.aS.asMap().entrySet().removeIf(entry -> !list.contains(entry.getKey()));
        }
    }
    
    private List<String> c(final String pathname, final boolean b) {
        final ArrayList list = new ArrayList();
        final File file = new File(pathname);
        if (!file.exists()) {
            return list;
        }
        try {
            final Stream<Path> walk = Files.walk(file.toPath(), new FileVisitOption[0]);
            try {
                walk.forEach(path -> {
                    if (!FilenameUtils.getExtension(path.toString()).equals("yml")) {
                        return;
                    }
                    else {
                        path.toString();
                        final String s;
                        list2.add(s);
                        boolean b3 = false;
                        if (b2) {
                            final rd rd = (rd)this.aS.getIfPresent((Object)s);
                            if (rd != null && rd.oQ() == path.toFile().lastModified()) {
                                b3 = (0 != 0);
                            }
                        }
                        if (b3) {
                            if (b2) {
                                this.aS.invalidate((Object)s);
                            }
                            final rd rd2 = new rd((Plugin)Main.iU(), (boolean)(0 != 0), s, (boolean)(0 != 0), (boolean)(0 != 0), (boolean)(1 != 0), (boolean)(0 != 0));
                            if (rd2.oO() && rd2.a("info.enabled", (boolean)(1 != 0))) {
                                if (!(!a(rd2.cM("info.namespace"), rd2))) {
                                    rL.r(path.toFile());
                                    if (b2) {
                                        if (R.dg) {
                                            final String s2;
                                            ru.dT("Detected file changes: " + s2);
                                        }
                                    }
                                    else if (R.df) {
                                        final String s2;
                                        ru.dT("Found file: " + s2);
                                    }
                                    rd2.oQ();
                                    this.aS.put((Object)s, (Object)rd2);
                                }
                            }
                        }
                        return;
                    }
                });
                if (walk != null) {
                    walk.close();
                }
            }
            catch (final Throwable t) {
                if (walk != null) {
                    try {
                        walk.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                throw t;
            }
        }
        catch (final IOException cause) {
            throw new RuntimeException("Failed to find YML configurations files.", cause);
        }
        return list;
    }
    
    private static List<File> C() {
        final ArrayList list = new ArrayList();
        final ArrayList<File> a = rL.a(new File(G.ad), File::isDirectory);
        for (int i = 0; i < a.size(); ++i) {
            final File file = (File)a.get(i);
            if (!R.dB.contains(file.getName())) {
                if (rL.s(file) != 0) {
                    list.add(file);
                }
            }
        }
        final File file2 = new File(G.ah);
        if (file2.exists()) {
            list.add(0, file2);
        }
        for (final String anObject : R.dB) {
            for (final File file3 : a) {
                if (file3.getName().equals(anObject)) {
                    list.add(0, file3);
                }
            }
        }
        return list;
    }
    
    public static File A(final String child) {
        final Iterator<File> iterator = G.X.ao.iterator();
        while (iterator.hasNext()) {
            final File file = new File(iterator.next(), child);
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }
    
    public static File B(String eh) {
        eh = rL.eh(eh);
        final String f = rL.F(eh, "assets/");
        for (final File file : G.X.an) {
            final File file2 = new File(file, eh);
            if (file2.exists()) {
                return file2;
            }
            final File file3 = new File(file, f);
            if (file3.exists()) {
                return file3;
            }
        }
        Object anObject = null;
        final String[] split = f.split("/");
        if (split.length > 0) {
            anObject = split[0];
        }
        for (File parent : G.X.am) {
            if (parent.getName().equals(anObject)) {
                final File file4 = new File(parent, rL.F(f, "" + anObject));
                if (file4.exists()) {
                    return file4;
                }
                continue;
            }
        }
        return null;
    }
    
    public static List<File> C(String eh) {
        final ArrayList list = new ArrayList();
        eh = rL.eh(eh);
        final String f = rL.F(eh, "assets/");
        for (final File file : G.X.an) {
            final File file2 = new File(file, eh);
            if (file2.exists()) {
                list.add(file2);
            }
            final File file3 = new File(file, f);
            if (file3.exists()) {
                list.add(file3);
            }
        }
        Object anObject = null;
        final String[] split = f.split("/");
        if (split.length > 1) {
            anObject = split[0];
        }
        for (File parent : G.X.am) {
            if (parent.getName().equals(anObject)) {
                final File file4 = new File(parent, rL.F(f, "" + anObject));
                if (!file4.exists()) {
                    continue;
                }
                list.add(file4);
            }
        }
        return list;
    }
    
    public static List<File> a(final File file) {
        final ArrayList list = new ArrayList();
        final File[] listFiles = file.listFiles(File::isDirectory);
        if (listFiles == null) {
            return list;
        }
        for (final File file2 : listFiles) {
            if (iX.FK.contains(file2.getName())) {
                list.add(file2.getParentFile());
                break;
            }
            list.add(file2);
        }
        return list;
    }
    
    public static List<File> D() {
        final ArrayList list = new ArrayList();
        final Iterator<File> iterator = k().an.iterator();
        while (iterator.hasNext()) {
            list.addAll(a(iterator.next()));
        }
        return list;
    }
    
    public static List<File> E() {
        final ArrayList list = new ArrayList();
        final Iterator<File> iterator = D().iterator();
        while (iterator.hasNext()) {
            for (final File file : FileUtils.listFiles((File)iterator.next(), new String[] { "json" }, true)) {
                if (rL.u(file).contains("/models/")) {
                    list.add(file);
                }
            }
        }
        return list;
    }
    
    private void d(final boolean b) {
        this.am = C();
        this.an = A();
        this.ao = B();
        this.ap = (new File(G.ah).exists() || new File(G.ag).exists());
        if (b && this.ap) {
            ru.dV("Detected legacy ItemsAdder pack (pre 3.3.0).");
            ru.dV("Trying to load files, unexpected results might occur.");
            ru.dV("It's adviced to follow the new guidelines: https://a.devs.beer/ia-new-guidelines-330");
        }
    }
    
    static {
        Z = Main.iU().getDataFolder().getAbsolutePath();
        aa = G.Z + "/storage/";
        ac = G.Z + "/output/generated.zip";
        ad = G.Z + "/contents/";
        ae = G.ad + "vanilla/resourcepack/";
        af = G.Z + "/data/resource_pack/";
        ag = G.af + "assets/";
        ah = G.Z + "/data/items_packs/";
    }
}
