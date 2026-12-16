// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.holder;

import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.inventory.InventoryView;
import kotlin.jvm.functions.Function1;
import kotlin.Unit;
import org.bukkit.inventory.meta.ItemMeta;
import ru.elementcraft.enderchest.configuration.LockedSlot;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.Material;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import ru.cwcode.cwutils.player.PlayerUtils;
import org.black_ixx.playerpoints.PlayerPoints;
import ru.elementcraft.enderchest.configuration.Slot;
import kotlin.collections.ArraysKt;
import org.bukkit.entity.HumanEntity;
import kotlin.text.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.inventory.InventoryClickEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import ru.elementcraft.enderchest.service.SlotService;
import ru.elementcraft.enderchest.economy.EconomyManager;
import ru.elementcraft.enderchest.service.ChestService;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.inventory.InventoryHolder;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000l
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0015
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012
                                                   \b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010!\u001a\u00020 H\u0016J\u000e\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020%J!\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020 2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010)J\u0019\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010(\u001a\u00020 ¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020#2\u0006\u0010$\u001a\u00020-J\u000e\u0010.\u001a\u00020#2\u0006\u0010$\u001a\u00020/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004
                                                   \u0002\u0010\u001aR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u00060""" }, d2 = { "Lru/elementcraft/enderchest/holder/EnderChestHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "player", "Lorg/bukkit/entity/Player;", "items", "", "Lorg/bukkit/inventory/ItemStack;", "disabledSlots", "", "whoChestPlayerName", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "chestService", "Lru/elementcraft/enderchest/service/ChestService;", "economyManager", "Lru/elementcraft/enderchest/economy/EconomyManager;", "slotService", "Lru/elementcraft/enderchest/service/SlotService;", "enderChestBlock", "Lorg/bukkit/Location;", "<init>", "(Lorg/bukkit/entity/Player;[Lorg/bukkit/inventory/ItemStack;[ILjava/lang/String;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/economy/EconomyManager;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "[Lorg/bukkit/inventory/ItemStack;", "getWhoChestPlayerName", "()Ljava/lang/String;", "getEnderChestBlock", "()Lorg/bukkit/Location;", "inventory", "Lorg/bukkit/inventory/Inventory;", "getInventory", "shiftClick", "", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "click", "setItems", "inv", "(Lorg/bukkit/inventory/Inventory;[Lorg/bukkit/inventory/ItemStack;)V", "getItems", "(Lorg/bukkit/inventory/Inventory;)[Lorg/bukkit/inventory/ItemStack;", "drag", "Lorg/bukkit/event/inventory/InventoryDragEvent;", "moveItem", "Lorg/bukkit/event/inventory/InventoryMoveItemEvent;", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        EnderChestHolder.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 EnderChestHolder.kt
                        ru/elementcraft/enderchest/holder/EnderChestHolder
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        *L
                        1#1,234:1
                        13423#2:235
                        13424#2:240
                        13423#2,2:247
                        13423#2,2:249
                        1557#3:236
                        1628#3,3:237
                        1863#3,2:245
                        1557#3:251
                        1628#3,3:252
                        37#4:241
                        36#4,3:242
                        *S KotlinDebug
                        *F
                        + 1 EnderChestHolder.kt
                        ru/elementcraft/enderchest/holder/EnderChestHolder
                        *L
                        50#1:235
                        50#1:240
                        137#1:247,2
                        195#1:249,2
                        75#1:236
                        75#1:237,3
                        95#1:245,2
                        58#1:251
                        58#1:252,3
                        93#1:241
                        93#1:242,3
                        *E
                        """ })
public final class EnderChestHolder implements InventoryHolder
{
    @NotNull
    private final Player player;
    @NotNull
    private final ItemStack[] items;
    @NotNull
    private final int[] disabledSlots;
    @NotNull
    private final String whoChestPlayerName;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ChestService chestService;
    @NotNull
    private final EconomyManager economyManager;
    @NotNull
    private final SlotService slotService;
    @Nullable
    private final Location enderChestBlock;
    @NotNull
    private final Inventory inventory;
    
