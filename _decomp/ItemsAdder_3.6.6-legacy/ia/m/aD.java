// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import dev.lone.itemsadder.api.Events.PlayerEmoteEndEvent;
import dev.lone.itemsadder.api.Events.PlayerEmoteEndEvent$Cause;
import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.PlayerEmotePlayEvent;
import org.bukkit.HeightMap;
import com.google.common.collect.ImmutableList;
import org.bukkit.Bukkit;
import java.util.concurrent.TimeUnit;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Consumer;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import dev.lone.LoneLibs.p;
import org.bukkit.ChatColor;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.FileUtils;
import java.io.File;
import org.bukkit.entity.EntityType;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import java.util.concurrent.Executors;
import dev.lone.LoneLibs.data.HashMapPrimitive;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.HashMap;
import java.util.ArrayList;
import org.bukkit.World;
import java.util.UUID;
import java.util.List;
import java.util.Map;
import org.bukkit.NamespacedKey;

public class ad
{
    public static int fd;
    public static final int fe = 50;
    private static final long ff = 5L;
    private static final long fg = 200L;
    private static final long fh = 20L;
    public static final int fi = 40;
    public static final int fj = 20;
    public static final double fk = 0.30000001192092896;
    public static final long fl = 10L;
    public static final double fm = 1.75;
    public static final NamespacedKey fn;
    public static final NamespacedKey fo;
    public static final NamespacedKey fp;
    public static final NamespacedKey fq;
    public static final String fr = "_iainternal:player";
    public static final String fs = "_iainternal/models/entity/player/";
    public static final String ft = "player_animations";
    public static final String fu = "player_advanced_animations";
    public static final String fv = "player";
    public static final String fw = "internal/player/player.player_animations";
    public static final String fx = "ewogICJ0aW1lc3RhbXAiIDogMTY0MzE3MDI3Mjg4NywKICAicHJvZmlsZUlkIiA6ICIzZmM3ZmRmOTM5NjM0YzQxOTExOTliYTNmN2NjM2ZlZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJZZWxlaGEiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQ5MWUyZDMwNzFmNmYxNGQ5MTY3OGU4YTRjZWE2ZGIyMzUxMDI4MTVjNmZmM2QxOWIwYmI5ZTE2ZjlhYjUyZCIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";
    public final Map<String, ai> fy;
    private final List<ag> fz;
    private final Map<UUID, ag> fA;
    private final Map<Integer, ag> fB;
    private final Map<World, ArrayList<ag>> fC;
    private final Map<Integer, ag> fD;
    private List<String> fE;
    private HashMap<String, ai> fF;
    private List<String> fG;
    private final Map<UUID, aB> fH;
    private final Map<UUID, ac> fI;
    public final List<Integer> fJ;
    private static ad fK;
    private static boolean fL;
    private aF fM;
    ScheduledExecutorService fN;
    
    public static boolean X() {
        return ad.fK != null;
    }
    
    public static ad Y() {
        if (ad.fK == null) {
            ad.fK = new ad();
        }
        return ad.fK;
    }
    
    ad() {
        this.fy = Collections.synchronizedMap(new HashMap<String, ai>());
        this.fz = Collections.synchronizedList(new ArrayList<ag>());
        this.fA = Collections.synchronizedMap(new HashMap<UUID, ag>());
        this.fB = Collections.synchronizedMap((Map<Integer, ag>)new HashMapPrimitive());
        this.fC = Collections.synchronizedMap(new HashMap<World, ArrayList<ag>>());
        this.fD = Collections.synchronizedMap((Map<Integer, ag>)new HashMapPrimitive());
        this.fE = new ArrayList<String>();
        this.fF = new HashMap<String, ai>();
        this.fG = new ArrayList<String>();
        this.fH = Collections.synchronizedMap(new HashMap<UUID, aB>());
        this.fI = Collections.synchronizedMap(new HashMap<UUID, ac>());
        this.fJ = Collections.synchronizedList(new ArrayList<Integer>());
        this.fN = Executors.newSingleThreadScheduledExecutor();
        if (!ad.fL) {
            (this.fM = new aF()).register((Plugin)Main.iU());
            this.af();
        }
    }
    
    public void Z() {
        ad.fL = true;
        this.ag();
        rA.m(this.getClass());
        this.fN.shutdown();
    }
    
    public boolean aa() {
        return this.fy.containsKey("_iainternal:player");
    }
    
    public int ab() {
        return this.fz.size();
    }
    
    public void ac() {
        this.fy.clear();
    }
    
