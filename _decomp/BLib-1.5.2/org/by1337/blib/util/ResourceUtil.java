// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.File;
import java.io.Reader;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import com.google.gson.internal.Primitives;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import org.by1337.blib.configuration.YamlConfig;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.google.gson.Gson;

public class ResourceUtil
{
    private static final Gson GSON;
    
    @NotNull
    public static YamlConfig load(@NotNull final String path, @NotNull final Plugin plugin) {
        return tryRun(() -> new YamlConfig(saveIfNotExist(path, plugin)));
    }
    
    public static <T> T loadJson(@NotNull final String path, @NotNull final Plugin plugin, final Type typeOfT) {
        return loadJson(path, plugin, (com.google.gson.reflect.TypeToken<T>)TypeToken.get(typeOfT));
    }
    
    public static <T> T loadJson(@NotNull final String path, @NotNull final Plugin plugin, final Class<T> classOfT) {
        final T object = loadJson(path, plugin, (com.google.gson.reflect.TypeToken<T>)TypeToken.get((Class)classOfT));
        return Primitives.wrap((Class)classOfT).cast(object);
    }
    
    public static <T> T loadJson(@NotNull final String path, @NotNull final Plugin plugin, final TypeToken<T> typeOfT) {
        return tryRun(() -> {
            new InputStreamReader(new FileInputStream(saveIfNotExist(path, plugin)));
            final InputStreamReader inputStreamReader;
            try (final InputStreamReader in = inputStreamReader) {
                ResourceUtil.GSON.fromJson((Reader)in, typeOfT);
                return;
            }
        });
    }
    
    @NotNull
    @CanIgnoreReturnValue
    public static File saveIfNotExist(@NotNull String path, @NotNull final Plugin plugin) {
        path = path.replace('\\', '/');
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        final File f = new File(plugin.getDataFolder(), path);
        if (!f.exists()) {
            plugin.saveResource(path, false);
        }
        return f;
    }
    
    public static <T> T tryRun(@NotNull final ThrowingRunnable<T> runnable) {
        try {
            return runnable.run();
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        GSON = new Gson();
    }
    
    @FunctionalInterface
    public interface ThrowingRunnable<T>
    {
        @NotNull
        T run() throws Throwable;
    }
}
