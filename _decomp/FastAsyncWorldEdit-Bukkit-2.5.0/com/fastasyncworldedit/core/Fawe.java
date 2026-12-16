// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import javax.management.Notification;
import java.lang.management.MemoryUsage;
import java.util.Iterator;
import java.util.List;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryPoolMXBean;
import javax.management.NotificationFilter;
import com.fastasyncworldedit.core.util.MemUtil;
import javax.management.NotificationEmitter;
import java.lang.management.ManagementFactory;
import com.sk89q.worldedit.WorldEdit;
import java.io.InputStream;
import com.github.luben.zstd.Zstd;
import net.jpountz.lz4.LZ4Factory;
import java.util.Date;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.File;
import javax.annotation.Nullable;
import java.io.IOException;
import java.io.FileNotFoundException;
import com.fastasyncworldedit.core.util.CachedTextureUtil;
import com.fastasyncworldedit.core.util.RandomTextureUtil;
import com.fastasyncworldedit.core.util.CleanTextureUtil;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import javax.management.InstanceAlreadyExistsException;
import com.fastasyncworldedit.core.util.WEManager;
import java.util.concurrent.TimeUnit;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.fastasyncworldedit.core.util.FaweTimer;
import org.apache.logging.log4j.Logger;

public class Fawe
{
    private static final Logger LOGGER;
    private static Fawe instance;
    private final FaweTimer timer;
    private final IFawe implementation;
    private FaweVersion version;
    private TextureUtil textures;
    private QueueHandler queueHandler;
    private Thread thread;
    
    private Fawe(final IFawe implementation) {
        Fawe.instance = this;
        this.implementation = implementation;
        this.thread = Thread.currentThread();
        this.setupConfigs();
        TaskManager.IMP = this.implementation.getTaskManager();
        TaskManager.taskManager().async(() -> {
            MainUtil.deleteOlder(MainUtil.getFile(this.implementation.getDirectory(), Settings.settings().PATHS.HISTORY), TimeUnit.DAYS.toMillis(Settings.settings().HISTORY.DELETE_AFTER_DAYS), false);
            MainUtil.deleteOlder(MainUtil.getFile(this.implementation.getDirectory(), Settings.settings().PATHS.CLIPBOARD), TimeUnit.DAYS.toMillis(Settings.settings().CLIPBOARD.DELETE_AFTER_DAYS), false);
            return;
        });
        this.setupMemoryListener();
        this.timer = new FaweTimer();
        TaskManager.taskManager().later(() -> {
            try {
                WEManager.weManager().addManagers(this.implementation.getMaskManagers());
            }
            catch (final Throwable t) {}
            return;
        }, 0);
        TaskManager.taskManager().repeat(this.timer, 1);
    }
    
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static <T extends IFawe> T imp() {
        return (T)((Fawe.instance != null) ? Fawe.instance.implementation : null);
    }
    
    public static <T extends IFawe> T platform() {
        return (T)((Fawe.instance != null) ? Fawe.instance.implementation : null);
    }
    
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static Fawe get() {
        return Fawe.instance;
    }
    
    public static Fawe instance() {
        return Fawe.instance;
    }
    
    public static void set(final IFawe implementation) throws InstanceAlreadyExistsException, IllegalArgumentException {
        if (Fawe.instance != null) {
            throw new InstanceAlreadyExistsException("FAWE has already been initialized with: " + Fawe.instance.implementation);
        }
        if (implementation == null) {
            throw new IllegalArgumentException("Implementation may not be null.");
        }
        Fawe.instance = new Fawe(implementation);
    }
    
    public static void setupInjector() {
        final boolean x86OS = System.getProperty("sun.arch.data.model").contains("32");
        final boolean x86JVM = System.getProperty("os.arch").contains("32");
        if (x86OS != x86JVM) {
            Fawe.LOGGER.info("You are running 32-bit Java on a 64-bit machine. Please upgrade to 64-bit Java.");
        }
    }
    
    public static boolean isMainThread() {
        return Fawe.instance == null || Fawe.instance.thread == Thread.currentThread();
    }
    
