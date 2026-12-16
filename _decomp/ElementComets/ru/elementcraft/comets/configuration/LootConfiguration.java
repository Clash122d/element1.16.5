// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import ru.elementcraft.commons.universal.util.IntRange;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0010
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u00050	¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u00050	H\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u00050	H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u00050	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 """ }, d2 = { "Lru/elementcraft/comets/configuration/LootConfiguration;", "", "material", "Lorg/bukkit/Material;", "chance", "", "amount", "Lru/elementcraft/commons/universal/util/IntRange;", "enchantments", "", "Lorg/bukkit/enchantments/Enchantment;", "<init>", "(Lorg/bukkit/Material;ILru/elementcraft/commons/universal/util/IntRange;Ljava/util/Map;)V", "getMaterial", "()Lorg/bukkit/Material;", "getChance", "()I", "getAmount", "()Lru/elementcraft/commons/universal/util/IntRange;", "getEnchantments", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "element-comets" })
public final class LootConfiguration
{
    @NotNull
    private final Material material;
    private final int chance;
    @NotNull
    private final IntRange amount;
    @NotNull
    private final Map<Enchantment, Integer> enchantments;
    
    public LootConfiguration(@NotNull final Material material, final int chance, @NotNull final IntRange amount, @NotNull final Map<Enchantment, Integer> enchantments) {
        Intrinsics.checkNotNullParameter((Object)material, "material");
        Intrinsics.checkNotNullParameter((Object)amount, "amount");
        Intrinsics.checkNotNullParameter((Object)enchantments, "enchantments");
        this.material = material;
        this.chance = chance;
        this.amount = amount;
        this.enchantments = enchantments;
    }
    
    @NotNull
    public final Material getMaterial() {
        return this.material;
    }
    
    public final int getChance() {
        return this.chance;
    }
    
    @NotNull
    public final IntRange getAmount() {
        return this.amount;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> getEnchantments() {
        return this.enchantments;
    }
    
    @NotNull
    public final Material component1() {
        return this.material;
    }
    
    public final int component2() {
        return this.chance;
    }
    
    @NotNull
    public final IntRange component3() {
        return this.amount;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> component4() {
        return this.enchantments;
    }
    
    @NotNull
    public final LootConfiguration copy(@NotNull final Material material, final int chance, @NotNull final IntRange amount, @NotNull final Map<Enchantment, Integer> enchantments) {
        Intrinsics.checkNotNullParameter((Object)material, "material");
        Intrinsics.checkNotNullParameter((Object)amount, "amount");
        Intrinsics.checkNotNullParameter((Object)enchantments, "enchantments");
        return new LootConfiguration(material, chance, amount, enchantments);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "LootConfiguration(material=" + this.material + ", chance=" + this.chance + ", amount=" + this.amount + ", enchantments=" + this.enchantments;
    }
    
    @Override
    public int hashCode() {
        int result = this.material.hashCode();
        result = result * 31 + Integer.hashCode(this.chance);
        result = result * 31 + this.amount.hashCode();
        result = result * 31 + this.enchantments.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LootConfiguration)) {
            return false;
        }
        final LootConfiguration lootConfiguration = (LootConfiguration)other;
        return this.material == lootConfiguration.material && this.chance == lootConfiguration.chance && Intrinsics.areEqual((Object)this.amount, (Object)lootConfiguration.amount) && Intrinsics.areEqual((Object)this.enchantments, (Object)lootConfiguration.enchantments);
    }
    
    public LootConfiguration() {
        this(null, 0, null, null, 15, null);
    }
}