    public List<String> f(final String s, final boolean b) {
        final Set<String> keySet = this.fy.keySet();
        final ArrayList list = new ArrayList();
        for (final String s2 : keySet) {
            if (s2.contains(s)) {
                list.add(s2);
            }
        }
        if (list.size() > 0) {
            if (!b) {
                list.remove("_iainternal:player");
            }
            list.removeAll(this.fG);
            return list;
        }
        return Collections.singletonList("MobNotFound");
    }
    
    public aw a(final String s, final String s2, final String s3, final String s4, final EntityType entityType, final boolean b, final boolean b2, final boolean b3, final boolean b4, final boolean b5, final boolean b6, final double n, final String s5, final String s6, final double n2, final double n3) {
        aw aw;
        try {
            aw = new aw(s, s2);
            if (!aw.ae(s3)) {
                return null;
            }
        }
        catch (final Exception ex) {
            ru.dU("Failed to load custom player model entity: " + s + ":" + s2);
            ex.printStackTrace();
            return null;
        }
        ru.dT("Loaded player model " + s + ":" + s2);
        this.a(s4, entityType, b, b2, b3, b4, b5, b6, n, s5, s6, n2, n3, aw, false, true, true);
        return aw;
    }
    
    public at a(final String s, final String s2, final String s3, final String s4, final boolean b, final String s5, final EntityType entityType, final boolean b2, final boolean b3, final boolean b4, final boolean b5, final boolean b6, final boolean b7, final double n, final String s6, final String s7, final double n2, final double n3, final boolean b8) {
        at at;
        try {
            at = new at(s, s2);
            at.a(s3, s4, b);
        }
        catch (final Exception ex) {
            ru.dU("Failed to load custom entity: " + s + ":" + s2);
            ex.printStackTrace();
            return null;
        }
        this.a(s5, entityType, b2, b3, b4, b5, b6, b7, n, s6, s7, n2, n3, at, b8, true, true);
        return at;
    }
    
    public void a(final String s, final String s2, final String s3, final String s4, final EntityType entityType, final boolean b, final boolean b2, final boolean b3, final boolean b4, final boolean b5, final boolean b6, final double n, final String s5, final String s6, final double n2, final double n3, final boolean b7, final boolean b8, final boolean b9) {
        try {
            final at at = new at(s, s2);
            if (!at.ae(s3)) {
                return;
            }
            this.a(s4, entityType, b, b2, b3, b4, b5, b6, n, s5, s6, n2, n3, at, b7, b8, b9);
        }
        catch (final Exception ex) {
            ru.dU("Failed to load custom entity: " + s + ":" + s2);
            ex.printStackTrace();
        }
    }
    
    void a(final ag e) {
        this.fz.add(e);
        if (e.gv.bD()) {
            this.fA.put(e.aF().getUniqueId(), e);
            this.fB.put(e.aF().getEntityId(), e);
        }
        this.fC.computeIfAbsent(e.gv.aE(), p0 -> new ArrayList()).add(e);
        e.gn.forEach((p1, aa) -> this.fD.put(aa.jn.IK, ag));
    }
    
    void a(final String s, final EntityType entityType, final boolean b, final boolean b2, final boolean b3, final boolean b4, final boolean b5, final boolean b6, final double n, final String s2, final String s3, final double n2, final double n3, final at at, final boolean b7, final boolean b8, final boolean b9) {
        final ai ai = new ai(at, s, entityType, b, b2, b3, b4, b5, b6, b7, b8, b9);
        ai.b(n);
        ai.V(s2);
        ai.W(s3);
        ai.d(n2);
        ai.c(n3);
        this.fy.put(at.getNamespacedID(), ai);
    }
    
    public void ad() {
        final String s = "_iainternal:player".split(":")[0];
        try {
            if (this.a(s, "_iainternal:player".split(":")[1], "player", Main.bx("internal/player/player.player_animations"), true, "", EntityType.ZOMBIE, false, true, false, false, false, true, 20.0, null, null, -1.0, -1.0, false) == null) {
                ru.dU("Failed to read player animation data. player model is null.");
                return;
            }
            final Iterator<File> iterator = G.D().iterator();
            while (iterator.hasNext()) {
                FileUtils.listFiles((File)iterator.next(), new String[] { "player_animations" }, true).forEach(file -> {
                    try {
                        if (this.b(file)) {
                            ru.dV("Warning: Skipped loading of a '.player_animations' file.");
                            ru.dV("Found both '.player_advanced_animations' and '.player_animations' file in folder.");
                            ru.dV("Please delete the folder and regenerate it using Blockbench. File: " + rL.r(file));
                        }
                        else {
                            at.b(file, qd.m(file) + "_" + FilenameUtils.removeExtension(file.getName()), FileUtils.readFileToString(file, StandardCharsets.UTF_8.toString()));
                        }
                    }
                    catch (final Exception ex2) {
                        ru.dU("Failed to load player animations from file: " + file.getAbsolutePath());
                        ex2.printStackTrace();
                    }
                });
            }
        }
        catch (final IOException ex) {
            ru.dU("Failed to read player animation data.");
            ex.printStackTrace();
        }
    }
    
