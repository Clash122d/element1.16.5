// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.war.stage;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010	\u001a\u00020
                                                   H&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0011\u001a\u00020
                                                   2\u0006\u0010\f\u001a\u00020\rH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u0015\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "", "result", "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "getResult", "()Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "start", "", "stop", "force", "", "join", "player", "Lorg/bukkit/entity/Player;", "toggleSpectating", "markReady", "markUnready", "isWarMember", "Result", "StartNewStageResult", "StopWarResult", "element-clans" })
public interface WarProcessStage
{
    @Nullable
    Result getResult();
    
    void start();
    
    void stop(final boolean force);
    
    void join(@NotNull final Player player);
    
    void toggleSpectating(@NotNull final Player player);
    
    void markReady(@NotNull final Player player);
    
    void markUnready(@NotNull final Player player);
    
    boolean isWarMember(@NotNull final Player player);
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/WarProcessStage$StartNewStageResult;", "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "newStage", "Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "<init>", "(Lru/elementcraft/clans/model/war/stage/WarProcessStage;)V", "getNewStage", "()Lru/elementcraft/clans/model/war/stage/WarProcessStage;", "element-clans" })
    public static final class StartNewStageResult implements Result
    {
        @NotNull
        private final WarProcessStage newStage;
        
        public StartNewStageResult(@NotNull final WarProcessStage newStage) {
            Intrinsics.checkNotNullParameter((Object)newStage, "newStage");
            this.newStage = newStage;
        }
        
        @NotNull
        public final WarProcessStage getNewStage() {
            return this.newStage;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/WarProcessStage$StopWarResult;", "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "<init>", "()V", "element-clans" })
    public static final class StopWarResult implements Result
    {
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000
                                                       
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000\bf\u0018\u00002\u00020\u0001\u00f8\u0001\u0000\u0082\u0002\u0006
                                                       \u0004\b!0\u0001¨\u0006\u0002\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/clans/model/war/stage/WarProcessStage$Result;", "", "element-clans" })
    public interface Result
    {
    }
}
