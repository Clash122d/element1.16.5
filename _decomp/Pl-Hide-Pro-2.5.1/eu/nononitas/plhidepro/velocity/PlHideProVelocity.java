// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity;

import java.io.InputStream;
import ninja.leaping.configurate.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Paths;
import java.io.IOException;
import java.io.OutputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import com.velocitypowered.api.event.Subscribe;
import java.util.List;
import eu.nononitas.plhidepro.velocity.b.e;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;
import dev.simplix.protocolize.api.Protocolize;
import com.velocitypowered.api.command.Command;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.velocity.c.b;
import eu.nononitas.plhidepro.c.c;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import ninja.leaping.configurate.ConfigurationNode;
import com.google.inject.Inject;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import java.nio.file.Path;
import java.util.UUID;
import java.util.HashMap;
import eu.nononitas.plhidepro.velocity.c.d;
import com.velocitypowered.api.plugin.PluginDescription;
import eu.nononitas.plhidepro.velocity.c.a;
import java.io.File;
import org.slf4j.Logger;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "pl-hide-pro", name = "Pl-Hide-Pro", version = "2.5.1", authors = { "Nononitas" }, dependencies = { @Dependency(id = "protocolize"), @Dependency(id = "luckperms", optional = true) })
public class PlHideProVelocity
{
    public static final String a = "§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r";
    private static final int b = 4;
    private static ProxyServer c;
    private static Logger d;
    private static File e;
    private static a f;
    private static PluginDescription g;
    private static PlHideProVelocity h;
    private static eu.nononitas.plhidepro.a i;
    private final d.e j;
    private final HashMap<UUID, String> k;
    private a l;
    
    @Inject
    public PlHideProVelocity(final ProxyServer c, final Logger d, @DataDirectory final Path path, final PluginDescription g, final d.e j) {
        this.k = new HashMap<UUID, String>();
        PlHideProVelocity.c = c;
        PlHideProVelocity.d = d;
        this.j = j;
        PlHideProVelocity.e = path.getParent().resolve("Pl-Hide-Pro").toFile();
        PlHideProVelocity.g = g;
        PlHideProVelocity.h = this;
    }
    
    public static void a() {
        if (!PlHideProVelocity.f.b()) {
            PlHideProVelocity.f.a("config-velocity.yml");
        }
        PlHideProVelocity.f.d();
    }
    
    public static ProxyServer b() {
        return PlHideProVelocity.c;
    }
    
    public static Logger c() {
        return PlHideProVelocity.d;
    }
    
    public static File d() {
        return PlHideProVelocity.e;
    }
    
    public static ConfigurationNode e() {
        return PlHideProVelocity.f.e();
    }
    
    public static a f() {
        return PlHideProVelocity.f;
    }
    
    public static PluginDescription g() {
        return PlHideProVelocity.g;
    }
    
    public static PlHideProVelocity h() {
        return PlHideProVelocity.h;
    }
    
    public static eu.nononitas.plhidepro.a i() {
        return PlHideProVelocity.i;
    }
    