    public void ae() {
        final Iterator<File> iterator = G.D().iterator();
        while (iterator.hasNext()) {
            FileUtils.listFiles((File)iterator.next(), new String[] { "player_advanced_animations" }, true).forEach(file -> {
                try {
                    if (this.b(file)) {
                        ru.dV("Warning: Skipped loading of advanced player animations. Found duplicate. Please delete it and regenerate it using Blockbench. File: " + rL.r(file));
                    }
                    else {
                        Y().h(file.getParentFile().getParentFile().getParentFile().getParentFile().getName() + ":" + file.getParentFile().getName(), rL.H(rL.eh(file.getAbsolutePath()), "assets/"));
                    }
                }
                catch (final Exception ex) {
                    ru.dU("Failed to load player animations from file: " + file.getAbsolutePath());
                    ex.printStackTrace();
                }
            });
        }
    }
    
    private boolean b(final File file) {
        for (final Map.Entry<String, V> entry : Y().fy.entrySet()) {
            final String s = entry.getKey();
            final ai ai = (ai)entry.getValue();
            if (s.equals("_iainternal:player")) {
                continue;
            }
            if (ai.gU.iw && ai.gU.d(file)) {
                return true;
            }
        }
        return false;
    }
    
    public void h(final String s, final String s2) {
        final aw a = this.a(s.split(":")[0], s.split(":")[1], s2, s, EntityType.ZOMBIE, false, true, false, false, false, true, 20.0, null, null, -1.0, -1.0);
        if (a == null) {
            return;
        }
        ru.dT(ChatColor.AQUA + "------ Loaded custom player model with emotes: " + a.getNamespacedID());
    }
    
    public void d(final rd rd) {
        final ConfigurationSection cy = rd.cY("emotes");
        if (cy == null) {
            return;
        }
        for (String s : cy.getKeys(false)) {
            final ConfigurationSection configurationSection = cy.getConfigurationSection(s);
            if (configurationSection.getString("id", (String)null) == null) {
                ru.dV("Missing id for emote '" + s + "'. File:" + rd.oV());
            }
            else {
                final p empty = p.empty();
                final al a = this.a(s, (p<at>)empty);
                if (a != null) {
                    if (!configurationSection.getBoolean("enabled", true)) {
                        ((at)empty.v).ad(s);
                    }
                    else {
                        a.a(configurationSection.getBoolean("hide_equipment.helmet", false), configurationSection.getBoolean("hide_equipment.mainhand", false), configurationSection.getBoolean("hide_equipment.offhand", false));
                        a.o(configurationSection.getBoolean("can_player_move", false));
                        a.a(configurationSection.getBoolean("cancel_conditions.sneak", true), configurationSection.getBoolean("cancel_conditions.take_damage", true), configurationSection.getBoolean("cancel_conditions.deal_damage", true), configurationSection.getBoolean("cancel_conditions.in_air", true));
                    }
                }
                else {
                    ru.dV("Unknown emote '" + s + "'. File:" + rd.oV());
                }
            }
        }
    }
    
    public ag a(final String s, final Location location, final boolean b, final boolean b2, final boolean b3) {
        return this.a(s, null, location, b, b2, b3);
    }
    
    public ag a(final String s, final Location location, final boolean b) {
        return this.a(s, null, location, b, false, false);
    }
    
