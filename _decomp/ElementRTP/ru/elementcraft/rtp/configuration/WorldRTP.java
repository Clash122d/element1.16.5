// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.MapsKt;
import kotlin.TuplesKt;
import java.util.Set;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.universal.util.IntRange;
import kotlin.Pair;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\u000e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                   \u0010\u000bJ	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J	\u0010\u0014\u001a\u00020	H\u00c6\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020	H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J	\u0010\u001b\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/rtp/configuration/WorldRTP;", "", "message", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "ranges", "", "", "Lru/elementcraft/rtp/configuration/WorldRanges;", "cooldown", "Ljava/time/Duration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Map;Ljava/time/Duration;)V", "getMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getRanges", "()Ljava/util/Map;", "getCooldown", "()Ljava/time/Duration;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-rtp" })
public final class WorldRTP
{
    @NotNull
    private final ComponentWrapper message;
    @NotNull
    private final Map<String, WorldRanges> ranges;
    @NotNull
    private final Duration cooldown;
    
    public WorldRTP(@NotNull final ComponentWrapper message, @NotNull final Map<String, WorldRanges> ranges, @NotNull final Duration cooldown) {
        Intrinsics.checkNotNullParameter((Object)message, "message");
        Intrinsics.checkNotNullParameter((Object)ranges, "ranges");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        this.message = message;
        this.ranges = ranges;
        this.cooldown = cooldown;
    }
    
    @NotNull
    public final ComponentWrapper getMessage() {
        return this.message;
    }
    
    @NotNull
    public final Map<String, WorldRanges> getRanges() {
        return this.ranges;
    }
    
    @NotNull
    public final Duration getCooldown() {
        return this.cooldown;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.message;
    }
    
    @NotNull
    public final Map<String, WorldRanges> component2() {
        return this.ranges;
    }
    
    @NotNull
    public final Duration component3() {
        return this.cooldown;
    }
    
    @NotNull
    public final WorldRTP copy(@NotNull final ComponentWrapper message, @NotNull final Map<String, WorldRanges> ranges, @NotNull final Duration cooldown) {
        Intrinsics.checkNotNullParameter((Object)message, "message");
        Intrinsics.checkNotNullParameter((Object)ranges, "ranges");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        return new WorldRTP(message, ranges, cooldown);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WorldRTP(message=" + this.message + ", ranges=" + this.ranges + ", cooldown=" + this.cooldown;
    }
    
    @Override
    public int hashCode() {
        int result = this.message.hashCode();
        result = result * 31 + this.ranges.hashCode();
        result = result * 31 + this.cooldown.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorldRTP)) {
            return false;
        }
        final WorldRTP worldRTP = (WorldRTP)other;
        return Intrinsics.areEqual((Object)this.message, (Object)worldRTP.message) && Intrinsics.areEqual((Object)this.ranges, (Object)worldRTP.ranges) && Intrinsics.areEqual((Object)this.cooldown, (Object)worldRTP.cooldown);
    }
    
    public WorldRTP() {
        this(null, null, null, 7, null);
    }
}