    public static void handleFaweException(final boolean[] faweExceptionReasonsUsed, final FaweException e, final Logger logger) {
        final FaweException.Type type = e.getType();
        switch (type) {
            case OTHER: {
                logger.catching((Throwable)e);
                throw e;
            }
            case PLAYER_ONLY:
            case ACTOR_REQUIRED:
            case LOW_MEMORY: {
                if (!faweExceptionReasonsUsed[type.ordinal()]) {
                    logger.warn("FaweException: " + e.getMessage());
                    faweExceptionReasonsUsed[type.ordinal()] = true;
                    throw e;
                }
            }
            case MAX_TILES:
            case NO_REGION:
            case MAX_CHECKS:
            case MAX_CHANGES:
            case MAX_ENTITIES:
            case MAX_ITERATIONS:
            case OUTSIDE_REGION:
            case CLIPBOARD: {
                if (!faweExceptionReasonsUsed[type.ordinal()]) {
                    faweExceptionReasonsUsed[type.ordinal()] = true;
                    throw e;
                }
                return;
            }
            default: {
                if (!faweExceptionReasonsUsed[type.ordinal()]) {
                    faweExceptionReasonsUsed[type.ordinal()] = true;
                    logger.warn("FaweException: " + e.getMessage());
                }
            }
        }
    }
    
    public void onDisable() {
        if (platform().getPreloader(false) != null) {
            platform().getPreloader(false).cancel();
        }
    }
    
    public QueueHandler getQueueHandler() {
        if (this.queueHandler == null) {
            synchronized (this) {
                if (this.queueHandler == null) {
                    this.queueHandler = this.implementation.getQueueHandler();
                }
            }
        }
        return this.queueHandler;
    }
    
    public TextureUtil getCachedTextureUtil(final boolean randomize, final int min, final int max) {
        TextureUtil tu = this.getTextureUtil();
        try {
            tu = ((min == 0 && max == 100) ? tu : new CleanTextureUtil(tu, min, max));
            tu = (randomize ? new RandomTextureUtil(tu) : new CachedTextureUtil(tu));
        }
        catch (final FileNotFoundException neverHappens) {
            neverHappens.printStackTrace();
        }
        return tu;
    }
    
