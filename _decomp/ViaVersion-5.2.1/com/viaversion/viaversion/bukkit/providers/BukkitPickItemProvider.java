// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.providers;

import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemFactory;
import com.viaversion.viaversion.bukkit.platform.PaperViaInjector;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.UUID;
import org.bukkit.GameMode;
import org.bukkit.Material;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.ViaVersionPlugin;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.provider.PickItemProvider;

public final class BukkitPickItemProvider extends PickItemProvider
{
    private static final boolean HAS_PLACEMENT_MATERIAL_METHOD;
    private static final boolean HAS_SPAWN_EGG_METHOD;
    private static final double BLOCK_RANGE = 5.5;
    private static final double BLOCK_RANGE_SQUARED = 30.25;
    private static final double ENTITY_RANGE = 6.0;
    private final ViaVersionPlugin plugin;
    
    public BukkitPickItemProvider(final ViaVersionPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void pickItemFromBlock(final UserConnection connection, final BlockPosition blockPosition, final boolean includeData) {
        final UUID uuid = connection.getProtocolInfo().getUuid();
        final Player player = this.plugin.getServer().getPlayer(uuid);
        if (player == null) {
            return;
        }
        this.plugin.runSyncFor(() -> {
            final Location playerLocation = player.getLocation();
            if (blockPosition.distanceFromCenterSquared(playerLocation.getX(), playerLocation.getY(), playerLocation.getZ()) <= 30.25) {
                final Block block = player.getWorld().getBlockAt(blockPosition.x(), blockPosition.y(), blockPosition.z());
                if (block.getType() != Material.AIR) {
                    final ItemStack item = this.blockToItem(block, includeData && player.getGameMode() == GameMode.CREATIVE);
                    if (item != null) {
                        this.pickItem(player, item);
                    }
                }
            }
        }, player);
    }
    
    private ItemStack blockToItem(final Block block, final boolean includeData) {
        if (BukkitPickItemProvider.HAS_PLACEMENT_MATERIAL_METHOD) {
            final ItemStack item = new ItemStack(block.getBlockData().getPlacementMaterial(), 1);
            if (includeData) {
                final ItemMeta itemMeta = item.getItemMeta();
                if (itemMeta instanceof final BlockStateMeta blockStateMeta) {
                    blockStateMeta.setBlockState(block.getState());
                    item.setItemMeta((ItemMeta)blockStateMeta);
                }
            }
            return item;
        }
        if (block.getType().isItem()) {
            return new ItemStack(block.getType(), 1);
        }
        return null;
    }
    
    @Override
    public void pickItemFromEntity(final UserConnection connection, final int entityId, final boolean includeData) {
        if (!BukkitPickItemProvider.HAS_SPAWN_EGG_METHOD) {
            return;
        }
        final UUID uuid = connection.getProtocolInfo().getUuid();
        final Player player = this.plugin.getServer().getPlayer(uuid);
        if (player == null) {
            return;
        }
        this.plugin.runSyncFor(() -> {
            final Entity entity = player.getWorld().getNearbyEntities(player.getLocation(), 6.0, 6.0, 6.0).stream().filter(e -> e.getEntityId() == entityId).findAny().orElse(null);
            if (entity != null) {
                final Material spawnEggType = Bukkit.getItemFactory().getSpawnEgg(entity.getType());
                if (spawnEggType != null) {
                    this.pickItem(player, new ItemStack(spawnEggType, 1));
                }
            }
        }, player);
    }
    
    private void pickItem(final Player player, final ItemStack item) {
        final PlayerInventory inventory = player.getInventory();
        final ItemStack[] contents = inventory.getStorageContents();
        int sourceSlot = -1;
        for (int i = 0; i < contents.length; ++i) {
            final ItemStack content = contents[i];
            if (content != null && content.isSimilar(item)) {
                sourceSlot = i;
                break;
            }
        }
        if (sourceSlot != -1) {
            this.moveToHotbar(inventory, sourceSlot, contents);
        }
        else if (player.getGameMode() == GameMode.CREATIVE) {
            this.spawnItem(item, inventory, contents);
        }
    }
    
    private void spawnItem(final ItemStack item, final PlayerInventory inventory, final ItemStack[] contents) {
        final int targetSlot = this.findEmptyHotbarSlot(inventory, inventory.getHeldItemSlot());
        inventory.setHeldItemSlot(targetSlot);
        final ItemStack heldItem = inventory.getItem(targetSlot);
        int emptySlot = targetSlot;
        if (heldItem != null && heldItem.getType() != Material.AIR) {
            for (int i = 0; i < contents.length; ++i) {
                if (contents[i] == null || contents[i].getType() == Material.AIR) {
                    emptySlot = i;
                    break;
                }
            }
        }
        inventory.setItem(emptySlot, heldItem);
        inventory.setItemInMainHand(item);
    }
    
    private void moveToHotbar(final PlayerInventory inventory, final int sourceSlot, final ItemStack[] contents) {
        if (sourceSlot < 9) {
            inventory.setHeldItemSlot(sourceSlot);
            return;
        }
        final int heldSlot = inventory.getHeldItemSlot();
        final int targetSlot = this.findEmptyHotbarSlot(inventory, heldSlot);
        inventory.setHeldItemSlot(targetSlot);
        final ItemStack heldItem = inventory.getItem(targetSlot);
        inventory.setItemInMainHand(contents[sourceSlot]);
        inventory.setItem(sourceSlot, heldItem);
    }
    
    private int findEmptyHotbarSlot(final PlayerInventory inventory, final int heldSlot) {
        for (int i = 0; i < 9; ++i) {
            final ItemStack item = inventory.getItem(i);
            if (item == null || item.getType() == Material.AIR) {
                return i;
            }
        }
        return heldSlot;
    }
    
    static {
        HAS_PLACEMENT_MATERIAL_METHOD = PaperViaInjector.hasMethod("org.bukkit.block.data.BlockData", "getPlacementMaterial");
        HAS_SPAWN_EGG_METHOD = PaperViaInjector.hasMethod(ItemFactory.class, "getSpawnEgg", EntityType.class);
    }
}
