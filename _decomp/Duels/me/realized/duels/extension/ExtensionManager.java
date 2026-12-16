// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.extension;

import me.realized.duels.api.Duels;
import me.realized.duels.util.NumberUtil;
import org.bukkit.Bukkit;
import me.realized.duels.util.Log;
import java.util.HashMap;
import java.io.File;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.api.extension.DuelsExtension;
import java.util.Map;
import java.lang.reflect.Method;
import me.realized.duels.util.Loadable;

public class ExtensionManager implements Loadable
{
    private static Method INIT_EXTENSION;
    private final Map<String, DuelsExtension> extensions;
    private final Map<DuelsExtension, ExtensionInfo> info;
    private final DuelsPlugin plugin;
    private final File folder;
    
    public ExtensionManager(final DuelsPlugin plugin) {
        this.extensions = new HashMap<String, DuelsExtension>();
        this.info = new HashMap<DuelsExtension, ExtensionInfo>();
        this.plugin = plugin;
        this.folder = new File(plugin.getDataFolder(), "extensions");
        if (!this.folder.exists()) {
            this.folder.mkdir();
        }
    }
    
    @Override
    public void handleLoad() {
        final File[] jars = this.folder.listFiles((dir, name) -> name.endsWith(".jar"));
        if (jars == null) {
            return;
        }
        final File[] array = jars;
        for (int length = array.length, i = 0; i < length; ++i) {
            final File file = array[i];
            try {
                final ExtensionInfo info = new ExtensionInfo(file);
                if (this.extensions.containsKey(info.getName())) {
                    Log.error((Loadable)this, "Could not load extension " + file.getName() + ": An extension with the name '" + info.getName() + "' already exists");
                }
                else if (!info.getDepends().isEmpty() && info.getDepends().stream().anyMatch(depend -> !Bukkit.getPluginManager().isPluginEnabled(depend))) {
                    Log.error((Loadable)this, "Could not load extension " + file.getName() + ": This extension require the following plugins to enable - " + String.valueOf(info.getDepends()));
                }
                else if (info.getApiVersion() != null && NumberUtil.isLower(this.plugin.getVersion(), info.getApiVersion())) {
                    Log.error((Loadable)this, "Could not load extension " + file.getName() + ": This extension requires Duels v" + info.getApiVersion() + " or higher!");
                }
                else {
                    final ExtensionClassLoader classLoader = new ExtensionClassLoader(file, info, DuelsExtension.class.getClassLoader());
                    final DuelsExtension extension = classLoader.getExtension();
                    if (extension == null) {
                        Log.error((Loadable)this, "Could not load extension " + file.getName() + ": Failed to initiate main class");
                    }
                    else {
                        final String requiredVersion = extension.getRequiredVersion();
                        if (requiredVersion != null && NumberUtil.isLower(this.plugin.getVersion(), requiredVersion)) {
                            Log.error((Loadable)this, "Could not load extension " + file.getName() + ": This extension requires Duels v" + requiredVersion + " or higher!");
                        }
                        else {
                            ExtensionManager.INIT_EXTENSION.invoke(extension, this.plugin, info.getName(), this.folder, file);
                            extension.setEnabled(true);
                            Log.info((Loadable)this, "Extension '" + extension.getName() + " v" + info.getVersion() + "' is now enabled.");
                            this.extensions.put(extension.getName(), extension);
                            this.info.put(extension, info);
                        }
                    }
                }
            }
            catch (final Throwable thrown) {
                Log.error((Loadable)this, "Could not enable extension " + file.getName(), thrown);
            }
        }
    }
    
    @Override
    public void handleUnload() {
        this.extensions.values().forEach(extension -> {
            try {
                extension.setEnabled(false);
                final ClassLoader classLoader = extension.getClass().getClassLoader();
                if (classLoader instanceof final ExtensionClassLoader extensionClassLoader) {
                    extensionClassLoader.close();
                }
                Log.info((Loadable)this, "Extension '" + extension.getName() + " v" + this.info.get(extension).getVersion() + "' is now disabled.");
            }
            catch (final Exception ex) {
                Log.error((Loadable)this, "Could not disable extension " + extension.getName(), (Throwable)ex);
            }
            return;
        });
        this.extensions.clear();
        this.info.clear();
    }
    
    public DuelsExtension getExtension(final String name) {
        return this.extensions.get(name);
    }
    
    public ExtensionInfo getInfo(final DuelsExtension extension) {
        return this.info.get(extension);
    }
    
    static {
        try {
            (ExtensionManager.INIT_EXTENSION = DuelsExtension.class.getDeclaredMethod("init", Duels.class, String.class, File.class, File.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException ex) {}
    }
}
