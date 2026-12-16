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
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerFriendlyFireDamageEvent;", "Lorg/bukkit/event/Event;", "Lorg/bukkit/event/Cancellable;", "victim", "Lorg/bukkit/entity/Player;", "damager", "friendlyFire", "", "<init>", "(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/Player;Z)V", "getVictim", "()Lorg/bukkit/entity/Player;", "getDamager", "getFriendlyFire", "()Z", "getHandlers", "Lorg/bukkit/event/HandlerList;", "cancelled", "isCancelled", "setCancelled", "", "cancel", "Companion", "element-clans" })
public final class PlayerFriendlyFireDamageEvent extends Event implements Cancellable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player victim;
    @NotNull
    private final Player damager;
    private final boolean friendlyFire;
    private boolean cancelled;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerFriendlyFireDamageEvent(@NotNull final Player victim, @NotNull final Player damager, final boolean friendlyFire) {
        Intrinsics.checkNotNullParameter((Object)victim, "victim");
        Intrinsics.checkNotNullParameter((Object)damager, "damager");
        super(false);
        this.victim = victim;
        this.damager = damager;
        this.friendlyFire = friendlyFire;
    }
    
    @NotNull
    public final Player getVictim() {
        return this.victim;
    }
    
    @NotNull
    public final Player getDamager() {
        return this.damager;
    }
    
    public final boolean getFriendlyFire() {
        return this.friendlyFire;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerFriendlyFireDamageEvent._handlers;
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
        return PlayerFriendlyFireDamageEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerFriendlyFireDamageEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerFriendlyFireDamageEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerFriendlyFireDamageEvent.access$get_handlers$cp();
        }
    }
}
