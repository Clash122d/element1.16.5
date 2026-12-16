// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010	\u001a\u00020
                                                   H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerHandleDeathEvent;", "Lorg/bukkit/event/Event;", "Lorg/bukkit/event/Cancellable;", "victim", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "getVictim", "()Lorg/bukkit/entity/Player;", "getHandlers", "Lorg/bukkit/event/HandlerList;", "cancelled", "", "isCancelled", "setCancelled", "", "cancel", "Companion", "element-clans" })
public final class PlayerHandleDeathEvent extends Event implements Cancellable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player victim;
    private boolean cancelled;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerHandleDeathEvent(@NotNull final Player victim) {
        Intrinsics.checkNotNullParameter((Object)victim, "victim");
        super(false);
        this.victim = victim;
    }
    
    @NotNull
    public final Player getVictim() {
        return this.victim;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerHandleDeathEvent._handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return PlayerHandleDeathEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerHandleDeathEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerHandleDeathEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerHandleDeathEvent.access$get_handlers$cp();
        }
    }
}
