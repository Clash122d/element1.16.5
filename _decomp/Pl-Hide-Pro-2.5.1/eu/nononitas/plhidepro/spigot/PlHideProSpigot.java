// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot;

import java.net.URLConnection;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.command.Command;
import org.bukkit.configuration.ConfigurationSection;
import java.io.InputStream;
import java.util.logging.Logger;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Paths;
import java.io.IOException;
import java.io.OutputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import org.bukkit.plugin.PluginManager;
import eu.nononitas.plhidepro.spigot.b.e;
import org.bukkit.event.Listener;
import java.util.List;
import java.util.Iterator;
import java.lang.reflect.Method;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.InvocationTargetException;
import eu.nononitas.plhidepro.spigot.c.d;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import com.comphenix.protocol.events.PacketListener;
import eu.nononitas.plhidepro.spigot.b.f;
import com.comphenix.protocol.events.ListenerOptions;
import java.util.Arrays;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.ProtocolLibrary;
import eu.nononitas.plhidepro.c.c;
import java.lang.reflect.Field;
import eu.nononitas.plhidepro.c.b;
import java.util.Map;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.a;
import org.bukkit.plugin.java.JavaPlugin;

public class PlHideProSpigot extends JavaPlugin
{
    public static final int a = 11;
    private static boolean b;
    private static PlHideProSpigot c;
    private static String d;
    private static a e;
    private static boolean f;
    private eu.nononitas.plhidepro.spigot.c.a g;
    
    public PlHideProSpigot() {
        this.g = new eu.nononitas.plhidepro.spigot.c.a("lists", this);
    }
    
    public static boolean a() {
        return PlHideProSpigot.f;
    }
    
    public static void a(final boolean f) {
        PlHideProSpigot.f = f;
    }
    
    @Nullable
    public static String a(final String s) {
        String s2 = e().getConfig().getString(s);
        if (s2 != null) {
            s2 = PlHidePro.a(s2);
        }
        return s2;
    }
    
    public static String b() {
        return PlHideProSpigot.d;
    }
    
    public static a c() {
        return PlHideProSpigot.e;
    }
    
    public static boolean d() {
        return PlHideProSpigot.b;
    }
    
    public static PlHideProSpigot e() {
        return PlHideProSpigot.c;
    }
    
    public static String f() {
        return Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
    }
    
    private static void j() {
        Field declaredField;
        try {
            declaredField = Class.forName("org.bukkit.craftbukkit." + f() + ".CraftServer").getDeclaredField("commandMap");
            declaredField.setAccessible(true);
        }
        catch (final NoSuchFieldException | ClassNotFoundException ex) {
            ((Throwable)ex).printStackTrace();
            return;
        }
        SimpleCommandMap obj;
        try {
            obj = (SimpleCommandMap)declaredField.get(Bukkit.getServer());
        }
        catch (final IllegalAccessException ex2) {
            ex2.printStackTrace();
            return;
        }
        Field declaredField2;
        try {
            declaredField2 = SimpleCommandMap.class.getDeclaredField("knownCommands");
            declaredField2.setAccessible(true);
        }
        catch (final NoSuchFieldException ex3) {
            ex3.printStackTrace();
            return;
        }
        Map map;
        try {
            map = (Map)declaredField2.get(obj);
        }
        catch (final IllegalAccessException ex4) {
            ex4.printStackTrace();
            return;
        }
        map.forEach((substring, p1) -> {
            if (substring.toLowerCase().contains(":")) {
                substring.indexOf(":");
                final int endIndex;
                substring.substring(0, endIndex);
                substring = substring.substring(endIndex + 1);
                final String s;
                eu.nononitas.plhidepro.c.b.a(s, substring);
            }
        });
    }
    
