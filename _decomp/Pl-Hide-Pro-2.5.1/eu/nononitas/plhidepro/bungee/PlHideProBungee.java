// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Paths;
import java.io.File;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import java.util.List;
import net.md_5.bungee.api.plugin.PluginManager;
import java.util.concurrent.TimeUnit;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;
import dev.simplix.protocolize.api.Protocolize;
import net.md_5.bungee.api.plugin.Command;
import eu.nononitas.plhidepro.bungee.b.e;
import eu.nononitas.plhidepro.bungee.c.c;
import java.util.Iterator;
import java.util.logging.Logger;
import java.lang.reflect.Field;
import net.md_5.bungee.api.ProxyServer;
import com.google.common.collect.Multimap;
import eu.nononitas.plhidepro.bungee.c.d;
import eu.nononitas.plhidepro.bungee.c.b;
import net.md_5.bungee.config.Configuration;
import org.jetbrains.annotations.Nullable;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.bungee.c.a;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;

public class PlHideProBungee extends Plugin implements Listener
{
    public static final String a = "§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r";
    public static final int b = 9;
    private static PlHideProBungee c;
    private static a d;
    private static a e;
    private static eu.nononitas.plhidepro.a f;
    
    static void a() {
        if (!PlHideProBungee.d.c()) {
            PlHideProBungee.d.b();
        }
        PlHideProBungee.d.e();
    }
    
    public static eu.nononitas.plhidepro.a b() {
        return PlHideProBungee.f;
    }
    
    @Nullable
    public static String a(final String s) {
        String s2 = c().getString(s);
        if (s2 != null) {
            s2 = PlHidePro.a(s2);
        }
        return s2;
    }
    
    public static Configuration c() {
        return PlHideProBungee.d.f();
    }
    
    public static a d() {
        return PlHideProBungee.d;
    }
    
    public static a e() {
        return PlHideProBungee.e;
    }
    
    public static PlHideProBungee f() {
        return PlHideProBungee.c;
    }
    
    public static void g() {
        if (c().getBoolean("bungee-mode")) {
            eu.nononitas.plhidepro.bungee.c.b.a();
            eu.nononitas.plhidepro.bungee.c.d.a(c().getString("ip"), c().getInt("port"));
        }
    }
    
    private static void i() {
        Field declaredField;
        try {
            declaredField = Class.forName("net.md_5.bungee.api.plugin.PluginManager").getDeclaredField("commandsByPlugin");
            declaredField.setAccessible(true);
        }
        catch (final NoSuchFieldException | ClassNotFoundException ex) {
            ((Throwable)ex).printStackTrace();
            return;
        }
        Multimap multimap;
        try {
            multimap = (Multimap)declaredField.get(ProxyServer.getInstance().getPluginManager());
        }
        catch (final IllegalAccessException ex2) {
            ex2.printStackTrace();
            return;
        }
        multimap.forEach((plugin, command) -> {
            if (plugin != null) {
                eu.nononitas.plhidepro.c.b.a(plugin.getDescription().getName(), command.getName());
            }
        });
    }
    
    public static boolean h() {
        final Configuration section = c().getSection("groups");
        final Logger logger = f().getLogger();
        boolean b = true;
        if (!section.contains("default")) {
            logger.severe("default group is missing");
            b = false;
        }
        for (final String s : section.getKeys()) {
            if (!section.contains(s + ".commands")) {
                logger.severe("The list commands is missing for the group " + s);
                b = false;
            }
            if (!section.contains(s + ".tabcomplete")) {
                logger.severe("The list tabcomplete is missing for the group " + s);
                b = false;
            }
            if (!section.contains(s + ".priority")) {
                logger.severe("The option priority is missing for the group " + s);
                b = false;
            }
            if (!section.contains(s + ".blocked-command-message")) {
                logger.severe("The option blocked-command-message is missing for the group " + s);
                b = false;
            }
            if (!section.contains(s + ".servers")) {
                logger.severe("The list servers is missing for the group " + s);
                b = false;
            }
            if (!section.contains(s + ".inherited-groups")) {
                logger.severe("The option inherited-groups is missing for the group " + s);
                b = false;
            }
        }
        return b;
    }
    
