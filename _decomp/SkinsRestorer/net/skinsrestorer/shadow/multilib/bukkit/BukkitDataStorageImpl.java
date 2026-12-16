// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.bukkit;

import net.skinsrestorer.shadow.multilib.util.StringAddition;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.io.InputStream;
import net.skinsrestorer.shadow.snakeyaml.constructor.BaseConstructor;
import net.skinsrestorer.shadow.snakeyaml.LoaderOptions;
import net.skinsrestorer.shadow.snakeyaml.constructor.SafeConstructor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Writer;
import net.skinsrestorer.shadow.snakeyaml.Yaml;
import net.skinsrestorer.shadow.snakeyaml.DumperOptions;
import java.io.FileWriter;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.multilib.DataStorageImpl;

public class BukkitDataStorageImpl implements DataStorageImpl
{
    CompletableFuture<Map<String, Object>> yaml;
    CompletableFuture<Void> saveFuture;
    
    synchronized void scheduleSave() {
        if (this.saveFuture == null || this.saveFuture.isDone()) {
            this.saveFuture = CompletableFuture.runAsync(this::saveYaml, CompletableFuture.delayedExecutor(15L, TimeUnit.SECONDS));
        }
    }
    
    File getFile() {
        return new File((Object)((Object)this.getClass().getPackageName() + ".").replace("\tcom.github.puregero.multilib.bukkit.".substring(1), "") + "datastorage.yml");
    }
    
    synchronized void saveYaml() {
        final File file = this.getFile();
        try (final FileWriter out = new FileWriter(file)) {
            final DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options.setPrettyFlow(true);
            new Yaml(options).dump(this.yaml.join(), out);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    synchronized CompletableFuture<Map<String, Object>> loadYaml() {
        if (this.yaml == null) {
            this.yaml = CompletableFuture.supplyAsync(() -> {
                this.registerShutdownHook();
                final File file = this.getFile();
                if (file.isFile()) {
                    try {
                        final FileInputStream in = new FileInputStream(file);
                        try {
                            new(net.skinsrestorer.shadow.snakeyaml.Yaml.class)();
                            new SafeConstructor(new LoaderOptions());
                            final SafeConstructor constructor;
                            new Yaml(constructor);
                            final Yaml yaml;
                            final Map map = yaml.load(in);
                            in.close();
                            return map;
                        }
                        catch (final Throwable t) {
                            try {
                                in.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                            throw t;
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
                return (Map<String, Object>)new HashMap();
            });
        }
        return this.yaml;
    }
    
    void registerShutdownHook() {
        final JavaPlugin plugin = JavaPlugin.getProvidingPlugin((Class)this.getClass());
        plugin.getServer().getPluginManager().registerEvents((Listener)new Listener() {
            @EventHandler
            public void onDisable(final PluginDisableEvent event) {
                if (event.getPlugin() == plugin && BukkitDataStorageImpl.this.saveFuture != null && !BukkitDataStorageImpl.this.saveFuture.isDone()) {
                    System.out.println("Saving unsaved datastorage.yaml...");
                    BukkitDataStorageImpl.this.saveYaml();
                }
            }
        }, (Plugin)plugin);
    }
    
    @Override
    public CompletableFuture<String> get(final String key) {
        return this.loadYaml().thenApply(yaml -> yaml.get(key));
    }
    
    @Override
    public CompletableFuture<Map<String, String>> list(final String keyPrefix) {
        return this.loadYaml().thenApply(yaml -> {
            final HashMap<String, String> list = new HashMap<String, String>();
            yaml.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, Object> entry = iterator.next();
                if (entry.getKey() != null && entry.getKey().startsWith(keyPrefix)) {
                    final Object patt3656$temp = entry.getValue();
                    if (patt3656$temp instanceof String) {
                        final String string = (String)patt3656$temp;
                        list.put(entry.getKey(), string);
                    }
                    else {
                        continue;
                    }
                }
            }
            return list;
        });
    }
    
    @Override
    public CompletableFuture<String> set(final String key, final String value) {
        return this.loadYaml().thenApply(yaml -> {
            if (value == null) {
                yaml.remove(key);
            }
            else {
                yaml.put(key, value);
            }
            this.scheduleSave();
            return value;
        });
    }
    
    @Override
    public CompletableFuture<String> add(final String key, final String increment) {
        return this.loadYaml().thenApply(yaml -> {
            final String result = StringAddition.add(yaml.get(key), increment);
            yaml.put(key, result);
            this.scheduleSave();
            return result;
        });
    }
}
