// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.task;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000D
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010	R\u0012\u0010
                                                   \u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u001c\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/dailytasks/model/task/Task;", "", "type", "Lru/elementcraft/dailytasks/model/task/TaskType;", "getType", "()Lru/elementcraft/dailytasks/model/task/TaskType;", "goal", "", "getGoal", "()J", "description", "Lnet/kyori/adventure/text/Component;", "getDescription", "()Lnet/kyori/adventure/text/Component;", "setup", "", "destroy", "progressOf", "playerUuid", "Ljava/util/UUID;", "setProgress", "progress", "isCompleted", "", "copyProgress", "", "serializeData", "", "element-daily-tasks" })
public interface Task
{
    @NotNull
    TaskType getType();
    
    long getGoal();
    
    @NotNull
    Component getDescription();
    
    void setup();
    
    void destroy();
    
    long progressOf(@NotNull final UUID playerUuid);
    
    void setProgress(@NotNull final UUID playerUuid, final long progress);
    
    default boolean isCompleted(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        return this.progressOf(playerUuid) >= this.getGoal();
    }
    
    @NotNull
    Map<UUID, Long> copyProgress();
    
    @NotNull
    String serializeData();
}
