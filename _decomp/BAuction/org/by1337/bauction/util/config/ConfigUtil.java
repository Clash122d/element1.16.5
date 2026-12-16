// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.config;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.by1337.bauction.Main;
import java.io.File;
import org.by1337.blib.configuration.YamlConfig;

public class ConfigUtil
{
    public static YamlConfig load(final String path) {
        return tryRun(() -> new YamlConfig(trySave(path)));
    }
    
    @CanIgnoreReturnValue
    public static File trySave(String path) {
        path = path.replace('\\', '/');
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        final File f = new File(Main.getInstance().getDataFolder(), path);
        if (!f.exists()) {
            Main.getInstance().saveResource(path, false);
        }
        return f;
    }
    
    public static <T> T tryRun(final ThrowableRunnable<T> runnable) {
        try {
            return runnable.run();
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    @FunctionalInterface
    public interface ThrowableRunnable<T>
    {
        T run() throws Throwable;
    }
}
