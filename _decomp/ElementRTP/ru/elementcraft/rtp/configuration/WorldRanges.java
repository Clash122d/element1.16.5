// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.util.IntRange;
import java.util.Set;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010	¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/rtp/configuration/WorldRanges;", "", "xRanges", "", "Lru/elementcraft/commons/universal/util/IntRange;", "zRanges", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getXRanges", "()Ljava/util/Set;", "getZRanges", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
public final class WorldRanges
{
    @NotNull
    private final Set<IntRange> xRanges;
    @NotNull
    private final Set<IntRange> zRanges;
    
    public WorldRanges(@NotNull final Set<IntRange> xRanges, @NotNull final Set<IntRange> zRanges) {
        Intrinsics.checkNotNullParameter((Object)xRanges, "xRanges");
        Intrinsics.checkNotNullParameter((Object)zRanges, "zRanges");
        this.xRanges = xRanges;
        this.zRanges = zRanges;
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
    public final Set<IntRange> component1() {
        return this.xRanges;
    }
    
    @NotNull
    public final Set<IntRange> component2() {
        return this.zRanges;
    }
    
    @NotNull
    public final WorldRanges copy(@NotNull final Set<IntRange> xRanges, @NotNull final Set<IntRange> zRanges) {
        Intrinsics.checkNotNullParameter((Object)xRanges, "xRanges");
        Intrinsics.checkNotNullParameter((Object)zRanges, "zRanges");
        return new WorldRanges(xRanges, zRanges);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WorldRanges(xRanges=" + this.xRanges + ", zRanges=" + this.zRanges;
    }
    
    @Override
    public int hashCode() {
        int result = this.xRanges.hashCode();
        result = result * 31 + this.zRanges.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorldRanges)) {
            return false;
        }
        final WorldRanges worldRanges = (WorldRanges)other;
        return Intrinsics.areEqual((Object)this.xRanges, (Object)worldRanges.xRanges) && Intrinsics.areEqual((Object)this.zRanges, (Object)worldRanges.zRanges);
    }
}