    public void onEnable() {
        PlHideProBungee.c = this;
        PlHideProBungee.d = new a("config");
        PlHideProBungee.e = new a("lists");
        if (!PlHideProBungee.e.c()) {
            PlHideProBungee.e.a();
        }
        PlHideProBungee.e.e();
        a();
        this.j();
        PlHideProBungee.f = eu.nononitas.plhidepro.a.a(this.getDataFolder().getPath(), c().getBoolean("debug"));
        PlHidePro.a(new c());
        h();
        eu.nononitas.plhidepro.c.c.a = this.getDescription().getVersion();
        final PluginManager pluginManager = this.getProxy().getPluginManager();
        pluginManager.registerListener((Plugin)this, (Listener)new e());
        pluginManager.registerListener((Plugin)this, (Listener)new eu.nononitas.plhidepro.bungee.b.a());
        pluginManager.registerListener((Plugin)this, (Listener)this);
        pluginManager.registerListener((Plugin)this, (Listener)new eu.nononitas.plhidepro.bungee.b.b());
        pluginManager.registerListener((Plugin)this, (Listener)new eu.nononitas.plhidepro.bungee.b.c());
        pluginManager.registerCommand((Plugin)this, (Command)new eu.nononitas.plhidepro.bungee.a());
        Protocolize.listenerProvider().registerListener((AbstractPacketListener)new eu.nononitas.plhidepro.bungee.b.b());
        Protocolize.listenerProvider().registerListener((AbstractPacketListener)new eu.nononitas.plhidepro.bungee.b.d());
        ProxyServer.getInstance().getScheduler().runAsync((Plugin)this, () -> {
            eu.nononitas.plhidepro.c.c.a(false);
            final List list;
            list.forEach(msg -> {
                if (!msg.equalsIgnoreCase("FileNotFound")) {
                    this.getLogger().info(msg);
                }
                return;
            });
            final eu.nononitas.plhidepro.bungee.c.e e = new eu.nononitas.plhidepro.bungee.c.e(this, 7044);
            if (list.stream().anyMatch(s -> s.equalsIgnoreCase("FileNotFound"))) {
                e.a();
            }
            return;
        });
        g();
        this.getProxy().getScheduler().schedule((Plugin)this, PlHideProBungee::i, 500L, TimeUnit.MILLISECONDS);
    }
    
    public void onDisable() {
        PlHideProBungee.f.b();
        eu.nononitas.plhidepro.bungee.c.d.b();
        if (eu.nononitas.plhidepro.bungee.c.b.b() != null) {
            eu.nononitas.plhidepro.bungee.c.b.b().d();
        }
    }
    
    public String a(final ProxiedPlayer proxiedPlayer) {
        return (proxiedPlayer.getPendingConnection().getVersion() < 393) ? "MC|Brand" : "minecraft:brand";
    }
    
    private void j() {
        final int n = 9;
        int i = c().getInt("version");
        final Logger logger = f().getLogger();
        final File dataFolder = f().getDataFolder();
        final File obj = new File(dataFolder, "backups");
        new a("config_with_explanations").b();
        if (i < n) {
            obj.mkdir();
            try {
                logger.warning("§3Pl§7-§3Hide§7-§6Pro§7-§9Bungee §8\u258e §r§eNew config version available. Creating backup with the name §cconfig-old-" + i + ".yml in the backups folder");
                Files.copy(Paths.get(dataFolder + "/config.yml", new String[0]), Paths.get(obj + "/config-old-" + i + ".yml", new String[0]), StandardCopyOption.REPLACE_EXISTING);
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            final a d = d();
            final Configuration c = c();
            while (i < n) {
                switch (i) {
                    case 7: {
                        c.set("block-plugin-named-commands-tabcomplete", (Object)null);
                        c.set("block-plugin-named-commands-execution", (Object)null);
                        final Configuration section = c.getSection("groups");
                        for (final String s : section.getKeys()) {
                            section.set(s + ".group-mode-commands", (Object)null);
                            section.set(s + ".group-mode-tabcomplete", (Object)null);
                        }
                        break;
                    }
                    case 8: {
                        final Configuration section2 = c.getSection("groups");
                        for (final String str : section2.getKeys()) {
                            section2.set(str + ".inherited-groups", (Object)section2.getList(str + ".included-groups"));
                            section2.set(str + ".included-groups", (Object)null);
                        }
                        break;
                    }
                }
                c.set("version", (Object)(++i));
                d.d();
            }
        }
    }
}
