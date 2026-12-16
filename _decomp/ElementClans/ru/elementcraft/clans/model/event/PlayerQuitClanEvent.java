// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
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
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerQuitClanEvent;", "Lorg/bukkit/event/Event;", "player", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "clanId", "", "<init>", "(Lru/elementcraft/commons/paper/LocalOfflinePlayer;I)V", "getPlayer", "()Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "getClanId", "()I", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-clans" })
public final class PlayerQuitClanEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final LocalOfflinePlayer player;
    private final int clanId;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerQuitClanEvent(@NotNull final LocalOfflinePlayer player, final int clanId) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        super(true);
        this.player = player;
        this.clanId = clanId;
    }
    
    @NotNull
    public final LocalOfflinePlayer getPlayer() {
        return this.player;
    }
    
    public final int getClanId() {
        return this.clanId;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerQuitClanEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return PlayerQuitClanEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerQuitClanEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerQuitClanEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerQuitClanEvent.access$get_handlers$cp();
        }
    }
}
