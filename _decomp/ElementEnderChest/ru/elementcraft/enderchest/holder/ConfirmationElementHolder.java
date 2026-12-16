// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.holder;

import java.util.UUID;
import org.bukkit.plugin.PluginManager;
import ru.elementcraft.enderchest.event.EnderChestSlotPurchaseElementEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.PlayerPoints;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.inventory.InventoryClickEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import ru.elementcraft.enderchest.service.SlotService;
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
                                                   \u0000N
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
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012
                                                   \b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0014H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/enderchest/holder/ConfirmationElementHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "player", "Lorg/bukkit/entity/Player;", "slot", "Lru/elementcraft/enderchest/configuration/Slot;", "slotIndex", "", "chestService", "Lru/elementcraft/enderchest/service/ChestService;", "slotService", "Lru/elementcraft/enderchest/service/SlotService;", "location", "Lorg/bukkit/Location;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/entity/Player;Lru/elementcraft/enderchest/configuration/Slot;ILru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V", "inventory", "Lorg/bukkit/inventory/Inventory;", "click", "", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "getInventory", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        ConfirmationElementHolder.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConfirmationElementHolder.kt
                        ru/elementcraft/enderchest/holder/ConfirmationElementHolder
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
                        + 1 ConfirmationElementHolder.kt
                        ru/elementcraft/enderchest/holder/ConfirmationElementHolder
                        *L
                        45#1:91
                        45#1:92,3
                        55#1:95
                        55#1:96,3
                        *E
                        """ })
public final class ConfirmationElementHolder implements InventoryHolder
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
    private final SlotService slotService;
    @Nullable
    private final Location location;
    @NotNull
    private final Inventory inventory;
    
    public ConfirmationElementHolder(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Player player, @NotNull final Slot slot, final int slotIndex, @NotNull final ChestService chestService, @NotNull final SlotService slotService, @Nullable final Location location) {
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
        //    25: aload           slotService
        //    27: ldc             "slotService"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload_0         /* this */
        //    33: invokespecial   java/lang/Object.<init>:()V
        //    36: aload_0         /* this */
        //    37: aload_1         /* configurationProvider */
        //    38: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    41: aload_0         /* this */
        //    42: aload_2         /* player */
        //    43: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.player:Lorg/bukkit/entity/Player;
        //    46: aload_0         /* this */
        //    47: aload_3         /* slot */
        //    48: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.slot:Lru/elementcraft/enderchest/configuration/Slot;
        //    51: aload_0         /* this */
        //    52: iload           slotIndex
        //    54: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.slotIndex:I
        //    57: aload_0         /* this */
        //    58: aload           chestService
        //    60: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    63: aload_0         /* this */
        //    64: aload           slotService
        //    66: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.slotService:Lru/elementcraft/enderchest/service/SlotService;
        //    69: aload_0         /* this */
        //    70: aload           location
        //    72: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.location:Lorg/bukkit/Location;
        //    75: aload_0         /* this */
        //    76: aload_0         /* this */
        //    77: checkcast       Lorg/bukkit/inventory/InventoryHolder;
        //    80: bipush          27
        //    82: aload_0         /* this */
        //    83: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    86: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    91: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //    94: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMessages:()Lru/elementcraft/enderchest/configuration/Messages;
        //    97: invokevirtual   ru/elementcraft/enderchest/configuration/Messages.getEnderChestTitle:()Ljava/lang/String;
        //   100: iconst_0       
        //   101: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   104: aconst_null    
        //   105: iconst_2       
        //   106: aconst_null    
        //   107: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   110: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   113: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.legacy:(Lnet/kyori/adventure/text/ComponentLike;)Ljava/lang/String;
        //   116: invokestatic    org/bukkit/Bukkit.createInventory:(Lorg/bukkit/inventory/InventoryHolder;ILjava/lang/String;)Lorg/bukkit/inventory/Inventory;
        //   119: astore          8
        //   121: aload           8
        //   123: astore          9
        //   125: astore          26
        //   127: iconst_0       
        //   128: istore          $i$a$-apply-ConfirmationElementHolder$inventory$1
        //   130: aload           $this$inventory_u24lambda_u242
        //   132: bipush          11
        //   134: getstatic       org/bukkit/Material.PLAYER_HEAD:Lorg/bukkit/Material;
        //   137: iconst_0       
        //   138: aload_0         /* this */
        //   139: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   142: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   147: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   150: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   153: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getDisplayName:()Ljava/lang/String;
        //   156: iconst_0       
        //   157: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   160: aconst_null    
        //   161: iconst_2       
        //   162: aconst_null    
        //   163: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   166: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   169: iconst_0       
        //   170: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   175: dup            
        //   176: ldc             "decoration(...)"
        //   178: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   181: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   184: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   187: aload_0         /* this */
        //   188: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   191: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   196: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   199: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   202: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getLore:()Ljava/util/List;
        //   205: checkcast       Ljava/lang/Iterable;
        //   208: astore          11
        //   210: astore          12
        //   212: istore          13
        //   214: astore          14
        //   216: istore          15
        //   218: astore          16
        //   220: iconst_0       
        //   221: istore          $i$f$map
        //   223: aload           $this$map$iv
        //   225: astore          18
        //   227: new             Ljava/util/ArrayList;
        //   230: dup            
        //   231: aload           $this$map$iv
        //   233: bipush          10
        //   235: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   238: invokespecial   java/util/ArrayList.<init>:(I)V
        //   241: checkcast       Ljava/util/Collection;
        //   244: astore          destination$iv$iv
        //   246: iconst_0       
        //   247: istore          $i$f$mapTo
        //   249: aload           $this$mapTo$iv$iv
        //   251: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   256: astore          21
        //   258: aload           21
        //   260: invokeinterface java/util/Iterator.hasNext:()Z
        //   265: ifeq            336
        //   268: aload           21
        //   270: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   275: astore          item$iv$iv
        //   277: aload           destination$iv$iv
        //   279: aload           item$iv$iv
        //   281: checkcast       Ljava/lang/String;
        //   284: astore          23
        //   286: astore          24
        //   288: iconst_0       
        //   289: istore          $i$a$-map-ConfirmationElementHolder$inventory$1$1
        //   291: aload           it
        //   293: iconst_0       
        //   294: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   297: aconst_null    
        //   298: iconst_2       
        //   299: aconst_null    
        //   300: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   303: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   306: iconst_0       
        //   307: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   312: dup            
        //   313: ldc             "decoration(...)"
        //   315: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   318: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   321: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   324: aload           24
        //   326: swap           
        //   327: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   332: pop            
        //   333: goto            258
        //   336: aload           destination$iv$iv
        //   338: checkcast       Ljava/util/List;
        //   341: nop            
        //   342: astore          24
        //   344: aload           16
        //   346: iload           15
        //   348: aload           14
        //   350: iload           13
        //   352: aload           12
        //   354: aload           24
        //   356: aconst_null    
        //   357: aconst_null    
        //   358: aload_0         /* this */
        //   359: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   362: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   367: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   370: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getYes:()Lru/elementcraft/enderchest/configuration/Yes;
        //   373: invokevirtual   ru/elementcraft/enderchest/configuration/Yes.getTexture:()Ljava/lang/String;
        //   376: aconst_null    
        //   377: aconst_null    
        //   378: sipush          434
        //   381: aconst_null    
        //   382: astore          27
        //   384: istore          28
        //   386: astore          29
        //   388: astore          30
        //   390: astore          31
        //   392: astore          32
        //   394: astore          33
        //   396: astore          34
        //   398: astore          35
        //   400: istore          36
        //   402: astore          37
        //   404: new             Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   407: dup            
        //   408: aload           37
        //   410: iload           36
        //   412: aload           35
        //   414: aload           34
        //   416: aload           33
        //   418: aload           32
        //   420: aload           31
        //   422: aload           30
        //   424: aload           29
        //   426: iload           28
        //   428: aload           27
        //   430: invokespecial   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.<init>:(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   433: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   436: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   441: aload           $this$inventory_u24lambda_u242
        //   443: bipush          15
        //   445: getstatic       org/bukkit/Material.PLAYER_HEAD:Lorg/bukkit/Material;
        //   448: iconst_0       
        //   449: aload_0         /* this */
        //   450: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   453: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   458: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   461: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   464: invokevirtual   ru/elementcraft/enderchest/configuration/No.getDisplayName:()Ljava/lang/String;
        //   467: iconst_0       
        //   468: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   471: aconst_null    
        //   472: iconst_2       
        //   473: aconst_null    
        //   474: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   477: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   480: iconst_0       
        //   481: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   486: dup            
        //   487: ldc             "decoration(...)"
        //   489: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   492: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   495: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   498: aload_0         /* this */
        //   499: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   502: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   507: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   510: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   513: invokevirtual   ru/elementcraft/enderchest/configuration/No.getLore:()Ljava/util/List;
        //   516: checkcast       Ljava/lang/Iterable;
        //   519: astore          11
        //   521: astore          12
        //   523: istore          13
        //   525: astore          14
        //   527: istore          15
        //   529: astore          16
        //   531: iconst_0       
        //   532: istore          $i$f$map
        //   534: aload           $this$map$iv
        //   536: astore          18
        //   538: new             Ljava/util/ArrayList;
        //   541: dup            
        //   542: aload           $this$map$iv
        //   544: bipush          10
        //   546: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   549: invokespecial   java/util/ArrayList.<init>:(I)V
        //   552: checkcast       Ljava/util/Collection;
        //   555: astore          destination$iv$iv
        //   557: iconst_0       
        //   558: istore          $i$f$mapTo
        //   560: aload           $this$mapTo$iv$iv
        //   562: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   567: astore          21
        //   569: aload           21
        //   571: invokeinterface java/util/Iterator.hasNext:()Z
        //   576: ifeq            647
        //   579: aload           21
        //   581: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   586: astore          item$iv$iv
        //   588: aload           destination$iv$iv
        //   590: aload           item$iv$iv
        //   592: checkcast       Ljava/lang/String;
        //   595: astore          23
        //   597: astore          24
        //   599: iconst_0       
        //   600: istore          $i$a$-map-ConfirmationElementHolder$inventory$1$2
        //   602: aload           it
        //   604: iconst_0       
        //   605: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   608: aconst_null    
        //   609: iconst_2       
        //   610: aconst_null    
        //   611: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   614: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   617: iconst_0       
        //   618: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   623: dup            
        //   624: ldc             "decoration(...)"
        //   626: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   629: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   632: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   635: aload           24
        //   637: swap           
        //   638: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   643: pop            
        //   644: goto            569
        //   647: aload           destination$iv$iv
        //   649: checkcast       Ljava/util/List;
        //   652: nop            
        //   653: astore          24
        //   655: aload           16
        //   657: iload           15
        //   659: aload           14
        //   661: iload           13
        //   663: aload           12
        //   665: aload           24
        //   667: aconst_null    
        //   668: aconst_null    
        //   669: aload_0         /* this */
        //   670: getfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   673: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   678: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   681: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getNo:()Lru/elementcraft/enderchest/configuration/No;
        //   684: invokevirtual   ru/elementcraft/enderchest/configuration/No.getTexture:()Ljava/lang/String;
        //   687: aconst_null    
        //   688: aconst_null    
        //   689: sipush          434
        //   692: aconst_null    
        //   693: astore          38
        //   695: istore          39
        //   697: astore          40
        //   699: astore          41
        //   701: astore          42
        //   703: astore          43
        //   705: astore          44
        //   707: astore          45
        //   709: astore          46
        //   711: istore          47
        //   713: astore          48
        //   715: new             Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   718: dup            
        //   719: aload           48
        //   721: iload           47
        //   723: aload           46
        //   725: aload           45
        //   727: aload           44
        //   729: aload           43
        //   731: aload           42
        //   733: aload           41
        //   735: aload           40
        //   737: iload           39
        //   739: aload           38
        //   741: invokespecial   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.<init>:(Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   744: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   747: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   752: nop            
        //   753: aload           26
        //   755: aload           8
        //   757: dup            
        //   758: ldc             "apply(...)"
        //   760: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   763: putfield        ru/elementcraft/enderchest/holder/ConfirmationElementHolder.inventory:Lorg/bukkit/inventory/Inventory;
        //   766: return         
        //    Signature:
        //  (Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider<Lru/elementcraft/enderchest/configuration/Configuration;>;Lorg/bukkit/entity/Player;Lru/elementcraft/enderchest/configuration/Slot;ILru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V
        //    MethodParameters:
        //  Name                   Flags  
        //  ---------------------  -----
        //  configurationProvider  
        //  player                 
        //  slot                   
        //  slotIndex              
        //  chestService           
        //  slotService            
        //  location               
        //    StackMapTable: 00 04 FF 01 02 00 1B 07 00 02 07 00 52 07 00 B7 07 00 B9 01 07 00 BB 07 00 BD 07 00 BF 07 00 C1 07 00 C1 01 07 00 A4 07 00 C3 01 07 00 7A 01 07 00 C1 01 07 00 A4 07 00 B1 01 07 00 C5 00 00 00 00 07 00 02 00 00 FB 00 4D FF 00 E8 00 26 07 00 02 07 00 52 07 00 B7 07 00 B9 01 07 00 BB 07 00 BD 07 00 BF 07 00 C1 07 00 C1 01 07 00 A4 07 00 C3 01 07 00 7A 01 07 00 C1 01 07 00 A4 07 00 B1 01 07 00 C5 00 00 07 00 04 00 07 00 02 05 01 05 05 07 00 CE 05 05 07 00 D4 07 00 C3 01 07 00 7A 00 00 FB 00 4D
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
                if (PlayerPoints.getInstance().getAPI().look(this.player.getUniqueId()) >= this.slot.getElements() && PlayerPoints.getInstance().getAPI().take(this.player.getUniqueId(), this.slot.getElements())) {
                    final SlotService slotService = this.slotService;
                    final String name = this.player.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                    slotService.giveSlot(name, this.slotIndex, false);
                    final int slotIndex = this.slotIndex;
                    final boolean quest = 27 <= slotIndex && slotIndex < 36;
                    final PluginManager pluginManager = Bukkit.getPluginManager();
                    final String name2 = this.player.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
                    final UUID uniqueId = this.player.getUniqueId();
                    Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                    pluginManager.callEvent((Event)new EnderChestSlotPurchaseElementEvent(name2, uniqueId, this.slotIndex, this.slot.getLevels() != null, quest, this.slot.getElements()));
                    this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getBoughtMessage());
                }
                else {
                    this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getNotEnoughMessage());
                }
                this.chestService.load(this.player, this.location);
                break;
            }
            case 15: {
                this.chestService.load(this.player, this.location);
                break;
            }
        }
    }
    
    @NotNull
    public Inventory getInventory() {
        return this.inventory;
    }
}
