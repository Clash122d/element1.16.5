// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.InputStream;
import java.nio.file.Path;
import java.net.URL;
import com.google.common.collect.Table;
import com.google.common.io.ByteStreams;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import com.google.common.collect.ImmutableTable;
import java.util.Locale;
import java.util.logging.Level;
import java.util.Objects;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.lib.asyncprofiler.AsyncProfiler;

public class AsyncProfilerAccess
{
    private static AsyncProfilerAccess instance;
    private final AsyncProfiler profiler;
    private final ProfilingEvent profilingEvent;
    private final ProfilingEvent allocationProfilingEvent;
    private final Exception setupException;
    
    public static synchronized AsyncProfilerAccess getInstance(final SparkPlatform platform) {
        if (AsyncProfilerAccess.instance == null) {
            Objects.requireNonNull(platform, "platform");
            AsyncProfilerAccess.instance = new AsyncProfilerAccess(platform);
        }
        return AsyncProfilerAccess.instance;
    }
    
    AsyncProfilerAccess(final SparkPlatform platform) {
        ProfilingEvent profilingEvent = null;
        ProfilingEvent allocationProfilingEvent = null;
        Exception setupException = null;
        AsyncProfiler profiler;
        try {
            profiler = load(platform);
            if (isEventSupported(profiler, ProfilingEvent.ALLOC, false)) {
                allocationProfilingEvent = ProfilingEvent.ALLOC;
            }
            if (isEventSupported(profiler, ProfilingEvent.CPU, false)) {
                profilingEvent = ProfilingEvent.CPU;
            }
            else if (isEventSupported(profiler, ProfilingEvent.WALL, true)) {
                profilingEvent = ProfilingEvent.WALL;
            }
        }
        catch (final Exception e) {
            profiler = null;
            setupException = e;
        }
        this.profiler = profiler;
        this.profilingEvent = profilingEvent;
        this.allocationProfilingEvent = allocationProfilingEvent;
        this.setupException = setupException;
    }
    
    public AsyncProfilerJob startNewProfilerJob() {
        if (this.profiler == null) {
            throw new UnsupportedOperationException("async-profiler not supported", this.setupException);
        }
        return AsyncProfilerJob.createNew(this, this.profiler);
    }
    
    public ProfilingEvent getProfilingEvent() {
        return this.profilingEvent;
    }
    
    public ProfilingEvent getAllocationProfilingEvent() {
        return this.allocationProfilingEvent;
    }
    
    public boolean checkSupported(final SparkPlatform platform) {
        if (this.setupException != null) {
            if (this.setupException instanceof UnsupportedSystemException) {
                platform.getPlugin().log(Level.INFO, "The async-profiler engine is not supported for your os/arch (" + this.setupException.getMessage() + "), so the built-in Java engine will be used instead.");
            }
            else if (this.setupException instanceof NativeLoadingException && this.setupException.getCause().getMessage().contains("libstdc++")) {
                platform.getPlugin().log(Level.WARNING, "Unable to initialise the async-profiler engine because libstdc++ is not installed.");
                platform.getPlugin().log(Level.WARNING, "Please see here for more information: https://spark.lucko.me/docs/misc/Using-async-profiler#install-libstdc");
            }
            else {
                platform.getPlugin().log(Level.WARNING, "Unable to initialise the async-profiler engine: " + this.setupException.getMessage());
                platform.getPlugin().log(Level.WARNING, "Please see here for more information: https://spark.lucko.me/docs/misc/Using-async-profiler");
                this.setupException.printStackTrace();
            }
        }
        return this.profiler != null;
    }
    
    public boolean checkAllocationProfilingSupported(final SparkPlatform platform) {
        final boolean supported = this.allocationProfilingEvent != null;
        if (!supported && this.profiler != null) {
            platform.getPlugin().log(Level.WARNING, "The allocation profiling mode is not supported on your system. This is most likely because Hotspot debug symbols are not available.");
            platform.getPlugin().log(Level.WARNING, "To resolve, try installing the 'openjdk-11-dbg' or 'openjdk-8-dbg' package using your OS package manager.");
        }
        return supported;
    }
    
    private static AsyncProfiler load(final SparkPlatform platform) throws Exception {
        final String os = System.getProperty("os.name").toLowerCase(Locale.ROOT).replace(" ", "");
        String arch = System.getProperty("os.arch").toLowerCase(Locale.ROOT);
        if (os.equals("linux") && arch.equals("amd64") && isLinuxMusl()) {
            arch = "amd64-musl";
        }
        final Table<String, String, String> supported = (Table<String, String, String>)ImmutableTable.builder().put((Object)"linux", (Object)"amd64", (Object)"linux/amd64").put((Object)"linux", (Object)"amd64-musl", (Object)"linux/amd64-musl").put((Object)"linux", (Object)"aarch64", (Object)"linux/aarch64").put((Object)"macosx", (Object)"amd64", (Object)"macos").put((Object)"macosx", (Object)"aarch64", (Object)"macos").build();
        final String libPath = (String)supported.get((Object)os, (Object)arch);
        if (libPath == null) {
            throw new UnsupportedSystemException(os, arch);
        }
        final String resource = "spark/" + libPath + "/libasyncProfiler.so";
        final URL profilerResource = AsyncProfilerAccess.class.getClassLoader().getResource(resource);
        if (profilerResource == null) {
            throw new IllegalStateException("Could not find " + resource + " in spark jar file");
        }
        final Path extractPath = platform.getTemporaryFiles().create("spark-", "-libasyncProfiler.so.tmp");
        try (final InputStream in = profilerResource.openStream();
             final OutputStream out = Files.newOutputStream(extractPath, new OpenOption[0])) {
            ByteStreams.copy(in, out);
        }
        try {
            return AsyncProfiler.getInstance(extractPath.toAbsolutePath().toString());
        }
        catch (final UnsatisfiedLinkError e) {
            throw new NativeLoadingException(e);
        }
    }
    
    private static boolean isEventSupported(final AsyncProfiler profiler, final ProfilingEvent event, final boolean throwException) {
        try {
            final String resp = profiler.execute("check,event=" + event).trim();
            if (resp.equalsIgnoreCase("ok")) {
                return true;
            }
            if (throwException) {
                throw new IllegalArgumentException(resp);
            }
        }
        catch (final Exception e) {
            if (throwException) {
                throw new RuntimeException("Event " + event + " is not supported", e);
            }
        }
        return false;
    }
    
    private static boolean isLinuxMusl() {
        try {
            final InputStream stream = new ProcessBuilder(new String[] { "sh", "-c", "ldd `which ls`" }).start().getInputStream();
            final BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
            final String output = reader.lines().collect(Collectors.joining());
            return output.contains("musl");
        }
        catch (final Throwable e) {
            return false;
        }
    }
    
    enum ProfilingEvent
    {
        CPU("cpu"), 
        WALL("wall"), 
        ALLOC("alloc");
        
        private final String id;
        
        private ProfilingEvent(final String id) {
            this.id = id;
        }
        
        @Override
        public String toString() {
            return this.id;
        }
    }
    
    private static final class UnsupportedSystemException extends UnsupportedOperationException
    {
        public UnsupportedSystemException(final String os, final String arch) {
            super(os + '/' + arch);
        }
    }
    
    private static final class NativeLoadingException extends RuntimeException
    {
        public NativeLoadingException(final Throwable cause) {
            super("A runtime error occurred whilst loading the native library", cause);
        }
    }
}
