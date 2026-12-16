// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.concurrent;

import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020	J\u001f\u0010
                                                   \u001a\u0002H\u000b"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r¢\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0010"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\rJ\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;)V", "asExecutor", "Ljava/util/concurrent/Executor;", "execute", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "executeAsync", "Ljava/util/concurrent/CompletableFuture;", "checkMainThread", "", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        BukkitThread.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BukkitThread.kt
                        ru/elementcraft/commons/paper/concurrent/BukkitThread
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,41:1
                        1#2:42
                        *E
                        """ })
public final class BukkitThread
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    
    @Inject
    public BukkitThread(@NotNull final Plugin plugin, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(server, "server");
        this.plugin = plugin;
        this.server = server;
    }
    
    @NotNull
    public final Executor asExecutor() {
        return BukkitThread::asExecutor$lambda$1;
    }
    
    public final <T> T execute(@NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.executeAsync(block).get();
    }
    
    @NotNull
    public final <T> CompletableFuture<T> executeAsync(@NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final CompletableFuture<Object> supplyAsync = (CompletableFuture<Object>)CompletableFuture.supplyAsync(BukkitThread::executeAsync$lambda$2, this.asExecutor());
        Intrinsics.checkNotNullExpressionValue(supplyAsync, "supplyAsync(...)");
        return (CompletableFuture<T>)supplyAsync;
    }
    
    public final void checkMainThread() {
        if (!this.server.isPrimaryThread()) {
            final int n = 0;
            throw new IllegalArgumentException("This code must run on a primary thread".toString());
        }
    }
    
    private static final void asExecutor$lambda$1$lambda$0(final Runnable $it, final CompletableFuture $completableFuture) {
        try {
            $it.run();
            $completableFuture.complete(null);
        }
        catch (final Throwable e) {
            $completableFuture.completeExceptionally(e);
        }
    }
    
    private static final void asExecutor$lambda$1(final BukkitThread this$0, final Runnable it) {
        if (this$0.server.isPrimaryThread()) {
            it.run();
        }
        else {
            final CompletableFuture completableFuture = new CompletableFuture();
            this$0.server.getScheduler().runTask(this$0.plugin, BukkitThread::asExecutor$lambda$1$lambda$0);
            completableFuture.get();
        }
    }
    
    private static final Object executeAsync$lambda$2(final Function0 $block) {
        return $block.invoke();
    }
}
