// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.inventory.PlayerInventory;
import kotlin.text.StringsKt;
import java.util.Locale;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import java.util.List;
import java.util.logging.Level;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Wither;
import org.bukkit.entity.EnderDragon;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Item;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.Inventory;
import ru.elementcraft.wgaddons.configuration.ItemRemover;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.event.block.BlockDispenseEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0019H\u0007J \u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J.\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0006\u0010%\u001a\u00020&H\u0002J(\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0006\u0010%\u001a\u00020&H\u0002J \u0010(\u001a\u0004\u0018\u00010\u001e2\u0006\u0010)\u001a\u00020\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006*""" }, d2 = { "Lru/elementcraft/wgaddons/listener/InventoryListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "setup", "", "onBlockDispenseEvent", "event", "Lorg/bukkit/event/block/BlockDispenseEvent;", "onInventoryOpenEvent", "Lorg/bukkit/event/inventory/InventoryOpenEvent;", "onPlayerDropItemEvent", "Lorg/bukkit/event/player/PlayerDropItemEvent;", "onEntityPickupItemEvent", "Lorg/bukkit/event/entity/EntityPickupItemEvent;", "onInventoryCloseEvent", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "onPlayerInteractEntityEvent", "Lorg/bukkit/event/player/PlayerInteractEntityEvent;", "informDetected", "item", "Lorg/bukkit/inventory/ItemStack;", "playerName", "", "pattern", "findAndRemoveItemsInventory", "inventory", "Lorg/bukkit/inventory/Inventory;", "patterns", "", "stackedSkulls", "", "findBlacklistedItem", "detectPattern", "target", "element-wg-addons" })
public final class InventoryListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public InventoryListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onBlockDispenseEvent(@NotNull final BlockDispenseEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getShulkerDispense().getDisabled()) {
            return;
        }
        final ItemMeta metaData = event.getItem().getItemMeta();
        if (metaData instanceof BlockStateMeta && ((BlockStateMeta)metaData).getBlockState() instanceof ShulkerBox) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onInventoryOpenEvent(@NotNull final InventoryOpenEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getItemRemover().getEnabled()) {
            return;
        }
        final HumanEntity player = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        final HumanEntity entity = player;
        if (!(entity instanceof Player)) {
            return;
        }
        final ItemRemover itemRemover = ((Configuration)this.configurationProvider.get()).getItemRemover();
        final String name = ((Player)entity).getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final Inventory topInventory = event.getView().getTopInventory();
        Intrinsics.checkNotNullExpressionValue((Object)topInventory, "getTopInventory(...)");
        this.findAndRemoveItemsInventory(name, topInventory, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls());
        final String name2 = ((Player)entity).getName();
        Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
        final Inventory bottomInventory = event.getView().getBottomInventory();
        Intrinsics.checkNotNullExpressionValue((Object)bottomInventory, "getBottomInventory(...)");
        this.findAndRemoveItemsInventory(name2, bottomInventory, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onPlayerDropItemEvent(@NotNull final PlayerDropItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getItemRemover().getEnabled()) {
            return;
        }
        final Item itemDrop2 = event.getItemDrop();
        if (itemDrop2 == null) {
            return;
        }
        final Item itemDrop = itemDrop2;
        final ItemRemover itemRemover = ((Configuration)this.configurationProvider.get()).getItemRemover();
        final ItemStack itemStack = itemDrop.getItemStack();
        Intrinsics.checkNotNullExpressionValue((Object)itemStack, "getItemStack(...)");
        if (this.findBlacklistedItem(itemStack, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls()) != null) {
            event.setCancelled(true);
            final Player player2 = event.getPlayer();
            Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
            final Player player = player2;
            Bukkit.getScheduler().runTask(this.plugin, InventoryListener::onPlayerDropItemEvent$lambda$0);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onEntityPickupItemEvent(@NotNull final EntityPickupItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getItemRemover().getEnabled()) {
            return;
        }
        final LivingEntity entity2 = event.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity2, "getEntity(...)");
        final LivingEntity entity = entity2;
        if (!(entity instanceof Player)) {
            return;
        }
        final ItemStack itemStack2 = event.getItem().getItemStack();
        Intrinsics.checkNotNullExpressionValue((Object)itemStack2, "getItemStack(...)");
        final ItemStack itemStack = itemStack2;
        final ItemRemover itemRemover = ((Configuration)this.configurationProvider.get()).getItemRemover();
        final String detected = this.findBlacklistedItem(itemStack, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls());
        if (detected != null) {
            event.setCancelled(true);
            event.getItem().remove();
            final ItemStack item = itemStack;
            final String name = ((Player)entity).getName();
            Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
            this.informDetected(item, name, detected);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onInventoryCloseEvent(@NotNull final InventoryCloseEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getItemRemover().getEnabled()) {
            return;
        }
        final HumanEntity player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final HumanEntity player = player2;
        final ItemRemover itemRemover = ((Configuration)this.configurationProvider.get()).getItemRemover();
        final String name = player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final Inventory topInventory = event.getView().getTopInventory();
        Intrinsics.checkNotNullExpressionValue((Object)topInventory, "getTopInventory(...)");
        this.findAndRemoveItemsInventory(name, topInventory, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls());
        final String name2 = player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
        final Inventory bottomInventory = event.getView().getBottomInventory();
        Intrinsics.checkNotNullExpressionValue((Object)bottomInventory, "getBottomInventory(...)");
        this.findAndRemoveItemsInventory(name2, bottomInventory, itemRemover.getPatterns(), itemRemover.getDeleteStackedSkulls());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onPlayerInteractEntityEvent(@NotNull final PlayerInteractEntityEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!(event.getRightClicked() instanceof EnderDragon) && !(event.getRightClicked() instanceof Wither)) {
            return;
        }
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        ItemStack item = null;
        if (event.getHand() == EquipmentSlot.HAND) {
            item = player.getInventory().getItemInMainHand();
        }
        else if (event.getHand() == EquipmentSlot.OFF_HAND) {
            item = player.getInventory().getItemInOffHand();
        }
        if (item == null) {
            return;
        }
        if (item.getType() != Material.NAME_TAG) {
            return;
        }
        event.setCancelled(true);
    }
    
    private final void informDetected(final ItemStack item, final String playerName, final String pattern) {
        this.plugin.getLogger().log(Level.WARNING, "Detected blacklisted item " + item + " for player " + playerName + " with pattern '" + pattern);
    }
    
    private final void findAndRemoveItemsInventory(final String playerName, final Inventory inventory, final List<String> patterns, final boolean stackedSkulls) {
        final Iterator iterator = ArrayIteratorKt.iterator((Object[])inventory.getStorageContents());
        while (iterator.hasNext()) {
            final ItemStack item = (ItemStack)iterator.next();
            if (item == null) {
                continue;
            }
            final String detected = this.findBlacklistedItem(item, patterns, stackedSkulls);
            if (detected == null) {
                continue;
            }
            inventory.remove(item);
            this.informDetected(item, playerName, detected);
        }
    }
    
    private final String findBlacklistedItem(final ItemStack item, final List<String> patterns, final boolean stackedSkulls) {
        if (stackedSkulls && item.getType() == Material.PLAYER_HEAD && item.getAmount() > 1) {
            return "the number of skulls is more than one";
        }
        final ItemMeta itemMeta2 = item.getItemMeta();
        if (itemMeta2 == null) {
            return null;
        }
        final ItemMeta itemMeta = itemMeta2;
        final String displayName2 = itemMeta.getDisplayName();
        Intrinsics.checkNotNullExpressionValue((Object)displayName2, "getDisplayName(...)");
        final String displayName = displayName2;
        final String detected = this.detectPattern(displayName, patterns);
        if (detected != null) {
            return detected;
        }
        final List lore = itemMeta.getLore();
        if (lore != null) {
            for (final String name : lore) {
                if (name != null) {
                    final String detected2 = this.detectPattern(name, patterns);
                    if (detected2 != null) {
                        return detected2;
                    }
                    continue;
                }
            }
        }
        return null;
    }
    
    private final String detectPattern(final String target, final List<String> patterns) {
        for (final String pattern : patterns) {
            final String lowerCase = target.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
            final CharSequence charSequence = lowerCase;
            final String lowerCase2 = pattern.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default(charSequence, (CharSequence)lowerCase2, false, 2, (Object)null)) {
                return pattern;
            }
        }
        return null;
    }
    
    private static final void onPlayerDropItemEvent$lambda$0(final InventoryListener this$0, final Player $player, final ItemRemover $itemRemover) {
        final String name = $player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final PlayerInventory inventory = $player.getInventory();
        Intrinsics.checkNotNullExpressionValue((Object)inventory, "getInventory(...)");
        this$0.findAndRemoveItemsInventory(name, (Inventory)inventory, $itemRemover.getPatterns(), $itemRemover.getDeleteStackedSkulls());
    }
}
