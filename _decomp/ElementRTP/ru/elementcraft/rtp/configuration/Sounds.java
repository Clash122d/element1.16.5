// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Sound;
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
                                                   \u0002\b\u000f
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\f¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/rtp/configuration/Sounds;", "", "enabled", "", "before", "Lorg/bukkit/Sound;", "after", "<init>", "(ZLorg/bukkit/Sound;Lorg/bukkit/Sound;)V", "getEnabled", "()Z", "getBefore", "()Lorg/bukkit/Sound;", "getAfter", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class Sounds
{
    private final boolean enabled;
    @NotNull
    private final Sound before;
    @NotNull
    private final Sound after;
    
    public Sounds(final boolean enabled, @NotNull final Sound before, @NotNull final Sound after) {
        Intrinsics.checkNotNullParameter((Object)before, "before");
        Intrinsics.checkNotNullParameter((Object)after, "after");
        this.enabled = enabled;
        this.before = before;
        this.after = after;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    @NotNull
    public final Sound getBefore() {
        return this.before;
    }
    
    @NotNull
    public final Sound getAfter() {
        return this.after;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    @NotNull
    public final Sound component2() {
        return this.before;
    }
    
    @NotNull
    public final Sound component3() {
        return this.after;
    }
    
    @NotNull
    public final Sounds copy(final boolean enabled, @NotNull final Sound before, @NotNull final Sound after) {
        Intrinsics.checkNotNullParameter((Object)before, "before");
        Intrinsics.checkNotNullParameter((Object)after, "after");
        return new Sounds(enabled, before, after);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Sounds(enabled=" + this.enabled + ", before=" + this.before + ", after=" + this.after;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.before.hashCode();
        result = result * 31 + this.after.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Sounds)) {
            return false;
        }
        final Sounds sounds = (Sounds)other;
        return this.enabled == sounds.enabled && this.before == sounds.before && this.after == sounds.after;
    }
    
    public Sounds() {
        this(false, null, null, 7, null);
    }
}
