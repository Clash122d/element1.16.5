// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import java.util.concurrent.Executor;
import org.jetbrains.annotations.Contract;
import lombok.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.CompletableFuture;
import eu.decentsoftware.holograms.api.utils.collection.DList;
import java.util.concurrent.ExecutorService;

public class DExecutor
{
    private static boolean initialized;
    private static ExecutorService service;
    private final ExecutorService executor;
    private final DList<CompletableFuture<Void>> running;
    
    public static void init(final int threads) {
        if (!DExecutor.initialized) {
            final AtomicInteger threadId = new AtomicInteger(0);
            DExecutor.service = Executors.newFixedThreadPool(threads, runnable -> {
                final Thread thread = new Thread(runnable);
                thread.setName("DecentHolograms Thread #" + threadId.incrementAndGet());
                thread.setPriority(5);
                thread.setDaemon(true);
                thread.setUncaughtExceptionHandler((t, ex) -> Log.warn("Exception encountered in %s", ex, t.getName()));
                return thread;
            });
            DExecutor.initialized = true;
        }
    }
    
    public static void shutdownNow() {
        DExecutor.service.shutdownNow();
        DExecutor.initialized = false;
    }
    
    @NonNull
    @Contract("_ -> new")
    public static DExecutor create(final int estimate) {
        if (!DExecutor.initialized) {
            throw new IllegalStateException("DExecutor is not initialized!");
        }
        return new DExecutor(DExecutor.service, estimate);
    }
    
    public static void execute(@NonNull final Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable is marked non-null but is null");
        }
        DExecutor.service.execute(runnable);
    }
    
    DExecutor(@NonNull final ExecutorService executor, final int estimate) {
        if (executor == null) {
            throw new NullPointerException("executor is marked non-null but is null");
        }
        this.executor = executor;
        this.running = new DList<CompletableFuture<Void>>(estimate);
    }
    
    public CompletableFuture<Void> queue(@NonNull final Runnable r) {
        if (r == null) {
            throw new NullPointerException("r is marked non-null but is null");
        }
        synchronized (this.running) {
            final CompletableFuture<Void> c = CompletableFuture.runAsync(r, this.executor);
            this.running.add(c);
            return c;
        }
    }
    
    static {
        DExecutor.initialized = false;
    }
}