    public void onEnable() {
        loadConfig0();
        PlHideProSpigot.c = this;
        final String name = Bukkit.getServer().getClass().getPackage().getName();
        final String substring = name.substring(name.lastIndexOf("v"));
        PlHideProSpigot.b = (substring.equals("v1_8_R3") || substring.contains("v1_9_R") || substring.contains("v1_10_R1") || substring.contains("v1_11_R1") || substring.contains("v1_12_R1"));
        PlHideProSpigot.d = (PlHideProSpigot.b ? "MC|Brand" : "minecraft:brand");
        eu.nononitas.plhidepro.c.c.a = this.getDescription().getVersion();
        this.g();
        this.reloadConfig();
        if (!this.g.a()) {
            this.g.b();
        }
        this.g.c();
        PlHideProSpigot.e = eu.nononitas.plhidepro.a.a(this.getDataFolder().getPath(), this.getConfig().getBoolean("debug"));
        PlHidePro.a(new eu.nononitas.plhidepro.spigot.c.b());
        this.l();
        eu.nononitas.plhidepro.spigot.a.b.a();
        if (ProtocolLibrary.getPlugin().getDescription().getVersion().startsWith("4.")) {
            this.getLogger().severe("Incompatible ProtocolLib version detected. Please use at least version 5.0.0");
            this.getPluginLoader().disablePlugin((Plugin)this);
            return;
        }
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new f((Plugin)this, ListenerPriority.HIGHEST, Arrays.asList(PacketType.Play.Server.TAB_COMPLETE, PacketType.Play.Client.TAB_COMPLETE), new ListenerOptions[] { ListenerOptions.ASYNC }));
        if (!d()) {
            ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new eu.nononitas.plhidepro.spigot.b.b(e(), PacketType.Play.Server.COMMANDS));
        }
        this.k();
        this.getCommand("plhide").setExecutor((CommandExecutor)new eu.nononitas.plhidepro.spigot.a());
        this.getCommand("plhide").setTabCompleter((TabCompleter)new eu.nononitas.plhidepro.spigot.a());
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
            eu.nononitas.plhidepro.c.c.a(false);
            final List list;
            list.forEach(msg -> {
                if (!msg.equalsIgnoreCase("FileNotFound")) {
                    Bukkit.getLogger().info(msg);
                }
                return;
            });
            Bukkit.getScheduler().runTask((Plugin)this, () -> {
                final d d = new d((Plugin)this, 5014);
                d.a(new d.h("players", () -> Bukkit.getOnlinePlayers().size()));
                d.a(new d.h("servers", () -> 1));
                d.a(new d.g("op-protection", () -> String.valueOf(this.getConfig().getBoolean("op-protection"))));
                d.a(new d.g("update-notify", () -> String.valueOf(this.getConfig().getBoolean("update-notify"))));
                if (list2.stream().anyMatch(s -> s.equalsIgnoreCase("FileNotFound"))) {
                    d.b();
                }
            });
            return;
        });
        try {
            final Method declaredMethod = this.getServer().getMessenger().getClass().getDeclaredMethod("addToOutgoing", Plugin.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.getServer().getMessenger(), this, b());
        }
        catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
            this.getLogger().severe("Failed to register brand channel");
            ((Throwable)ex).printStackTrace();
        }
        Bukkit.getScheduler().runTask((Plugin)this, () -> {
            j();
            if (this.getConfig().getBoolean("bungee-mode")) {
                a(true);
                eu.nononitas.plhidepro.spigot.c.c.a(this.getConfig().getString("ip"), this.getConfig().getInt("port"));
                eu.nononitas.plhidepro.spigot.c.c.a().c();
            }
            return;
        });
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            PlHidePro.a().a((PlHidePlayer)new eu.nononitas.plhidepro.spigot.a.a((Player)iterator.next()));
        }
    }
    
    public void onDisable() {
        PlHideProSpigot.e.b();
        eu.nononitas.plhidepro.spigot.c.c.b();
    }
    
    private void k() {
        final PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents((Listener)new eu.nononitas.plhidepro.spigot.b.d(), (Plugin)this);
        pluginManager.registerEvents((Listener)new eu.nononitas.plhidepro.spigot.b.a(), (Plugin)this);
        pluginManager.registerEvents((Listener)new e(), (Plugin)this);
        eu.nononitas.plhidepro.spigot.b.e.a();
    }
    
    void g() {
        if (!new File(this.getDataFolder(), "config.yml").exists()) {
            this.saveDefaultConfig();
        }
    }
    
    public FileConfiguration h() {
        return this.g.e();
    }
    
    public void i() {
        this.g.c();
    }
    
    private void l() {
        int i = e().getConfig().getInt("version");
        final int n = 11;
        final Logger logger = e().getLogger();
        final File dataFolder = e().getDataFolder();
        final File obj = new File(dataFolder, "backups");
        final File file = new File(e().getDataFolder(), "config_with_explanations.yml");
        try (final InputStream resource = e().getResource("config.yml");
             final FileOutputStream fileOutputStream = new FileOutputStream(file)) {
            file.createNewFile();
            ByteStreams.copy(resource, (OutputStream)fileOutputStream);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
        if (i < n) {
            obj.mkdir();
            try {
                logger.warning("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§eNew config version available. Creating backup with the name §cconfig-old-" + i + ".yml in the backups folder");
                Files.copy(Paths.get(dataFolder + "/config.yml", new String[0]), Paths.get(obj + "/config-old-" + i + ".yml", new String[0]), StandardCopyOption.REPLACE_EXISTING);
            }
            catch (final IOException ex2) {
                ex2.printStackTrace();
            }
            final FileConfiguration config = e().getConfig();
            while (i < n) {
                switch (i) {
                    case 9: {
                        config.set("block-plugin-named-commands-tabcomplete", (Object)null);
                        config.set("block-plugin-named-commands-execution", (Object)null);
                        final ConfigurationSection configurationSection = config.getConfigurationSection("groups");
                        for (final String s : configurationSection.getKeys(false)) {
                            configurationSection.set(s + ".group-mode-commands", (Object)null);
                            configurationSection.set(s + ".group-mode-tabcomplete", (Object)null);
                        }
                        break;
                    }
                    case 10: {
                        final ConfigurationSection configurationSection2 = config.getConfigurationSection("groups");
                        for (final String str : configurationSection2.getKeys(false)) {
                            configurationSection2.set(str + ".inherited-groups", (Object)configurationSection2.getList(str + ".included-groups"));
                            configurationSection2.set(str + ".included-groups", (Object)null);
                        }
                        break;
                    }
                }
                config.set("version", (Object)(++i));
                e().saveConfig();
            }
        }
    }
    
    static {
        PlHideProSpigot.f = false;
    }
}
