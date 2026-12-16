// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import ru.elementcraft.dailytasks.model.task.Task;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/dailytasks/model/events/DailyTaskProgressCompletedEvent;", "Lorg/bukkit/event/Event;", "player", "Lorg/bukkit/entity/Player;", "task", "Lru/elementcraft/dailytasks/model/task/Task;", "taskId", "", "<init>", "(Lorg/bukkit/entity/Player;Lru/elementcraft/dailytasks/model/task/Task;I)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getTask", "()Lru/elementcraft/dailytasks/model/task/Task;", "getTaskId", "()I", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-daily-tasks" })
public final class DailyTaskProgressCompletedEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player player;
    @NotNull
    private final Task task;
    private final int taskId;
    @NotNull
    private static final HandlerList _handlers;
    
    public DailyTaskProgressCompletedEvent(@NotNull final Player player, @NotNull final Task task, final int taskId) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)task, "task");
        this.player = player;
        this.task = task;
        this.taskId = taskId;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    public final Task getTask() {
        return this.task;
    }
    
    public final int getTaskId() {
        return this.taskId;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return DailyTaskProgressCompletedEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return DailyTaskProgressCompletedEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return DailyTaskProgressCompletedEvent._handlers;
    }
    
    static {
        Companion = new Companion(null);
        _handlers = new HandlerList();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/model/events/DailyTaskProgressCompletedEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-daily-tasks" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return DailyTaskProgressCompletedEvent.access$get_handlers$cp();
        }
    }
}
