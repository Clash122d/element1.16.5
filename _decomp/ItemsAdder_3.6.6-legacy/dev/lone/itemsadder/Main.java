// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder;

import java.net.URLConnection;
import org.bukkit.entity.Player;
import ia.m.eL;
import java.util.List;
import java.io.IOException;
import com.google.gson.Gson;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.event.player.PlayerQuitEvent;
import ia.m.rA;
import org.bukkit.event.player.PlayerJoinEvent;
import dev.lone.itemsadder.Core.OtherPlugins.Mimic.MimicRegistryManager;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import ia.m.nK;
import com.comphenix.protocol.ProtocolLibrary;
import ia.m.fh;
import ia.m.gG;
import ia.m.gB;
import ia.m.jd;
import ia.m.ad;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import ia.m.ix;
import ia.m.hT;
import ia.m.hQ;
import ia.m.hW;
import ia.m.hX;
import ia.m.ib;
import ia.m.io;
import ia.m.hP;
import ia.m.ig;
import ia.m.ih;
import ia.m.ip;
import ia.m.iq;
import ia.m.ie;
import ia.m.id;
import ia.m.ij;
import ia.m.ik;
import ia.m.ia;
import ia.m.hS;
import ia.m.ir;
import ia.m.ic;
import ia.m.ii;
import ia.m.if;
import ia.m.hR;
import ia.m.hO;
import ia.m.hV;
import ia.m.im;
import ia.m.in;
import ia.m.hU;
import ia.m.hZ;
import ia.m.il;
import ia.m.hY;
import ia.m.hN;
import ia.m.it;
import ia.m.is;
import com.google.gson.JsonObject;
import java.util.Iterator;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ItemStack;
import dev.lone.LoneLibs.armorequip.ArmorListener;
import org.bukkit.Keyed;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.Material;
import org.bukkit.event.Event;
import ia.m.hw;
import ia.m.gK;
import ia.m.go;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import ia.m.gn;
import ia.m.sf;
import ia.m.gp;
import ia.m.iA;
import ia.m.iE;
import ia.m.pF;
import ia.m.R;
import ia.m.L;
import dev.lone.itemsadder.Core.OtherPlugins.Vault.GenericVaultManager;
import fr.mrmicky.fastinv.FastInvManager;
import dev.lone.itemsadder.Core.OtherPlugins.AdvancedSlimePaperWrapper;
import dev.lone.itemsadder.Core.OtherPlugins.vulcan.VulcanHook;
import dev.lone.itemsadder.Core.OtherPlugins.Denizen.DenizenHook;
import dev.lone.itemsadder.Core.OtherPlugins.ItemBridge.ItemBridgeHook;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.MythicMobsHook;
import dev.lone.itemsadder.api.Skript.SkriptManager;
import me.libraryaddict.disguise.utilities.LibsPremium;
import dev.lone.itemsadder.Core.OtherPlugins.rwg.RwgCompat;
import dev.lone.itemsadder.Core.OtherPlugins.viaversion.Protocol;
import dev.lone.itemsadder.Core.OtherPlugins.Citizens.CitizensHook;
import dev.lone.itemsadder.Core.OtherPlugins.Glow;
import ia.m.rs;
import dev.lone.itemsadder.Core.OtherPlugins.CustomCrafting.CustomCraftingAPIWrapper;
import org.bukkit.util.Consumer;
import org.bukkit.event.Listener;
import ia.m.F;
import org.bukkit.ChatColor;
import ia.m.rL;
import ia.m.iV;
import ia.m.ms;
import ia.m.iY;
import org.bukkit.Bukkit;
import ia.m.ru;
import dev.lone.LoneLibs.LoneLibs$CompareVersionResult;
import dev.lone.LoneLibs.LoneLibs;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.ProtectionPlugins;
import org.bukkit.command.PluginCommand;
import dev.lone.itemsadder.Core.OtherPlugins.PAPI.PAPI_PlayerStats;
import dev.lone.itemsadder.Core.OtherPlugins.PAPI.PAPI_FontImages;
import ia.m.iL;
import ia.m.rq;
import ia.m.rd;
import ia.m.sn;
import lonelibs.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import ia.m.G;
import dev.lone.LoneLibs.chat.Msg;
import org.bukkit.plugin.Plugin;
import ia.m.U;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements U
{
    public static String b;
    public static String zU;
    public static String zV;
    public static final String zW = "dev.lone.itemsadder";
    private static volatile Main zX;
    private static volatile Plugin a;
    public static Msg zY;
    private G cs;
    private BukkitAudiences zZ;
    public static sn Aa;
    public static boolean Ab;
    public static boolean Ac;
    public static boolean Ad;
    public static boolean Ae;
    public static boolean Af;
    public static boolean Ag;
    public static boolean Ah;
    public static boolean Ai;
    public static boolean Aj;
    public static boolean Ak;
    public static boolean Al;
    public static boolean hasGlowAPI;
    public static boolean Am;
    public static boolean An;
    public static boolean Ao;
    public static boolean Ap;
    public static boolean Aq;
    public static boolean Ar;
    public static boolean hasViaVersion;
    public static boolean As;
    public static boolean At;
    public static boolean Au;
    public static boolean Av;
    public static rd Aw;
    public static rq Ax;
    public static boolean Ay;
    public iL Az;
    private PAPI_FontImages AA;
    private PAPI_PlayerStats AB;
    public static boolean AC;
    public boolean AD;
    
    public Main() {
        this.AD = false;
    }
    
    public static Main iU() {
        return Main.zX;
    }
    
    public static Plugin iV() {
        return (Plugin)Main.zX;
    }
    
    public static PluginCommand bs(final String s) {
        return iU().getCommand(s);
    }
    
    public BukkitAudiences iW() {
        if (this.zZ == null) {
            throw new IllegalStateException("Tried to access Adventure when the plugin was disabled!");
        }
        return this.zZ;
    }
    
    public static boolean iX() {
        return Main.zV.equals(new String(new byte[] { 37, 37, 95, 95, 85, 83, 69, 82, 78, 65, 77, 69, 95, 95, 37, 37 }));
    }
    
    public void onLoad() {
        Main.zX = this;
        ((Main)(Main.a = (Plugin)this)).ja();
        Main.zY = new Msg(Main.Ax.dR("prefix"));
        ProtectionPlugins.register((Plugin)this);
    }
    
    public void onEnable() {
        loadConfig0();
        int n = 0;
        try {
            final LoneLibs$CompareVersionResult compareVersion = LoneLibs.compareVersion("1.0.54");
            n = ((compareVersion == LoneLibs$CompareVersionResult.INSTALLED_IS_SAME || compareVersion == LoneLibs$CompareVersionResult.INSTALLED_IS_NEWER) ? 1 : 0);
        }
        catch (final Throwable t) {}
        if (n == 0) {
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("Please update LoneLibs! https://a.devs.beer/ia-install-lonelibs");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            Bukkit.getPluginManager().disablePlugin(iV());
            Bukkit.shutdown();
        }
        if (!iY.i((Plugin)this)) {
            return;
        }
        ms.init();
        iV.init();
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("ProtocolLib");
        if (plugin == null) {
            ru.dU("Please install ProtocolLib. Follow the installation tutorial: http://a.devs.beer/ia-missing-lib");
        }
        else {
            final String[] split = plugin.getDescription().getVersion().split("\\.");
            if (rL.m(split[0], 0) < 5 && ((iY.Gd && (rL.m(split[0], 0) < 4 || rL.m(split[1], 0) < 7)) || rL.m(split[0], 0) < 4 || rL.m(split[1], 0) < 6)) {
                ru.dU("Please update ProtocolLib. Follow the installation tutorial: http://a.devs.beer/update-plib");
            }
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
            String zv = null;
            if (iX()) {
                try {
                    g("https://api.spigotmc.org/simple/0.2/index.php?action=getAuthor&id=" + Main.b, 15000);
                    final JsonObject jsonObject;
                    if (jsonObject == null) {
                        throw new RuntimeException("User not found");
                    }
                    else {
                        jsonObject.get("username").getAsString();
                        ru.dT(ChatColor.GREEN + "[License] Spigot product licensed to: " + ChatColor.AQUA + zv + " (" + Main.b);
                    }
                }
                catch (final RuntimeException ex2) {}
                catch (final Exception ex3) {
                    ru.dT(ChatColor.YELLOW + "You can ignore this message: Can't connect to SpigotMC.org, probably internet connection is blocked.\n" + ChatColor.GRAY + "( " + ex3.getMessage() + " ) - User ID: " + Main.b);
                }
            }
            else {
                zv = Main.zV;
                ru.dT(ChatColor.GREEN + "[License] Store product licensed to: " + ChatColor.AQUA + zv + " (" + Main.b);
            }
            if (zv == null) {
                ru.dU("[License] Unknown user ID: " + ChatColor.AQUA + Main.b);
            }
            return;
        });
        Bukkit.getPluginManager().registerEvents((Listener)new F(Main.a), Main.a);
        if (!iV.FG) {
            this.zZ = BukkitAudiences.create((Plugin)this);
        }
        Main.AC = !Main.Aw.a("disable-plugin-loading-messages_DONT_ASK_ME_FOR_SUPPORT_IF_YOU_SET_TRUE__THANKS", false);
        ru.pn();
        if (Main.Aw.a("update-checker", true)) {
            new d(this, 73355).a((Consumer<String>)(anotherString -> {
                final String version = this.getDescription().getVersion();
                if (!version.equalsIgnoreCase(anotherString)) {
                    ru.dT(" ");
                    ru.dT(ChatColor.GREEN + "UPDATE available: " + ChatColor.AQUA + "https://www.spigotmc.org/resources/73355/");
                    ru.dT(ChatColor.DARK_GRAY + "Current version: " + version + ChatColor.DARK_GRAY + " | Online version: " + anotherString);
                    ru.dT(" ");
                    this.AD = true;
                }
            }));
        }
        if (iY()) {
            ru.dU(ChatColor.RED + "YOU RELOADED THE PLUGIN/SERVER, this may cause bugs.");
            ru.dU(ChatColor.DARK_GRAY + "Next time use &b/iareload" + ChatColor.DARK_GRAY + " to reload configurations.");
            ru.dU(ChatColor.DARK_GRAY + "&bRestart the server" + ChatColor.DARK_GRAY + " if you want to update the plugin jar.\n\n");
        }
        System.setProperty("ItemsAdderLoaded", "yeaboi");
        Main.Ac = bv("MythicMobs");
        if (Main.Ac && !bt("io.lumine.mythic.api.skills.ISkillMechanic")) {
            Main.Ac = false;
            ru.dU("Failed to hook into MythicMobs. Please update to Mythicmobs 5.0.1 or greather.");
        }
        Main.Ae = bv("Mimic");
        Main.Ad = bv("RPGInventory");
        Main.Af = bv("PlaceholderAPI");
        Main.Ag = bv("Vault");
        Main.Ah = bv("PermissionsEx");
        Main.Ai = bv("MMOItems");
        Main.Aj = bv("HyperStones");
        Main.Ak = bv("CustomCrafting");
        if (Main.Ak) {
            CustomCraftingAPIWrapper.init(ru::dU);
        }
        Main.Al = bv("CraftEnhance");
        Glow.init(Main.hasGlowAPI = bv("GlowAPI"), rs::J);
        Main.An = bv("Orebfuscator");
        Main.Ao = bv("ExecutableItems");
        Main.Ap = bv("AdvancedEnchantments");
        Main.Aq = bv("Realistic_World");
        Main.Ar = bu("Citizens");
        CitizensHook.hookIfNeeded();
        Protocol.setHasViaVersion(Main.hasViaVersion = bv("ViaVersion"), iY.Ga);
        Main.As = bv("ItemBridge");
        Main.At = bv("ModelEngine");
        Main.Au = bv("Denizen");
        Main.Av = bv("EpicBackpacks");
        Main.Am = bv("Slimefun");
        if (Main.Aq) {
            RwgCompat.inst().enable();
        }
        Main.Aa = sn.pP();
        Main.Ab = bv("LibsDisguises");
        if (Main.Ab) {
            try {
                final String replace = LibsPremium.getPluginInformation().getBuildNumber().replace("#", "");
                if (rL.g(replace) && Integer.parseInt(replace) < 764) {
                    ru.dU("LibsDisguises is not updated! Please update it to make (legacy) custom mobs working: " + ChatColor.AQUA + "ci.md-5.net/job/LibsDisguises/");
                }
            }
            catch (final Throwable t2) {}
        }
        if (!bv("ProtocolLib")) {
            ru.dU("ProtocolLib not installed, please install it: " + ChatColor.AQUA + "www.spigotmc.org/resources/1997/");
            return;
        }
        if (!bv("LoneLibs")) {
            ru.dU("LoneLibs not installed, please install it: " + ChatColor.AQUA + "www.spigotmc.org/resources/75974/");
            return;
        }
        if (bv("Skript")) {
            new SkriptManager().init(this);
        }
        if (Main.Ac) {
            MythicMobsHook.inst().register((Plugin)this);
        }
        if (Main.As) {
            ItemBridgeHook.hook((Plugin)this);
        }
        if (Main.Au) {
            DenizenHook.hook();
        }
        if (bv("Vulcan")) {
            VulcanHook.register(Main.a, player -> G.k().ba.QM.by(player), ru::dU);
        }
        AdvancedSlimePaperWrapper.init();
        try {
            FastInvManager.register((Plugin)this);
        }
        catch (final IllegalStateException ex) {}
        GenericVaultManager.init(ru::dU);
        L.c((Plugin)this);
        this.cs = G.a((Plugin)this);
        this.iZ();
        if (R.dU) {
            new pF((Plugin)this).register();
        }
        new iE().register((Plugin)this);
        if (Main.Aw.cP("items.give_death_location_maps")) {
            new iA((Plugin)this);
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this);
        sf.a((Listener)new gp(), (Plugin)this);
        sf.a((Listener)new gn(), (Plugin)this);
        if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId()) {
            sf.a((Listener)new go(), (Plugin)this);
        }
        new gK().register();
        final hw hw = new hw();
        Bukkit.getServer().getPluginManager().callEvent((Event)hw);
        if (hw.isCancelled()) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
                while (true) {
                    if (this.cs.ak) {
                        if (!this.cs.al) {
                            continue;
                        }
                        else {
                            break;
                        }
                    }
                }
                Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
                    G.k().aq.forEach((p2, el) -> {
                        Material.values();
                        final Object o = new Random();
                        el.setType(array[random.nextInt(array.length - 1)]);
                        el.gO();
                        return;
                    });
                    G.k().bC.t();
                    G.k().bD.yM.clear();
                    G.k().bD.yN.clear();
                    G.k().bR.EX.jp().clear();
                    G.k().s();
                    gK.q();
                    final ArrayList list = new ArrayList();
                    Bukkit.recipeIterator().forEachRemaining(recipe2 -> {
                        if (recipe2 instanceof Keyed) {
                            final Keyed keyed2 = (Keyed)recipe2;
                            if (!(!keyed2.getKey().getNamespace().equals("minecraft"))) {
                                list2.add(keyed2);
                            }
                        }
                        return;
                    });
                    list.iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        Bukkit.removeRecipe(iterator3.next().getKey());
                    }
                }, rL.a(15, 32) * 20L);
            });
            return;
        }
        this.Az = new iL((Plugin)this);
        new ArmorListener().register((Plugin)this);
        if (Main.Aw.cP("recipes.remove-vanilla-recipes.enabled")) {
            final boolean booleanValue = Main.Aw.a("debug.recipes.log-recipes-removed-vanilla", false);
            for (String s : Main.Aw.cI("recipes.remove-vanilla-recipes.list")) {
                if (Main.Aw.a("recipes.remove-vanilla-recipes.list." + s, Boolean.valueOf(false))) {
                    for (Recipe recipe : Bukkit.getRecipesFor(new ItemStack(Material.valueOf(s)))) {
                        if (recipe instanceof Keyed) {
                            final Keyed keyed = (Keyed)recipe;
                            if (!keyed.getKey().getNamespace().equals("minecraft")) {
                                continue;
                            }
                            Bukkit.removeRecipe(keyed.getKey());
                            if (!booleanValue) {
                                continue;
                            }
                            ru.dV("Removed recipe " + keyed.getKey());
                        }
                    }
                }
            }
        }
    }
    
    public static boolean iY() {
        return System.getProperties().containsKey("ItemsAdderLoaded");
    }
    
    private void iZ() {
        new is();
        new it();
        new hN();
        new hY();
        new il();
        new hZ();
        new hU();
        new in();
        new im();
        new hV();
        new hO();
        new hR();
        new if();
        new ii();
        new ic();
        new ir();
        new hS();
        new ia();
        new ik();
        new ij();
        new id();
        new ie();
        new iq();
        new ip();
        new ih();
        new ig();
        new hP();
        new io();
        new ib();
        new hX();
        new hW();
        new hQ();
        new hT();
        new ix();
    }
    
    public void ja() {
        Main.Aw = new rd((Plugin)this, true, "config.yml", true, false);
        Main.Ax = new rq((Plugin)this, Main.Aw.B("config_files.lang", "en"), true);
        if (!Main.Aw.a("update-checker", true)) {
            this.AD = false;
        }
        ru.a(Main.Ax.dR("prefix"), (Plugin)this);
        R.d((Plugin)this);
        Main.Aw = new rd((Plugin)this, true, "config.yml", true, true);
        R.Q();
    }
    
    @EventHandler
    private void b(final PluginEnableEvent pluginEnableEvent) {
        if (pluginEnableEvent.getPlugin().getName().equals("CustomCrafting")) {
            Main.Ak = true;
            CustomCraftingAPIWrapper.init(ru::dU);
        }
        if (pluginEnableEvent.getPlugin().getName().equals("CraftEnhance")) {
            Main.Al = true;
        }
        if (pluginEnableEvent.getPlugin().getName().equals("Slimefun")) {
            Main.Am = true;
        }
        CitizensHook.hookIfNeeded(pluginEnableEvent.getPlugin());
        if (pluginEnableEvent.getPlugin().getName().equals("HyperStones")) {
            Main.Aj = true;
        }
        if (pluginEnableEvent.getPlugin().getName().equals("Realistic_World")) {
            Main.Aq = true;
            RwgCompat.inst().enable();
        }
        if (GenericVaultManager.vaultHook != null && GenericVaultManager.vaultHook.chat == null) {
            GenericVaultManager.tryInitVault();
        }
    }
    
    @EventHandler
    private void b(final PluginDisableEvent pluginDisableEvent) {
        if (pluginDisableEvent.getPlugin().getName().equals(this.getName())) {
            return;
        }
        if (this.cs != null) {
            this.cs.b(pluginDisableEvent.getPlugin());
        }
    }
    
    public void onDisable() {
        if (Main.Ar) {
            CitizensHook.unregister();
        }
        if (Main.Ac) {
            MythicMobsHook.inst().unregister();
        }
        if (Main.As) {
            ItemBridgeHook.unhook();
        }
        if (Main.Au) {
            DenizenHook.unhook();
        }
        if (ad.X()) {
            ad.Y().Z();
        }
        if (this.cs != null) {
            this.cs.a(false);
            this.cs.t();
            this.cs.v();
            jd.Z();
            gB.b(this.cs.bK);
            gG.t();
            gB.b(this.cs.bL);
            gB.b(this.cs.bM);
            gB.b(this.cs.bN);
        }
        fh.gj();
        ProtocolLibrary.getProtocolManager().removePacketListeners((Plugin)this);
        nK.unregister();
        if (this.zZ != null) {
            this.zZ.close();
            this.zZ = null;
        }
        if (ms.X()) {
            ms.kG().t();
        }
        Main.zX = null;
    }
    
    @EventHandler
    private void b(final ItemsAdderLoadDataEvent itemsAdderLoadDataEvent) {
        if (Main.Af) {
            try {
                if (this.AA != null) {
                    this.AA.unregister();
                }
                if (this.AB != null) {
                    this.AB.unregister();
                }
            }
            catch (final Throwable t) {}
            (this.AA = new PAPI_FontImages()).register();
            (this.AB = new PAPI_PlayerStats()).register();
        }
        if (Main.Ae) {
            MimicRegistryManager.register((Plugin)this);
        }
    }
    
    @EventHandler
    private void a(final PlayerJoinEvent playerJoinEvent) {
        if (this.AD && playerJoinEvent.getPlayer().isOp()) {
            rA.b(() -> ru.n(playerJoinEvent2.getPlayer(), ChatColor.GREEN + "UPDATE available: " + ChatColor.AQUA + "https://www.spigotmc.org/resources/73355/"), 80L);
        }
    }
    
    @EventHandler
    private void a(final PlayerQuitEvent playerQuitEvent) {
        if (ms.X()) {
            ms.aY(playerQuitEvent.getPlayer());
        }
    }
    
    public File getFile() {
        return super.getFile();
    }
    
    public static boolean bt(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    private static boolean bu(final String s) {
        return Bukkit.getPluginManager().isPluginEnabled(s);
    }
    
    public static boolean bv(final String s) {
        return Bukkit.getPluginManager().getPlugin(s) != null;
    }
    
    public static boolean bw(final String s) {
        final Plugin plugin = Bukkit.getPluginManager().getPlugin(s);
        if (plugin == null) {
            return false;
        }
        Bukkit.getPluginManager().disablePlugin(plugin);
        return true;
    }
    
    public static YamlConfiguration f(final File file) {
        try {
            if (a(file, "plugin.yml") == null) {
                return null;
            }
            final YamlConfiguration yamlConfiguration = new YamlConfiguration();
            yamlConfiguration.loadFromString(a(file, "plugin.yml"));
            return yamlConfiguration;
        }
        catch (final InvalidConfigurationException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static String a(final File file, final String name) {
        try {
            final JarFile jarFile = new JarFile(file);
            String s;
            try (final InputStream inputStream = jarFile.getInputStream(jarFile.getJarEntry(name))) {
                s = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).lines().collect(Collectors.joining("\n"));
            }
            finally {
                jarFile.close();
            }
            return s;
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static String bx(String name) {
        if (!name.startsWith("/")) {
            name = "/" + name;
        }
        final InputStream resourceAsStream = Main.class.getResourceAsStream(name);
        final InputStreamReader in = new InputStreamReader(resourceAsStream);
        final BufferedReader bufferedReader = new BufferedReader(in);
        final StringBuffer sb = new StringBuffer();
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            sb.append(line);
        }
        bufferedReader.close();
        in.close();
        resourceAsStream.close();
        return sb.toString();
    }
    
    public static String g(final File file) {
        final FileInputStream in = new FileInputStream(file);
        final InputStreamReader in2 = new InputStreamReader(in);
        final BufferedReader bufferedReader = new BufferedReader(in2);
        final StringBuffer sb = new StringBuffer();
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            sb.append(line);
        }
        bufferedReader.close();
        in2.close();
        in.close();
        return sb.toString();
    }
    
    public static JsonObject g(final String spec, final int n) {
        final HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(spec).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Macintosh; U; Intel Mac OS X 10.4; en-US; rv:1.9.2.2) Gecko/20100316 Firefox/3.6.2");
        httpURLConnection.setRequestProperty("Content-length", "0");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setConnectTimeout(n);
        httpURLConnection.setReadTimeout(n);
        httpURLConnection.connect();
        final int responseCode = httpURLConnection.getResponseCode();
        switch (responseCode) {
            case 200:
            case 201: {
                final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                final StringBuilder sb = new StringBuilder();
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    sb.append(line).append("\n");
                }
                bufferedReader.close();
                httpURLConnection.disconnect();
                return (JsonObject)new Gson().fromJson(sb.toString(), (Class)JsonObject.class);
            }
            case 404: {
                return null;
            }
            default: {
                httpURLConnection.disconnect();
                throw new IOException("Error connecting: " + responseCode);
            }
        }
    }
    
    static {
        Main.b = "1132902";
        Main.zU = "-981524204";
        Main.zV = "%%__USERNAME__%%";
    }
}