    public EnderChestHolder(@NotNull final Player player, @NotNull final ItemStack[] items, @NotNull final int[] disabledSlots, @NotNull final String whoChestPlayerName, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ChestService chestService, @NotNull final EconomyManager economyManager, @NotNull final SlotService slotService, @Nullable final Location enderChestBlock) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "player"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* items */
        //     7: ldc             "items"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* disabledSlots */
        //    13: ldc             "disabledSlots"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           whoChestPlayerName
        //    20: ldc             "whoChestPlayerName"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           configurationProvider
        //    27: ldc             "configurationProvider"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload           chestService
        //    34: ldc             "chestService"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: aload           economyManager
        //    41: ldc             "economyManager"
        //    43: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    46: aload           slotService
        //    48: ldc             "slotService"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: aload_0         /* this */
        //    54: invokespecial   java/lang/Object.<init>:()V
        //    57: aload_0         /* this */
        //    58: aload_1         /* player */
        //    59: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.player:Lorg/bukkit/entity/Player;
        //    62: aload_0         /* this */
        //    63: aload_2         /* items */
        //    64: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.items:[Lorg/bukkit/inventory/ItemStack;
        //    67: aload_0         /* this */
        //    68: aload_3         /* disabledSlots */
        //    69: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.disabledSlots:[I
        //    72: aload_0         /* this */
        //    73: aload           whoChestPlayerName
        //    75: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.whoChestPlayerName:Ljava/lang/String;
        //    78: aload_0         /* this */
        //    79: aload           configurationProvider
        //    81: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    84: aload_0         /* this */
        //    85: aload           chestService
        //    87: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //    90: aload_0         /* this */
        //    91: aload           economyManager
        //    93: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.economyManager:Lru/elementcraft/enderchest/economy/EconomyManager;
        //    96: aload_0         /* this */
        //    97: aload           slotService
        //    99: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.slotService:Lru/elementcraft/enderchest/service/SlotService;
        //   102: aload_0         /* this */
        //   103: aload           enderChestBlock
        //   105: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.enderChestBlock:Lorg/bukkit/Location;
        //   108: aload_0         /* this */
        //   109: aload_0         /* this */
        //   110: checkcast       Lorg/bukkit/inventory/InventoryHolder;
        //   113: bipush          54
        //   115: aload_0         /* this */
        //   116: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   119: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   124: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   127: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMessages:()Lru/elementcraft/enderchest/configuration/Messages;
        //   130: invokevirtual   ru/elementcraft/enderchest/configuration/Messages.getEnderChestTitle:()Ljava/lang/String;
        //   133: iconst_0       
        //   134: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   137: aconst_null    
        //   138: iconst_2       
        //   139: aconst_null    
        //   140: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   143: invokeinterface net/kyori/adventure/text/Component.asComponent:()Lnet/kyori/adventure/text/Component;
        //   148: invokestatic    org/bukkit/Bukkit.createInventory:(Lorg/bukkit/inventory/InventoryHolder;ILnet/kyori/adventure/text/Component;)Lorg/bukkit/inventory/Inventory;
        //   151: astore          11
        //   153: aload           11
        //   155: astore          12
        //   157: astore          43
        //   159: iconst_0       
        //   160: istore          $i$a$-apply-EnderChestHolder$inventory$1
        //   162: aload_0         /* this */
        //   163: aload           $this$inventory_u24lambda_u247
        //   165: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   168: aload           $this$inventory_u24lambda_u247
        //   170: aload_0         /* this */
        //   171: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.items:[Lorg/bukkit/inventory/ItemStack;
        //   174: invokevirtual   ru/elementcraft/enderchest/holder/EnderChestHolder.setItems:(Lorg/bukkit/inventory/Inventory;[Lorg/bukkit/inventory/ItemStack;)V
        //   177: aload_0         /* this */
        //   178: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.disabledSlots:[I
        //   181: arraylength    
        //   182: ifne            189
        //   185: iconst_1       
        //   186: goto            190
        //   189: iconst_0       
        //   190: ifeq            197
        //   193: iconst_0       
        //   194: goto            204
        //   197: aload_0         /* this */
        //   198: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.disabledSlots:[I
        //   201: invokestatic    kotlin/collections/ArraysKt.minOrThrow:([I)I
        //   204: istore          firstDisabledSlot
        //   206: aload_0         /* this */
        //   207: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.disabledSlots:[I
        //   210: astore          $this$forEach$iv
        //   212: iconst_0       
        //   213: istore          $i$f$forEach
        //   215: iconst_0       
        //   216: istore          17
        //   218: aload           $this$forEach$iv
        //   220: arraylength    
        //   221: istore          18
        //   223: iload           17
        //   225: iload           18
        //   227: if_icmpge       710
        //   230: aload           $this$forEach$iv
        //   232: iload           17
        //   234: iaload         
        //   235: istore          element$iv
        //   237: iload           element$iv
        //   239: istore          i
        //   241: iconst_0       
        //   242: istore          $i$a$-forEach-EnderChestHolder$inventory$1$1
        //   244: aload_0         /* this */
        //   245: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   248: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   253: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   256: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getLockedSlot:()Lru/elementcraft/enderchest/configuration/LockedSlot;
        //   259: astore          lockedSlot
        //   261: iload           firstDisabledSlot
        //   263: iload           i
        //   265: if_icmpeq       335
        //   268: aload           $this$inventory_u24lambda_u247
        //   270: iload           i
        //   272: new             Lorg/bukkit/inventory/ItemStack;
        //   275: dup            
        //   276: aload           lockedSlot
        //   278: invokevirtual   ru/elementcraft/enderchest/configuration/LockedSlot.getType:()Lorg/bukkit/Material;
        //   281: invokespecial   org/bukkit/inventory/ItemStack.<init>:(Lorg/bukkit/Material;)V
        //   284: astore          23
        //   286: aload           23
        //   288: astore          24
        //   290: istore          25
        //   292: astore          26
        //   294: iconst_0       
        //   295: istore          $i$a$-apply-EnderChestHolder$inventory$1$1$1
        //   297: aload           $this$inventory_u24lambda_u247_u24lambda_u246_u24lambda_u243
        //   299: aload           lockedSlot
        //   301: invokedynamic   BootstrapMethod #0, invoke:(Lru/elementcraft/enderchest/configuration/LockedSlot;)Lkotlin/jvm/functions/Function1;
        //   306: invokedynamic   BootstrapMethod #1, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   311: invokevirtual   org/bukkit/inventory/ItemStack.editMeta:(Ljava/util/function/Consumer;)Z
        //   314: pop            
        //   315: nop            
        //   316: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   319: astore          28
        //   321: aload           26
        //   323: iload           25
        //   325: aload           23
        //   327: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   332: goto            703
        //   335: aload_0         /* this */
        //   336: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   339: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   344: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //   347: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getSlots:()Ljava/util/Map;
        //   350: iload           i
        //   352: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   355: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   360: checkcast       Lru/elementcraft/enderchest/configuration/Slot;
        //   363: dup            
        //   364: ifnonnull       371
        //   367: pop            
        //   368: goto            703
        //   371: astore          slotConfiguration
        //   373: aload           $this$inventory_u24lambda_u247
        //   375: iload           i
        //   377: new             Lorg/bukkit/inventory/ItemStack;
        //   380: dup            
        //   381: aload           slotConfiguration
        //   383: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getType:()Lorg/bukkit/Material;
        //   386: iconst_1       
        //   387: invokespecial   org/bukkit/inventory/ItemStack.<init>:(Lorg/bukkit/Material;I)V
        //   390: astore          24
        //   392: aload           24
        //   394: astore          27
        //   396: istore          25
        //   398: astore          26
        //   400: iconst_0       
        //   401: istore          $i$a$-apply-EnderChestHolder$inventory$1$1$2
        //   403: aload           $this$inventory_u24lambda_u247_u24lambda_u246_u24lambda_u245
        //   405: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   408: astore          meta
        //   410: aload           meta
        //   412: aload           slotConfiguration
        //   414: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getDisplayName:()Ljava/lang/String;
        //   417: iconst_2       
        //   418: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   421: astore          31
        //   423: aload           31
        //   425: iconst_0       
        //   426: ldc_w           "levels"
        //   429: aload           slotConfiguration
        //   431: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getLevels:()Ljava/lang/Integer;
        //   434: dup            
        //   435: ifnull          444
        //   438: invokevirtual   java/lang/Integer.intValue:()I
        //   441: goto            446
        //   444: pop            
        //   445: iconst_0       
        //   446: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   449: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   452: aastore        
        //   453: aload           31
        //   455: iconst_1       
        //   456: ldc_w           "elements"
        //   459: aload           slotConfiguration
        //   461: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getElements:()I
        //   464: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   467: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   470: aastore        
        //   471: aload           31
        //   473: aconst_null    
        //   474: iconst_2       
        //   475: aconst_null    
        //   476: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   479: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   482: iconst_0       
        //   483: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   488: invokeinterface org/bukkit/inventory/meta/ItemMeta.displayName:(Lnet/kyori/adventure/text/Component;)V
        //   493: aload           meta
        //   495: aload           slotConfiguration
        //   497: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getLore:()Ljava/util/List;
        //   500: checkcast       Ljava/lang/Iterable;
        //   503: astore          31
        //   505: astore          32
        //   507: iconst_0       
        //   508: istore          $i$f$map
        //   510: aload           $this$map$iv
        //   512: astore          34
        //   514: new             Ljava/util/ArrayList;
        //   517: dup            
        //   518: aload           $this$map$iv
        //   520: bipush          10
        //   522: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   525: invokespecial   java/util/ArrayList.<init>:(I)V
        //   528: checkcast       Ljava/util/Collection;
        //   531: astore          destination$iv$iv
        //   533: iconst_0       
        //   534: istore          $i$f$mapTo
        //   536: aload           $this$mapTo$iv$iv
        //   538: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   543: astore          37
        //   545: aload           37
        //   547: invokeinterface java/util/Iterator.hasNext:()Z
        //   552: ifeq            663
        //   555: aload           37
        //   557: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   562: astore          item$iv$iv
        //   564: aload           destination$iv$iv
        //   566: aload           item$iv$iv
        //   568: checkcast       Ljava/lang/String;
        //   571: astore          39
        //   573: astore          40
        //   575: iconst_0       
        //   576: istore          $i$a$-map-EnderChestHolder$inventory$1$1$2$1
        //   578: aload           it
        //   580: iconst_2       
        //   581: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   584: astore          42
        //   586: aload           42
        //   588: iconst_0       
        //   589: ldc_w           "levels"
        //   592: aload           slotConfiguration
        //   594: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getLevels:()Ljava/lang/Integer;
        //   597: dup            
        //   598: ifnull          607
        //   601: invokevirtual   java/lang/Integer.intValue:()I
        //   604: goto            609
        //   607: pop            
        //   608: iconst_0       
        //   609: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   612: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   615: aastore        
        //   616: aload           42
        //   618: iconst_1       
        //   619: ldc_w           "elements"
        //   622: aload           slotConfiguration
        //   624: invokevirtual   ru/elementcraft/enderchest/configuration/Slot.getElements:()I
        //   627: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   630: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   633: aastore        
        //   634: aload           42
        //   636: aconst_null    
        //   637: iconst_2       
        //   638: aconst_null    
        //   639: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   642: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   645: iconst_0       
        //   646: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   651: aload           40
        //   653: swap           
        //   654: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   659: pop            
        //   660: goto            545
        //   663: aload           destination$iv$iv
        //   665: checkcast       Ljava/util/List;
        //   668: nop            
        //   669: aload           32
        //   671: swap           
        //   672: invokeinterface org/bukkit/inventory/meta/ItemMeta.lore:(Ljava/util/List;)V
        //   677: aload           $this$inventory_u24lambda_u247_u24lambda_u246_u24lambda_u245
        //   679: aload           meta
        //   681: invokevirtual   org/bukkit/inventory/ItemStack.setItemMeta:(Lorg/bukkit/inventory/meta/ItemMeta;)Z
        //   684: pop            
        //   685: nop            
        //   686: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   689: astore          28
        //   691: aload           26
        //   693: iload           25
        //   695: aload           24
        //   697: invokeinterface org/bukkit/inventory/Inventory.setItem:(ILorg/bukkit/inventory/ItemStack;)V
        //   702: nop            
        //   703: nop            
        //   704: iinc            17, 1
        //   707: goto            223
        //   710: nop            
        //   711: nop            
        //   712: aload           43
        //   714: aload           11
        //   716: dup            
        //   717: ldc_w           "apply(...)"
        //   720: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   723: putfield        ru/elementcraft/enderchest/holder/EnderChestHolder.inventory:Lorg/bukkit/inventory/Inventory;
        //   726: nop            
        //   727: aload_0         /* this */
        //   728: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.player:Lorg/bukkit/entity/Player;
        //   731: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   736: aload_0         /* this */
        //   737: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.whoChestPlayerName:Ljava/lang/String;
        //   740: iconst_1       
        //   741: invokestatic    kotlin/text/StringsKt.equals:(Ljava/lang/String;Ljava/lang/String;Z)Z
        //   744: ifeq            915
        //   747: aload_0         /* this */
        //   748: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //   751: invokevirtual   ru/elementcraft/enderchest/service/ChestService.getSavedChests:()Ljava/util/Map;
        //   754: aload_0         /* this */
        //   755: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.whoChestPlayerName:Ljava/lang/String;
        //   758: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   763: checkcast       Lorg/bukkit/inventory/Inventory;
        //   766: astore          savedInventory
        //   768: aload_0         /* this */
        //   769: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.chestService:Lru/elementcraft/enderchest/service/ChestService;
        //   772: invokevirtual   ru/elementcraft/enderchest/service/ChestService.getSavedChests:()Ljava/util/Map;
        //   775: aload_0         /* this */
        //   776: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.whoChestPlayerName:Ljava/lang/String;
        //   779: aload_0         /* this */
        //   780: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.inventory:Lorg/bukkit/inventory/Inventory;
        //   783: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   788: pop            
        //   789: aload           savedInventory
        //   791: ifnull          915
        //   794: aload           savedInventory
        //   796: invokeinterface org/bukkit/inventory/Inventory.getViewers:()Ljava/util/List;
        //   801: dup            
        //   802: ldc_w           "getViewers(...)"
        //   805: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   808: checkcast       Ljava/util/Collection;
        //   811: astore          $this$toTypedArray$iv
        //   813: iconst_0       
        //   814: istore          $i$f$toTypedArray
        //   816: aload           $this$toTypedArray$iv
        //   818: astore          thisCollection$iv
        //   820: aload           thisCollection$iv
        //   822: iconst_0       
        //   823: anewarray       Lorg/bukkit/entity/HumanEntity;
        //   826: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   831: checkcast       [Lorg/bukkit/entity/HumanEntity;
        //   834: astore          12
        //   836: aload           12
        //   838: aload           12
        //   840: arraylength    
        //   841: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   844: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   847: astore          viewers
        //   849: aload           viewers
        //   851: checkcast       Ljava/lang/Iterable;
        //   854: astore          $this$forEach$iv
        //   856: iconst_0       
        //   857: istore          $i$f$forEach
        //   859: aload           $this$forEach$iv
        //   861: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   866: astore          14
        //   868: aload           14
        //   870: invokeinterface java/util/Iterator.hasNext:()Z
        //   875: ifeq            914
        //   878: aload           14
        //   880: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   885: astore          element$iv
        //   887: aload           element$iv
        //   889: checkcast       Lorg/bukkit/entity/HumanEntity;
        //   892: astore          viewer
        //   894: iconst_0       
        //   895: istore          $i$a$-forEach-EnderChestHolder$1
        //   897: aload           viewer
        //   899: aload_0         /* this */
        //   900: invokedynamic   BootstrapMethod #2, invoke:(Lorg/bukkit/entity/HumanEntity;Lru/elementcraft/enderchest/holder/EnderChestHolder;)Lkotlin/jvm/functions/Function0;
        //   905: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   908: pop            
        //   909: nop            
        //   910: nop            
        //   911: goto            868
        //   914: nop            
        //   915: aload_0         /* this */
        //   916: getfield        ru/elementcraft/enderchest/holder/EnderChestHolder.enderChestBlock:Lorg/bukkit/Location;
        //   919: ifnull          932
        //   922: aload_0         /* this */
        //   923: invokedynamic   BootstrapMethod #3, invoke:(Lru/elementcraft/enderchest/holder/EnderChestHolder;)Lkotlin/jvm/functions/Function0;
        //   928: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   931: pop            
        //   932: nop            
        //   933: return         
        //    Signature:
        //  (Lorg/bukkit/entity/Player;[Lorg/bukkit/inventory/ItemStack;[ILjava/lang/String;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider<Lru/elementcraft/enderchest/configuration/Configuration;>;Lru/elementcraft/enderchest/service/ChestService;Lru/elementcraft/enderchest/economy/EconomyManager;Lru/elementcraft/enderchest/service/SlotService;Lorg/bukkit/Location;)V
        //    MethodParameters:
        //  Name                   Flags  
        //  ---------------------  -----
        //  player                 
        //  items                  
        //  disabledSlots          
        //  whoChestPlayerName     
        //  configurationProvider  
        //  chestService           
        //  economyManager         
        //  slotService            
        //  enderChestBlock        
        //    StackMapTable: 00 13 FF 00 BD 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 40 01 06 46 01 FF 00 12 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 6F 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 63 07 00 FB FF 00 48 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 14 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 06 07 01 12 07 00 A0 07 01 14 01 07 00 A0 07 00 F1 FF 00 01 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 14 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 06 07 01 12 07 00 A0 07 01 14 01 07 00 A0 01 FF 00 62 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 36 07 01 12 01 07 01 36 07 01 43 01 07 01 49 00 00 00 00 00 07 00 02 00 00 FF 00 3D 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 36 07 01 12 01 07 01 36 07 01 43 01 07 01 49 07 00 04 07 00 A0 07 01 43 01 07 01 14 07 00 02 00 05 07 00 A0 07 01 14 01 07 00 A0 07 00 F1 FF 00 01 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 36 07 01 12 01 07 01 36 07 01 43 01 07 01 49 07 00 04 07 00 A0 07 01 43 01 07 01 14 07 00 02 00 05 07 00 A0 07 01 14 01 07 00 A0 01 FF 00 35 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 07 00 FB 07 00 B6 01 07 00 AA 07 00 B6 00 01 07 01 12 07 01 36 07 01 12 01 07 01 36 07 01 43 01 07 01 49 00 00 00 00 00 07 00 02 00 00 FF 00 27 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 01 01 01 07 00 B8 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 06 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 AA 07 00 AA 01 01 07 00 9E 01 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 9D 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 07 00 AA 07 01 56 07 01 36 01 07 01 49 07 00 04 00 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 2D FF 00 00 00 2C 07 00 02 07 00 9C 07 00 9D 07 00 9E 07 00 A0 07 00 73 07 00 A2 07 00 A4 07 00 A6 07 00 A8 00 07 00 04 07 00 04 01 00 07 00 04 00 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 10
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
    
