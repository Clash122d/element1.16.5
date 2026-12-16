// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.listeners;

import java.util.UUID;
import org.bukkit.entity.HumanEntity;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import ru.elementcraft.shopgiver.configuration.PotionStackerConfiguration;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.CreatureSpawner;
import net.kyori.adventure.text.ComponentLike;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import org.bukkit.event.block.BlockBreakEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.inventory.Inventory;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntMap;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000x
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0019H\u0007J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001eH\u0007J\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0006\u001a\u00020"H\u0002J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010$\u001a\u00020"H\u0002J \u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010\r\u001a\u0015\u0012\f\u0012
                                                    \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006)""" }, d2 = { "Lru/elementcraft/shopgiver/listeners/PlayerListener;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "config", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "spiGUI", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lcom/samjakob/spigui/SpiGUI;)V", "potionStackerGuis2InteractableSlot", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2IntMap;", "Lorg/bukkit/inventory/Inventory;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "onBlockBreak", "", "event", "Lorg/bukkit/event/block/BlockBreakEvent;", "onBlockPlace", "Lorg/bukkit/event/block/BlockPlaceEvent;", "onPlayerInteractHighest", "Lorg/bukkit/event/player/PlayerInteractEvent;", "onPlayerInteractLowest", "onPlayerCloseInventoryMonitor", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "onPlayerClickInventoryLow", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "openPotionStackerGui", "player", "Lorg/bukkit/entity/Player;", "Lru/elementcraft/shopgiver/configuration/PotionStackerConfiguration;", "stackPotions", "stackerConfig", "maxStackSize", "", "potionType", "Lorg/bukkit/Material;", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        PlayerListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 PlayerListener.kt
                        ru/elementcraft/shopgiver/listeners/PlayerListener
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder$Companion
                        + 4 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 5 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 6 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        *L
                        1#1,206:1
                        1#2:207
                        38#3:208
                        38#3:210
                        216#4:209
                        217#4:211
                        774#5:212
                        865#5,2:213
                        1557#5:215
                        1628#5,3:216
                        1485#5:219
                        1510#5,3:220
                        1513#5,3:230
                        1863#5:233
                        1863#5,2:234
                        1864#5:236
                        381#6,7:223
                        *S KotlinDebug
                        *F
                        + 1 PlayerListener.kt
                        ru/elementcraft/shopgiver/listeners/PlayerListener
                        *L
                        158#1:208
                        165#1:210
                        164#1:209
                        164#1:211
                        182#1:212
                        182#1:213,2
                        183#1:215
                        183#1:216,3
                        184#1:219
                        184#1:220,3
                        184#1:230,3
                        186#1:233
                        188#1:234,2
                        186#1:236
                        184#1:223,7
                        *E
                        """ })
public final class PlayerListener implements Listener
{
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    @NotNull
    private final SpiGUI spiGUI;
    @NotNull
    private final Object2IntMap<Inventory> potionStackerGuis2InteractableSlot;
    
