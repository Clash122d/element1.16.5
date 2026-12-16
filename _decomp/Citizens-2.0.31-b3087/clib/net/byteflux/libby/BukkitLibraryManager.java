// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby;

import java.nio.file.Path;
import java.net.URLClassLoader;
import clib.net.byteflux.libby.logging.adapters.LogAdapter;
import clib.net.byteflux.libby.logging.adapters.JDKLogAdapter;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import clib.net.byteflux.libby.classloader.URLClassLoaderHelper;

public class BukkitLibraryManager extends LibraryManager
{
    private final URLClassLoaderHelper classLoader;
    
    public BukkitLibraryManager(final Plugin plugin) {
        this(plugin, "lib");
    }
    
    public BukkitLibraryManager(final Plugin plugin, final String directoryName) {
        super(new JDKLogAdapter(Objects.requireNonNull(plugin, "plugin").getLogger()), plugin.getDataFolder().toPath(), directoryName);
        this.classLoader = new URLClassLoaderHelper((URLClassLoader)plugin.getClass().getClassLoader(), this);
    }
    
    @Override
    protected void addToClasspath(final Path file) {
        this.classLoader.addToClasspath(file);
    }
}
