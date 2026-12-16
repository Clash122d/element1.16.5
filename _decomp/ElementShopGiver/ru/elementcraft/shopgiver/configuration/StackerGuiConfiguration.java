// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.MapsKt;
import kotlin.Pair;
import java.util.Set;
import java.util.List;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\b\u0012
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010	\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0
                                                   H\u00c6\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010	\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0
                                                   H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001J	\u0010 \u001a\u00020!H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010	\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006"""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;", "", "title", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "rows", "", "stackButtonPosition", "stackButton", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "staticItems", "", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;IILru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Ljava/util/Map;)V", "getTitle", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getRows", "()I", "getStackButtonPosition", "getStackButton", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getStaticItems", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class StackerGuiConfiguration
{
    @NotNull
    private final ComponentWrapper title;
    private final int rows;
    private final int stackButtonPosition;
    @NotNull
    private final ItemConfiguration stackButton;
    @NotNull
    private final Map<Integer, ItemConfiguration> staticItems;
    
    public StackerGuiConfiguration(@NotNull final ComponentWrapper title, final int rows, final int stackButtonPosition, @NotNull final ItemConfiguration stackButton, @NotNull final Map<Integer, ItemConfiguration> staticItems) {
        Intrinsics.checkNotNullParameter((Object)title, "title");
        Intrinsics.checkNotNullParameter((Object)stackButton, "stackButton");
        Intrinsics.checkNotNullParameter((Object)staticItems, "staticItems");
        this.title = title;
        this.rows = rows;
        this.stackButtonPosition = stackButtonPosition;
        this.stackButton = stackButton;
        this.staticItems = staticItems;
    }
    
    @NotNull
    public final ComponentWrapper getTitle() {
        return this.title;
    }
    
    public final int getRows() {
        return this.rows;
    }
    
    public final int getStackButtonPosition() {
        return this.stackButtonPosition;
    }
    
    @NotNull
    public final ItemConfiguration getStackButton() {
        return this.stackButton;
    }
    
    @NotNull
    public final Map<Integer, ItemConfiguration> getStaticItems() {
        return this.staticItems;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.title;
    }
    
    public final int component2() {
        return this.rows;
    }
    
    public final int component3() {
        return this.stackButtonPosition;
    }
    
    @NotNull
    public final ItemConfiguration component4() {
        return this.stackButton;
    }
    
    @NotNull
    public final Map<Integer, ItemConfiguration> component5() {
        return this.staticItems;
    }
    
    @NotNull
    public final StackerGuiConfiguration copy(@NotNull final ComponentWrapper title, final int rows, final int stackButtonPosition, @NotNull final ItemConfiguration stackButton, @NotNull final Map<Integer, ItemConfiguration> staticItems) {
        Intrinsics.checkNotNullParameter((Object)title, "title");
        Intrinsics.checkNotNullParameter((Object)stackButton, "stackButton");
        Intrinsics.checkNotNullParameter((Object)staticItems, "staticItems");
        return new StackerGuiConfiguration(title, rows, stackButtonPosition, stackButton, staticItems);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "StackerGuiConfiguration(title=" + this.title + ", rows=" + this.rows + ", stackButtonPosition=" + this.stackButtonPosition + ", stackButton=" + this.stackButton + ", staticItems=" + this.staticItems;
    }
    
    @Override
    public int hashCode() {
        int result = this.title.hashCode();
        result = result * 31 + Integer.hashCode(this.rows);
        result = result * 31 + Integer.hashCode(this.stackButtonPosition);
        result = result * 31 + this.stackButton.hashCode();
        result = result * 31 + this.staticItems.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackerGuiConfiguration)) {
            return false;
        }
        final StackerGuiConfiguration stackerGuiConfiguration = (StackerGuiConfiguration)other;
        return Intrinsics.areEqual((Object)this.title, (Object)stackerGuiConfiguration.title) && this.rows == stackerGuiConfiguration.rows && this.stackButtonPosition == stackerGuiConfiguration.stackButtonPosition && Intrinsics.areEqual((Object)this.stackButton, (Object)stackerGuiConfiguration.stackButton) && Intrinsics.areEqual((Object)this.staticItems, (Object)stackerGuiConfiguration.staticItems);
    }
    
    public StackerGuiConfiguration() {
        this(null, 0, 0, null, null, 31, null);
    }
}
