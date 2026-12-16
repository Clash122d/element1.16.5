// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.ItemBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010
                                                   
                                                   \u0002\b\u0016
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012
                                                   \b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070	\u0012\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e\u0012
                                                   \b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012
                                                   \b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020,J	\u0010-\u001a\u00020\u0003H\u00c6\u0003J	\u0010.\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070	H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003J\u0015\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000eH\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003¢\u0006\u0002\u0010&J\u0017\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eH\u00c6\u0003J\u0094\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052
                                                   \b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070	2\u000e\b\u0002\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e2
                                                   \b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112
                                                   \b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eH\u00c6\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010;\u001a\u00020\u0005H\u00d6\u0001J	\u0010<\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006
                                                   
                                                   \u0002\u0010'\u001a\u0004\b%\u0010&R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010"¨\u0006=""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "", "material", "Lorg/bukkit/Material;", "amount", "", "displayName", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "lore", "", "flags", "", "Lorg/bukkit/inventory/ItemFlag;", "enchantments", "", "Lorg/bukkit/enchantments/Enchantment;", "headTexture", "", "durability", "", "storedEnchantments", "<init>", "(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;)V", "getMaterial", "()Lorg/bukkit/Material;", "getAmount", "()I", "getDisplayName", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getLore", "()Ljava/util/List;", "getFlags", "()Ljava/util/Set;", "getEnchantments", "()Ljava/util/Map;", "getHeadTexture", "()Ljava/lang/String;", "getDurability", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getStoredEnchantments", "toBuilder", "Lru/elementcraft/commons/paper/ItemBuilder;", "toItem", "Lorg/bukkit/inventory/ItemStack;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "equals", "", "other", "hashCode", "toString", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        ItemConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ItemConfiguration.kt
                        ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,27:1
                        1#2:28
                        *E
                        """ })
public final class ItemConfiguration
{
    @NotNull
    private final Material material;
    private final int amount;
    @Nullable
    private final ComponentWrapper displayName;
    @NotNull
    private final List<ComponentWrapper> lore;
    @NotNull
    private final Set<ItemFlag> flags;
    @NotNull
    private final Map<Enchantment, Integer> enchantments;
    @Nullable
    private final String headTexture;
    @Nullable
    private final Short durability;
    @Nullable
    private final Map<Enchantment, Integer> storedEnchantments;
    
    public ItemConfiguration(@NotNull final Material material, final int amount, @Nullable final ComponentWrapper displayName, @NotNull final List<ComponentWrapper> lore, @NotNull final Set<? extends ItemFlag> flags, @NotNull final Map<Enchantment, Integer> enchantments, @Nullable final String headTexture, @Nullable final Short durability, @Nullable final Map<Enchantment, Integer> storedEnchantments) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(lore, "lore");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(enchantments, "enchantments");
        this.material = material;
        this.amount = amount;
        this.displayName = displayName;
        this.lore = lore;
        this.flags = (Set<ItemFlag>)flags;
        this.enchantments = enchantments;
        this.headTexture = headTexture;
        this.durability = durability;
        this.storedEnchantments = storedEnchantments;
    }
    
    @NotNull
    public final Material getMaterial() {
        return this.material;
    }
    
    public final int getAmount() {
        return this.amount;
    }
    
    @Nullable
    public final ComponentWrapper getDisplayName() {
        return this.displayName;
    }
    
    @NotNull
    public final List<ComponentWrapper> getLore() {
        return this.lore;
    }
    
    @NotNull
    public final Set<ItemFlag> getFlags() {
        return this.flags;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> getEnchantments() {
        return this.enchantments;
    }
    
    @Nullable
    public final String getHeadTexture() {
        return this.headTexture;
    }
    
    @Nullable
    public final Short getDurability() {
        return this.durability;
    }
    
    @Nullable
    public final Map<Enchantment, Integer> getStoredEnchantments() {
        return this.storedEnchantments;
    }
    
    @NotNull
    public final ItemBuilder toBuilder() {
        final ItemBuilder $this$toBuilder_u24lambda_u240 = new ItemBuilder(null, 0, null, null, null, null, null, null, null, null, 1023, null);
        final int n = 0;
        $this$toBuilder_u24lambda_u240.import(this);
        return $this$toBuilder_u24lambda_u240;
    }
    
    @NotNull
    public final ItemStack toItem() {
        return this.toBuilder().build();
    }
    
    @NotNull
    public final Material component1() {
        return this.material;
    }
    
    public final int component2() {
        return this.amount;
    }
    
    @Nullable
    public final ComponentWrapper component3() {
        return this.displayName;
    }
    
    @NotNull
    public final List<ComponentWrapper> component4() {
        return this.lore;
    }
    
    @NotNull
    public final Set<ItemFlag> component5() {
        return this.flags;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> component6() {
        return this.enchantments;
    }
    
    @Nullable
    public final String component7() {
        return this.headTexture;
    }
    
    @Nullable
    public final Short component8() {
        return this.durability;
    }
    
    @Nullable
    public final Map<Enchantment, Integer> component9() {
        return this.storedEnchantments;
    }
    
    @NotNull
    public final ItemConfiguration copy(@NotNull final Material material, final int amount, @Nullable final ComponentWrapper displayName, @NotNull final List<ComponentWrapper> lore, @NotNull final Set<? extends ItemFlag> flags, @NotNull final Map<Enchantment, Integer> enchantments, @Nullable final String headTexture, @Nullable final Short durability, @Nullable final Map<Enchantment, Integer> storedEnchantments) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(lore, "lore");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(enchantments, "enchantments");
        return new ItemConfiguration(material, amount, displayName, lore, flags, enchantments, headTexture, durability, storedEnchantments);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ItemConfiguration(material=" + this.material + ", amount=" + this.amount + ", displayName=" + this.displayName + ", lore=" + this.lore + ", flags=" + this.flags + ", enchantments=" + this.enchantments + ", headTexture=" + this.headTexture + ", durability=" + this.durability + ", storedEnchantments=" + this.storedEnchantments;
    }
    
    @Override
    public int hashCode() {
        int result = this.material.hashCode();
        result = result * 31 + Integer.hashCode(this.amount);
        result = result * 31 + ((this.displayName == null) ? 0 : this.displayName.hashCode());
        result = result * 31 + this.lore.hashCode();
        result = result * 31 + this.flags.hashCode();
        result = result * 31 + this.enchantments.hashCode();
        result = result * 31 + ((this.headTexture == null) ? 0 : this.headTexture.hashCode());
        result = result * 31 + ((this.durability == null) ? 0 : this.durability.hashCode());
        result = result * 31 + ((this.storedEnchantments == null) ? 0 : this.storedEnchantments.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemConfiguration)) {
            return false;
        }
        final ItemConfiguration itemConfiguration = (ItemConfiguration)other;
        return this.material == itemConfiguration.material && this.amount == itemConfiguration.amount && Intrinsics.areEqual(this.displayName, itemConfiguration.displayName) && Intrinsics.areEqual(this.lore, itemConfiguration.lore) && Intrinsics.areEqual(this.flags, itemConfiguration.flags) && Intrinsics.areEqual(this.enchantments, itemConfiguration.enchantments) && Intrinsics.areEqual(this.headTexture, itemConfiguration.headTexture) && Intrinsics.areEqual(this.durability, itemConfiguration.durability) && Intrinsics.areEqual(this.storedEnchantments, itemConfiguration.storedEnchantments);
    }
    
    public ItemConfiguration() {
        this(null, 0, null, null, null, null, null, null, null, 511, null);
    }
}
