// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration;

import org.jetbrains.annotations.Nullable;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/PotionStackerConfiguration;", "", "maxStackSize", "", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "gui", "Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;", "<init>", "(ILru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;)V", "getMaxStackSize", "()I", "getItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getGui", "()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class PotionStackerConfiguration
{
    private final int maxStackSize;
    @NotNull
    private final ItemConfiguration item;
    @NotNull
    private final StackerGuiConfiguration gui;
    
    public PotionStackerConfiguration(final int maxStackSize, @NotNull final ItemConfiguration item, @NotNull final StackerGuiConfiguration gui) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        this.maxStackSize = maxStackSize;
        this.item = item;
        this.gui = gui;
    }
    
    public final int getMaxStackSize() {
        return this.maxStackSize;
    }
    
    @NotNull
    public final ItemConfiguration getItem() {
        return this.item;
    }
    
    @NotNull
    public final StackerGuiConfiguration getGui() {
        return this.gui;
    }
    
    public final int component1() {
        return this.maxStackSize;
    }
    
    @NotNull
    public final ItemConfiguration component2() {
        return this.item;
    }
    
    @NotNull
    public final StackerGuiConfiguration component3() {
        return this.gui;
    }
    
    @NotNull
    public final PotionStackerConfiguration copy(final int maxStackSize, @NotNull final ItemConfiguration item, @NotNull final StackerGuiConfiguration gui) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)gui, "gui");
        return new PotionStackerConfiguration(maxStackSize, item, gui);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PotionStackerConfiguration(maxStackSize=" + this.maxStackSize + ", item=" + this.item + ", gui=" + this.gui;
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.maxStackSize);
        result = result * 31 + this.item.hashCode();
        result = result * 31 + this.gui.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PotionStackerConfiguration)) {
            return false;
        }
        final PotionStackerConfiguration potionStackerConfiguration = (PotionStackerConfiguration)other;
        return this.maxStackSize == potionStackerConfiguration.maxStackSize && Intrinsics.areEqual((Object)this.item, (Object)potionStackerConfiguration.item) && Intrinsics.areEqual((Object)this.gui, (Object)potionStackerConfiguration.gui);
    }
}
