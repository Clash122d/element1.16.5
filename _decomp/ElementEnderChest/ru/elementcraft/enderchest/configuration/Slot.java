// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.configuration;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010
                                                   
                                                   \u0002\b\u0018
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ	\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003¢\u0006\u0002\u0010\u0012J	\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u00c6\u0003J	\u0010 \u001a\u00020
                                                   H\u00c6\u0003J	\u0010!\u001a\u00020\fH\u00c6\u0003JR\u0010"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010	\u001a\u00020
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010'\u001a\u00020\u0003H\u00d6\u0001J	\u0010(\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006
                                                   
                                                   \u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)""" }, d2 = { "Lru/elementcraft/enderchest/configuration/Slot;", "", "elements", "", "levels", "displayName", "", "lore", "", "type", "Lorg/bukkit/Material;", "data", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lorg/bukkit/Material;S)V", "getElements", "()I", "getLevels", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisplayName", "()Ljava/lang/String;", "getLore", "()Ljava/util/List;", "getType", "()Lorg/bukkit/Material;", "getData", "()S", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lorg/bukkit/Material;S)Lru/elementcraft/enderchest/configuration/Slot;", "equals", "", "other", "hashCode", "toString", "element-ender-chest" })
public final class Slot
{
    private final int elements;
    @Nullable
    private final Integer levels;
    @NotNull
    private final String displayName;
    @NotNull
    private final List<String> lore;
    @NotNull
    private final Material type;
    private final short data;
    
    public Slot(final int elements, @Nullable final Integer levels, @NotNull final String displayName, @NotNull final List<String> lore, @NotNull final Material type, final short data) {
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        this.elements = elements;
        this.levels = levels;
        this.displayName = displayName;
        this.lore = lore;
        this.type = type;
        this.data = data;
    }
    
    public final int getElements() {
        return this.elements;
    }
    
    @Nullable
    public final Integer getLevels() {
        return this.levels;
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
    
    public final short getData() {
        return this.data;
    }
    
    public final int component1() {
        return this.elements;
    }
    
    @Nullable
    public final Integer component2() {
        return this.levels;
    }
    
    @NotNull
    public final String component3() {
        return this.displayName;
    }
    
    @NotNull
    public final List<String> component4() {
        return this.lore;
    }
    
    @NotNull
    public final Material component5() {
        return this.type;
    }
    
    public final short component6() {
        return this.data;
    }
    
    @NotNull
    public final Slot copy(final int elements, @Nullable final Integer levels, @NotNull final String displayName, @NotNull final List<String> lore, @NotNull final Material type, final short data) {
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)lore, "lore");
        Intrinsics.checkNotNullParameter((Object)type, "type");
        return new Slot(elements, levels, displayName, lore, type, data);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Slot(elements=" + this.elements + ", levels=" + this.levels + ", displayName=" + this.displayName + ", lore=" + this.lore + ", type=" + this.type + ", data=" + this.data;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.elements);
        result = result * 31 + ((this.levels == null) ? 0 : this.levels.hashCode());
        result = result * 31 + this.displayName.hashCode();
        result = result * 31 + this.lore.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + Short.hashCode(this.data);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Slot)) {
            return false;
        }
        final Slot slot = (Slot)other;
        return this.elements == slot.elements && Intrinsics.areEqual((Object)this.levels, (Object)slot.levels) && Intrinsics.areEqual((Object)this.displayName, (Object)slot.displayName) && Intrinsics.areEqual((Object)this.lore, (Object)slot.lore) && this.type == slot.type && this.data == slot.data;
    }
}
