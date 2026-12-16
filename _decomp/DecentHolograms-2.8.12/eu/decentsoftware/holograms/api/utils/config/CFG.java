// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.config;

import lombok.Generated;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.Nullable;
import java.io.InputStream;
import eu.decentsoftware.holograms.api.utils.Log;
import org.bukkit.configuration.ConfigurationSection;
import java.io.Reader;
import java.io.InputStreamReader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.java.JavaPlugin;

public final class CFG
{
    @Nullable
    public static YamlConfiguration load(@NotNull final JavaPlugin plugin, @NotNull final Object object, @NotNull final File file) {
        try {
            if (!file.getParentFile().isDirectory() && !file.getParentFile().mkdirs()) {
                return null;
            }
            YamlConfiguration config;
            if (!file.exists()) {
                final InputStream is = plugin.getResource(file.getName());
                if (is != null) {
                    final InputStreamReader isr = new InputStreamReader(is);
                    config = YamlConfiguration.loadConfiguration((Reader)isr);
                    config.save(file);
                    loadFromConfigurationToObject(object, (ConfigurationSection)config);
                    return config;
                }
                config = (YamlConfiguration)saveIntoConfigurationFromObject(object);
                config.save(file);
            }
            else {
                config = YamlConfiguration.loadConfiguration(file);
                loadFromConfigurationToObject(object, (ConfigurationSection)config);
            }
            return config;
        }
        catch (final Exception e) {
            Log.warn("Failed to load configuration from file. (%s)", e, file.getName());
            return null;
        }
    }
    
    @NotNull
    public static ConfigurationSection saveIntoConfigurationFromObject(@NotNull final Object object) {
        return saveIntoConfigurationFromObject(object, (ConfigurationSection)new YamlConfiguration());
    }
    
    @NotNull
    public static ConfigurationSection saveIntoConfigurationFromObject(@NotNull final Object object, @NotNull final ConfigurationSection config) {
        final boolean stat = object instanceof Class;
        final Class<?> clazz = (Class<?>)(stat ? object : object.getClass());
        for (final Field f : clazz.getDeclaredFields()) {
            if (f.isAnnotationPresent(Key.class)) {
                f.setAccessible(true);
                final Key configValue = f.getAnnotation(Key.class);
                final String key = configValue.value();
                try {
                    Object newValue;
                    if (Modifier.isStatic(f.getModifiers())) {
                        newValue = f.get(null);
                    }
                    else if (!stat) {
                        newValue = f.get(object);
                    }
                    else {
                        newValue = null;
                    }
                    final Object currentValue = config.get(key);
                    if (currentValue == null || !currentValue.equals(newValue)) {
                        config.set(key, newValue);
                    }
                }
                catch (final Exception e) {
                    Log.warn("Failed to save field value to configuration. (%s)", e, f.getName());
                }
            }
        }
        return config;
    }
    
    public static void loadFromConfigurationToObject(@NotNull final Object object, @NotNull final ConfigurationSection config) {
        final boolean stat = object instanceof Class;
        final Class<?> clazz = (Class<?>)(stat ? object : object.getClass());
        for (final Field f : clazz.getDeclaredFields()) {
            if (f.isAnnotationPresent(Key.class)) {
                f.setAccessible(true);
                final Key configValue = f.getAnnotation(Key.class);
                final String key = configValue.value();
                final double min = configValue.min();
                final double max = configValue.max();
                try {
                    final Object o = config.get(key);
                    if (o != null) {
                        if (o instanceof Number) {
                            final Number number = (Number)o;
                            final Class<?> fType = f.getType();
                            if (fType.isAssignableFrom(Integer.TYPE)) {
                                final int numberValue = number.intValue();
                                setFieldValue(f, object, (int)Math.min(Math.max(numberValue, min), max));
                            }
                            else if (fType.isAssignableFrom(Float.TYPE)) {
                                final float numberValue2 = number.floatValue();
                                setFieldValue(f, object, (float)Math.min(Math.max(numberValue2, min), max));
                            }
                            else if (fType.isAssignableFrom(Double.TYPE)) {
                                final double numberValue3 = number.doubleValue();
                                setFieldValue(f, object, Math.min(Math.max(numberValue3, min), max));
                            }
                            else if (fType.isAssignableFrom(Short.TYPE)) {
                                final short numberValue4 = number.shortValue();
                                setFieldValue(f, object, (short)Math.min(Math.max(numberValue4, min), max));
                            }
                            else if (fType.isAssignableFrom(Byte.TYPE)) {
                                final byte numberValue5 = number.byteValue();
                                setFieldValue(f, object, (byte)Math.min(Math.max(numberValue5, min), max));
                            }
                        }
                        else {
                            setFieldValue(f, object, o);
                        }
                    }
                }
                catch (final Exception e) {
                    Log.warn("Failed to load field value from configuration. (%s)", e, f.getName());
                }
            }
        }
    }
    
    private static void setFieldValue(@NotNull final Field f, final Object parent, final Object o) throws IllegalAccessException {
        if (Modifier.isStatic(f.getModifiers())) {
            f.set(null, o);
        }
        else if (!(parent instanceof Class)) {
            f.set(parent, o);
        }
    }
    
    @Generated
    private CFG() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
