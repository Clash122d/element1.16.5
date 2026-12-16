// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.service;

import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import ru.elementcraft.enderchest.holder.ConfirmationLevelsHolder;
import ru.elementcraft.enderchest.holder.ConfirmationElementHolder;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import kotlin.jvm.functions.Function1;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import kotlin.Unit;
import org.bukkit.block.Block;
import ru.elementcraft.enderchest.holder.EnderChestHolder;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.lucko.helper.event.functional.single.SingleSubscriptionBuilder;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerInteractEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import org.bukkit.Bukkit;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.Inventory;
import java.util.Map;
import ru.elementcraft.enderchest.economy.EconomyManager;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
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
                                                   \u0002\u0010%
                                                   \u0002\u0010\u000e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2
                                                   \b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ"\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000f2
                                                   \b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/enderchest/service/ChestService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "storageService", "Lru/elementcraft/enderchest/service/StorageService;", "slotService", "Lru/elementcraft/enderchest/service/SlotService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "economyManager", "Lru/elementcraft/enderchest/economy/EconomyManager;", "<init>", "(Lru/elementcraft/enderchest/service/StorageService;Lru/elementcraft/enderchest/service/SlotService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/enderchest/economy/EconomyManager;)V", "savedChests", "", "", "Lorg/bukkit/inventory/Inventory;", "getSavedChests", "()Ljava/util/Map;", "plugin", "Lorg/bukkit/plugin/Plugin;", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "load", "player", "Lorg/bukkit/entity/Player;", "block", "Lorg/bukkit/Location;", "who", "element-ender-chest" })
public final class ChestService implements TerminableModule
{
    @NotNull
    private final StorageService storageService;
    @NotNull
    private final SlotService slotService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final EconomyManager economyManager;
    @NotNull
    private final Map<String, Inventory> savedChests;
    @Nullable
    private final Plugin plugin;
    
    @Inject
    public ChestService(@NotNull final StorageService storageService, @NotNull final SlotService slotService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final EconomyManager economyManager) {
        Intrinsics.checkNotNullParameter((Object)storageService, "storageService");
        Intrinsics.checkNotNullParameter((Object)slotService, "slotService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)economyManager, "economyManager");
        this.storageService = storageService;
        this.slotService = slotService;
        this.configurationProvider = configurationProvider;
        this.economyManager = economyManager;
        this.savedChests = new LinkedHashMap<String, Inventory>();
        this.plugin = Bukkit.getPluginManager().getPlugin("ElementEnderChest");
    }
    
    @NotNull
    public final Map<String, Inventory> getSavedChests() {
        return this.savedChests;
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        final SingleSubscriptionBuilder subscribe = Events.subscribe((Class)PlayerInteractEvent.class, EventPriority.HIGHEST);
        Intrinsics.checkNotNullExpressionValue((Object)subscribe, "subscribe(...)");
        ExtensionsKt.ignoreCancelled(subscribe).handler(ChestService::setup$lambda$2).bindWith(consumer);
        Events.subscribe((Class)InventoryCloseEvent.class).handler(ChestService::setup$lambda$4).bindWith(consumer);
        Events.subscribe((Class)InventoryClickEvent.class).handler(ChestService::setup$lambda$6).bindWith(consumer);
        Events.subscribe((Class)InventoryMoveItemEvent.class).handler(ChestService::setup$lambda$8).bindWith(consumer);
        Events.subscribe((Class)InventoryDragEvent.class).handler(ChestService::setup$lambda$10).bindWith(consumer);
    }
    
    public final void load(@NotNull final Player player, @Nullable final Location block) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final String name = player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        this.load(player, name, block);
    }
    
