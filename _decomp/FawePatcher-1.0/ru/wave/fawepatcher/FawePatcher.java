// 
// Decompiled by Procyon v0.6.0
// 

package ru.wave.fawepatcher;

import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.time.Instant;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.lang.reflect.Method;
import java.util.Map;
import java.lang.reflect.Field;
import org.bukkit.scheduler.BukkitTask;
import java.io.File;
import com.google.gson.Gson;
import lombok.Generated;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public final class FawePatcher extends JavaPlugin
{
    @Generated
    private static final Logger log;
    private static final Gson gson;
    private final File statusFile;
    private BukkitTask checkTask;
    
    public FawePatcher() {
        this.statusFile = new File("status.json");
    }
    
    private static void fixModifiersExceptionInJava17() {
        try {
            final Method getDeclaredFields0 = Class.class.getDeclaredMethod("getDeclaredFields0", Boolean.TYPE);
            getDeclaredFields0.setAccessible(true);
            final Class<?> reflectionClass = Class.forName("jdk.internal.reflect.Reflection");
            final Field[] array;
            final Field[] unfilteredFields = array = (Field[])getDeclaredFields0.invoke(reflectionClass, false);
            for (final Field field : array) {
                field.setAccessible(true);
                if (field.getName().equals("fieldFilterMap")) {
                    field.set(null, Map.of());
                    return;
                }
            }
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public void onEnable() {
        this.checkTask = Bukkit.getScheduler().runTaskTimer((Plugin)this, this::tryUpdateStatus, 0L, 100L);
    }
    
    public void onDisable() {
        this.checkTask.cancel();
    }
    
    private void tryUpdateStatus() {
        try {
            final ServerStatus serverStatus = new ServerStatus();
            serverStatus.setKeepAlive(Instant.now().getEpochSecond());
            serverStatus.getPorts().put("server_port", Bukkit.getPort());
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
                if (!this.statusFile.exists()) {
                    try {
                        this.statusFile.createNewFile();
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                    FawePatcher.log.warning("\u0424\u0430\u0439\u043b \u0441\u0442\u0430\u0442\u0443\u0441\u0430 \u043e\u0442\u0441\u0443\u0442\u0441\u0442\u0432\u043e\u0432\u0430\u043b, \u0441\u043e\u0437\u0434\u0430\u0435\u043c");
                }
                try (final FileWriter statusWriter = new FileWriter(this.statusFile)) {
                    FawePatcher.gson.toJson((Object)serverStatus, (Appendable)statusWriter);
                }
                catch (final Exception e2) {
                    throw new RuntimeException(e2);
                }
            });
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    static {
        log = Logger.getLogger(FawePatcher.class.getName());
        gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
        try {
            fixModifiersExceptionInJava17();
            FawePatcher.log.info("\u0424\u0438\u043a\u0441 \u0441 Field#modifiers \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d.");
        }
        catch (final Exception e) {
            FawePatcher.log.severe("\u0424\u0438\u043a\u0441 \u0441 Field#modifiers \u043d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0432\u044b\u043f\u043e\u043b\u043d\u0438\u0442\u044c, \u0434\u043e\u0431\u0430\u0432\u044c \u0444\u043b\u0430\u0433 \u0437\u0430\u043f\u0443\u0441\u043a\u0430 --add-opens java.base/jdk.internal.reflect=ALL-UNNAMED");
            e.printStackTrace();
        }
    }
}