    public ag a(final String s, final Location location, final String s2, final List<Player> list, final boolean fw, final boolean fx, final boolean fy, final Consumer<LivingEntity> consumer) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        if (s2 == null && s.equals("_iainternal:player")) {
            return null;
        }
        final ag ag = new ag(this.fy.get(s), true);
        ag.fW = fw;
        ag.fX = fx;
        ag.fY = fy;
        ag.fZ = true;
        if (fx) {
            ag.f(location);
            if (consumer != null) {
                consumer.accept((Object)null);
            }
        }
        else {
            ag.a(location, consumer);
        }
        final Iterator<Player> iterator = list.iterator();
        while (iterator.hasNext()) {
            ag.b(iterator.next(), true);
        }
        if (s2 != null) {
            ag.changePlayerSkin(s2);
        }
        this.a(ag);
        return ag;
    }
    
    public ag a(final String s, final String s2, final Location location, final boolean fw, final boolean fx, final boolean fy) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        final ai ai = this.fy.get(s);
        if (ai == null) {
            return null;
        }
        if (s2 == null && s.equals("_iainternal:player")) {
            return null;
        }
        if (ai.gU.iw && s2 == null) {
            return null;
        }
        final ag ag = new ag(ai, true);
        ag.c(location.getWorld());
        ag.fW = fw;
        ag.fY = fy;
        if (ag.fX = fx) {
            ag.f(location);
        }
        else {
            ag.e(location);
        }
        if (s2 != null) {
            ag.changePlayerSkin(s2);
        }
        this.a(ag);
        return ag;
    }
    
    public ag a(final String s, final LivingEntity livingEntity, final boolean b) {
        return this.a(s, null, livingEntity, true, b, false, true);
    }
    
    public ag a(final String s, final String s2, final LivingEntity livingEntity, final boolean fw, final boolean b, final boolean fy, final boolean b2) {
        if (this.c((Entity)livingEntity)) {
            this.f((Entity)livingEntity);
        }
        final ag ag = new ag(this.fy.get(s), b);
        ag.fW = fw;
        ag.fY = fy;
        ag.c(livingEntity.getWorld());
        ag.b(livingEntity, b2);
        this.a(s2, livingEntity, ag);
        this.a(ag);
        return ag;
    }
    
    public ag a(final String s, final String s2, final LivingEntity livingEntity, final List<Player> list, final boolean fw, final boolean b) {
        if (this.c((Entity)livingEntity)) {
            this.f((Entity)livingEntity);
        }
        final ag ag = new ag(this.fy.get(s), b);
        ag.fW = fw;
        ag.b(livingEntity, ag.fZ = true);
        this.a(s2, livingEntity, ag);
        final Iterator<Player> iterator = list.iterator();
        while (iterator.hasNext()) {
            ag.b(iterator.next(), true);
        }
        this.a(ag);
        return ag;
    }
    
    private void a(final String s, final LivingEntity livingEntity, final ag ag) {
        if (s == null) {
            final String s2 = (String)livingEntity.getPersistentDataContainer().get(ad.fq, PersistentDataType.STRING);
            if (s2 != null) {
                ag.changePlayerSkin(s2);
            }
        }
        else {
            ag.changePlayerSkin(s);
        }
    }
    
    public ag a(final LivingEntity livingEntity) {
        return this.a(livingEntity, true);
    }
    
    public ag a(final LivingEntity livingEntity, final boolean b) {
        if (!d((Entity)livingEntity)) {
            return null;
        }
        if (b) {
            this.f((Entity)livingEntity);
        }
        final ai ai = this.fy.get(livingEntity.getPersistentDataContainer().get(ad.fp, PersistentDataType.STRING));
        if (ai == null) {
            return null;
        }
        final String s = (String)livingEntity.getPersistentDataContainer().get(ad.fq, PersistentDataType.STRING);
        final ag ag = new ag(ai, true);
        ag.c(livingEntity.getWorld());
        ai.a(livingEntity, null, false);
        ag.b(livingEntity, true);
        this.a(ag);
        if (s != null) {
            ag.changePlayerSkin(s);
        }
        return ag;
    }
    
    public void b(final ag ag2) {
        if (ag2 != null) {
            ag2.aU();
            if (!ag2.fZ) {
                ag2.c(ag2.aE());
            }
            for (int i = 0; i < ag2.gx.size(); ++i) {
                final ah ah = ag2.gx.get(i);
                ah.gT = true;
                kL.ks().a(ah.fb, ag2.az());
            }
            for (int n = 0; n < ag2.gx.size(); ++n) {
                ag2.gn.forEach((p1, aa) -> {
                    final int n;
                    final Object o = ag2.gx.get(n);
                    ah2.gT = false;
                    aa.f(ah2);
                    if (aa.jo.ih == aq.MOUNT && aa.cu() != null) {
                        aa.cu().cD();
                    }
                    return;
                });
            }
            ag2.aG();
            ag2.gf.cd();
        }
    }
    
    public static void a(final Entity entity, final String s) {
        entity.getPersistentDataContainer().set(ad.fp, PersistentDataType.STRING, (Object)s);
    }
    
    public static void b(final Entity entity, final String s) {
        entity.getPersistentDataContainer().set(ad.fq, PersistentDataType.STRING, (Object)s);
    }
    
    public void af() {
        rA.a(p0 -> {
            int i = 0;
            while (i < this.fz.size()) {
                final ag ag = this.fz.get(i);
                final int n = ag.getLocation().getWorld().getViewDistance() * 16;
                if (ag.gd.getWorld() != ag.getLocation().getWorld() || ag.gd.distance(ag.getLocation()) >= n - 1) {
                    this.b(ag);
                }
                ag.gd = ag.getLocation();
                if (ag.bi()) {
                    ag.a(ag.bc());
                }
                else if (ag.aR()) {
                    ag.a(ag.aZ());
                }
                else {
                    ag.a(ag.aY());
                }
                ag.ay();
                int j = 0;
                final List list;
                while (j < list.size()) {
                    ((ah)list.get(j)).bu();
                    ++j;
                }
                ++i;
            }
            return;
        }, 0L, 5L);
        rA.a(p0 -> {
            int k = 0;
            while (k < this.fz.size()) {
                this.fz.get(k).aw();
                ++k;
            }
            return;
        }, 0L, 200L);
        rA.a(p0 -> {
            int l = 0;
            while (l < this.fz.size()) {
                final ag ag2 = this.fz.get(l);
                ag2.ax();
                ag2.gm.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final aB ab = iterator.next();
                    if (ab.cx()) {
                        ab.cE();
                        ab.cc();
                    }
                }
                ++l;
            }
            return;
        }, 0L, 20L);
        rA.b(p0 -> {
            int n2 = 0;
            while (n2 < this.fz.size()) {
                final ag ag3 = this.fz.get(n2);
                ag3.gm.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final aB ab2 = iterator2.next();
                    if (ab2.cx()) {
                        ab2.cG();
                    }
                }
                ag3.aG();
                ag3.av();
                ag3.bp();
                ++n2;
            }
            return;
        }, 0L, 20L);
        rA.c(() -> {
            final ArrayList list2 = new ArrayList();
            int n3 = 0;
            while (n3 < this.fz.size()) {
                final ag ag4 = this.fz.get(n3);
                if (!(!ag4.gv.bD())) {
                    if (!ag4.gf.cl() && (!ag4.aF().isValid() || ag4.aF().isDead())) {
                        list2.add(ag4);
                    }
                }
                ++n3;
            }
            list2.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                this.f((Entity)iterator3.next().aF());
            }
            return;
        }, 10L);
        this.fN.scheduleAtFixedRate(() -> {
            try {
                int n4 = 0;
                while (n4 < this.fz.size()) {
                    final ag ag5 = this.fz.get(n4);
                    if (!ag5.ge) {
                        if (ag5.ay().size() != 0) {
                            ag5.aA().cc();
                            ag5.bm();
                            ag5.ay();
                            int n5 = 0;
                            final List list3;
                            while (n5 < list3.size()) {
                                ((ah)list3.get(n5)).bv();
                                ++n5;
                            }
                        }
                    }
                    ++n4;
                }
            }
            catch (final Throwable t5) {
                t5.printStackTrace();
            }
            ++ad.fd;
            return;
        }, 0L, TimeUnit.MILLISECONDS.toNanos(50L), TimeUnit.NANOSECONDS);
        this.fN.scheduleAtFixedRate(() -> {
            try {
                int n6 = 0;
                while (n6 < this.fz.size()) {
                    final ag ag6 = this.fz.get(n6);
                    if (!ag6.ge) {
                        if (ag6.ay().size() != 0) {
                            ag6.ay();
                            int n7 = 0;
                            final List list4;
                            while (n7 < list4.size()) {
                                final ah ah = list4.get(n7);
                                if (ah.gR > ag6.gI) {
                                    ag6.c(ah);
                                }
                                else {
                                    ag6.a(ah);
                                }
                                ++n7;
                            }
                        }
                    }
                    ++n6;
                }
                ++ad.fd;
            }
            catch (final Throwable t6) {
                t6.printStackTrace();
            }
            return;
        }, 0L, TimeUnit.MILLISECONDS.toNanos(200L), TimeUnit.NANOSECONDS);
        rA.c(() -> {
            int n8 = 0;
            while (n8 < this.fz.size()) {
                final ag ag7 = this.fz.get(n8);
                if (ag7.bd()) {
                    ag7.gm.iterator();
                    final Iterator iterator4;
                    while (iterator4.hasNext()) {
                        final aB ab3 = iterator4.next();
                        if (ab3.cx()) {
                            ab3.cG();
                        }
                    }
                }
                ++n8;
            }
        }, 1L);
    }
    
    public void t(final Player player) {
        final ArrayList list = this.fC.get(player.getWorld());
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            final ag ag = (ag)list.get(i);
            if (!ag.fZ) {
                ag.b(player, true);
            }
        }
    }
    
    public void a(final Player player, final ag ag) {
        ag.removeViewer(player);
    }
    
    public void u(final Player player) {
        for (int i = 0; i < this.fz.size(); ++i) {
            this.fz.get(i).removeViewer(player);
        }
    }
    
    public void ag() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            for (int i = 0; i < this.fz.size(); ++i) {
                final ag ag = this.fz.get(i);
                ag.j(false);
                this.a(player, ag);
            }
        }
        this.fz.clear();
        this.fA.clear();
        this.fB.clear();
        this.fC.clear();
        this.fD.clear();
        this.fH.clear();
        this.fI.clear();
        this.fJ.clear();
        this.fy.clear();
    }
    
    public void a(final World world) {
        final ArrayList list = this.fC.get(world);
        if (list != null) {
            final Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.d((ag)iterator.next());
            }
        }
    }
    
    public void v(final Player player) {
        final ArrayList list = this.fC.get(player.getWorld());
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            final ag ag = (ag)list.get(i);
            if (!ag.fZ) {
                ag.b(ag.B(player));
            }
            else {
                ag.D(player);
            }
            ag.C(player);
        }
    }
    
    public void a(final World world, final Player player) {
        final ArrayList list = this.fC.get(world);
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            final ag ag = (ag)list.get(i);
            ag.E(player);
            if (!ag.fZ) {
                ag.removeViewer(player);
            }
        }
    }
    
    public boolean c(final Entity entity) {
        return this.fA.containsKey(entity.getUniqueId());
    }
    
    public boolean b(final UUID uuid) {
        return this.fA.containsKey(uuid);
    }
    
    public ag d(final Location location) {
        final ArrayList list = this.fC.get(location.getWorld());
        if (list == null) {
            return null;
        }
        double n = 200.0;
        ag ag = null;
        for (int i = 0; i < list.size(); ++i) {
            final ag ag2 = (ag)list.get(i);
            final double distance = ag2.getLocation().distance(location);
            if (distance <= n) {
                n = distance;
                ag = ag2;
            }
        }
        return ag;
    }
    
    public static boolean d(final Entity entity) {
        return entity.getPersistentDataContainer().has(ad.fp, PersistentDataType.STRING);
    }
    
    public boolean isCustomEntity(final Entity entity) {
        return this.fA.containsKey(entity.getUniqueId()) || d(entity);
    }
    
    public ai P(final String s) {
        return this.fy.get(s);
    }
    
    public ag c(final UUID uuid) {
        return this.fA.get(uuid);
    }
    
    public ag e(final Entity entity) {
        if (entity != null) {
            return this.fA.get(entity.getUniqueId());
        }
        return null;
    }
    
    public Entity w(final Player player) {
        final sA sa = new sA(player, 5.0);
        if (!sa.a(sC.ENTITY)) {
            return null;
        }
        if (!sa.qf()) {
            return null;
        }
        final Entity qe = sa.qe();
        if (!this.c(qe)) {
            return null;
        }
        return qe;
    }
    
    public ag d(final int n) {
        return this.fD.getOrDefault(n, this.fB.get(n));
    }
    
    public ag e(final int i) {
        return this.fD.get(i);
    }
    
    public ImmutableList<ag> ah() {
        return (ImmutableList<ag>)ImmutableList.copyOf((Collection)this.fz);
    }
    
    public void c(final ag ag) {
        ag.gn.forEach((p0, aa) -> this.fD.remove(aa.jn.IK));
    }
    
    public void f(final Entity entity) {
        if (entity == null) {
            return;
        }
        final ag c = this.c(entity.getUniqueId());
        if (c != null) {
            c.aM();
            this.fz.remove(c);
            final ArrayList list = this.fC.get(c.aE());
            if (list != null) {
                list.remove(c);
            }
        }
        new HashMap(this.fH).forEach((uuid, ab) -> {
            if (ab.cy() == ag) {
                this.d(uuid);
            }
            return;
        });
        this.fA.remove(entity.getUniqueId());
        this.fB.remove(entity.getEntityId());
    }
    
    public void d(final ag o) {
        if (o != null) {
            if (o.aF() != null) {
                this.f((Entity)o.aF());
                return;
            }
            o.aM();
            this.fz.remove(o);
            final ArrayList list = this.fC.get(o.aE());
            if (list != null) {
                list.remove(o);
            }
        }
        new HashMap(this.fH).forEach((uuid, ab) -> {
            if (ab.cy() == ag) {
                this.d(uuid);
            }
        });
    }
    
    public void a(final ag ag, final boolean b, final boolean b2) {
        if (ag.aF() instanceof Player) {
            final ac ac = this.fI.get(ag.aF().getUniqueId());
            if (ac != null) {
                ac.W();
                this.fI.remove(ag.aF().getUniqueId());
            }
        }
        ag.a(b, b2);
        this.d(ag);
    }
    
    public void a(final ac ac, final boolean b, final boolean b2) {
        final ag renderer = ac.renderer;
        ac.W();
        this.fI.remove(renderer.aF().getUniqueId());
        renderer.a(b, b2);
        this.d(renderer);
    }
    
    public void e(final ag ag) {
        this.d(ag);
        ag.bk();
    }
    
    public boolean a(final LivingEntity livingEntity, final aB ab) {
        if (this.b(livingEntity)) {
            return false;
        }
        ab.d(livingEntity);
        this.fH.put(livingEntity.getUniqueId(), ab);
        return true;
    }
    
    public boolean a(final LivingEntity livingEntity, final ag ag) {
        if (this.b(livingEntity)) {
            return false;
        }
        final aB be = ag.be();
        if (be == null) {
            return false;
        }
        be.d(livingEntity);
        this.fH.put(livingEntity.getUniqueId(), be);
        return true;
    }
    
    public void removePassenger(final LivingEntity livingEntity) {
        this.d(livingEntity.getUniqueId());
    }
    
    public void d(final UUID uuid) {
        final aB ab = this.fH.get(uuid);
        if (ab == null) {
            return;
        }
        ab.removePassenger();
        this.fH.remove(uuid);
    }
    
    public void a(final aB ab) {
        if (ab == null || ab.jF == null) {
            return;
        }
        this.fH.remove(ab.jF.getUniqueId());
        ab.removePassenger();
    }
    
    public void f(final ag ag) {
        final Iterator<aB> iterator = ag.gm.iterator();
        while (iterator.hasNext()) {
            this.a(iterator.next());
        }
    }
    
    public boolean b(final LivingEntity livingEntity) {
        return this.fH.containsKey(livingEntity.getUniqueId());
    }
    
    public boolean b(final LivingEntity livingEntity, final ag ag) {
        final aB ab = this.fH.get(livingEntity.getUniqueId());
        return ab != null && ab.jE.jm == ag;
    }
    
    public aB c(final LivingEntity livingEntity) {
        return this.fH.get(livingEntity.getUniqueId());
    }
    
    public void a(final Player player, final boolean b) {
        this.removePassenger((LivingEntity)player);
        final Location clone = player.getLocation().clone();
        clone.setY((double)(jr.a(clone.getChunk(), clone.getBlockX(), clone.getBlockZ(), HeightMap.MOTION_BLOCKING) + 1.5f));
        if (b) {
            rA.d(() -> player2.teleport(location));
        }
        else {
            player.teleport(clone);
        }
    }
    
    public ag a(final LivingEntity livingEntity, final String s, final Location location, final String s2, final String s3) {
        final ag ag = new ag(this.fy.get(s2), false);
        ag.k(true);
        if (s3 != null && ag.T(s3) == null) {
            return null;
        }
        ag.c(location.getWorld());
        ag.b((al)null);
        ag.c((al)null);
        ag.f((al)null);
        ag.e((al)null);
        if (livingEntity == null) {
            ag.e(location);
            ag.aG();
            this.a(ag);
        }
        else {
            ag.b(livingEntity, false);
            this.a(ag);
        }
        ag.changePlayerSkin(s);
        return ag;
    }
    
    public ag x(final Player player) {
        final ac y = this.y(player);
        if (y == null) {
            return null;
        }
        return y.renderer;
    }
    
    public ac y(final Player player) {
        return this.fI.get(player.getUniqueId());
    }
    
    public af f(final Player player, final String s) {
        if (!sf.a((Event)new PlayerEmotePlayEvent(player, s))) {
            return af.CANCELLED;
        }
        final p empty = p.empty();
        final al a = this.a(s, (p<at>)empty);
        if (a == null || !empty.points()) {
            return af.UNKNOWN_EMOTE;
        }
        if (!player.isOnGround() && a.hX) {
            return af.CANCELLED;
        }
        if (this.y(player) != null) {
            this.z(player);
        }
        final ag a2 = this.a((LivingEntity)player, player.getName(), player.getLocation(), ((at)empty.v).getNamespacedID(), s);
        if (a2 == null) {
            return af.UNKNOWN_EMOTE;
        }
        this.fI.put(player.getUniqueId(), new ac(player, a2));
        rA.a(() -> {
            if (ac.fc.get()) {
                return;
            }
            else {
                ac.c((int)al.hK);
                return;
            }
        }, 43);
        a2.a(s, 0, false, () -> rA.d(() -> this.a(ac2)));
        return af.PLAY;
    }
    
    private al a(final String key, final p<at> p2) {
        al al = null;
        final Iterator<Map.Entry<String, ai>> iterator = this.fy.entrySet().iterator();
        while (iterator.hasNext()) {
            final ai ai = ((Map.Entry<K, ai>)iterator.next()).getValue();
            if (ai.gU.iw) {
                al = ai.gU.iu.get(key);
                p2.to((Object)ai.gU);
                if (al != null) {
                    break;
                }
                continue;
            }
        }
        return al;
    }
    
    public static ae a(final ag ag, final String key) {
        final ai ai = Y().an().get(key);
        if (ai == null) {
            return new ae(false, false, null);
        }
        final String namespacedID = ai.gU.getNamespacedID();
        if (namespacedID.equals(ag.aP())) {
            ag.a(key, 0, false, () -> g(ag2));
            return new ae(true, false, null);
        }
        a(namespacedID, ag.aH(), ag.aF()).a(key, 0, false, () -> g(ag3));
        return new ae(true, true, namespacedID);
    }
    
    private static void g(final ag ag) {
        if (!h(ag)) {
            rA.b(() -> {
                if (!h(ag2)) {
                    a("_iainternal:player", ag2.aH(), ag2.aF()).R("idle");
                }
            }, 1L);
        }
        else {
            ag.R("idle");
        }
    }
    
    private static ag a(final String s, final String s2, final LivingEntity livingEntity) {
        final ag a = Y().a(s, livingEntity, true);
        if (s2 != null) {
            a.changePlayerSkin(s2);
        }
        a.at();
        a.av();
        return a;
    }
    
    public ai ai() {
        return this.fy.get("_iainternal:player");
    }
    
    public List<String> aj() {
        return this.fE;
    }
    
    public List<String> ak() {
        return this.i(true);
    }
    
    public List<String> i(final boolean b) {
        final ArrayList list = new ArrayList();
        for (final Map.Entry<K, ai> entry : Y().fy.entrySet()) {
            if (b || !entry.getValue().gU.iw) {
                list.add(entry.getKey());
            }
        }
        return list;
    }
    
    public void al() {
        final ArrayList fe = new ArrayList();
        final ai ai = Y().ai();
        if (ai != null) {
            fe.addAll(ai.gU.getAnimationsNames());
            fe.remove("idle");
        }
        final Iterator<Map.Entry<String, ai>> iterator = this.fy.entrySet().iterator();
        while (iterator.hasNext()) {
            final ai ai2 = ((Map.Entry<K, ai>)iterator.next()).getValue();
            if (ai2.gU.iw) {
                ai2.gU.iu.forEach((s, p2) -> list.add(s));
                this.fG.add(ai2.gU.getNamespacedID());
                ai2.gU.iu.forEach((key, p2) -> this.fF.put(key, value));
            }
        }
        this.fE = fe;
    }
    
    public List<String> am() {
        return this.fG;
    }
    
    public HashMap<String, ai> an() {
        return this.fF;
    }
    
    public static boolean h(final ag ag) {
        return ag.aP().equals("_iainternal:player");
    }
    
    public void a(final Player player, final al al) {
        if (this.z(player)) {
            return;
        }
        sf.a((Event)new PlayerEmoteEndEvent(player, al.hG, PlayerEmoteEndEvent$Cause.STOP));
    }
    
    public boolean z(final Player player) {
        final ac y = this.y(player);
        if (y != null) {
            sf.a((Event)new PlayerEmoteEndEvent(player, y.renderer.gf.ai(null), PlayerEmoteEndEvent$Cause.STOP));
            this.a(y, false, false);
            return true;
        }
        return false;
    }
    
    private void a(final ac ac) {
        if (ac.renderer.ge) {
            return;
        }
        sf.a((Event)new PlayerEmoteEndEvent(ac.fb, ac.renderer.gf.ai(null), PlayerEmoteEndEvent$Cause.FINISHED));
        this.a(ac.renderer, true, false);
    }
    
    static {
        ad.fd = 0;
        fn = new NamespacedKey("itemsadder", "entity_mount_seat");
        fo = new NamespacedKey("itemsadder", "entity_mount_seat_custom_entity");
        fp = new NamespacedKey("itemsadder", "custom_entity");
        fq = new NamespacedKey("itemsadder", "custom_entity_player_skin");
    }
}
