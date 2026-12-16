// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.Location;
import org.bukkit.event.block.BlockDispenseArmorEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import com.sk89q.worldguard.blacklist.event.BlockDispenseBlacklistEvent;
import org.bukkit.event.block.BlockDispenseEvent;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.blacklist.event.ItemDropBlacklistEvent;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldguard.blacklist.event.ItemEquipBlacklistEvent;
import com.sk89q.worldguard.bukkit.event.inventory.UseItemEvent;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.blacklist.event.ItemAcquireBlacklistEvent;
import org.bukkit.entity.Item;
import com.sk89q.worldguard.bukkit.event.entity.DestroyEntityEvent;
import org.bukkit.Material;
import com.sk89q.worldguard.blacklist.event.ItemUseBlacklistEvent;
import com.sk89q.worldguard.bukkit.util.Materials;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import com.sk89q.worldguard.blacklist.event.BlockInteractBlacklistEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import com.sk89q.worldguard.blacklist.event.BlockPlaceBlacklistEvent;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.blacklist.event.ItemDestroyWithBlacklistEvent;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import com.sk89q.worldguard.blacklist.event.BlockBreakBlacklistEvent;
import com.sk89q.worldguard.bukkit.BukkitUtil;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class BlacklistListener extends AbstractListener
{
    public BlacklistListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBreakBlock(final BreakBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        event.filter(target -> {
            if (!wcfg.getBlacklist().check(new BlockBreakBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(target), BukkitUtil.createTarget(target.getBlock(), event.getEffectiveMaterial())), false, false)) {
                return false;
            }
            else {
                return wcfg.getBlacklist().check(new ItemDestroyWithBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(target), BukkitUtil.createTarget(player.getInventory().getItemInMainHand())), false, false);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlaceBlock(final PlaceBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        event.filter(target -> wcfg.getBlacklist().check(new BlockPlaceBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(target), BukkitUtil.createTarget(target.getBlock(), event.getEffectiveMaterial())), false, false));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseBlock(final UseBlockEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        event.filter(target -> wcfg.getBlacklist().check(new BlockInteractBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(target), BukkitUtil.createTarget(target.getBlock(), event.getEffectiveMaterial())), false, false));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSpawnEntity(final SpawnEntityEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        final Material material = Materials.getRelatedMaterial(event.getEffectiveType());
        if (material != null && !wcfg.getBlacklist().check(new ItemUseBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(event.getTarget()), BukkitUtil.createTarget(material)), false, false)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDestroyEntity(final DestroyEntityEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final Entity target = event.getEntity();
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        if (target instanceof Item) {
            final Item item = (Item)target;
            if (!wcfg.getBlacklist().check(new ItemAcquireBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(target.getLocation()), BukkitUtil.createTarget(item.getItemStack())), false, true)) {
                event.setCancelled(true);
                return;
            }
        }
        final Material material = Materials.getRelatedMaterial(target.getType());
        if (material != null && !wcfg.getBlacklist().check(new BlockBreakBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(event.getTarget()), BukkitUtil.createTarget(material)), false, false)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUseItem(final UseItemEvent event) {
        final Player player = event.getCause().getFirstPlayer();
        if (player == null) {
            return;
        }
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        final ItemStack target = event.getItemStack();
        final WorldConfiguration wcfg = AbstractListener.getWorldConfig(localPlayer);
        if (wcfg.getBlacklist() == null) {
            return;
        }
        if (!wcfg.getBlacklist().check(new ItemUseBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(target)), false, false)) {
            event.setCancelled(true);
            return;
        }
        if (Materials.isArmor(target.getType()) && !wcfg.getBlacklist().check(new ItemEquipBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(target)), false, false)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerDropItem(final PlayerDropItemEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getPlayer().getWorld()));
        if (wcfg.getBlacklist() != null) {
            final Item ci = event.getItemDrop();
            if (!wcfg.getBlacklist().check(new ItemDropBlacklistEvent(this.getPlugin().wrapPlayer(event.getPlayer()), BukkitAdapter.asBlockVector(ci.getLocation()), BukkitUtil.createTarget(ci.getItemStack())), false, false)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockDispense(final BlockDispenseEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(event.getBlock().getWorld()));
        if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new BlockDispenseBlacklistEvent(null, BukkitAdapter.asBlockVector(event.getBlock().getLocation()), BukkitUtil.createTarget(event.getItem())), false, false)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryClick(final InventoryClickEvent event) {
        final HumanEntity entity = event.getWhoClicked();
        if (!(entity instanceof Player)) {
            return;
        }
        final Inventory inventory = event.getInventory();
        final ItemStack item = event.getCurrentItem();
        if (item != null && inventory.getHolder() != null) {
            final Player player = (Player)entity;
            final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
            final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
            if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemAcquireBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(entity.getLocation()), BukkitUtil.createTarget(item)), false, false)) {
                event.setCancelled(true);
                if (inventory.getHolder().equals(player)) {
                    event.setCurrentItem((ItemStack)null);
                }
            }
            final ItemStack equipped = this.checkEquipped(event);
            if (equipped != null && wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemEquipBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(equipped)), false, false)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryDrag(final InventoryDragEvent event) {
        final HumanEntity entity = event.getWhoClicked();
        if (!(entity instanceof Player)) {
            return;
        }
        if (event.getInventory().getType() != InventoryType.PLAYER && event.getInventory().getType() != InventoryType.CRAFTING) {
            return;
        }
        if (event.getRawSlots().stream().anyMatch(i -> i >= 5 && i <= 8)) {
            final Player player = (Player)entity;
            final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
            final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
            if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemEquipBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(event.getOldCursor())), false, false)) {
                event.setCancelled(true);
            }
        }
    }
    
    private ItemStack checkEquipped(final InventoryClickEvent event) {
        final Inventory clickedInventory = event.getClickedInventory();
        if (event.getSlotType() == InventoryType.SlotType.ARMOR) {
            switch (event.getAction()) {
                case PLACE_ONE:
                case PLACE_SOME:
                case PLACE_ALL:
                case SWAP_WITH_CURSOR: {
                    final ItemStack cursor = event.getCursor();
                    if (cursor != null) {
                        return cursor;
                    }
                }
                case HOTBAR_SWAP: {
                    if (event.getClick() == ClickType.SWAP_OFFHAND) {
                        return (clickedInventory == null) ? null : ((PlayerInventory)clickedInventory).getItemInOffHand();
                    }
                    return (clickedInventory == null) ? null : clickedInventory.getItem(event.getHotbarButton());
                }
            }
        }
        else if (clickedInventory != null && clickedInventory.getType() == InventoryType.PLAYER && event.getView().getTopInventory().getType() == InventoryType.PLAYER && event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            return event.getCurrentItem();
        }
        return null;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryCreative(final InventoryCreativeEvent event) {
        final HumanEntity entity = event.getWhoClicked();
        final ItemStack item = event.getCursor();
        if (item.getType() != Material.AIR && entity instanceof Player) {
            final Player player = (Player)entity;
            final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(entity.getWorld()));
            final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
            if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemAcquireBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(entity.getLocation()), BukkitUtil.createTarget(item)), false, false)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerItemHeld(final PlayerItemHeldEvent event) {
        final Player player = event.getPlayer();
        final Inventory inventory = (Inventory)player.getInventory();
        final ItemStack item = inventory.getItem(event.getNewSlot());
        if (item != null) {
            final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(player.getWorld()));
            final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
            if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemAcquireBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(item)), false, false)) {
                inventory.setItem(event.getNewSlot(), (ItemStack)null);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockDispenseArmor(final BlockDispenseArmorEvent event) {
        if (!(event.getTargetEntity() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getTargetEntity();
        final ItemStack stack = event.getItem();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(player.getWorld()));
        final LocalPlayer localPlayer = this.getPlugin().wrapPlayer(player);
        if (wcfg.getBlacklist() != null && !wcfg.getBlacklist().check(new ItemEquipBlacklistEvent(localPlayer, BukkitAdapter.asBlockVector(player.getLocation()), BukkitUtil.createTarget(stack)), false, true)) {
            event.setCancelled(true);
        }
    }
}
