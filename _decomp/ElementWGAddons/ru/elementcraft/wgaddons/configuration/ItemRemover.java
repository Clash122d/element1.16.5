// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010 
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u000e
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010	J	\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J	\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u000e¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/ItemRemover;", "", "enabled", "", "deleteStackedSkulls", "patterns", "", "", "<init>", "(ZZLjava/util/List;)V", "getEnabled", "()Z", "getDeleteStackedSkulls", "getPatterns", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "element-wg-addons" })
public final class ItemRemover
{
    private final boolean enabled;
    private final boolean deleteStackedSkulls;
    @NotNull
    private final List<String> patterns;
    
    public ItemRemover(final boolean enabled, final boolean deleteStackedSkulls, @NotNull final List<String> patterns) {
        Intrinsics.checkNotNullParameter((Object)patterns, "patterns");
        this.enabled = enabled;
        this.deleteStackedSkulls = deleteStackedSkulls;
        this.patterns = patterns;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    public final boolean getDeleteStackedSkulls() {
        return this.deleteStackedSkulls;
    }
    
    @NotNull
    public final List<String> getPatterns() {
        return this.patterns;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    public final boolean component2() {
        return this.deleteStackedSkulls;
    }
    
    @NotNull
    public final List<String> component3() {
        return this.patterns;
    }
    
    @NotNull
    public final ItemRemover copy(final boolean enabled, final boolean deleteStackedSkulls, @NotNull final List<String> patterns) {
        Intrinsics.checkNotNullParameter((Object)patterns, "patterns");
        return new ItemRemover(enabled, deleteStackedSkulls, patterns);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ItemRemover(enabled=" + this.enabled + ", deleteStackedSkulls=" + this.deleteStackedSkulls + ", patterns=" + this.patterns;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + Boolean.hashCode(this.deleteStackedSkulls);
        result = result * 31 + this.patterns.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemRemover)) {
            return false;
        }
        final ItemRemover itemRemover = (ItemRemover)other;
        return this.enabled == itemRemover.enabled && this.deleteStackedSkulls == itemRemover.deleteStackedSkulls && Intrinsics.areEqual((Object)this.patterns, (Object)itemRemover.patterns);
    }
    
    public ItemRemover() {
        this(false, false, null, 7, null);
    }
}
