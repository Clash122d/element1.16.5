// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.totems;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.collections.MapsKt;
import org.bukkit.enchantments.Enchantment;
import kotlin.collections.SetsKt;
import org.bukkit.inventory.ItemFlag;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Material;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\u000e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J	\u0010\u0011\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/totems/TotemConfiguration;", "", "totems", "", "", "Lru/elementcraft/shopgiver/configuration/totems/TotemConfig;", "<init>", "(Ljava/util/Map;)V", "getTotems", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "element-shop-giver" })
public final class TotemConfiguration
{
    @NotNull
    private final Map<String, TotemConfig> totems;
    
    public TotemConfiguration(@NotNull final Map<String, TotemConfig> totems) {
        Intrinsics.checkNotNullParameter((Object)totems, "totems");
        this.totems = totems;
    }
    
    @NotNull
    public final Map<String, TotemConfig> getTotems() {
        return this.totems;
    }
    
    @NotNull
    public final Map<String, TotemConfig> component1() {
        return this.totems;
    }
    
    @NotNull
    public final TotemConfiguration copy(@NotNull final Map<String, TotemConfig> totems) {
        Intrinsics.checkNotNullParameter((Object)totems, "totems");
        return new TotemConfiguration(totems);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TotemConfiguration(totems=" + this.totems;
    }
    
    @Override
    public int hashCode() {
        return this.totems.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof TotemConfiguration && Intrinsics.areEqual((Object)this.totems, (Object)((TotemConfiguration)other).totems));
    }
    
    public TotemConfiguration() {
        this(null, 1, null);
    }
}
