// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001a
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 
                                                   2\u00020\u0001:\u0001
                                                   B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020	H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/comets/api/CometDestroyEvent;", "Lorg/bukkit/event/Event;", "lastDamager", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "getLastDamager", "()Lorg/bukkit/entity/Player;", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-comets" })
public final class CometDestroyEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final Player lastDamager;
    @NotNull
    private static final HandlerList _handlers;
    
    public CometDestroyEvent(@Nullable final Player lastDamager) {
        super(!Bukkit.isPrimaryThread());
        this.lastDamager = lastDamager;
    }
    
    @Nullable
    public final Player getLastDamager() {
        return this.lastDamager;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return CometDestroyEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return CometDestroyEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return CometDestroyEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/comets/api/CometDestroyEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-comets" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return CometDestroyEvent.access$get_handlers$cp();
        }
    }
}
