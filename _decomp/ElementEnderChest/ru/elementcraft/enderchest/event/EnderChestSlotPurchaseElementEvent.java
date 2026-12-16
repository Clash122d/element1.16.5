// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.HandlerList;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.event.Event;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u000f
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020	\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010
                                                   \u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/enderchest/event/EnderChestSlotPurchaseElementEvent;", "Lorg/bukkit/event/Event;", "playerName", "", "uuid", "Ljava/util/UUID;", "slot", "", "gold", "", "quest", "price", "<init>", "(Ljava/lang/String;Ljava/util/UUID;IZZI)V", "getPlayerName", "()Ljava/lang/String;", "getUuid", "()Ljava/util/UUID;", "getSlot", "()I", "getGold", "()Z", "getQuest", "getPrice", "getHandlers", "Lorg/bukkit/event/HandlerList;", "Companion", "element-ender-chest" })
public final class EnderChestSlotPurchaseElementEvent extends Event
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String playerName;
    @NotNull
    private final UUID uuid;
    private final int slot;
    private final boolean gold;
    private final boolean quest;
    private final int price;
    @NotNull
    private static final HandlerList _handlers;
    
    public EnderChestSlotPurchaseElementEvent(@NotNull final String playerName, @NotNull final UUID uuid, final int slot, final boolean gold, final boolean quest, final int price) {
        Intrinsics.checkNotNullParameter((Object)playerName, "playerName");
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        this.playerName = playerName;
        this.uuid = uuid;
        this.slot = slot;
        this.gold = gold;
        this.quest = quest;
        this.price = price;
    }
    
    @NotNull
    public final String getPlayerName() {
        return this.playerName;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }
    
    public final int getSlot() {
        return this.slot;
    }
    
    public final boolean getGold() {
        return this.gold;
    }
    
    public final boolean getQuest() {
        return this.quest;
    }
    
    public final int getPrice() {
        return this.price;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return EnderChestSlotPurchaseElementEvent._handlers;
    }
    
    @JvmStatic
    @NotNull
    public static final HandlerList getHandlerList() {
        return EnderChestSlotPurchaseElementEvent.Companion.getHandlerList();
    }
    
    public static final /* synthetic */ HandlerList access$get_handlers$cp() {
        return EnderChestSlotPurchaseElementEvent._handlers;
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
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/enderchest/event/EnderChestSlotPurchaseElementEvent$Companion;", "", "<init>", "()V", "_handlers", "Lorg/bukkit/event/HandlerList;", "getHandlerList", "element-ender-chest" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final HandlerList getHandlerList() {
            return EnderChestSlotPurchaseElementEvent.access$get_handlers$cp();
        }
    }
}
