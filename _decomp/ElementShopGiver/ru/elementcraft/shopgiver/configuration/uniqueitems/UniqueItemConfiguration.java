// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.uniqueitems;

import org.jetbrains.annotations.Nullable;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.collections.MapsKt;
import org.bukkit.enchantments.Enchantment;
import kotlin.Pair;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Material;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                   \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfiguration;", "", "blindJustice", "Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfig;", "idealDuelist", "<init>", "(Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfig;Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfig;)V", "getBlindJustice", "()Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfig;", "getIdealDuelist", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-shop-giver" })
public final class UniqueItemConfiguration
{
    @NotNull
    private final UniqueItemConfig blindJustice;
    @NotNull
    private final UniqueItemConfig idealDuelist;
    
    public UniqueItemConfiguration(@NotNull final UniqueItemConfig blindJustice, @NotNull final UniqueItemConfig idealDuelist) {
        Intrinsics.checkNotNullParameter((Object)blindJustice, "blindJustice");
        Intrinsics.checkNotNullParameter((Object)idealDuelist, "idealDuelist");
        this.blindJustice = blindJustice;
        this.idealDuelist = idealDuelist;
    }
    
    @NotNull
    public final UniqueItemConfig getBlindJustice() {
        return this.blindJustice;
    }
    
    @NotNull
    public final UniqueItemConfig getIdealDuelist() {
        return this.idealDuelist;
    }
    
    @NotNull
    public final UniqueItemConfig component1() {
        return this.blindJustice;
    }
    
    @NotNull
    public final UniqueItemConfig component2() {
        return this.idealDuelist;
    }
    
    @NotNull
    public final UniqueItemConfiguration copy(@NotNull final UniqueItemConfig blindJustice, @NotNull final UniqueItemConfig idealDuelist) {
        Intrinsics.checkNotNullParameter((Object)blindJustice, "blindJustice");
        Intrinsics.checkNotNullParameter((Object)idealDuelist, "idealDuelist");
        return new UniqueItemConfiguration(blindJustice, idealDuelist);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "UniqueItemConfiguration(blindJustice=" + this.blindJustice + ", idealDuelist=" + this.idealDuelist;
    }
    
    @Override
    public int hashCode() {
        int result = this.blindJustice.hashCode();
        result = result * 31 + this.idealDuelist.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniqueItemConfiguration)) {
            return false;
        }
        final UniqueItemConfiguration uniqueItemConfiguration = (UniqueItemConfiguration)other;
        return Intrinsics.areEqual((Object)this.blindJustice, (Object)uniqueItemConfiguration.blindJustice) && Intrinsics.areEqual((Object)this.idealDuelist, (Object)uniqueItemConfiguration.idealDuelist);
    }
    
    public UniqueItemConfiguration() {
        this(null, null, 3, null);
    }
}
