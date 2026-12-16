// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.util;

import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.List;
import java.util.stream.Collector;
import org.bukkit.Bukkit;
import java.util.function.BiConsumer;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;

public final class Futures
{
    private Futures() {
    }
    
    public static <T> void onMainThread(@NotNull final Plugin plugin, @NotNull final CompletableFuture<T> future, @NotNull final BiConsumer<T, Throwable> consumer) {
        future.whenComplete((value, exception) -> {
            if (Bukkit.isPrimaryThread()) {
                consumer.accept(value, exception);
            }
            else {
                Bukkit.getScheduler().runTask(plugin, () -> consumer.accept(value, exception));
            }
        });
    }
    
    @NotNull
    public static <T> Collector<CompletableFuture<T>, ?, CompletableFuture<List<T>>> collector() {
        return (Collector<CompletableFuture<T>, ?, CompletableFuture<List<T>>>)Collectors.collectingAndThen((Collector<CompletableFuture<T>, ?, Collection<CompletableFuture<T>>>)Collectors.toList(), Futures::of);
    }
    
    @NotNull
    public static <T> CompletableFuture<List<T>> of(@NotNull final Stream<CompletableFuture<T>> futures) {
        return of((Collection<CompletableFuture<T>>)futures.collect((Collector<? super CompletableFuture<T>, ?, Collection<CompletableFuture<T>>>)Collectors.toList()));
    }
    
    @NotNull
    public static <T> CompletableFuture<List<T>> of(@NotNull final Collection<CompletableFuture<T>> futures) {
        return CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).thenApplyAsync($ -> awaitCompletion((Collection<CompletableFuture<Object>>)futures));
    }
    
    @NotNull
    private static <T> List<T> awaitCompletion(@NotNull final Collection<CompletableFuture<T>> futures) {
        return futures.stream().map((Function<? super CompletableFuture<T>, ?>)CompletableFuture::join).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
    }
}
