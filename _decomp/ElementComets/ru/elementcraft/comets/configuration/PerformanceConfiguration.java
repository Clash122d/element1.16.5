// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                   \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/comets/configuration/PerformanceConfiguration;", "", "scanBlocksPerTick", "", "setBlocksPerTick", "<init>", "(II)V", "getScanBlocksPerTick", "()I", "getSetBlocksPerTick", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "element-comets" })
public final class PerformanceConfiguration
{
    private final int scanBlocksPerTick;
    private final int setBlocksPerTick;
    
    public PerformanceConfiguration(final int scanBlocksPerTick, final int setBlocksPerTick) {
        this.scanBlocksPerTick = scanBlocksPerTick;
        this.setBlocksPerTick = setBlocksPerTick;
    }
    
    public final int getScanBlocksPerTick() {
        return this.scanBlocksPerTick;
    }
    
    public final int getSetBlocksPerTick() {
        return this.setBlocksPerTick;
    }
    
    public final int component1() {
        return this.scanBlocksPerTick;
    }
    
    public final int component2() {
        return this.setBlocksPerTick;
    }
    
    @NotNull
    public final PerformanceConfiguration copy(final int scanBlocksPerTick, final int setBlocksPerTick) {
        return new PerformanceConfiguration(scanBlocksPerTick, setBlocksPerTick);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PerformanceConfiguration(scanBlocksPerTick=" + this.scanBlocksPerTick + ", setBlocksPerTick=" + this.setBlocksPerTick;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.scanBlocksPerTick);
        result = result * 31 + Integer.hashCode(this.setBlocksPerTick);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceConfiguration)) {
            return false;
        }
        final PerformanceConfiguration performanceConfiguration = (PerformanceConfiguration)other;
        return this.scanBlocksPerTick == performanceConfiguration.scanBlocksPerTick && this.setBlocksPerTick == performanceConfiguration.setBlocksPerTick;
    }
    
    public PerformanceConfiguration() {
        this(0, 0, 3, null);
    }
}
