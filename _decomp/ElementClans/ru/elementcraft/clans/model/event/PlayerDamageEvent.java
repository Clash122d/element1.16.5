// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000:
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u000b
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerDamageEvent;", "Lorg/bukkit/event/Event;", "Lorg/bukkit/event/Cancellable;", "victim", "Lorg/bukkit/entity/Player;", "damager", "Lorg/bukkit/entity/LivingEntity;", "damage", "", "<init>", "(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/LivingEntity;D)V", "getVictim", "()Lorg/bukkit/entity/Player;", "getDamager", "()Lorg/bukkit/entity/LivingEntity;", "getDamage", "()D", "setDamage", "(D)V", "isKill", "", "()Z", "cancelled", "isCancelled", "setCancelled", "", "cancel", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-clans" })
public final class PlayerDamageEvent extends Event implements Cancellable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Player victim;
    @Nullable
    private final LivingEntity damager;
    private double damage;
    private boolean cancelled;
    @NotNull
    private static final HandlerList _handlers;
    
    public PlayerDamageEvent(@NotNull final Player victim, @Nullable final LivingEntity damager, final double damage) {
        Intrinsics.checkNotNullParameter((Object)victim, "victim");
        super(false);
        this.victim = victim;
        this.damager = damager;
        this.damage = damage;
    }
    
    @NotNull
    public final Player getVictim() {
        return this.victim;
    }
    
    @Nullable
    public final LivingEntity getDamager() {
        return this.damager;
    }
    
    public final double getDamage() {
        return this.damage;
    }
    
    public final void setDamage(final double <set-?>) {
        this.damage = <set-?>;
    }
    
    public final boolean isKill() {
        return this.victim.getHealth() <= this.damage;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerDamageEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return PlayerDamageEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return PlayerDamageEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/clans/model/event/PlayerDamageEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-clans" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return PlayerDamageEvent.access$get_handlers$cp();
        }
    }
}
