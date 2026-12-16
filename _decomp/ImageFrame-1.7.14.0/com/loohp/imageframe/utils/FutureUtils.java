// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import org.bukkit.entity.Entity;
import java.util.concurrent.Callable;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import com.loohp.imageframe.objectholders.Scheduler;
import java.util.concurrent.Future;

public class FutureUtils
{
    public static Future<Void> callSyncMethod(final Runnable task) {
        if (Scheduler.FOLIA) {
            if (Bukkit.isGlobalTickThread()) {
                task.run();
                return (Future<Void>)CompletableFuture.completedFuture((Object)null);
            }
            final CompletableFuture<Void> future = new CompletableFuture<Void>();
            Bukkit.getGlobalRegionScheduler().run((Plugin)ImageFrame.plugin, st -> {
                task.run();
                future.complete(null);
                return;
            });
            return future;
        }
        else {
            if (Bukkit.isPrimaryThread()) {
                task.run();
                return (Future<Void>)CompletableFuture.completedFuture((Object)null);
            }
            return Bukkit.getScheduler().callSyncMethod((Plugin)ImageFrame.plugin, () -> {
                task.run();
                return null;
            });
        }
    }
    
    public static <T> Future<T> callSyncMethod(final Callable<T> task) {
        if (Scheduler.FOLIA) {
            CompletableFuture<T> future = null;
            if (Bukkit.isGlobalTickThread()) {
                try {
                    return CompletableFuture.completedFuture(task.call());
                }
                catch (final Exception e) {
                    future = new CompletableFuture<T>();
                    future.completeExceptionally(e);
                    return future;
                }
            }
            final CompletableFuture<T> future2 = new CompletableFuture<T>();
            Bukkit.getGlobalRegionScheduler().run((Plugin)ImageFrame.plugin, st -> {
                try {
                    future.complete(task.call());
                }
                catch (final Exception e2) {
                    future.completeExceptionally(e2);
                }
                return;
            });
            return future2;
        }
        if (Bukkit.isPrimaryThread()) {
            try {
                return CompletableFuture.completedFuture(task.call());
            }
            catch (final Exception e) {
                final CompletableFuture<T> future = new CompletableFuture<T>();
                future.completeExceptionally(e);
                return future;
            }
        }
        return Bukkit.getScheduler().callSyncMethod((Plugin)ImageFrame.plugin, (Callable)task);
    }
    
    public static <T> Future<T> callSyncMethod(final Callable<T> task, final Callable<T> retired, final Entity entity) {
        if (Scheduler.FOLIA) {
            CompletableFuture<T> future = null;
            if (Bukkit.isOwnedByCurrentRegion(entity)) {
                try {
                    return CompletableFuture.completedFuture(task.call());
                }
                catch (final Exception e) {
                    future = new CompletableFuture<T>();
                    future.completeExceptionally(e);
                    return future;
                }
            }
            final CompletableFuture<T> future2 = new CompletableFuture<T>();
            entity.getScheduler().run((Plugin)ImageFrame.plugin, st -> {
                try {
                    future.complete(task.call());
                }
                catch (final Exception e2) {
                    future.completeExceptionally(e2);
                }
                return;
            }, () -> {
                try {
                    future.complete(retired.call());
                }
                catch (final Exception e3) {
                    future.completeExceptionally(e3);
                }
                return;
            });
            return future2;
        }
        if (Bukkit.isPrimaryThread()) {
            try {
                return CompletableFuture.completedFuture(task.call());
            }
            catch (final Exception e) {
                final CompletableFuture<T> future = new CompletableFuture<T>();
                future.completeExceptionally(e);
                return future;
            }
        }
        return Bukkit.getScheduler().callSyncMethod((Plugin)ImageFrame.plugin, (Callable)task);
    }
    
    public static <T> Future<T> callAsyncMethod(final Callable<T> task) {
        final CompletableFuture<T> future = new CompletableFuture<T>();
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
            try {
                future.complete(task.call());
            }
            catch (final Exception e) {
                future.completeExceptionally(e);
            }
            return;
        });
        return future;
    }
    
    public static Runnable errorHandled(final ThrowingRunnable runnable, final Consumer<Throwable> errorHandler) {
        return () -> {
            try {
                runnable.run();
            }
            catch (final Throwable e) {
                errorHandler.accept(e);
            }
        };
    }
    
    public static <T> void applyWhenComplete(final Future<T> future, final Consumer<T> completionTask, final Consumer<Throwable> errorHandler, final boolean synced) {
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
            try {
                final Object t = future.get();
                if (synced) {
                    Scheduler.runTask((Plugin)ImageFrame.plugin, () -> completionTask.accept(t));
                }
                else {
                    completionTask.accept(t);
                }
            }
            catch (final InterruptedException | ExecutionException e) {
                errorHandler.accept(e);
            }
        });
    }
    
    @FunctionalInterface
    public interface ThrowingRunnable
    {
        void run() throws Throwable;
    }
}
