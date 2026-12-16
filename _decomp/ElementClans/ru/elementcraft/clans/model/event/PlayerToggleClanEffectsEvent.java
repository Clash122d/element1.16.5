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
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerToggleClanEffectsEvent;", "Lorg/bukkit/event/Event;", "player", "Lorg/bukkit/entity/Player;", "newState", "", "<init>", "(Lorg/bukkit/entity/Player;Z)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "getNewState", "()Z", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-clans" })
public final class PlayerToggleClanEffectsEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player player;
    private final boolean newState;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerToggleClanEffectsEvent(@NotNull final Player player, final boolean newState) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        super(true);
        this.player = player;
        this.newState = newState;
    }
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    public final boolean getNewState() {
        return this.newState;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerToggleClanEffectsEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return PlayerToggleClanEffectsEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerToggleClanEffectsEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerToggleClanEffectsEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerToggleClanEffectsEvent.access$get_handlers$cp();
        }
    }
}