    @Inject
    public PlayerListener(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> config, @NotNull final SpiGUI spiGUI) {
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)spiGUI, "spiGUI");
        this.server = server;
        this.plugin = plugin;
        this.config = config;
        this.spiGUI = spiGUI;
        final Object2IntMap object2IntMap = FastMap.newObject2IntMap();
        Intrinsics.checkNotNullExpressionValue((Object)object2IntMap, "newObject2IntMap(...)");
        this.potionStackerGuis2InteractableSlot = (Object2IntMap<Inventory>)object2IntMap;
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public final void onBlockBreak(@NotNull final BlockBreakEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final Block block2 = event.getBlock();
        Intrinsics.checkNotNullExpressionValue((Object)block2, "getBlock(...)");
        final Block block = block2;
        final ItemStack itemInMainHand = event.getPlayer().getInventory().getItemInMainHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInMainHand, "getItemInMainHand(...)");
        final ItemStack item = itemInMainHand;
        if (item.getType() == Material.AIR) {
            return;
        }
        if (NBT.get(item, (Function)PlayerListener::onBlockBreak$lambda$0)) {
            if (block.getType() != Material.SPAWNER) {
                player.sendMessage((ComponentLike)((Configuration)this.config.get()).getMessageThisPickaxeForSpawnerOnly());
                event.setCancelled(true);
                return;
            }
            final BlockState state = block.getState();
            Intrinsics.checkNotNull((Object)state, "null cannot be cast to non-null type org.bukkit.block.CreatureSpawner");
            final EntityType spawnedType2 = ((CreatureSpawner)state).getSpawnedType();
            Intrinsics.checkNotNullExpressionValue((Object)spawnedType2, "getSpawnedType(...)");
            final EntityType spawnedType = spawnedType2;
            final ItemStack droppedItem = new ItemStack(Material.SPAWNER, 1);
            final ItemMeta itemMeta = droppedItem.getItemMeta();
            Intrinsics.checkNotNull((Object)itemMeta, "null cannot be cast to non-null type org.bukkit.inventory.meta.BlockStateMeta");
            final BlockStateMeta bsm = (BlockStateMeta)itemMeta;
            final BlockState blockState = bsm.getBlockState();
            Intrinsics.checkNotNull((Object)blockState, "null cannot be cast to non-null type org.bukkit.block.CreatureSpawner");
            final CreatureSpawner cs = (CreatureSpawner)blockState;
            cs.setSpawnedType(spawnedType);
            bsm.setBlockState((BlockState)cs);
            droppedItem.setItemMeta((ItemMeta)bsm);
            NBT.modify(droppedItem, PlayerListener::onBlockBreak$lambda$1);
            final Location location = block.getLocation();
            Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
            final Location blockLocation = location;
            block.breakNaturally();
            blockLocation.getWorld().dropItemNaturally(blockLocation, droppedItem);
            item.setAmount(0);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onBlockPlace(@NotNull final BlockPlaceEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Block block2 = event.getBlock();
        Intrinsics.checkNotNullExpressionValue((Object)block2, "getBlock(...)");
        final Block block = block2;
        final ItemStack itemInHand = event.getItemInHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInHand, "getItemInHand(...)");
        final ItemStack item = itemInHand;
        final Boolean uniqueItem = (Boolean)NBT.get(item, (Function)PlayerListener::onBlockPlace$lambda$2);
        if (uniqueItem) {
            event.setCancelled(true);
            return;
        }
        if (item.getType() != Material.SPAWNER) {
            return;
        }
        NBT.get(item, PlayerListener::onBlockPlace$lambda$3);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onPlayerInteractHighest(@NotNull final PlayerInteractEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final ItemStack item = event.getItem();
        if (item == null || item.getType() == Material.AIR) {
            return;
        }
        if (item.getType() == Material.EXPERIENCE_BOTTLE) {
            final Object value = NBT.get(item, (Function)PlayerListener::onPlayerInteractHighest$lambda$4);
            final Integer it = (Integer)value;
            final int n = 0;
            final Integer n2 = (Integer)((it > 0) ? value : null);
            if (n2 != null) {
                final int it2 = n2.intValue();
                final int n3 = 0;
                item.setAmount(item.getAmount() - 1);
                player.giveExpLevels(it2);
                event.setCancelled(true);
                event.setUseInteractedBlock(Event.Result.DENY);
                event.setUseItemInHand(Event.Result.DENY);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public final void onPlayerInteractLowest(@NotNull final PlayerInteractEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final ItemStack it = event.getItem();
        final int n = 0;
        final ItemStack itemStack = ExtensionsKt.isValid(it) ? it : null;
        if (itemStack == null) {
            return;
        }
        final ItemStack item = itemStack;
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final PotionStackerConfiguration potionStackerConfiguration = ((Configuration)this.config.get()).getPotionStackers().get(NBT.get(item, (Function)PlayerListener::onPlayerInteractLowest$lambda$8));
        if (potionStackerConfiguration != null) {
            final PotionStackerConfiguration it2 = potionStackerConfiguration;
            final int n2 = 0;
            event.setCancelled(true);
            this.openPotionStackerGui(player, it2);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onPlayerCloseInventoryMonitor(@NotNull final InventoryCloseEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        this.potionStackerGuis2InteractableSlot.removeInt((Object)event.getInventory());
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public final void onPlayerClickInventoryLow(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Inventory topInventory2 = event.getWhoClicked().getOpenInventory().getTopInventory();
        Intrinsics.checkNotNullExpressionValue((Object)topInventory2, "getTopInventory(...)");
        final Inventory topInventory = topInventory2;
        final Integer value = this.potionStackerGuis2InteractableSlot.getInt((Object)topInventory);
        int it = value.intValue();
        final int n = 0;
        final Integer n2 = (it > 0) ? value : null;
        if (n2 != null) {
            it = n2.intValue();
            final int n3 = 0;
            if (event.getSlot() != it) {
                event.setCancelled(true);
            }
        }
    }
    
    private final void openPotionStackerGui(final Player player, final PotionStackerConfiguration config) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/shopgiver/listeners/PlayerListener.spiGUI:Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI;
        //     4: aload_2         /* config */
        //     5: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //     8: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getTitle:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    11: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    14: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.legacy:(Lnet/kyori/adventure/text/ComponentLike;)Ljava/lang/String;
        //    17: aload_2         /* config */
        //    18: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //    21: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getRows:()I
        //    24: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI.create:(Ljava/lang/String;I)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu;
        //    27: astore_3        /* gui */
        //    28: aload_3         /* gui */
        //    29: iconst_1       
        //    30: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu.setBlockDefaultInteractions:(Z)V
        //    33: aload_3         /* gui */
        //    34: iconst_0       
        //    35: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu.setAutomaticPaginationEnabled:(Z)V
        //    38: aload_3         /* gui */
        //    39: aload_2         /* config */
        //    40: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //    43: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getStackButtonPosition:()I
        //    46: getstatic       ru/elementcraft/commons/paper/ItemBuilder.Companion:Lru/elementcraft/commons/paper/ItemBuilder$Companion;
        //    49: astore          4
        //    51: aload_0         /* this */
        //    52: getfield        ru/elementcraft/shopgiver/listeners/PlayerListener.server:Lorg/bukkit/Server;
        //    55: astore          server$iv
        //    57: iconst_0       
        //    58: istore          $i$f$build
        //    60: new             Lru/elementcraft/commons/paper/ItemBuilder;
        //    63: dup            
        //    64: aconst_null    
        //    65: iconst_0       
        //    66: aconst_null    
        //    67: aconst_null    
        //    68: aconst_null    
        //    69: aconst_null    
        //    70: aconst_null    
        //    71: aconst_null    
        //    72: aconst_null    
        //    73: aconst_null    
        //    74: sipush          1023
        //    77: aconst_null    
        //    78: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.<init>:(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    81: astore          7
        //    83: aload           7
        //    85: astore          8
        //    87: istore          22
        //    89: astore          21
        //    91: iconst_0       
        //    92: istore          $i$a$-build-PlayerListener$openPotionStackerGui$1
        //    94: aload           $this$openPotionStackerGui_u24lambda_u2412
        //    96: aload_2         /* config */
        //    97: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //   100: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getStackButton:()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   103: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.import:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V
        //   106: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   109: astore          23
        //   111: aload           21
        //   113: iload           22
        //   115: aload           7
        //   117: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.build:()Lorg/bukkit/inventory/ItemStack;
        //   120: astore          24
        //   122: new             Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   125: dup            
        //   126: aload           24
        //   128: invokespecial   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.<init>:(Lorg/bukkit/inventory/ItemStack;)V
        //   131: aload_0         /* this */
        //   132: aload_2         /* config */
        //   133: invokedynamic   BootstrapMethod #6, onClick:(Lru/elementcraft/shopgiver/listeners/PlayerListener;Lru/elementcraft/shopgiver/configuration/PotionStackerConfiguration;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButtonListener;
        //   138: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.withListener:(Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButtonListener;)Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   141: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu.setButton:(ILru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;)V
        //   144: aload_2         /* config */
        //   145: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //   148: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getStaticItems:()Ljava/util/Map;
        //   151: astore          $this$forEach$iv
        //   153: iconst_0       
        //   154: istore          $i$f$forEach
        //   156: aload           $this$forEach$iv
        //   158: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   163: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   168: astore          6
        //   170: aload           6
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            317
        //   180: aload           6
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: checkcast       Ljava/util/Map$Entry;
        //   190: astore          element$iv
        //   192: aload           element$iv
        //   194: astore          8
        //   196: iconst_0       
        //   197: istore          $i$a$-forEach-PlayerListener$openPotionStackerGui$3
        //   199: aload           8
        //   201: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   206: checkcast       Ljava/lang/Number;
        //   209: invokevirtual   java/lang/Number.intValue:()I
        //   212: istore          slot
        //   214: aload           8
        //   216: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   221: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   224: astore          item
        //   226: aload_3         /* gui */
        //   227: iload           slot
        //   229: getstatic       ru/elementcraft/commons/paper/ItemBuilder.Companion:Lru/elementcraft/commons/paper/ItemBuilder$Companion;
        //   232: astore          12
        //   234: aload_0         /* this */
        //   235: getfield        ru/elementcraft/shopgiver/listeners/PlayerListener.server:Lorg/bukkit/Server;
        //   238: astore          server$iv
        //   240: iconst_0       
        //   241: istore          $i$f$build
        //   243: new             Lru/elementcraft/commons/paper/ItemBuilder;
        //   246: dup            
        //   247: aconst_null    
        //   248: iconst_0       
        //   249: aconst_null    
        //   250: aconst_null    
        //   251: aconst_null    
        //   252: aconst_null    
        //   253: aconst_null    
        //   254: aconst_null    
        //   255: aconst_null    
        //   256: aconst_null    
        //   257: sipush          1023
        //   260: aconst_null    
        //   261: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.<init>:(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   264: astore          15
        //   266: aload           15
        //   268: astore          16
        //   270: istore          17
        //   272: astore          18
        //   274: iconst_0       
        //   275: istore          $i$a$-build-PlayerListener$openPotionStackerGui$3$1
        //   277: aload           $this$openPotionStackerGui_u24lambda_u2416_u24lambda_u2415
        //   279: aload           item
        //   281: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.import:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V
        //   284: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   287: astore          20
        //   289: aload           18
        //   291: iload           17
        //   293: aload           15
        //   295: invokevirtual   ru/elementcraft/commons/paper/ItemBuilder.build:()Lorg/bukkit/inventory/ItemStack;
        //   298: astore          25
        //   300: new             Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;
        //   303: dup            
        //   304: aload           25
        //   306: invokespecial   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton.<init>:(Lorg/bukkit/inventory/ItemStack;)V
        //   309: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu.setButton:(ILru/elementcraft/commons/__libraries__/com/samjakob/spigui/buttons/SGButton;)V
        //   312: nop            
        //   313: nop            
        //   314: goto            170
        //   317: nop            
        //   318: aload_3         /* gui */
        //   319: invokevirtual   ru/elementcraft/commons/__libraries__/com/samjakob/spigui/menu/SGMenu.getInventory:()Lorg/bukkit/inventory/Inventory;
        //   322: dup            
        //   323: ldc_w           "getInventory(...)"
        //   326: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   329: astore          inventory
        //   331: aload_0         /* this */
        //   332: getfield        ru/elementcraft/shopgiver/listeners/PlayerListener.potionStackerGuis2InteractableSlot:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2IntMap;
        //   335: aload           inventory
        //   337: aload_2         /* config */
        //   338: invokevirtual   ru/elementcraft/shopgiver/configuration/PotionStackerConfiguration.getGui:()Lru/elementcraft/shopgiver/configuration/StackerGuiConfiguration;
        //   341: invokevirtual   ru/elementcraft/shopgiver/configuration/StackerGuiConfiguration.getStackButtonPosition:()I
        //   344: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2IntMap.put:(Ljava/lang/Object;I)I
        //   349: pop            
        //   350: aload_1         /* player */
        //   351: aload           inventory
        //   353: invokeinterface org/bukkit/entity/Player.openInventory:(Lorg/bukkit/inventory/Inventory;)Lorg/bukkit/inventory/InventoryView;
        //   358: pop            
        //   359: return         
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  player  
        //  config  
        //    StackMapTable: 00 02 FF 00 AA 00 19 07 00 02 07 00 8C 07 01 A6 07 01 F7 07 00 42 01 07 02 3D 07 00 04 07 00 04 01 00 00 00 00 00 00 00 00 00 00 00 07 01 F7 01 07 02 10 07 00 9A 00 00 FB 00 92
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
    
    private final void stackPotions(final Player player, final PotionStackerConfiguration stackerConfig) {
        final int maxStackSize = stackerConfig.getMaxStackSize();
        this.stackPotions(player, maxStackSize, Material.POTION);
        this.stackPotions(player, maxStackSize, Material.SPLASH_POTION);
    }
    
    private final void stackPotions(final Player player, final int maxStackSize, final Material potionType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //     6: invokeinterface org/bukkit/inventory/PlayerInventory.getStorageContents:()[Lorg/bukkit/inventory/ItemStack;
        //    11: dup            
        //    12: ldc_w           "getStorageContents(...)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: checkcast       [Ljava/lang/Object;
        //    21: invokestatic    kotlin/collections/ArraysKt.filterNotNull:([Ljava/lang/Object;)Ljava/util/List;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore          4
        //    29: nop            
        //    30: iconst_0       
        //    31: istore          $i$f$filter
        //    33: aload           $this$filter$iv
        //    35: astore          6
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: invokespecial   java/util/ArrayList.<init>:()V
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          destination$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$filterTo
        //    52: aload           $this$filterTo$iv$iv
        //    54: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    59: astore          9
        //    61: aload           9
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            128
        //    71: aload           9
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          element$iv$iv
        //    80: aload           element$iv$iv
        //    82: checkcast       Lorg/bukkit/inventory/ItemStack;
        //    85: astore          it
        //    87: iconst_0       
        //    88: istore          $i$a$-filter-PlayerListener$stackPotions$1
        //    90: aload           it
        //    92: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.isValid:(Lorg/bukkit/inventory/ItemStack;)Z
        //    95: ifeq            111
        //    98: aload           it
        //   100: invokevirtual   org/bukkit/inventory/ItemStack.getType:()Lorg/bukkit/Material;
        //   103: aload_3         /* potionType */
        //   104: if_acmpne       111
        //   107: iconst_1       
        //   108: goto            112
        //   111: iconst_0       
        //   112: ifeq            61
        //   115: aload           destination$iv$iv
        //   117: aload           element$iv$iv
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            61
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: astore          4
        //   139: nop            
        //   140: iconst_0       
        //   141: istore          $i$f$map
        //   143: aload           $this$map$iv
        //   145: astore          6
        //   147: new             Ljava/util/ArrayList;
        //   150: dup            
        //   151: aload           $this$map$iv
        //   153: bipush          10
        //   155: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   158: invokespecial   java/util/ArrayList.<init>:(I)V
        //   161: checkcast       Ljava/util/Collection;
        //   164: astore          destination$iv$iv
        //   166: iconst_0       
        //   167: istore          $i$f$mapTo
        //   169: aload           $this$mapTo$iv$iv
        //   171: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   176: astore          9
        //   178: aload           9
        //   180: invokeinterface java/util/Iterator.hasNext:()Z
        //   185: ifeq            235
        //   188: aload           9
        //   190: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   195: astore          item$iv$iv
        //   197: aload           destination$iv$iv
        //   199: aload           item$iv$iv
        //   201: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   204: astore          11
        //   206: astore          23
        //   208: iconst_0       
        //   209: istore          $i$a$-map-PlayerListener$stackPotions$2
        //   211: aload           it
        //   213: invokedynamic   BootstrapMethod #7, accept:()Ljava/util/function/Consumer;
        //   218: invokestatic    ru/elementcraft/commons/__libraries__/nbtapi/NBT.modify:(Lorg/bukkit/inventory/ItemStack;Ljava/util/function/Consumer;)V
        //   221: aload           it
        //   223: aload           23
        //   225: swap           
        //   226: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   231: pop            
        //   232: goto            178
        //   235: aload           destination$iv$iv
        //   237: checkcast       Ljava/util/List;
        //   240: nop            
        //   241: checkcast       Ljava/lang/Iterable;
        //   244: astore          4
        //   246: nop            
        //   247: iconst_0       
        //   248: istore          $i$f$groupBy
        //   250: aload           $this$groupBy$iv
        //   252: astore          6
        //   254: new             Ljava/util/LinkedHashMap;
        //   257: dup            
        //   258: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   261: checkcast       Ljava/util/Map;
        //   264: astore          destination$iv$iv
        //   266: iconst_0       
        //   267: istore          $i$f$groupByTo
        //   269: aload           $this$groupByTo$iv$iv
        //   271: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   276: astore          9
        //   278: aload           9
        //   280: invokeinterface java/util/Iterator.hasNext:()Z
        //   285: ifeq            390
        //   288: aload           9
        //   290: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   295: astore          element$iv$iv
        //   297: aload           element$iv$iv
        //   299: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   302: astore          it
        //   304: iconst_0       
        //   305: istore          $i$a$-groupBy-PlayerListener$stackPotions$3
        //   307: aload           it
        //   309: invokevirtual   org/bukkit/inventory/ItemStack.getItemMeta:()Lorg/bukkit/inventory/meta/ItemMeta;
        //   312: astore          key$iv$iv
        //   314: aload           destination$iv$iv
        //   316: astore          $this$getOrPut$iv$iv$iv
        //   318: iconst_0       
        //   319: istore          $i$f$getOrPut
        //   321: aload           $this$getOrPut$iv$iv$iv
        //   323: aload           key$iv$iv
        //   325: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   330: astore          value$iv$iv$iv
        //   332: aload           value$iv$iv$iv
        //   334: ifnonnull       369
        //   337: iconst_0       
        //   338: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   340: new             Ljava/util/ArrayList;
        //   343: dup            
        //   344: invokespecial   java/util/ArrayList.<init>:()V
        //   347: checkcast       Ljava/util/List;
        //   350: astore          answer$iv$iv$iv
        //   352: aload           $this$getOrPut$iv$iv$iv
        //   354: aload           key$iv$iv
        //   356: aload           answer$iv$iv$iv
        //   358: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   363: pop            
        //   364: aload           answer$iv$iv$iv
        //   366: goto            371
        //   369: aload           value$iv$iv$iv
        //   371: nop            
        //   372: checkcast       Ljava/util/List;
        //   375: astore          list$iv$iv
        //   377: aload           list$iv$iv
        //   379: aload           element$iv$iv
        //   381: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   386: pop            
        //   387: goto            278
        //   390: aload           destination$iv$iv
        //   392: nop            
        //   393: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //   398: checkcast       Ljava/lang/Iterable;
        //   401: astore          4
        //   403: nop            
        //   404: iconst_0       
        //   405: istore          $i$f$forEach
        //   407: aload           $this$forEach$iv
        //   409: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   414: astore          6
        //   416: aload           6
        //   418: invokeinterface java/util/Iterator.hasNext:()Z
        //   423: ifeq            709
        //   426: aload           6
        //   428: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   433: astore          element$iv
        //   435: aload           element$iv
        //   437: checkcast       Ljava/util/List;
        //   440: astore          potions
        //   442: iconst_0       
        //   443: istore          $i$a$-forEach-PlayerListener$stackPotions$4
        //   445: aload           potions
        //   447: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   450: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   453: astore          baseItem
        //   455: aload           potions
        //   457: checkcast       Ljava/lang/Iterable;
        //   460: astore          $this$forEach$iv
        //   462: iconst_0       
        //   463: istore          $i$f$forEach
        //   465: aload           $this$forEach$iv
        //   467: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   472: astore          13
        //   474: aload           13
        //   476: invokeinterface java/util/Iterator.hasNext:()Z
        //   481: ifeq            520
        //   484: aload           13
        //   486: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   491: astore          element$iv
        //   493: aload           element$iv
        //   495: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   498: astore          it
        //   500: iconst_0       
        //   501: istore          $i$a$-forEach-PlayerListener$stackPotions$4$1
        //   503: aload_1         /* player */
        //   504: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   509: aload           it
        //   511: invokeinterface org/bukkit/inventory/PlayerInventory.remove:(Lorg/bukkit/inventory/ItemStack;)V
        //   516: nop            
        //   517: goto            474
        //   520: nop            
        //   521: aload           potions
        //   523: checkcast       Ljava/lang/Iterable;
        //   526: astore          12
        //   528: iconst_0       
        //   529: istore          13
        //   531: aload           12
        //   533: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   538: astore          14
        //   540: aload           14
        //   542: invokeinterface java/util/Iterator.hasNext:()Z
        //   547: ifeq            590
        //   550: aload           14
        //   552: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   557: astore          15
        //   559: iload           13
        //   561: aload           15
        //   563: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   566: astore          16
        //   568: istore          17
        //   570: iconst_0       
        //   571: istore          $i$a$-sumOfInt-PlayerListener$stackPotions$4$totalPotionCount$1
        //   573: aload           it
        //   575: invokevirtual   org/bukkit/inventory/ItemStack.getAmount:()I
        //   578: istore          19
        //   580: iload           17
        //   582: iload           19
        //   584: iadd           
        //   585: istore          13
        //   587: goto            540
        //   590: iload           13
        //   592: istore          totalPotionCount
        //   594: iconst_0       
        //   595: istore          givenPotionCount
        //   597: iload           totalPotionCount
        //   599: iload           givenPotionCount
        //   601: if_icmple       704
        //   604: iload           totalPotionCount
        //   606: iload           givenPotionCount
        //   608: isub           
        //   609: istore          remainingPotions
        //   611: iload           remainingPotions
        //   613: iload_2         /* maxStackSize */
        //   614: invokestatic    kotlin/ranges/RangesKt.coerceAtMost:(II)I
        //   617: istore          stackSize
        //   619: aload_1         /* player */
        //   620: invokeinterface org/bukkit/entity/Player.getInventory:()Lorg/bukkit/inventory/PlayerInventory;
        //   625: iconst_1       
        //   626: anewarray       Lorg/bukkit/inventory/ItemStack;
        //   629: astore          15
        //   631: aload           15
        //   633: iconst_0       
        //   634: aload           baseItem
        //   636: invokevirtual   org/bukkit/inventory/ItemStack.clone:()Lorg/bukkit/inventory/ItemStack;
        //   639: astore          16
        //   641: aload           16
        //   643: astore          18
        //   645: istore          20
        //   647: astore          19
        //   649: astore          17
        //   651: iconst_0       
        //   652: istore          $i$a$-apply-PlayerListener$stackPotions$4$2
        //   654: aload           $this$stackPotions_u24lambda_u2425_u24lambda_u2424
        //   656: iload           stackSize
        //   658: invokevirtual   org/bukkit/inventory/ItemStack.setAmount:(I)V
        //   661: aload           $this$stackPotions_u24lambda_u2425_u24lambda_u2424
        //   663: invokedynamic   BootstrapMethod #8, accept:()Ljava/util/function/Consumer;
        //   668: invokestatic    ru/elementcraft/commons/__libraries__/nbtapi/NBT.modify:(Lorg/bukkit/inventory/ItemStack;Ljava/util/function/Consumer;)V
        //   671: nop            
        //   672: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   675: astore          22
        //   677: aload           17
        //   679: aload           19
        //   681: iload           20
        //   683: aload           16
        //   685: aastore        
        //   686: aload           15
        //   688: invokeinterface org/bukkit/inventory/PlayerInventory.addItem:([Lorg/bukkit/inventory/ItemStack;)Ljava/util/HashMap;
        //   693: pop            
        //   694: iload           givenPotionCount
        //   696: iload           stackSize
        //   698: iadd           
        //   699: istore          givenPotionCount
        //   701: goto            597
        //   704: nop            
        //   705: nop            
        //   706: goto            416
        //   709: nop            
        //   710: return         
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  player        
        //  maxStackSize  
        //  potionType    
        //    StackMapTable: 00 12 FF 00 3D 00 0A 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 85 07 02 8A 01 07 02 3D 00 00 FE 00 31 07 00 04 07 00 9A 01 40 01 F8 00 0F 31 38 FF 00 2A 00 0A 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 85 07 00 42 01 07 02 3D 00 00 FF 00 5A 00 11 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 85 07 00 42 01 07 02 3D 07 00 04 07 00 9A 01 07 01 08 07 00 42 01 07 00 04 00 00 41 07 00 04 FF 00 12 00 0A 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 85 07 00 42 01 07 02 3D 00 00 FF 00 19 00 08 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 3D 07 00 04 00 00 FF 00 39 00 0E 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 3D 07 00 04 07 02 91 01 07 00 9A 07 02 85 01 07 02 3D 00 00 2D FF 00 13 00 0F 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 3D 07 00 04 07 02 91 01 07 00 9A 07 02 85 07 02 85 01 07 02 3D 00 00 31 FF 00 06 00 0E 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 3D 07 00 04 07 02 91 01 07 00 9A 01 01 01 00 00 FB 00 6A FF 00 04 00 08 07 00 02 07 00 8C 01 07 00 A0 07 02 85 01 07 02 3D 07 00 04 00 00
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
    
    private static final Boolean onBlockBreak$lambda$0(final ReadableItemNBT it) {
        return it.getBoolean("spawner_pickaxe");
    }
    
    private static final void onBlockBreak$lambda$1(final EntityType $spawnedType, final ReadWriteItemNBT it) {
        it.setString("mob_type", $spawnedType.name());
    }
    
    private static final Boolean onBlockPlace$lambda$2(final ReadableItemNBT it) {
        return it.hasTag("unique_item_type") || it.hasTag("totem");
    }
    
    private static final void onBlockPlace$lambda$3(final Block $block, final ReadableItemNBT it) {
        final String mobTypeString = it.getString("mob_type");
        if (mobTypeString == null || mobTypeString.length() == 0) {
            return;
        }
        try {
            final String upperCase = mobTypeString.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)upperCase, "toUpperCase(...)");
            final EntityType entityType = EntityType.valueOf(upperCase);
            final BlockState state = $block.getState();
            Intrinsics.checkNotNull((Object)state, "null cannot be cast to non-null type org.bukkit.block.CreatureSpawner");
            final CreatureSpawner blockState = (CreatureSpawner)state;
            blockState.setSpawnedType(entityType);
            blockState.update();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static final Integer onPlayerInteractHighest$lambda$4(final ReadableItemNBT it) {
        return it.getInteger("exp_levels");
    }
    
    private static final Integer onPlayerInteractLowest$lambda$8(final ReadableItemNBT it) {
        return it.getInteger("potion_stacker_level");
    }
    
    private static final void openPotionStackerGui$lambda$14$lambda$13(final InventoryClickEvent $it) {
        $it.getView().close();
    }
    
    private static final void openPotionStackerGui$lambda$14(final PlayerListener this$0, final PotionStackerConfiguration $config, final InventoryClickEvent it) {
        this$0.server.getScheduler().runTask(this$0.plugin, PlayerListener::openPotionStackerGui$lambda$14$lambda$13);
        final HumanEntity whoClicked = it.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        this$0.stackPotions((Player)whoClicked, $config);
    }
    
    private static final void stackPotions$lambda$19$lambda$18(final ReadWriteItemNBT nbt) {
        nbt.removeKey("potion-stacker-protection");
    }
    
    private static final void stackPotions$lambda$25$lambda$24$lambda$23(final ReadWriteItemNBT it) {
        it.setUUID("potion-stacker-protection", UUID.randomUUID());
    }
}
