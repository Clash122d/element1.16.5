// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import java.util.Set;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J	\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/rtp/configuration/Particles;", "", "enabled", "", "types", "", "Lru/elementcraft/commons/__libraries__/xyz/xenondevs/particle/ParticleEffect;", "<init>", "(ZLjava/util/Set;)V", "getEnabled", "()Z", "getTypes", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class Particles
{
    private final boolean enabled;
    @NotNull
    private final Set<ParticleEffect> types;
    
    public Particles(final boolean enabled, @NotNull final Set<? extends ParticleEffect> types) {
        Intrinsics.checkNotNullParameter((Object)types, "types");
        this.enabled = enabled;
        this.types = (Set<ParticleEffect>)types;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    @NotNull
    public final Set<ParticleEffect> getTypes() {
        return this.types;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    @NotNull
    public final Set<ParticleEffect> component2() {
        return this.types;
    }
    
    @NotNull
    public final Particles copy(final boolean enabled, @NotNull final Set<? extends ParticleEffect> types) {
        Intrinsics.checkNotNullParameter((Object)types, "types");
        return new Particles(enabled, types);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Particles(enabled=" + this.enabled + ", types=" + this.types;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.types.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Particles)) {
            return false;
        }
        final Particles particles = (Particles)other;
        return this.enabled == particles.enabled && Intrinsics.areEqual((Object)this.types, (Object)particles.types);
    }
    
    public Particles() {
        this(false, null, 3, null);
    }
}
