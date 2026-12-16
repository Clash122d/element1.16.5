// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.Set;
import ru.elementcraft.commons.universal.util.IntRange;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000:
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0017
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010	\u001a\u00020
                                                   \u0012\b\b\u0002\u0010\u000b\u001a\u00020
                                                   \u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J	\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J	\u0010 \u001a\u00020\u0007H\u00c6\u0003J	\u0010!\u001a\u00020
                                                   H\u00c6\u0003J	\u0010"\u001a\u00020
                                                   H\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010	\u001a\u00020
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020
                                                   2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010(\u001a\u00020
                                                   H\u00d6\u0001J	\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*""" }, d2 = { "Lru/elementcraft/comets/configuration/SpawnConfiguration;", "", "world", "", "period", "Ljava/time/Duration;", "locationX", "Lru/elementcraft/commons/universal/util/IntRange;", "locationZ", "playerCheckRadius", "", "regionCheckRadius", "messages", "", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "<init>", "(Ljava/lang/String;Ljava/time/Duration;Lru/elementcraft/commons/universal/util/IntRange;Lru/elementcraft/commons/universal/util/IntRange;IILjava/util/Set;)V", "getWorld", "()Ljava/lang/String;", "getPeriod", "()Ljava/time/Duration;", "getLocationX", "()Lru/elementcraft/commons/universal/util/IntRange;", "getLocationZ", "getPlayerCheckRadius", "()I", "getRegionCheckRadius", "getMessages", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "element-comets" })
public final class SpawnConfiguration
{
    @NotNull
    private final String world;
    @NotNull
    private final Duration period;
    @NotNull
    private final IntRange locationX;
    @NotNull
    private final IntRange locationZ;
    private final int playerCheckRadius;
    private final int regionCheckRadius;
    @NotNull
    private final Set<ComponentWrapper> messages;
    
    public SpawnConfiguration(@NotNull final String world, @NotNull final Duration period, @NotNull final IntRange locationX, @NotNull final IntRange locationZ, final int playerCheckRadius, final int regionCheckRadius, @NotNull final Set<ComponentWrapper> messages) {
        Intrinsics.checkNotNullParameter((Object)world, "world");
        Intrinsics.checkNotNullParameter((Object)period, "period");
        Intrinsics.checkNotNullParameter((Object)locationX, "locationX");
        Intrinsics.checkNotNullParameter((Object)locationZ, "locationZ");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        this.world = world;
        this.period = period;
        this.locationX = locationX;
        this.locationZ = locationZ;
        this.playerCheckRadius = playerCheckRadius;
        this.regionCheckRadius = regionCheckRadius;
        this.messages = messages;
    }
    
    @NotNull
    public final String getWorld() {
        return this.world;
    }
    
    @NotNull
    public final Duration getPeriod() {
        return this.period;
    }
    
    @NotNull
    public final IntRange getLocationX() {
        return this.locationX;
    }
    
    @NotNull
    public final IntRange getLocationZ() {
        return this.locationZ;
    }
    
    public final int getPlayerCheckRadius() {
        return this.playerCheckRadius;
    }
    
    public final int getRegionCheckRadius() {
        return this.regionCheckRadius;
    }
    
    @NotNull
    public final Set<ComponentWrapper> getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final String component1() {
        return this.world;
    }
    
    @NotNull
    public final Duration component2() {
        return this.period;
    }
    
    @NotNull
    public final IntRange component3() {
        return this.locationX;
    }
    
    @NotNull
    public final IntRange component4() {
        return this.locationZ;
    }
    
    public final int component5() {
        return this.playerCheckRadius;
    }
    
    public final int component6() {
        return this.regionCheckRadius;
    }
    
    @NotNull
    public final Set<ComponentWrapper> component7() {
        return this.messages;
    }
    
    @NotNull
    public final SpawnConfiguration copy(@NotNull final String world, @NotNull final Duration period, @NotNull final IntRange locationX, @NotNull final IntRange locationZ, final int playerCheckRadius, final int regionCheckRadius, @NotNull final Set<ComponentWrapper> messages) {
        Intrinsics.checkNotNullParameter((Object)world, "world");
        Intrinsics.checkNotNullParameter((Object)period, "period");
        Intrinsics.checkNotNullParameter((Object)locationX, "locationX");
        Intrinsics.checkNotNullParameter((Object)locationZ, "locationZ");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        return new SpawnConfiguration(world, period, locationX, locationZ, playerCheckRadius, regionCheckRadius, messages);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SpawnConfiguration(world=" + this.world + ", period=" + this.period + ", locationX=" + this.locationX + ", locationZ=" + this.locationZ + ", playerCheckRadius=" + this.playerCheckRadius + ", regionCheckRadius=" + this.regionCheckRadius + ", messages=" + this.messages;
    }
    
    @Override
    public int hashCode() {
        int result = this.world.hashCode();
        result = result * 31 + this.period.hashCode();
        result = result * 31 + this.locationX.hashCode();
        result = result * 31 + this.locationZ.hashCode();
        result = result * 31 + Integer.hashCode(this.playerCheckRadius);
        result = result * 31 + Integer.hashCode(this.regionCheckRadius);
        result = result * 31 + this.messages.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpawnConfiguration)) {
            return false;
        }
        final SpawnConfiguration spawnConfiguration = (SpawnConfiguration)other;
        return Intrinsics.areEqual((Object)this.world, (Object)spawnConfiguration.world) && Intrinsics.areEqual((Object)this.period, (Object)spawnConfiguration.period) && Intrinsics.areEqual((Object)this.locationX, (Object)spawnConfiguration.locationX) && Intrinsics.areEqual((Object)this.locationZ, (Object)spawnConfiguration.locationZ) && this.playerCheckRadius == spawnConfiguration.playerCheckRadius && this.regionCheckRadius == spawnConfiguration.regionCheckRadius && Intrinsics.areEqual((Object)this.messages, (Object)spawnConfiguration.messages);
    }
    
    public SpawnConfiguration() {
        this(null, null, null, null, 0, 0, null, 127, null);
    }
}
