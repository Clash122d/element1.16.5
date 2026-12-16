// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import ru.elementcraft.rtp.RTPType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u000b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020
                                                   H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020
                                                   H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020
                                                   X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/rtp/events/PlayerRTPEvent;", "Lorg/bukkit/event/Event;", "Lorg/bukkit/event/Cancellable;", "player", "Lorg/bukkit/entity/Player;", "rtpType", "Lru/elementcraft/rtp/RTPType;", "futureTask", "Ljava/lang/Runnable;", "bypassTeleportHandler", "", "<init>", "(Lorg/bukkit/entity/Player;Lru/elementcraft/rtp/RTPType;Ljava/lang/Runnable;Z)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getRtpType", "()Lru/elementcraft/rtp/RTPType;", "getFutureTask", "()Ljava/lang/Runnable;", "getBypassTeleportHandler", "()Z", "getHandlers", "Lorg/bukkit/event/HandlerList;", "cancelled", "isCancelled", "setCancelled", "", "cancel", "Companion", "element-rtp" })
public final class PlayerRTPEvent extends Event implements Cancellable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player player;
    @NotNull
    private final RTPType rtpType;
    @NotNull
    private final Runnable futureTask;
    private final boolean bypassTeleportHandler;
    private boolean cancelled;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerRTPEvent(@NotNull final Player player, @NotNull final RTPType rtpType, @NotNull final Runnable futureTask, final boolean bypassTeleportHandler) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)rtpType, "rtpType");
        Intrinsics.checkNotNullParameter((Object)futureTask, "futureTask");
        super(true);
        this.player = player;
        this.rtpType = rtpType;
        this.futureTask = futureTask;
        this.bypassTeleportHandler = bypassTeleportHandler;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    public final RTPType getRtpType() {
        return this.rtpType;
    }
    
    @NotNull
    public final Runnable getFutureTask() {
        return this.futureTask;
    }
    
    public final boolean getBypassTeleportHandler() {
        return this.bypassTeleportHandler;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerRTPEvent._handlers;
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
        return PlayerRTPEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerRTPEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/rtp/events/PlayerRTPEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-rtp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerRTPEvent.access$get_handlers$cp();
        }
    }
}