    public TextureUtil getTextureUtil() {
        TextureUtil tmp = this.textures;
        if (tmp == null) {
            synchronized (this) {
                tmp = this.textures;
                if (tmp == null) {
                    try {
                        tmp = (this.textures = new TextureUtil());
                        tmp.loadModTextures();
                    }
                    catch (final IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return tmp;
    }
    
    public FaweTimer getTimer() {
        return this.timer;
    }
    
    @Nullable
    public FaweVersion getVersion() {
        return this.version;
    }
    
    public double getTPS() {
        return this.timer.getTPS();
    }
    
    public void setupConfigs() {
        MainUtil.copyFile(MainUtil.getJarFile(), "lang/strings.json", null);
        final File file = new File(this.implementation.getDirectory(), "config.yml");
        Settings.settings().PLATFORM = this.implementation.getPlatform().replace("\"", "");
        try {
            final InputStream stream = this.getClass().getResourceAsStream("/fawe.properties");
            try {
                final BufferedReader br = new BufferedReader(new InputStreamReader(stream));
                try {
                    final String versionString = br.readLine();
                    final String commitString = br.readLine();
                    final String dateString = br.readLine();
                    br.close();
                    this.version = FaweVersion.tryParse(versionString, commitString, dateString);
                    Settings.settings().DATE = new Date(100 + this.version.year, this.version.month, this.version.day).toString();
                    Settings.settings().BUILD = "https://ci.athion.net/job/FastAsyncWorldEdit/" + this.version.build;
                    Settings.settings().COMMIT = "https://github.com/IntellectualSites/FastAsyncWorldEdit/commit/" + Integer.toHexString(this.version.hash);
                    br.close();
                }
                catch (final Throwable t) {
                    try {
                        br.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                    throw t;
                }
                if (stream != null) {
                    stream.close();
                }
            }
            catch (final Throwable t2) {
                if (stream != null) {
                    try {
                        stream.close();
                    }
                    catch (final Throwable exception2) {
                        t2.addSuppressed(exception2);
                    }
                }
                throw t2;
            }
        }
        catch (final Throwable t3) {}
        try {
            Settings.settings().reload(file);
        }
        catch (final Throwable e) {
            Fawe.LOGGER.error("Failed to load config.", e);
        }
        Settings.settings().QUEUE.TARGET_SIZE = Math.max(Settings.settings().QUEUE.TARGET_SIZE, Settings.settings().QUEUE.PARALLEL_THREADS);
        if (Settings.settings().QUEUE.TARGET_SIZE < 2 * Settings.settings().QUEUE.PARALLEL_THREADS) {
            Fawe.LOGGER.error("queue.target_size is {}, and queue.parallel_threads is {}. It is HIGHLY recommended that queue.target_size be at least twice queue.parallel_threads or higher.", (Object)Settings.settings().QUEUE.TARGET_SIZE, (Object)Settings.settings().QUEUE.PARALLEL_THREADS);
        }
        try {
            final byte[] in = new byte[0];
            final byte[] compressed = LZ4Factory.fastestJavaInstance().fastCompressor().compress(in);
            final byte[] ob = new byte[100];
            assert LZ4Factory.fastestJavaInstance().fastDecompressor().decompress(ob, compressed) == 0;
            Fawe.LOGGER.info("LZ4 Compression Binding loaded successfully");
        }
        catch (final Throwable e) {
            Fawe.LOGGER.error("LZ4 Compression Binding Not Found.\nFAWE will still work but compression will be slower.", e);
        }
        try {
            final byte[] in = new byte[0];
            final byte[] compressed = Zstd.compress(in);
            final byte[] ob = new byte[100];
            assert Zstd.decompress(ob, compressed) == 0L;
            Fawe.LOGGER.info("ZSTD Compression Binding loaded successfully");
        }
        catch (final Throwable e) {
            if (Settings.settings().CLIPBOARD.COMPRESSION_LEVEL > 6 || Settings.settings().HISTORY.COMPRESSION_LEVEL > 6) {
                Settings.settings().CLIPBOARD.COMPRESSION_LEVEL = Math.min(6, Settings.settings().CLIPBOARD.COMPRESSION_LEVEL);
                Settings.settings().HISTORY.COMPRESSION_LEVEL = Math.min(6, Settings.settings().HISTORY.COMPRESSION_LEVEL);
                Fawe.LOGGER.error("ZSTD Compression Binding Not Found.\nFAWE will still work but compression won't work as well.", e);
            }
        }
        Settings.settings().save(file);
    }
    
    public WorldEdit getWorldEdit() {
        return WorldEdit.getInstance();
    }
    
    private void setupMemoryListener() {
        if (Settings.settings().MAX_MEMORY_PERCENT < 1 || Settings.settings().MAX_MEMORY_PERCENT > 99) {
            return;
        }
        try {
            final MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();
            final NotificationEmitter ne = (NotificationEmitter)memBean;
            ne.addNotificationListener((notification, handback) -> {
                final long heapSize = Runtime.getRuntime().totalMemory();
                final long heapMaxSize = Runtime.getRuntime().maxMemory();
                if (heapSize < heapMaxSize) {
                    return;
                }
                else {
                    MemUtil.memoryLimitedTask();
                    return;
                }
            }, null, null);
            final List<MemoryPoolMXBean> memPools = ManagementFactory.getMemoryPoolMXBeans();
            for (final MemoryPoolMXBean mp : memPools) {
                if (mp.isUsageThresholdSupported()) {
                    final MemoryUsage mu = mp.getUsage();
                    final long max = mu.getMax();
                    if (max < 0L) {
                        continue;
                    }
                    final long alert = max * Settings.settings().MAX_MEMORY_PERCENT / 100L;
                    mp.setUsageThreshold(alert);
                }
            }
        }
        catch (final Throwable ignored) {
            Fawe.LOGGER.error("FAWE encountered an error trying to listen to JVM memory.\nPlease change your Java security settings or disable this message bychanging 'max-memory-percent' in the config files to '-1'.");
        }
    }
    
    public Thread getMainThread() {
        return this.thread;
    }
    
    public Thread setMainThread() {
        return this.thread = Thread.currentThread();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
