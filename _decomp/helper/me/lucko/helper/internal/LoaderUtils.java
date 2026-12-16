// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import me.lucko.helper.Helper;
import java.util.stream.Stream;
import org.bukkit.plugin.Plugin;
import java.util.Set;
import javax.annotation.Nonnull;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import me.lucko.helper.plugin.HelperPlugin;

public final class LoaderUtils
{
    private static HelperPlugin plugin;
    private static Thread mainThread;
    
    @Nonnull
    public static synchronized HelperPlugin getPlugin() {
        if (LoaderUtils.plugin == null) {
            final JavaPlugin pl = JavaPlugin.getProvidingPlugin((Class)LoaderUtils.class);
            if (!(pl instanceof HelperPlugin)) {
                throw new IllegalStateException("helper providing plugin does not implement HelperPlugin: " + pl.getClass().getName());
            }
            LoaderUtils.plugin = (HelperPlugin)pl;
            String pkg = LoaderUtils.class.getPackage().getName();
            pkg = pkg.substring(0, pkg.length() - ".internal".length());
            Bukkit.getLogger().info("[helper] helper (" + pkg + ") bound to plugin " + LoaderUtils.plugin.getName() + " - " + LoaderUtils.plugin.getClass().getName());
            setup();
        }
        return LoaderUtils.plugin;
    }
    
    public static synchronized void forceSetPlugin(final HelperPlugin plugin) {
        LoaderUtils.plugin = plugin;
    }
    
    public static Set<Plugin> getHelperImplementationPlugins() {
        return Stream.concat((Stream<?>)Stream.of(getPlugin()), (Stream<?>)Arrays.stream(Helper.plugins().getPlugins()).filter(pl -> pl.getClass().isAnnotationPresent(HelperImplementationPlugin.class))).collect((Collector<? super Object, ?, Set<Plugin>>)Collectors.toSet());
    }
    
    public static Set<HelperPlugin> getHelperPlugins() {
        return Stream.concat((Stream<?>)Stream.of(getPlugin()), Arrays.stream(Helper.plugins().getPlugins()).filter(pl -> pl instanceof HelperPlugin).map(pl -> (HelperPlugin)pl)).collect((Collector<? super Object, ?, Set<HelperPlugin>>)Collectors.toSet());
    }
    
    @Nonnull
    public static synchronized Thread getMainThread() {
        if (LoaderUtils.mainThread == null && Bukkit.getServer().isPrimaryThread()) {
            LoaderUtils.mainThread = Thread.currentThread();
        }
        return LoaderUtils.mainThread;
    }
    
    private static void setup() {
        getMainThread();
    }
    
    private LoaderUtils() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        LoaderUtils.plugin = null;
        LoaderUtils.mainThread = null;
    }
}
