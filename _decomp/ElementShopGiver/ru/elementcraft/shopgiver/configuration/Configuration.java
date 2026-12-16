// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import java.util.Set;
import java.util.List;
import kotlin.collections.MapsKt;
import kotlin.Pair;
import org.bukkit.enchantments.Enchantment;
import kotlin.collections.SetsKt;
import org.bukkit.inventory.ItemFlag;
import kotlin.collections.CollectionsKt;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.shopgiver.configuration.totems.TotemConfiguration;
import ru.elementcraft.shopgiver.configuration.uniqueitems.UniqueItemConfiguration;
import ru.elementcraft.shopgiver.configuration.scrolls.ScrollConfiguration;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000H
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0018
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007\u0012\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J	\u0010 \u001a\u00020\u0003H\u00c6\u0003J	\u0010!\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00c6\u0003J	\u0010$\u001a\u00020\fH\u00c6\u0003J	\u0010%\u001a\u00020\u000eH\u00c6\u0003J	\u0010&\u001a\u00020\u0010H\u00c6\u0003Jg\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u00072\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010+\u001a\u00020\bH\u00d6\u0001J	\u0010,\u001a\u00020-H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006.""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/Configuration;", "", "messageThisPickaxeForSpawnerOnly", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "itemSpawnerPickaxe", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "potionStackers", "", "", "Lru/elementcraft/shopgiver/configuration/PotionStackerConfiguration;", "expBottles", "scrolls", "Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfiguration;", "uniqueItems", "Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfiguration;", "totems", "Lru/elementcraft/shopgiver/configuration/totems/TotemConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Ljava/util/Map;Ljava/util/Map;Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfiguration;Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfiguration;Lru/elementcraft/shopgiver/configuration/totems/TotemConfiguration;)V", "getMessageThisPickaxeForSpawnerOnly", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getItemSpawnerPickaxe", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getPotionStackers", "()Ljava/util/Map;", "getExpBottles", "getScrolls", "()Lru/elementcraft/shopgiver/configuration/scrolls/ScrollConfiguration;", "getUniqueItems", "()Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfiguration;", "getTotems", "()Lru/elementcraft/shopgiver/configuration/totems/TotemConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "element-shop-giver" })
public final class Configuration
{
    @NotNull
    private final ComponentWrapper messageThisPickaxeForSpawnerOnly;
    @NotNull
    private final ItemConfiguration itemSpawnerPickaxe;
    @NotNull
    private final Map<Integer, PotionStackerConfiguration> potionStackers;
    @NotNull
    private final Map<Integer, ItemConfiguration> expBottles;
    @NotNull
    private final ScrollConfiguration scrolls;
    @NotNull
    private final UniqueItemConfiguration uniqueItems;
    @NotNull
    private final TotemConfiguration totems;
    
    public Configuration(@NotNull final ComponentWrapper messageThisPickaxeForSpawnerOnly, @NotNull final ItemConfiguration itemSpawnerPickaxe, @NotNull final Map<Integer, PotionStackerConfiguration> potionStackers, @NotNull final Map<Integer, ItemConfiguration> expBottles, @NotNull final ScrollConfiguration scrolls, @NotNull final UniqueItemConfiguration uniqueItems, @NotNull final TotemConfiguration totems) {
        Intrinsics.checkNotNullParameter((Object)messageThisPickaxeForSpawnerOnly, "messageThisPickaxeForSpawnerOnly");
        Intrinsics.checkNotNullParameter((Object)itemSpawnerPickaxe, "itemSpawnerPickaxe");
        Intrinsics.checkNotNullParameter((Object)potionStackers, "potionStackers");
        Intrinsics.checkNotNullParameter((Object)expBottles, "expBottles");
        Intrinsics.checkNotNullParameter((Object)scrolls, "scrolls");
        Intrinsics.checkNotNullParameter((Object)uniqueItems, "uniqueItems");
        Intrinsics.checkNotNullParameter((Object)totems, "totems");
        this.messageThisPickaxeForSpawnerOnly = messageThisPickaxeForSpawnerOnly;
        this.itemSpawnerPickaxe = itemSpawnerPickaxe;
        this.potionStackers = potionStackers;
        this.expBottles = expBottles;
        this.scrolls = scrolls;
        this.uniqueItems = uniqueItems;
        this.totems = totems;
    }
    
    @NotNull
    public final ComponentWrapper getMessageThisPickaxeForSpawnerOnly() {
        return this.messageThisPickaxeForSpawnerOnly;
    }
    
