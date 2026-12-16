// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.holder;

import java.util.UUID;
import org.bukkit.plugin.PluginManager;
import ru.elementcraft.enderchest.event.EnderChestSlotPurchaseLevelsEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.player.PlayerUtils;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.inventory.InventoryClickEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import ru.elementcraft.enderchest.service.SlotService;
import ru.elementcraft.enderchest.economy.EconomyManager;
import ru.elementcraft.enderchest.service.ChestService;
import ru.elementcraft.enderchest.configuration.Slot;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.inventory.InventoryHolder;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000T
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012
                                                   \b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0016H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/enderchest/holder/ConfirmationLevelsHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "player", "Lorg/bukkit/entity/Player;", "slot", "Lru/elementcraft/enderchest/configuration/Slot;", "slotIndex", "", "chestService", "Lru/elementcraft/enderchest/service/ChestService;", "economyManager", "Lru/elementcraft/enderchest/economy/EconomyManager;", "slotService", "Lru/elementcraft/enderchest/service/SlotService;", "block", "Lorg/bukkit/Location;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/entity/Player;Lru/elementcraft/enderchest/configuration/Slot;ILru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/economy/EconomyManager;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V", "inventory", "Lorg/bukkit/inventory/Inventory;", "click", "", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "getInventory", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        ConfirmationLevelsHolder.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConfirmationLevelsHolder.kt
                        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,90:1
                        1557#2:91
                        1628#2,3:92
                        1557#2:95
                        1628#2,3:96
                        *S KotlinDebug
                        *F
                        + 1 ConfirmationLevelsHolder.kt
                        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder
                        *L
                        47#1:91
                        47#1:92,3
                        57#1:95
                        57#1:96,3
                        *E
                        """ })
public final class ConfirmationLevelsHolder implements InventoryHolder
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Player player;
    @NotNull
    private final Slot slot;
    private final int slotIndex;
    @NotNull
    private final ChestService chestService;
    @NotNull
    private final EconomyManager economyManager;
    @NotNull
    private final SlotService slotService;
    @Nullable
    private final Location block;
    @NotNull
    private final Inventory inventory;
    
    public ConfirmationLevelsHolder(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Player player, @NotNull final Slot slot, final int slotIndex, @NotNull final ChestService chestService, @NotNull final EconomyManager economyManager, @NotNull final SlotService slotService, @Nullable final Location block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "configurationProvider"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* player */
        //     7: ldc             "player"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* slot */
        //    13: ldc             "slot"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           chestService
        //    20: ldc             "chestService"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           economyManager
        //    27: ldc             "economyManager"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload           slotService
        //    34: ldc             "slotService"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: aload_0         /* this */
        //    40: invokespecial   java/lang/Object.<init>:()V
        //    43: aload_0         /* this */
        //    44: aload_1         /* configurationProvider */
        //    45: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    48: aload_0         /* this */
        //    49: aload_2         /* player */
        //    50: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.player:Lorg/bukkit/entity/Player;
        //    53: aload_0         /* this */
        //    54: aload_3         /* slot */
        //    55: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.slot:Lru/elementcraft/enderchest/configuration/Slot;
        //    58: aload_0         /* this */
        //    59: iload           slotIndex
        //    61: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.slotIndex:I
        //    64: aload_0         /* this */
        //    65: aload           chestService
        //    67: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    70: aload_0         /* this */
        //    71: aload           economyManager
        //    73: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.economyManager:Lru/elementcraft/enderchest/economy/EconomyManager;
        //    76: aload_0         /* this */
        //    77: aload           slotService
        //    79: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.slotService:Lru/elementcraft/enderchest/service/SlotService;
        //    82: aload_0         /* this */
        //    83: aload           block
        //    85: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.block:Lorg/bukkit/Location;
        //    88: aload_0         /* this */
        //    89: aload_0         /* this */
        //    90: checkcast       Lorg/bukkit/inventory/InventoryHolder;
        //    93: bipush          27
        //    95: aload_0         /* this */
        //    96: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    99: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   104: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   107: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMessages:()Lru/elementcraft/enderchest/configuration/Messages;
        //   110: invokevirtual   ru/elementcraft/enderchest/configuration/Messages.getEnderChestTitle:()Ljava/lang/String;
        //   113: iconst_0       
        //   114: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   117: aconst_null    
        //   118: iconst_2       
        //   119: aconst_null    
        //   120: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   123: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   126: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.legacy:(Lnet/kyori/adventure/text/ComponentLike;)Ljava/lang/String;
        //   129: invokestatic    org/bukkit/Bukkit.createInventory:(Lorg/bukkit/inventory/InventoryHolder;ILjava/lang/String;)Lorg/bukkit/inventory/Inventory;
        //   132: astore          9
        //   134: aload           9
        //   136: astore          10
        //   138: astore          27
        //   140: iconst_0       
        //   141: istore          $i$a$-apply-ConfirmationLevelsHolder$inventory$1
        //   143: aload           $this$inventory_u24lambda_u242
        //   145: bipush          11
        //   147: getstatic       org/bukkit/Material.PLAYER_HEAD:Lorg/bukkit/Material;
        //   150: iconst_0       
        //   151: aload_0         /* this */
        //   152: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   155: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   160: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   163: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   166: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getDisplayName:()Ljava/lang/String;
        //   169: iconst_0       
        //   170: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   173: aconst_null    
        //   174: iconst_2       
        //   175: aconst_null    
        //   176: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   179: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   182: iconst_0       
        //   183: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   188: dup            
        //   189: ldc             "decoration(...)"
        //   191: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   194: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   197: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   200: aload_0         /* this */
        //   201: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   204: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   209: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   212: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   215: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getLore:()Ljava/util/List;
        //   218: checkcast       Ljava/lang/Iterable;
        //   221: astore          12
        //   223: astore          13
        //   225: istore          14
        //   227: astore          15
        //   229: istore          16
        //   231: astore          17
        //   233: iconst_0       
        //   234: istore          $i$f$map
        //   236: aload           $this$map$iv
        //   238: astore          19
        //   240: new             Ljava/util/ArrayList;
        //   243: dup            
        //   244: aload           $this$map$iv
        //   246: bipush          10
        //   248: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   251: invokespecial   java/util/ArrayList.<init>:(I)V
        //   254: checkcast       Ljava/util/Collection;
        //   257: astore          destination$iv$iv
        //   259: iconst_0       
        //   260: istore          $i$f$mapTo
        //   262: aload           $this$mapTo$iv$iv
        //   264: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   269: astore          22
        //   271: aload           22
        //   273: invokeinterface java/util/Iterator.hasNext:()Z
        //   278: ifeq            349
        //   281: aload           22
        //   283: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   288: astore          item$iv$iv
        //   290: aload           destination$iv$iv
        //   292: aload           item$iv$iv
        //   294: checkcast       Ljava/lang/String;
        //   297: astore          24
        //   299: astore          25
        //   301: iconst_0       
        //   302: istore          $i$a$-map-ConfirmationLevelsHolder$inventory$1$1
        //   304: aload           it
        //   306: iconst_0       
        //   307: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   310: aconst_null    
        //   311: iconst_2       
        //   312: aconst_null    
        //   313: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   316: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   319: iconst_0       
        //   320: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   325: dup            
        //   326: ldc             "decoration(...)"
        //   328: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   331: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   334: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   337: aload           25
        //   339: swap           
        //   340: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   345: pop            
        //   346: goto            271
        //   349: aload           destination$iv$iv
        //   351: checkcast       Ljava/util/List;
        //   354: nop            
        //   355: astore          25
        //   357: aload           17
        //   359: iload           16
        //   361: aload           15
        //   363: iload           14
        //   365: aload           13
        //   367: aload           25
        //   369: aconst_null    
        //   370: aconst_null    
        //   371: aload_0         /* this */
        //   372: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   375: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   380: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   383: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   386: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getTexture:()Ljava/lang/String;
        //   389: aconst_null    
        //   390: aconst_null    
        //   391: sipush          434
        //   394: aconst_null    
        //   395: astore          28
        //   397: istore          29
        //   399: astore          30
        //   401: astore          31
        //   403: astore          32
        //   405: astore          33
        //   407: astore          34
        //   409: astore          35
        //   411: astore          36
        //   413: istore          37
        //   415: astore          38
        //   417: new             Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   420: dup            
        //   421: aload           38
        //   423: iload           37
        //   425: aload           36
        //   427: aload           35
        //   429: aload           34
        //   431: aload           33
        //   433: aload           32
        //   435: aload           31
        //   437: aload           30
        //   439: iload           29
        //   441: aload           28
        //   443: invokespecial   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.<init>:(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   446: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   449: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   454: aload           $this$inventory_u24lambda_u242
        //   456: bipush          15
        //   458: getstatic       org/bukkit/Material.PLAYER_HEAD:Lorg/bukkit/Material;
        //   461: iconst_0       
        //   462: aload_0         /* this */
        //   463: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   466: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   471: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   474: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   477: invokevirtual   ru/elementcraft/enderchest/configuration/No.getDisplayName:()Ljava/lang/String;
        //   480: iconst_0       
        //   481: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   484: aconst_null    
        //   485: iconst_2       
        //   486: aconst_null    
        //   487: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   490: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   493: iconst_0       
        //   494: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   499: dup            
        //   500: ldc             "decoration(...)"
        //   502: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   505: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   508: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   511: aload_0         /* this */
        //   512: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   515: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   520: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   523: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   526: invokevirtual   ru/elementcraft/enderchest/configuration/No.getLore:()Ljava/util/List;
        //   529: checkcast       Ljava/lang/Iterable;
        //   532: astore          12
        //   534: astore          13
        //   536: istore          14
        //   538: astore          15
        //   540: istore          16
        //   542: astore          17
        //   544: iconst_0       
        //   545: istore          $i$f$map
        //   547: aload           $this$map$iv
        //   549: astore          19
        //   551: new             Ljava/util/ArrayList;
        //   554: dup            
        //   555: aload           $this$map$iv
        //   557: bipush          10
        //   559: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   562: invokespecial   java/util/ArrayList.<init>:(I)V
        //   565: checkcast       Ljava/util/Collection;
        //   568: astore          destination$iv$iv
        //   570: iconst_0       
        //   571: istore          $i$f$mapTo
        //   573: aload           $this$mapTo$iv$iv
        //   575: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   580: astore          22
        //   582: aload           22
        //   584: invokeinterface java/util/Iterator.hasNext:()Z
        //   589: ifeq            660
        //   592: aload           22
        //   594: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   599: astore          item$iv$iv
        //   601: aload           destination$iv$iv
        //   603: aload           item$iv$iv
        //   605: checkcast       Ljava/lang/String;
        //   608: astore          24
        //   610: astore          25
        //   612: iconst_0       
        //   613: istore          $i$a$-map-ConfirmationLevelsHolder$inventory$1$2
        //   615: aload           it
        //   617: iconst_0       
        //   618: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   621: aconst_null    
        //   622: iconst_2       
        //   623: aconst_null    
        //   624: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   627: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   630: iconst_0       
        //   631: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   636: dup            
        //   637: ldc             "decoration(...)"
        //   639: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   642: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   645: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   648: aload           25
        //   650: swap           
        //   651: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   656: pop            
        //   657: goto            582
        //   660: aload           destination$iv$iv
        //   662: checkcast       Ljava/util/List;
        //   665: nop            
        //   666: astore          25
        //   668: aload           17
        //   670: iload           16
        //   672: aload           15
        //   674: iload           14
        //   676: aload           13
        //   678: aload           25
        //   680: aconst_null    
        //   681: aconst_null    
        //   682: aload_0         /* this */
        //   683: getfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   686: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   691: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   694: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   697: invokevirtual   ru/elementcraft/enderchest/configuration/No.getTexture:()Ljava/lang/String;
        //   700: aconst_null    
        //   701: aconst_null    
        //   702: sipush          434
        //   705: aconst_null    
        //   706: astore          39
        //   708: istore          40
        //   710: astore          41
        //   712: astore          42
        //   714: astore          43
        //   716: astore          44
        //   718: astore          45
        //   720: astore          46
        //   722: astore          47
        //   724: istore          48
        //   726: astore          49
        //   728: new             Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   731: dup            
        //   732: aload           49
        //   734: iload           48
        //   736: aload           47
        //   738: aload           46
        //   740: aload           45
        //   742: aload           44
        //   744: aload           43
        //   746: aload           42
        //   748: aload           41
        //   750: iload           40
        //   752: aload           39
        //   754: invokespecial   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.<init>:(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   757: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   760: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   765: nop            
        //   766: aload           27
        //   768: aload           9
        //   770: dup            
        //   771: ldc             "apply(...)"
        //   773: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   776: putfield        ru/elementcraft/enderchest/holder/ConfirmationLevelsHolder.inventory:Lorg/bukkit/inventory/Inventory;
        //   779: return         
        //    Signature:
        //  (Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider<Lru/elementcraft/enderchest/configuration/Configuration;>;Lorg/bukkit/entity/Player;Lru/elementcraft/enderchest/configuration/Slot;ILru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/economy/EconomyManager;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V
        //    MethodParameters:
        //  Name                   Flags  
        //  ---------------------  -----
        //  configurationProvider  
        //  player                 
        //  slot                   
        //  slotIndex              
        //  chestService           
        //  economyManager         
        //  slotService            
        //  block                  
        //    StackMapTable: 00 04 FF 01 0F 00 1C 07 00 02 07 00 57 07 00 BC 07 00 BE 01 07 00 C0 07 00 C2 07 00 C4 07 00 C6 07 00 C8 07 00 C8 01 07 00 A9 07 00 CA 01 07 00 7F 01 07 00 C8 01 07 00 A9 07 00 B6 01 07 00 CC 00 00 00 00 07 00 02 00 00 FB 00 4D FF 00 E8 00 27 07 00 02 07 00 57 07 00 BC 07 00 BE 01 07 00 C0 07 00 C2 07 00 C4 07 00 C6 07 00 C8 07 00 C8 01 07 00 A9 07 00 CA 01 07 00 7F 01 07 00 C8 01 07 00 A9 07 00 B6 01 07 00 CC 00 00 07 00 04 00 07 00 02 05 01 05 05 07 00 D5 05 05 07 00 DB 07 00 CA 01 07 00 7F 00 00 FB 00 4D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void click(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        event.setCancelled(true);
        final int slot = event.getSlot();
        switch (slot) {
            case 11: {
                if (this.slot.getLevels() != null && PlayerUtils.getPlayerExp(this.player) >= PlayerUtils.getExpAtLevel((int)this.slot.getLevels())) {
                    PlayerUtils.changePlayerExp(this.player, -PlayerUtils.getExpAtLevel((int)this.slot.getLevels()));
                    final SlotService slotService = this.slotService;
                    final String name = this.player.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                    slotService.giveSlot(name, this.slotIndex, false);
                    final PluginManager pluginManager = Bukkit.getPluginManager();
                    final String name2 = this.player.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
                    final UUID uniqueId = this.player.getUniqueId();
                    Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                    pluginManager.callEvent((Event)new EnderChestSlotPurchaseLevelsEvent(name2, uniqueId, this.slotIndex, this.slot.getLevels()));
                    this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getBoughtMessage());
                }
                else {
                    this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getNotEnoughMessage());
                }
                this.chestService.load(this.player, this.block);
                break;
            }
            case 15: {
                this.chestService.load(this.player, this.block);
                break;
            }
        }
    }
    
    @NotNull
    public Inventory getInventory() {
        return this.inventory;
    }
}
