// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/AfterTeleportProtection;", "", "enabled", "", "duration", "Ljava/time/Duration;", "<init>", "(ZLjava/time/Duration;)V", "getEnabled", "()Z", "getDuration", "()Ljava/time/Duration;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "element-wg-addons" })
public final class AfterTeleportProtection
{
    private final boolean enabled;
    @NotNull
    private final Duration duration;
    
    public AfterTeleportProtection(final boolean enabled, @NotNull final Duration duration) {
        Intrinsics.checkNotNullParameter((Object)duration, "duration");
        this.enabled = enabled;
        this.duration = duration;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    @NotNull
    public final Duration getDuration() {
        return this.duration;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    @NotNull
    public final Duration component2() {
        return this.duration;
    }
    
    @NotNull
    public final AfterTeleportProtection copy(final boolean enabled, @NotNull final Duration duration) {
        Intrinsics.checkNotNullParameter((Object)duration, "duration");
        return new AfterTeleportProtection(enabled, duration);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "AfterTeleportProtection(enabled=" + this.enabled + ", duration=" + this.duration;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.duration.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AfterTeleportProtection)) {
            return false;
        }
        final AfterTeleportProtection afterTeleportProtection = (AfterTeleportProtection)other;
        return this.enabled == afterTeleportProtection.enabled && Intrinsics.areEqual((Object)this.duration, (Object)afterTeleportProtection.duration);
    }
    
    public AfterTeleportProtection() {
        this(false, null, 3, null);
    }
}
