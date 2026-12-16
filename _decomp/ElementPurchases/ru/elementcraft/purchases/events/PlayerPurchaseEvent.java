// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.purchases.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001a
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010
                                                   \u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006""" }, d2 = { "Lru/elementcraft/purchases/events/PlayerPurchaseEvent;", "Lorg/bukkit/event/Event;", "playerName", "", "purchaseName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlayerName", "()Ljava/lang/String;", "getPurchaseName", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-purchases" })
public final class PlayerPurchaseEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String playerName;
    @NotNull
    private final String purchaseName;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerPurchaseEvent(@NotNull final String playerName, @NotNull final String purchaseName) {
        Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
        Intrinsics.checkNotNullParameter((Object)purchaseName, "purchaseName");
        this.playerName = playerName;
        this.purchaseName = purchaseName;
    }
    
    @NotNull
    public final String getPlayerName() {
        return this.playerName;
    }
    
    @NotNull
    public final String getPurchaseName() {
        return this.purchaseName;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerPurchaseEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return PlayerPurchaseEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerPurchaseEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/purchases/events/PlayerPurchaseEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-purchases" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerPurchaseEvent.access$get_handlers$cp();
        }
    }
}