    @NotNull
    public final Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    public final String getWhoChestPlayerName() {
        return this.whoChestPlayerName;
    }
    
    @Nullable
    public final Location getEnderChestBlock() {
        return this.enderChestBlock;
    }
    
    @NotNull
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public final void shiftClick(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final HumanEntity whoClicked = event.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        if (!Intrinsics.areEqual((Object)whoClicked, (Object)this.player)) {
            event.setCancelled(true);
            return;
        }
        if (!StringsKt.equals(this.player.getName(), this.whoChestPlayerName, true)) {
            event.setCancelled(true);
        }
    }
    
    public final void click(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final HumanEntity whoClicked = event.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        if (!Intrinsics.areEqual((Object)whoClicked, (Object)this.player)) {
            event.setCancelled(true);
            return;
        }
        if (!StringsKt.equals(this.player.getName(), this.whoChestPlayerName, true)) {
            event.setCancelled(true);
            return;
        }
        final int firstDisabledSlot = (this.disabledSlots.length == 0) ? 0 : ArraysKt.minOrThrow(this.disabledSlots);
        final int[] $this$forEach$iv = this.disabledSlots;
        final int $i$f$forEach = 0;
        for (int j = 0; j < $this$forEach$iv.length; ++j) {
            final int i;
            final int element$iv = i = $this$forEach$iv[j];
            final int n = 0;
            if (event.getSlot() == i) {
                event.setCancelled(true);
                final Slot slot = ((Configuration)this.configurationProvider.get()).getSlots().get(i);
                if (slot != null) {
                    final Slot slotConfiguration = slot;
                    if (firstDisabledSlot != event.getSlot()) {
                        this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getYouCanOpenOnlyOrdered());
                    }
                    else if (event.isRightClick()) {
                        final PlayerPointsAPI api = PlayerPoints.getInstance().getAPI();
                        if (api.look(this.player.getUniqueId()) >= slotConfiguration.getElements()) {
                            this.player.openInventory(new ConfirmationElementHolder(this.configurationProvider, this.player, slotConfiguration, i, this.chestService, this.slotService, this.enderChestBlock).getInventory());
                        }
                        else {
                            this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getNotEnoughMessage());
                        }
                    }
                    else if (event.isLeftClick()) {
                        if (slotConfiguration.getLevels() != null) {
                            if (PlayerUtils.getPlayerExp(this.player) >= PlayerUtils.getExpAtLevel((int)slotConfiguration.getLevels())) {
                                this.player.openInventory(new ConfirmationLevelsHolder(this.configurationProvider, this.player, slotConfiguration, i, this.chestService, this.economyManager, this.slotService, this.enderChestBlock).getInventory());
                            }
                            else {
                                this.player.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getNotEnoughMessage());
                            }
                        }
                    }
                }
            }
        }
    }
    
    public final void setItems(@NotNull final Inventory inv, @NotNull final ItemStack[] items) {
        Intrinsics.checkNotNullParameter((Object)inv, "inv");
        Intrinsics.checkNotNullParameter((Object)items, "items");
        for (int size = inv.getSize(), i = 0; i < size; ++i) {
            final int slot = i;
            final int n = 0;
            ItemStack itemStack;
            if ((itemStack = (ItemStack)ArraysKt.getOrNull((Object[])items, slot)) == null) {
                itemStack = new ItemStack(Material.AIR);
            }
            final ItemStack item = itemStack;
            inv.setItem(slot, (item.getType() == Material.AIR) ? null : item.clone());
        }
    }
    
    @NotNull
    public final ItemStack[] getItems(@NotNull final Inventory inv) {
        Intrinsics.checkNotNullParameter((Object)inv, "inv");
        int i = 0;
        final int size = inv.getSize();
        final ItemStack[] array = new ItemStack[size];
        while (i < size) {
            array[i] = new ItemStack(Material.AIR);
            ++i;
        }
        final ItemStack[] content = array;
        for (int slot = 0; slot < inv.getSize(); ++slot) {
            final ItemStack item = inv.getItem(slot);
            if (item != null && item.getType() != Material.AIR) {
                final ItemStack[] array2 = content;
                final int n = slot;
                final ItemStack clone = item.clone();
                Intrinsics.checkNotNullExpressionValue((Object)clone, "clone(...)");
                array2[n] = clone;
            }
        }
        final int[] $this$forEach$iv = this.disabledSlots;
        final int $i$f$forEach = 0;
        for (int j = 0; j < $this$forEach$iv.length; ++j) {
            final int it;
            final int element$iv = it = $this$forEach$iv[j];
            final int n2 = 0;
            if (0 <= it && it < content.length) {
                content[it] = new ItemStack(Material.AIR);
            }
        }
        return content;
    }
    
    public final void drag(@NotNull final InventoryDragEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final HumanEntity whoClicked = event.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        if (!Intrinsics.areEqual((Object)whoClicked, (Object)this.player)) {
            event.setCancelled(true);
            return;
        }
        if (!StringsKt.equals(this.player.getName(), this.whoChestPlayerName, true)) {
            event.setCancelled(true);
        }
    }
    
    public final void moveItem(@NotNull final InventoryMoveItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (event.getInitiator().getHolder() instanceof Player && !Intrinsics.areEqual((Object)event.getInitiator().getHolder(), (Object)this.player)) {
            event.setCancelled(true);
            return;
        }
        if (event.getDestination().getHolder() instanceof Player && !Intrinsics.areEqual((Object)event.getDestination().getHolder(), (Object)this.player)) {
            event.setCancelled(true);
            return;
        }
        if (!StringsKt.equals(this.player.getName(), this.whoChestPlayerName, true)) {
            event.setCancelled(true);
        }
    }
    
    private static final Unit inventory$lambda$7$lambda$6$lambda$3$lambda$1(final LockedSlot $lockedSlot, final ItemMeta meta) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* $lockedSlot */
        //     2: invokevirtual   ru/elementcraft/enderchest/configuration/LockedSlot.getDisplayName:()Ljava/lang/String;
        //     5: iconst_0       
        //     6: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //     9: aconst_null    
        //    10: iconst_2       
        //    11: aconst_null    
        //    12: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //    15: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //    18: iconst_0       
        //    19: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //    24: invokeinterface org/bukkit/inventory/meta/ItemMeta.displayName:(Lnet/kyori/adventure/text/Component;)V
        //    29: aload_1         /* meta */
        //    30: aload_0         /* $lockedSlot */
        //    31: invokevirtual   ru/elementcraft/enderchest/configuration/LockedSlot.getLore:()Ljava/util/List;
        //    34: checkcast       Ljava/lang/Iterable;
        //    37: astore_2       
        //    38: astore          11
        //    40: iconst_0       
        //    41: istore_3        /* $i$f$map */
        //    42: aload_2         /* $this$map$iv */
        //    43: astore          4
        //    45: new             Ljava/util/ArrayList;
        //    48: dup            
        //    49: aload_2         /* $this$map$iv */
        //    50: bipush          10
        //    52: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    55: invokespecial   java/util/ArrayList.<init>:(I)V
        //    58: checkcast       Ljava/util/Collection;
        //    61: astore          destination$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$mapTo
        //    66: aload           $this$mapTo$iv$iv
        //    68: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    73: astore          7
        //    75: aload           7
        //    77: invokeinterface java/util/Iterator.hasNext:()Z
        //    82: ifeq            141
        //    85: aload           7
        //    87: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    92: astore          item$iv$iv
        //    94: aload           destination$iv$iv
        //    96: aload           item$iv$iv
        //    98: checkcast       Ljava/lang/String;
        //   101: astore          9
        //   103: astore          12
        //   105: iconst_0       
        //   106: istore          $i$a$-map-EnderChestHolder$inventory$1$1$1$1$1
        //   108: aload           it
        //   110: iconst_0       
        //   111: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   114: aconst_null    
        //   115: iconst_2       
        //   116: aconst_null    
        //   117: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   120: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //   123: iconst_0       
        //   124: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //   129: aload           12
        //   131: swap           
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: goto            75
        //   141: aload           destination$iv$iv
        //   143: checkcast       Ljava/util/List;
        //   146: nop            
        //   147: aload           11
        //   149: swap           
        //   150: invokeinterface org/bukkit/inventory/meta/ItemMeta.lore:(Ljava/util/List;)V
        //   155: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   158: areturn        
        //    MethodParameters:
        //  Name         Flags      
        //  -----------  ---------
        //  $lockedSlot  SYNTHETIC
        //  meta         
        //    StackMapTable: 00 02 FF 00 4B 00 0C 07 00 B8 07 01 12 07 01 36 01 07 01 36 07 01 43 01 07 01 49 00 00 00 07 01 12 00 00 FB 00 41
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    
    private static final void inventory$lambda$7$lambda$6$lambda$3$lambda$2(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final InventoryView lambda$9$lambda$8(final HumanEntity $viewer, final EnderChestHolder this$0) {
        return $viewer.openInventory(this$0.inventory);
    }
    
    private static final Unit _init_$lambda$10(final EnderChestHolder this$0) {
        ExtensionsKt.changeChestState(this$0.enderChestBlock, true);
        return Unit.INSTANCE;
    }
}
