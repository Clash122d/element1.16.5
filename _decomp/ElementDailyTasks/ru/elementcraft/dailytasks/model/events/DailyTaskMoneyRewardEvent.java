// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.model.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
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
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f"\u0004\b\u0010\u0010\u0011¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/dailytasks/model/events/DailyTaskMoneyRewardEvent;", "Lorg/bukkit/event/Event;", "player", "Lorg/bukkit/entity/Player;", "taskId", "", "reward", "", "<init>", "(Lorg/bukkit/entity/Player;IJ)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getTaskId", "()I", "getReward", "()J", "setReward", "(J)V", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-daily-tasks" })
public final class DailyTaskMoneyRewardEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player player;
    private final int taskId;
    private long reward;
    @NotNull
    private static final HandlerList _handlers;
    
    public DailyTaskMoneyRewardEvent(@NotNull final Player player, final int taskId, final long reward) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        this.player = player;
        this.taskId = taskId;
        this.reward = reward;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    public final int getTaskId() {
        return this.taskId;
    }
    
    public final long getReward() {
        return this.reward;
    }
    
    public final void setReward(final long <set-?>) {
        this.reward = <set-?>;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return DailyTaskMoneyRewardEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return DailyTaskMoneyRewardEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return DailyTaskMoneyRewardEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/dailytasks/model/events/DailyTaskMoneyRewardEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-daily-tasks" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return DailyTaskMoneyRewardEvent.access$get_handlers$cp();
        }
    }
}
