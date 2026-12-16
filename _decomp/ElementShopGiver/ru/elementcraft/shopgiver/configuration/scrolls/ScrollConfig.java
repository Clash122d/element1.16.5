// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.scrolls;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0014
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u001c\u001a\u00020	H\u00c6\u0003J	\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010"\u001a\u00020\u0007H\u00d6\u0001J	\u0010#\u001a\u00020$H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010
                                                   \u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfig;", "", "activatedMessage", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "cooldownMessage", "durationEndMessage", "duration", "", "cooldown", "", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;IJLru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getActivatedMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getCooldownMessage", "getDurationEndMessage", "getDuration", "()I", "getCooldown", "()J", "getItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class ScrollConfig
{
    @NotNull
    private final ComponentWrapper activatedMessage;
    @NotNull
    private final ComponentWrapper cooldownMessage;
    @NotNull
    private final ComponentWrapper durationEndMessage;
    private final int duration;
    private final long cooldown;
    @NotNull
    private final ItemConfiguration item;
    
    public ScrollConfig(@NotNull final ComponentWrapper activatedMessage, @NotNull final ComponentWrapper cooldownMessage, @NotNull final ComponentWrapper durationEndMessage, final int duration, final long cooldown, @NotNull final ItemConfiguration item) {
        Intrinsics.checkNotNullParameter((Object)activatedMessage, "activatedMessage");
        Intrinsics.checkNotNullParameter((Object)cooldownMessage, "cooldownMessage");
        Intrinsics.checkNotNullParameter((Object)durationEndMessage, "durationEndMessage");
        Intrinsics.checkNotNullParameter((Object)item, "item");
        this.activatedMessage = activatedMessage;
        this.cooldownMessage = cooldownMessage;
        this.durationEndMessage = durationEndMessage;
        this.duration = duration;
        this.cooldown = cooldown;
        this.item = item;
    }
    
    @NotNull
    public final ComponentWrapper getActivatedMessage() {
        return this.activatedMessage;
    }
    
    @NotNull
    public final ComponentWrapper getCooldownMessage() {
        return this.cooldownMessage;
    }
    
    @NotNull
    public final ComponentWrapper getDurationEndMessage() {
        return this.durationEndMessage;
    }
    
    public final int getDuration() {
        return this.duration;
    }
    
    public final long getCooldown() {
        return this.cooldown;
    }
    
    @NotNull
    public final ItemConfiguration getItem() {
        return this.item;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.activatedMessage;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.cooldownMessage;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.durationEndMessage;
    }
    
    public final int component4() {
        return this.duration;
    }
    
    public final long component5() {
        return this.cooldown;
    }
    
    @NotNull
    public final ItemConfiguration component6() {
        return this.item;
    }
    
    @NotNull
    public final ScrollConfig copy(@NotNull final ComponentWrapper activatedMessage, @NotNull final ComponentWrapper cooldownMessage, @NotNull final ComponentWrapper durationEndMessage, final int duration, final long cooldown, @NotNull final ItemConfiguration item) {
        Intrinsics.checkNotNullParameter((Object)activatedMessage, "activatedMessage");
        Intrinsics.checkNotNullParameter((Object)cooldownMessage, "cooldownMessage");
        Intrinsics.checkNotNullParameter((Object)durationEndMessage, "durationEndMessage");
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return new ScrollConfig(activatedMessage, cooldownMessage, durationEndMessage, duration, cooldown, item);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ScrollConfig(activatedMessage=" + this.activatedMessage + ", cooldownMessage=" + this.cooldownMessage + ", durationEndMessage=" + this.durationEndMessage + ", duration=" + this.duration + ", cooldown=" + this.cooldown + ", item=" + this.item;
    }
    
    @Override
    public int hashCode() {
        int result = this.activatedMessage.hashCode();
        result = result * 31 + this.cooldownMessage.hashCode();
        result = result * 31 + this.durationEndMessage.hashCode();
        result = result * 31 + Integer.hashCode(this.duration);
        result = result * 31 + Long.hashCode(this.cooldown);
        result = result * 31 + this.item.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollConfig)) {
            return false;
        }
        final ScrollConfig scrollConfig = (ScrollConfig)other;
        return Intrinsics.areEqual((Object)this.activatedMessage, (Object)scrollConfig.activatedMessage) && Intrinsics.areEqual((Object)this.cooldownMessage, (Object)scrollConfig.cooldownMessage) && Intrinsics.areEqual((Object)this.durationEndMessage, (Object)scrollConfig.durationEndMessage) && this.duration == scrollConfig.duration && this.cooldown == scrollConfig.cooldown && Intrinsics.areEqual((Object)this.item, (Object)scrollConfig.item);
    }
}
