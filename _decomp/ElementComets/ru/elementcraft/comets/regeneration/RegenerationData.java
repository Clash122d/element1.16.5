// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.regeneration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.area.Area;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/comets/regeneration/RegenerationData;", "", "area", "Lru/elementcraft/commons/paper/area/Area;", "blocks", "", "Lru/elementcraft/commons/paper/world/wrapper/BlockInformation;", "<init>", "(Lru/elementcraft/commons/paper/area/Area;Ljava/util/Collection;)V", "getArea", "()Lru/elementcraft/commons/paper/area/Area;", "getBlocks", "()Ljava/util/Collection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-comets" })
public final class RegenerationData
{
    @NotNull
    private final Area area;
    @NotNull
    private final Collection<BlockInformation> blocks;
    
    public RegenerationData(@NotNull final Area area, @NotNull final Collection<BlockInformation> blocks) {
        Intrinsics.checkNotNullParameter((Object)area, "area");
        Intrinsics.checkNotNullParameter((Object)blocks, "blocks");
        this.area = area;
        this.blocks = blocks;
    }
    
    @NotNull
    public final Area getArea() {
        return this.area;
    }
    
    @NotNull
    public final Collection<BlockInformation> getBlocks() {
        return this.blocks;
    }
    
    @NotNull
    public final Area component1() {
        return this.area;
    }
    
    @NotNull
    public final Collection<BlockInformation> component2() {
        return this.blocks;
    }
    
    @NotNull
    public final RegenerationData copy(@NotNull final Area area, @NotNull final Collection<BlockInformation> blocks) {
        Intrinsics.checkNotNullParameter((Object)area, "area");
        Intrinsics.checkNotNullParameter((Object)blocks, "blocks");
        return new RegenerationData(area, blocks);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "RegenerationData(area=" + this.area + ", blocks=" + this.blocks;
    }
    
    @Override
    public int hashCode() {
        int result = this.area.hashCode();
        result = result * 31 + this.blocks.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegenerationData)) {
            return false;
        }
        final RegenerationData regenerationData = (RegenerationData)other;
        return Intrinsics.areEqual((Object)this.area, (Object)regenerationData.area) && Intrinsics.areEqual((Object)this.blocks, (Object)regenerationData.blocks);
    }
}
