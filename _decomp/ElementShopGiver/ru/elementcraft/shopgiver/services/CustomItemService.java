// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.services;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBTCompoundList;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import ru.elementcraft.shopgiver.configuration.totems.TotemConfig;
import ru.elementcraft.shopgiver.UniqueItemType;
import ru.elementcraft.shopgiver.ScrollItemType;
import ru.elementcraft.shopgiver.configuration.PotionStackerConfiguration;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000V
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010	\u001a\u0004\u0018\u00010
                                                   2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010
                                                   2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020
                                                   J\u0016\u0010\u000f\u001a\u00020
                                                   2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fJ\u0016\u0010\u0013\u001a\u00020
                                                   2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010
                                                   2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ(\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006!""" }, d2 = { "Lru/elementcraft/shopgiver/services/CustomItemService;", "", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "<init>", "(Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "createExpBottleItem", "Lorg/bukkit/inventory/ItemStack;", "level", "", "createPotionStackerItem", "createSpawnerPickaxeItem", "createScrollItem", "scrollItemType", "Lru/elementcraft/shopgiver/ScrollItemType;", "amount", "createUniqueItem", "uniqueItemType", "Lru/elementcraft/shopgiver/UniqueItemType;", "createTotemItem", "name", "", "itemAmount", "createAttribute", "", "nbt", "Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteItemNBT;", "type", "", "operation", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        CustomItemService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CustomItemService.kt
                        ru/elementcraft/shopgiver/services/CustomItemService
                        + 2 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder$Companion
                        *L
                        1#1,109:1
                        38#2:110
                        38#2:111
                        38#2:112
                        38#2:113
                        *S KotlinDebug
                        *F
                        + 1 CustomItemService.kt
                        ru/elementcraft/shopgiver/services/CustomItemService
                        *L
                        26#1:110
                        41#1:111
                        48#1:112
                        65#1:113
                        *E
                        """ })
public final class CustomItemService
{
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public CustomItemService(@NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.server = server;
        this.configurationProvider = configurationProvider;
    }
    
    @Nullable
    public final ItemStack createExpBottleItem(final int level) {
        final Configuration config = (Configuration)this.configurationProvider.get();
        final ItemConfiguration item = config.getExpBottles().get(level);
        if (item == null) {
            return (ItemStack)item;
        }
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$createExpBottleItem_u24lambda_u241;
        final ItemBuilder itemBuilder = $this$createExpBottleItem_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$createExpBottleItem_u24lambda_u241.import(item);
        $this$createExpBottleItem_u24lambda_u241.setNbtModifier(CustomItemService::createExpBottleItem$lambda$1$lambda$0);
        return itemBuilder.build();
    }
    
    @Nullable
    public final ItemStack createPotionStackerItem(final int level) {
        final Configuration config = (Configuration)this.configurationProvider.get();
        final PotionStackerConfiguration potionStackerConfig = config.getPotionStackers().get(level);
        if (potionStackerConfig == null) {
            return null;
        }
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$createPotionStackerItem_u24lambda_u243;
        final ItemBuilder itemBuilder = $this$createPotionStackerItem_u24lambda_u243 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$createPotionStackerItem_u24lambda_u243.import(potionStackerConfig.getItem());
        $this$createPotionStackerItem_u24lambda_u243.setNbtModifier(CustomItemService::createPotionStackerItem$lambda$3$lambda$2);
        return itemBuilder.build();
    }
    
    @NotNull
    public final ItemStack createSpawnerPickaxeItem() {
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$createSpawnerPickaxeItem_u24lambda_u245;
        final ItemBuilder itemBuilder = $this$createSpawnerPickaxeItem_u24lambda_u245 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$createSpawnerPickaxeItem_u24lambda_u245.import(((Configuration)this.configurationProvider.get()).getItemSpawnerPickaxe());
        $this$createSpawnerPickaxeItem_u24lambda_u245.setNbtModifier(CustomItemService::createSpawnerPickaxeItem$lambda$5$lambda$4);
        return itemBuilder.build();
    }
    
