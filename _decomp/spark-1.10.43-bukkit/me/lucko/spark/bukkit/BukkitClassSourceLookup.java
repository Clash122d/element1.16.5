// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.plugin.java.JavaPlugin;
import java.lang.reflect.Field;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;

public class BukkitClassSourceLookup extends ClassSourceLookup.ByClassLoader
{
    private static final Class<?> PLUGIN_CLASS_LOADER;
    private static final Field PLUGIN_FIELD;
    
    @Override
    public String identify(final ClassLoader loader) throws ReflectiveOperationException {
        if (BukkitClassSourceLookup.PLUGIN_CLASS_LOADER.isInstance(loader)) {
            final JavaPlugin plugin = (JavaPlugin)BukkitClassSourceLookup.PLUGIN_FIELD.get(loader);
            return plugin.getName();
        }
        return null;
    }
    
    static {
        try {
            PLUGIN_CLASS_LOADER = Class.forName("org.bukkit.plugin.java.PluginClassLoader");
            (PLUGIN_FIELD = BukkitClassSourceLookup.PLUGIN_CLASS_LOADER.getDeclaredField("plugin")).setAccessible(true);
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
