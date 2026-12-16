// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.holohealth.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.EntityType;
import java.util.Set;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J	\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/holohealth/configuration/Configuration;", "", "blacklistedEntities", "", "Lorg/bukkit/entity/EntityType;", "hologramUpdateRate", "Ljava/time/Duration;", "<init>", "(Ljava/util/Set;Ljava/time/Duration;)V", "getBlacklistedEntities", "()Ljava/util/Set;", "getHologramUpdateRate", "()Ljava/time/Duration;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-holo-health" })
public final class Configuration
{
    @NotNull
    private final Set<EntityType> blacklistedEntities;
    @NotNull
    private final Duration hologramUpdateRate;
    
    public Configuration(@NotNull final Set<? extends EntityType> blacklistedEntities, @NotNull final Duration hologramUpdateRate) {
        Intrinsics.checkNotNullParameter((Object)blacklistedEntities, "blacklistedEntities");
        Intrinsics.checkNotNullParameter((Object)hologramUpdateRate, "hologramUpdateRate");
        this.blacklistedEntities = (Set<EntityType>)blacklistedEntities;
        this.hologramUpdateRate = hologramUpdateRate;
    }
    
    @NotNull
    public final Set<EntityType> getBlacklistedEntities() {
        return this.blacklistedEntities;
    }
    
    @NotNull
    public final Duration getHologramUpdateRate() {
        return this.hologramUpdateRate;
    }
    
    @NotNull
    public final Set<EntityType> component1() {
        return this.blacklistedEntities;
    }
    
    @NotNull
    public final Duration component2() {
        return this.hologramUpdateRate;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Set<? extends EntityType> blacklistedEntities, @NotNull final Duration hologramUpdateRate) {
        Intrinsics.checkNotNullParameter((Object)blacklistedEntities, "blacklistedEntities");
        Intrinsics.checkNotNullParameter((Object)hologramUpdateRate, "hologramUpdateRate");
        return new Configuration(blacklistedEntities, hologramUpdateRate);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(blacklistedEntities=" + this.blacklistedEntities + ", hologramUpdateRate=" + this.hologramUpdateRate;
    }
    
    @Override
    public int hashCode() {
        int result = this.blacklistedEntities.hashCode();
        result = result * 31 + this.hologramUpdateRate.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.blacklistedEntities, (Object)configuration.blacklistedEntities) && Intrinsics.areEqual((Object)this.hologramUpdateRate, (Object)configuration.hologramUpdateRate);
    }
    
    public Configuration() {
        this(null, null, 3, null);
    }
}
