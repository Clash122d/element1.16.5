// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import ru.elementcraft.commons.universal.util.IntRange;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0012
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J	\u0010\u001a\u001a\u00020
                                                   H\u00c6\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010	\u001a\u00020
                                                   H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001f\u001a\u00020 H\u00d6\u0001J	\u0010!\u001a\u00020"H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#""" }, d2 = { "Lru/elementcraft/rtp/configuration/NearRTP;", "", "message", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "xRanges", "", "Lru/elementcraft/commons/universal/util/IntRange;", "zRanges", "distance", "cooldown", "Ljava/time/Duration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Set;Ljava/util/Set;Lru/elementcraft/commons/universal/util/IntRange;Ljava/time/Duration;)V", "getMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getXRanges", "()Ljava/util/Set;", "getZRanges", "getDistance", "()Lru/elementcraft/commons/universal/util/IntRange;", "getCooldown", "()Ljava/time/Duration;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class NearRTP
{
    @NotNull
    private final ComponentWrapper message;
    @NotNull
    private final Set<IntRange> xRanges;
    @NotNull
    private final Set<IntRange> zRanges;
    @NotNull
    private final IntRange distance;
    @NotNull
    private final Duration cooldown;
    
    public NearRTP(@NotNull final ComponentWrapper message, @NotNull final Set<IntRange> xRanges, @NotNull final Set<IntRange> zRanges, @NotNull final IntRange distance, @NotNull final Duration cooldown) {
        Intrinsics.checkNotNullParameter((Object)message, "message");
        Intrinsics.checkNotNullParameter((Object)xRanges, "xRanges");
        Intrinsics.checkNotNullParameter((Object)zRanges, "zRanges");
        Intrinsics.checkNotNullParameter((Object)distance, "distance");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        this.message = message;
        this.xRanges = xRanges;
        this.zRanges = zRanges;
        this.distance = distance;
        this.cooldown = cooldown;
    }
    
    @NotNull
    public final ComponentWrapper getMessage() {
        return this.message;
    }
    
    @NotNull
    public final Set<IntRange> getXRanges() {
        return this.xRanges;
    }
    
    @NotNull
    public final Set<IntRange> getZRanges() {
        return this.zRanges;
    }
    
    @NotNull
    public final IntRange getDistance() {
        return this.distance;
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
    public final Set<IntRange> component2() {
        return this.xRanges;
    }
    
    @NotNull
    public final Set<IntRange> component3() {
        return this.zRanges;
    }
    
    @NotNull
    public final IntRange component4() {
        return this.distance;
    }
    
    @NotNull
    public final Duration component5() {
        return this.cooldown;
    }
    
    @NotNull
    public final NearRTP copy(@NotNull final ComponentWrapper message, @NotNull final Set<IntRange> xRanges, @NotNull final Set<IntRange> zRanges, @NotNull final IntRange distance, @NotNull final Duration cooldown) {
        Intrinsics.checkNotNullParameter((Object)message, "message");
        Intrinsics.checkNotNullParameter((Object)xRanges, "xRanges");
        Intrinsics.checkNotNullParameter((Object)zRanges, "zRanges");
        Intrinsics.checkNotNullParameter((Object)distance, "distance");
        Intrinsics.checkNotNullParameter((Object)cooldown, "cooldown");
        return new NearRTP(message, xRanges, zRanges, distance, cooldown);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NearRTP(message=" + this.message + ", xRanges=" + this.xRanges + ", zRanges=" + this.zRanges + ", distance=" + this.distance + ", cooldown=" + this.cooldown;
    }
    
    @Override
    public int hashCode() {
        int result = this.message.hashCode();
        result = result * 31 + this.xRanges.hashCode();
        result = result * 31 + this.zRanges.hashCode();
        result = result * 31 + this.distance.hashCode();
        result = result * 31 + this.cooldown.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NearRTP)) {
            return false;
        }
        final NearRTP nearRTP = (NearRTP)other;
        return Intrinsics.areEqual((Object)this.message, (Object)nearRTP.message) && Intrinsics.areEqual((Object)this.xRanges, (Object)nearRTP.xRanges) && Intrinsics.areEqual((Object)this.zRanges, (Object)nearRTP.zRanges) && Intrinsics.areEqual((Object)this.distance, (Object)nearRTP.distance) && Intrinsics.areEqual((Object)this.cooldown, (Object)nearRTP.cooldown);
    }
    
    public NearRTP() {
        this(null, null, null, null, null, 31, null);
    }
}
