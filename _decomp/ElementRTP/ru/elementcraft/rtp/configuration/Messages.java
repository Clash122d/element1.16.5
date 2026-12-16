// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                   \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/rtp/configuration/Messages;", "", "prefix", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "cooldown", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;)V", "getPrefix", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getCooldown", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class Messages
{
    @NotNull
    private final ComponentWrapper prefix;
    @NotNull
    private final ComponentWrapper cooldown;
    
    public Messages(@NotNull final ComponentWrapper prefix, @NotNull final ComponentWrapper cooldown) {
        Intrinsics.checkNotNullParameter((Object)prefix, "prefix");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        this.prefix = prefix;
        this.cooldown = cooldown;
    }
    
    @NotNull
    public final ComponentWrapper getPrefix() {
        return this.prefix;
    }
    
    @NotNull
    public final ComponentWrapper getCooldown() {
        return this.cooldown;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.prefix;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.cooldown;
    }
    
    @NotNull
    public final Messages copy(@NotNull final ComponentWrapper prefix, @NotNull final ComponentWrapper cooldown) {
        Intrinsics.checkNotNullParameter((Object)prefix, "prefix");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        return new Messages(prefix, cooldown);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Messages(prefix=" + this.prefix + ", cooldown=" + this.cooldown;
    }
    
    @Override
    public int hashCode() {
        int result = this.prefix.hashCode();
        result = result * 31 + this.cooldown.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Messages)) {
            return false;
        }
        final Messages messages = (Messages)other;
        return Intrinsics.areEqual((Object)this.prefix, (Object)messages.prefix) && Intrinsics.areEqual((Object)this.cooldown, (Object)messages.cooldown);
    }
    
    public Messages() {
        this(null, null, 3, null);
    }
}
