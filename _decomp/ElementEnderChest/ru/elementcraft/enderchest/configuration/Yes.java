// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010 
                                                   \u0002\b\f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J	\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010
                                                   R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/enderchest/configuration/Yes;", "", "texture", "", "displayName", "lore", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTexture", "()Ljava/lang/String;", "getDisplayName", "getLore", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-ender-chest" })
public final class Yes
{
    @NotNull
    private final String texture;
    @NotNull
    private final String displayName;
    @NotNull
    private final List<String> lore;
    
    public Yes(@NotNull final String texture, @NotNull final String displayName, @NotNull final List<String> lore) {
        Intrinsics.checkNotNullParameter((Object)texture, "texture");
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        this.texture = texture;
        this.displayName = displayName;
        this.lore = lore;
    }
    
    @NotNull
    public final String getTexture() {
        return this.texture;
    }
    
    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }
    
    @NotNull
    public final List<String> getLore() {
        return this.lore;
    }
    
    @NotNull
    public final String component1() {
        return this.texture;
    }
    
    @NotNull
    public final String component2() {
        return this.displayName;
    }
    
    @NotNull
    public final List<String> component3() {
        return this.lore;
    }
    
    @NotNull
    public final Yes copy(@NotNull final String texture, @NotNull final String displayName, @NotNull final List<String> lore) {
        Intrinsics.checkNotNullParameter((Object)texture, "texture");
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        return new Yes(texture, displayName, lore);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Yes(texture=" + this.texture + ", displayName=" + this.displayName + ", lore=" + this.lore;
    }
    
    @Override
    public int hashCode() {
        int result = this.texture.hashCode();
        result = result * 31 + this.displayName.hashCode();
        result = result * 31 + this.lore.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Yes)) {
            return false;
        }
        final Yes yes = (Yes)other;
        return Intrinsics.areEqual((Object)this.texture, (Object)yes.texture) && Intrinsics.areEqual((Object)this.displayName, (Object)yes.displayName) && Intrinsics.areEqual((Object)this.lore, (Object)yes.lore);
    }
    
    public Yes() {
        this(null, null, null, 7, null);
    }
}