    @NotNull
    public final ItemConfiguration getItemSpawnerPickaxe() {
        return this.itemSpawnerPickaxe;
    }
    
    @NotNull
    public final Map<Integer, PotionStackerConfiguration> getPotionStackers() {
        return this.potionStackers;
    }
    
    @NotNull
    public final Map<Integer, ItemConfiguration> getExpBottles() {
        return this.expBottles;
    }
    
    @NotNull
    public final ScrollConfiguration getScrolls() {
        return this.scrolls;
    }
    
    @NotNull
    public final UniqueItemConfiguration getUniqueItems() {
        return this.uniqueItems;
    }
    
    @NotNull
    public final TotemConfiguration getTotems() {
        return this.totems;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.messageThisPickaxeForSpawnerOnly;
    }
    
    @NotNull
    public final ItemConfiguration component2() {
        return this.itemSpawnerPickaxe;
    }
    
    @NotNull
    public final Map<Integer, PotionStackerConfiguration> component3() {
        return this.potionStackers;
    }
    
    @NotNull
    public final Map<Integer, ItemConfiguration> component4() {
        return this.expBottles;
    }
    
    @NotNull
    public final ScrollConfiguration component5() {
        return this.scrolls;
    }
    
    @NotNull
    public final UniqueItemConfiguration component6() {
        return this.uniqueItems;
    }
    
    @NotNull
    public final TotemConfiguration component7() {
        return this.totems;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final ComponentWrapper messageThisPickaxeForSpawnerOnly, @NotNull final ItemConfiguration itemSpawnerPickaxe, @NotNull final Map<Integer, PotionStackerConfiguration> potionStackers, @NotNull final Map<Integer, ItemConfiguration> expBottles, @NotNull final ScrollConfiguration scrolls, @NotNull final UniqueItemConfiguration uniqueItems, @NotNull final TotemConfiguration totems) {
        Intrinsics.checkNotNullParameter((Object)messageThisPickaxeForSpawnerOnly, "messageThisPickaxeForSpawnerOnly");
        Intrinsics.checkNotNullParameter((Object)itemSpawnerPickaxe, "itemSpawnerPickaxe");
        Intrinsics.checkNotNullParameter((Object)potionStackers, "potionStackers");
        Intrinsics.checkNotNullParameter((Object)expBottles, "expBottles");
        Intrinsics.checkNotNullParameter((Object)scrolls, "scrolls");
        Intrinsics.checkNotNullParameter((Object)uniqueItems, "uniqueItems");
        Intrinsics.checkNotNullParameter((Object)totems, "totems");
        return new Configuration(messageThisPickaxeForSpawnerOnly, itemSpawnerPickaxe, potionStackers, expBottles, scrolls, uniqueItems, totems);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(messageThisPickaxeForSpawnerOnly=" + this.messageThisPickaxeForSpawnerOnly + ", itemSpawnerPickaxe=" + this.itemSpawnerPickaxe + ", potionStackers=" + this.potionStackers + ", expBottles=" + this.expBottles + ", scrolls=" + this.scrolls + ", uniqueItems=" + this.uniqueItems + ", totems=" + this.totems;
    }
    
    @Override
    public int hashCode() {
        int result = this.messageThisPickaxeForSpawnerOnly.hashCode();
        result = result * 31 + this.itemSpawnerPickaxe.hashCode();
        result = result * 31 + this.potionStackers.hashCode();
        result = result * 31 + this.expBottles.hashCode();
        result = result * 31 + this.scrolls.hashCode();
        result = result * 31 + this.uniqueItems.hashCode();
        result = result * 31 + this.totems.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.messageThisPickaxeForSpawnerOnly, (Object)configuration.messageThisPickaxeForSpawnerOnly) && Intrinsics.areEqual((Object)this.itemSpawnerPickaxe, (Object)configuration.itemSpawnerPickaxe) && Intrinsics.areEqual((Object)this.potionStackers, (Object)configuration.potionStackers) && Intrinsics.areEqual((Object)this.expBottles, (Object)configuration.expBottles) && Intrinsics.areEqual((Object)this.scrolls, (Object)configuration.scrolls) && Intrinsics.areEqual((Object)this.uniqueItems, (Object)configuration.uniqueItems) && Intrinsics.areEqual((Object)this.totems, (Object)configuration.totems);
    }
}
