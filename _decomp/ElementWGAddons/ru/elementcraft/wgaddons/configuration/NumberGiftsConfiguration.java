// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.MapsKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\u000e
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u000f\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/NumberGiftsConfiguration;", "", "groups", "", "", "", "<init>", "(Ljava/util/Map;)V", "getGroups", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "element-wg-addons" })
public final class NumberGiftsConfiguration
{
    @NotNull
    private final Map<String, Integer> groups;
    
    public NumberGiftsConfiguration(@NotNull final Map<String, Integer> groups) {
        Intrinsics.checkNotNullParameter((Object)groups, "groups");
        this.groups = groups;
    }
    
    @NotNull
    public final Map<String, Integer> getGroups() {
        return this.groups;
    }
    
    @NotNull
    public final Map<String, Integer> component1() {
        return this.groups;
    }
    
    @NotNull
    public final NumberGiftsConfiguration copy(@NotNull final Map<String, Integer> groups) {
        Intrinsics.checkNotNullParameter((Object)groups, "groups");
        return new NumberGiftsConfiguration(groups);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NumberGiftsConfiguration(groups=" + this.groups;
    }
    
    @Override
    public int hashCode() {
        return this.groups.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof NumberGiftsConfiguration && Intrinsics.areEqual((Object)this.groups, (Object)((NumberGiftsConfiguration)other).groups));
    }
    
    public NumberGiftsConfiguration() {
        this(null, 1, null);
    }
}
