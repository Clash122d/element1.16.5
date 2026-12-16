// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J	\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/enderchest/configuration/LockedSlot;", "", "displayName", "", "lore", "", "type", "Lorg/bukkit/Material;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lorg/bukkit/Material;)V", "getDisplayName", "()Ljava/lang/String;", "getLore", "()Ljava/util/List;", "getType", "()Lorg/bukkit/Material;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-ender-chest" })
public final class LockedSlot
{
    @NotNull
    private final String displayName;
    @NotNull
    private final List<String> lore;
    @NotNull
    private final Material type;
    
    public LockedSlot(@NotNull final String displayName, @NotNull final List<String> lore, @NotNull final Material type) {
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        this.displayName = displayName;
        this.lore = lore;
        this.type = type;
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
    public final Material getType() {
        return this.type;
    }
    
    @NotNull
    public final String component1() {
        return this.displayName;
    }
    
    @NotNull
    public final List<String> component2() {
        return this.lore;
    }
    
    @NotNull
    public final Material component3() {
        return this.type;
    }
    
    @NotNull
    public final LockedSlot copy(@NotNull final String displayName, @NotNull final List<String> lore, @NotNull final Material type) {
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        return new LockedSlot(displayName, lore, type);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "LockedSlot(displayName=" + this.displayName + ", lore=" + this.lore + ", type=" + this.type;
    }
    
    @Override
    public int hashCode() {
        int result = this.displayName.hashCode();
        result = result * 31 + this.lore.hashCode();
        result = result * 31 + this.type.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockedSlot)) {
            return false;
        }
        final LockedSlot lockedSlot = (LockedSlot)other;
        return Intrinsics.areEqual((Object)this.displayName, (Object)lockedSlot.displayName) && Intrinsics.areEqual((Object)this.lore, (Object)lockedSlot.lore) && this.type == lockedSlot.type;
    }
}
