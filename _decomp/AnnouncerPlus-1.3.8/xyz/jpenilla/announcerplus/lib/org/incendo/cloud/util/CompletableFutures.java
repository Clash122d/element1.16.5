// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util;

import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.concurrent.Executor;
import java.util.concurrent.CompletableFuture;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class CompletableFutures
{
    private CompletableFutures() {
    }
    
    public static <T> CompletableFuture<T> failedFuture(final Throwable throwable) {
        final CompletableFuture<T> future = new CompletableFuture<T>();
        future.completeExceptionally(throwable);
        return future;
    }
    
    public static <T> CompletableFuture<T> scheduleOn(final Executor executor, final Supplier<CompletableFuture<T>> futureSupplier) {
        return CompletableFuture.supplyAsync(futureSupplier, executor).thenCompose((Function<? super CompletableFuture<T>, ? extends CompletionStage<T>>)Function.identity());
    }
}