    public final void load(@NotNull final Player player, @NotNull final String who, @Nullable final Location block) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)who, "who");
        if (player.getOpenInventory().getTopInventory().getHolder() instanceof EnderChestHolder) {
            player.closeInventory();
            return;
        }
        ExtensionsKt.runAsync(ChestService::load$lambda$12);
    }
    
    private static final Unit setup$lambda$1$lambda$0(final ChestService this$0, final Player $player, final Block $clickedBlock) {
        this$0.load($player, $clickedBlock.getLocation());
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$1(final ChestService this$0, final PlayerInteractEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNull((Object)player2, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = player2;
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return Unit.INSTANCE;
        }
        final Block clickedBlock2 = event.getClickedBlock();
        if (clickedBlock2 == null) {
            return Unit.INSTANCE;
        }
        final Block clickedBlock = clickedBlock2;
        if (clickedBlock.getType() != Material.ENDER_CHEST) {
            return Unit.INSTANCE;
        }
        event.setCancelled(true);
        ExtensionsKt.runAsync(ChestService::setup$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$2(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$3(final ChestService this$0, final InventoryCloseEvent event) {
        final HumanEntity player2 = event.getPlayer();
        Intrinsics.checkNotNull((Object)player2, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)player2;
        final Inventory inventory2;
        final Inventory inventory = inventory2 = event.getInventory();
        final InventoryHolder holder = (inventory2 != null) ? inventory2.getHolder() : null;
        if (!(holder instanceof EnderChestHolder)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual((Object)((EnderChestHolder)holder).getWhoChestPlayerName(), (Object)player.getName())) {
            final StorageService storageService = this$0.storageService;
            final String name = ((EnderChestHolder)holder).getPlayer().getName();
            Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
            storageService.save(name, ((EnderChestHolder)holder).getItems(((EnderChestHolder)holder).getInventory()));
        }
        final Location location = ((EnderChestHolder)holder).getEnderChestBlock();
        if (location != null) {
            ExtensionsKt.changeChestState(location, false);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$4(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$5(final InventoryClickEvent event) {
        final Inventory clickedInventory = event.getClickedInventory();
        if (clickedInventory == null) {
            return Unit.INSTANCE;
        }
        final Inventory inventory = clickedInventory;
        final InventoryHolder holder2 = inventory.getHolder();
        if (holder2 == null) {
            return Unit.INSTANCE;
        }
        final InventoryHolder holder = holder2;
        final InventoryView openInventory2;
        final InventoryView openInventory = openInventory2 = event.getWhoClicked().getOpenInventory();
        final Inventory inventory2;
        final Inventory topInventory = inventory2 = ((openInventory2 != null) ? openInventory2.getTopInventory() : null);
        final InventoryHolder openHolder = (inventory2 != null) ? inventory2.getHolder() : null;
        if (openHolder instanceof final EnderChestHolder enderChestHolder3) {
            if (!Intrinsics.areEqual((Object)event.getWhoClicked().getName(), (Object)enderChestHolder3.getWhoChestPlayerName())) {
                event.setCancelled(true);
                return Unit.INSTANCE;
            }
            if (event.getClick() == ClickType.SHIFT_LEFT || event.getClick() == ClickType.SHIFT_RIGHT) {
                final EnderChestHolder enderChestHolder = (EnderChestHolder)openHolder;
                Intrinsics.checkNotNull((Object)event);
                enderChestHolder.shiftClick(event);
            }
        }
        else if (openHolder instanceof ConfirmationElementHolder) {
            event.setCancelled(true);
        }
        else if (openHolder instanceof ConfirmationLevelsHolder) {
            event.setCancelled(true);
        }
        final InventoryHolder inventoryHolder = holder;
        if (inventoryHolder instanceof EnderChestHolder) {
            final EnderChestHolder enderChestHolder2 = (EnderChestHolder)holder;
            Intrinsics.checkNotNull((Object)event);
            enderChestHolder2.click(event);
        }
        else if (inventoryHolder instanceof ConfirmationElementHolder) {
            final ConfirmationElementHolder confirmationElementHolder = (ConfirmationElementHolder)holder;
            Intrinsics.checkNotNull((Object)event);
            confirmationElementHolder.click(event);
        }
        else if (inventoryHolder instanceof ConfirmationLevelsHolder) {
            final ConfirmationLevelsHolder confirmationLevelsHolder = (ConfirmationLevelsHolder)holder;
            Intrinsics.checkNotNull((Object)event);
            confirmationLevelsHolder.click(event);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$7(final InventoryMoveItemEvent event) {
        final Inventory destination = event.getDestination();
        if (destination == null) {
            return Unit.INSTANCE;
        }
        final Inventory inventory = destination;
        final InventoryHolder holder2 = inventory.getHolder();
        if (holder2 == null) {
            return Unit.INSTANCE;
        }
        final InventoryHolder inventoryHolder;
        final InventoryHolder holder = inventoryHolder = holder2;
        if (inventoryHolder instanceof ConfirmationElementHolder) {
            event.setCancelled(true);
        }
        else if (inventoryHolder instanceof ConfirmationLevelsHolder) {
            event.setCancelled(true);
        }
        else if (inventoryHolder instanceof EnderChestHolder) {
            final EnderChestHolder enderChestHolder = (EnderChestHolder)holder;
            Intrinsics.checkNotNull((Object)event);
            enderChestHolder.moveItem(event);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$8(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$9(final InventoryDragEvent event) {
        final Inventory inventory2 = event.getInventory();
        if (inventory2 == null) {
            return Unit.INSTANCE;
        }
        final Inventory inventory = inventory2;
        final InventoryHolder holder2 = inventory.getHolder();
        if (holder2 == null) {
            return Unit.INSTANCE;
        }
        final InventoryHolder inventoryHolder;
        final InventoryHolder holder = inventoryHolder = holder2;
        if (inventoryHolder instanceof ConfirmationElementHolder) {
            event.setCancelled(true);
        }
        else if (inventoryHolder instanceof ConfirmationLevelsHolder) {
            event.setCancelled(true);
        }
        else if (inventoryHolder instanceof EnderChestHolder) {
            final EnderChestHolder enderChestHolder = (EnderChestHolder)holder;
            Intrinsics.checkNotNull((Object)event);
            enderChestHolder.drag(event);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$10(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void load$lambda$12$lambda$11(final Player $player, final EnderChestHolder $holder, final String $who, final ChestService this$0) {
        $player.openInventory($holder.getInventory());
        if (!Intrinsics.areEqual((Object)$player.getName(), (Object)$who) && !this$0.savedChests.containsKey($who)) {
            this$0.savedChests.put($who, $holder.getInventory());
        }
        else if (!Intrinsics.areEqual((Object)$player.getName(), (Object)$who)) {
            final Inventory inventory = this$0.savedChests.get($who);
            if (inventory == null) {
                return;
            }
            $player.openInventory(inventory);
        }
    }
    
    private static final Unit load$lambda$12(final ChestService this$0, final String $who, final Player $player, final Location $block) {
        final ItemStack[] items = this$0.storageService.load($who);
        final EnderChestHolder holder = new EnderChestHolder($player, items, this$0.slotService.getSlots($who), $who, this$0.configurationProvider, this$0, this$0.economyManager, this$0.slotService, $block);
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        final Plugin plugin = this$0.plugin;
        if (plugin == null) {
            return Unit.INSTANCE;
        }
        scheduler.runTask(plugin, ChestService::load$lambda$12$lambda$11);
        return Unit.INSTANCE;
    }
}