    @NotNull
    public final ItemStack createScrollItem(@NotNull final ScrollItemType scrollItemType, final int amount) {
        Intrinsics.checkNotNullParameter((Object)scrollItemType, "scrollItemType");
        return scrollItemType.createItem((Configuration)this.configurationProvider.get(), amount, this.server);
    }
    
    @NotNull
    public final ItemStack createUniqueItem(@NotNull final UniqueItemType uniqueItemType, final int amount) {
        Intrinsics.checkNotNullParameter((Object)uniqueItemType, "uniqueItemType");
        return uniqueItemType.createItem((Configuration)this.configurationProvider.get(), amount, this.server);
    }
    
    @Nullable
    public final ItemStack createTotemItem(@NotNull final String name, final int itemAmount) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        final TotemConfig totemConfig2 = ((Configuration)this.configurationProvider.get()).getTotems().getTotems().get(name);
        if (totemConfig2 == null) {
            return null;
        }
        final TotemConfig totemConfig = totemConfig2;
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$createTotemItem_u24lambda_u247;
        final ItemBuilder itemBuilder = $this$createTotemItem_u24lambda_u247 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$createTotemItem_u24lambda_u247.import(totemConfig.getItem());
        $this$createTotemItem_u24lambda_u247.setAmount(itemAmount);
        $this$createTotemItem_u24lambda_u247.setNbtModifier(CustomItemService::createTotemItem$lambda$7$lambda$6);
        return itemBuilder.build();
    }
    
    private final void createAttribute(final ReadWriteItemNBT nbt, final String type, final double amount, final int operation) {
        final ReadWriteNBTCompoundList tag = nbt.getCompoundList("AttributeModifiers");
        final ReadWriteNBT attributeTag = tag.addCompound();
        attributeTag.setString("AttributeName", type);
        attributeTag.setString("Name", type);
        attributeTag.setDouble("Amount", Double.valueOf(amount));
        attributeTag.setInteger("Operation", Integer.valueOf(operation));
        attributeTag.setString("Slot", "offhand");
        final UUID uuid = UUID.randomUUID();
        attributeTag.setInteger("UUIDLeast", Integer.valueOf((int)uuid.getLeastSignificantBits()));
        attributeTag.setInteger("UUIDMost", Integer.valueOf((int)uuid.getMostSignificantBits()));
    }
    
    private static final Unit createExpBottleItem$lambda$1$lambda$0(final int $level, final ReadWriteItemNBT nbt) {
        Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
        nbt.setInteger("exp_levels", Integer.valueOf($level));
        return Unit.INSTANCE;
    }
    
    private static final Unit createPotionStackerItem$lambda$3$lambda$2(final int $level, final ReadWriteItemNBT nbt) {
        Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
        nbt.setInteger("potion_stacker_level", Integer.valueOf($level));
        return Unit.INSTANCE;
    }
    
    private static final Unit createSpawnerPickaxeItem$lambda$5$lambda$4(final ReadWriteItemNBT nbt) {
        Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
        nbt.setBoolean("spawner_pickaxe", Boolean.valueOf(true));
        return Unit.INSTANCE;
    }
    
    private static final Unit createTotemItem$lambda$7$lambda$6(final String $name, final TotemConfig $totemConfig, final CustomItemService this$0, final ReadWriteItemNBT nbt) {
        Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
        nbt.setString("totem", $name);
        if ($totemConfig.getMaxHearts() != 0.0) {
            this$0.createAttribute(nbt, "generic.maxHealth", $totemConfig.getMaxHearts(), 0);
        }
        if ($totemConfig.getMovementSpeed() != 0.0) {
            this$0.createAttribute(nbt, "generic.movementSpeed", $totemConfig.getMovementSpeed(), 2);
        }
        if ($totemConfig.getAttackSpeed() != 0.0) {
            this$0.createAttribute(nbt, "generic.attackSpeed", $totemConfig.getAttackSpeed(), 2);
        }
        if ($totemConfig.getArmor() != 0.0) {
            this$0.createAttribute(nbt, "generic.armor", $totemConfig.getArmor(), 0);
        }
        if ($totemConfig.getDamage() != 0.0) {
            this$0.createAttribute(nbt, "generic.attackDamage", $totemConfig.getDamage(), 0);
        }
        return Unit.INSTANCE;
    }
}