    @Subscribe
    public void a(final ProxyInitializeEvent proxyInitializeEvent) {
        eu.nononitas.plhidepro.c.c.a = g().getVersion().get();
        PlHideProVelocity.f = new a("config");
        a();
        this.l = new a("lists");
        if (!this.l.b()) {
            this.l.a();
        }
        this.l.d();
        PlHideProVelocity.i = eu.nononitas.plhidepro.a.a(d().getPath(), e().getNode(new Object[] { "debug" }).getBoolean());
        PlHidePro.a(new b());
        if (!this.l()) {
            PlHidePro.b().d("Config update failed. Disabling Plugin");
            return;
        }
        eu.nononitas.plhidepro.velocity.a.b.a();
        PlHideProVelocity.c.getEventManager().register((Object)this, (Object)new eu.nononitas.plhidepro.velocity.b.b());
        PlHideProVelocity.c.getEventManager().register((Object)this, (Object)new eu.nononitas.plhidepro.velocity.b.c());
        PlHideProVelocity.c.getCommandManager().register("plhide-velocity", (Command)new eu.nononitas.plhidepro.velocity.a(), new String[0]);
        Protocolize.listenerProvider().registerListener((AbstractPacketListener)new eu.nononitas.plhidepro.velocity.b.d());
        Protocolize.listenerProvider().registerListener((AbstractPacketListener)new e());
        Protocolize.listenerProvider().registerListener((AbstractPacketListener)new eu.nononitas.plhidepro.velocity.b.a());
        this.j.a(this, 12655);
        b().getScheduler().buildTask((Object)h(), () -> {
            eu.nononitas.plhidepro.c.c.a(true);
            final List list;
            if (list.contains("FileNotFound")) {
                b().getEventManager().unregisterListeners((Object)h());
            }
            else {
                list.forEach(s -> c().info(s));
            }
        }).schedule();
    }
    
    public ConfigurationNode j() {
        return this.l.e();
    }
    
    public void k() {
        this.l.d();
    }
    
    public boolean l() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        final Logger c = c();
        final int n = 4;
        final File file = new File(d(), "config_with_explanations.yml");
        try (final InputStream resourceAsStream = PlHideProVelocity.class.getResourceAsStream("/config-velocity.yml");
             final FileOutputStream fileOutputStream = new FileOutputStream(file)) {
            file.createNewFile();
            ByteStreams.copy(resourceAsStream, (OutputStream)fileOutputStream);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
        int i = e().getNode(new Object[] { "version" }).getInt();
        final File d = d();
        final File obj = new File(d, "backups");
        if (i < n) {
            obj.mkdir();
            try {
                c.warn("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§eNew config version available. Creating backup with the name §cconfig-old-" + i + ".yml in the backups folder");
                Files.copy(Paths.get(d + "/config.yml", new String[0]), Paths.get(obj + "/config-old-" + i + ".yml", new String[0]), StandardCopyOption.REPLACE_EXISTING);
            }
            catch (final IOException ex2) {
                ex2.printStackTrace();
            }
            final ConfigurationNode e = e();
            while (i < n) {
                switch (i) {
                    case 1: {
                        e.removeChild((Object)"block-plugin-named-commands-tabcomplete");
                        e.removeChild((Object)"block-plugin-named-commands-execution");
                        e.getNode(new Object[] { "groups" }).getChildrenMap().forEach((p0, configurationNode) -> {
                            configurationNode.removeChild((Object)"group-mode-commands");
                            configurationNode.removeChild((Object)"group-mode-tabcomplete");
                            return;
                        });
                        break;
                    }
                    case 2: {
                        e.getNode(new Object[] { "f3-server-brand" }).setValue((Object)"&3Plugin&7-&3Hide&7-&6Pro");
                        e.getNode(new Object[] { "replace-f3-server-brand" }).setValue((Object)true);
                        break;
                    }
                    case 3: {
                        e.getNode(new Object[] { "groups" }).getChildrenMap().forEach((p1, configurationNode2) -> {
                            List list;
                            try {
                                list = configurationNode2.getNode(new Object[] { "included-groups" }).getList(TypeToken.of((Class)String.class));
                            }
                            catch (final ObjectMappingException ex3) {
                                ex3.printStackTrace();
                                atomicBoolean2.set((boolean)(0 != 0));
                                return;
                            }
                            configurationNode2.removeChild((Object)"included-groups");
                            configurationNode2.getNode(new Object[] { "inherited-groups" }).setValue((Object)list);
                            return;
                        });
                        break;
                    }
                }
                e.getNode(new Object[] { "version" }).setValue((Object)(++i));
                f().c();
            }
        }
        return atomicBoolean.get();
    }
    
    public HashMap<UUID, String> m() {
        return this.k;
    }
}
