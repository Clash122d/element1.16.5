// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.GameMode;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.block.Block;
import dev.lone.itemsadder.api.Events.campfire.CampfirePutItemEvent;
import dev.lone.itemsadder.api.Events.campfire.CampfireRemoveItemEvent;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.ProtectionPlugins;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.block.Action;
import org.bukkit.event.Event$Result;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.EventHandler;
import dev.lone.itemsadder.api.Events.campfire.CampfireLitEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.api.Events.campfire.CampfireUnlitEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.meta.ItemMeta;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.meta.BlockDataMeta;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.Campfire;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class pF implements U
{
    public static String b;
    final Plugin OS;
    
    public pF(final Plugin os) {
        this.OS = os;
    }
    
    public void register() {
        sf.a((Listener)this, this.OS);
    }
    
    public static void a(final Campfire campfire) {
        final org.bukkit.block.data.type.Campfire blockData = (org.bukkit.block.data.type.Campfire)campfire.getBlock().getBlockData();
        blockData.setSignalFire(false);
        blockData.setLit(false);
        campfire.getBlock().setBlockData((BlockData)blockData);
    }
    
    public static void a(final ItemStack itemStack, final Player player) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        final BlockData blockData = Material.CAMPFIRE.createBlockData();
        ((org.bukkit.block.data.type.Campfire)blockData).setLit(!R.dV);
        ((BlockDataMeta)itemMeta).setBlockData(blockData);
        itemStack.setItemMeta(itemMeta);
        final NItem nItem = new NItem(itemStack);
        nItem.getCompound("BlockStateTag").setString("facing", rs.a(player.getLocation().getYaw(), false).toString().toLowerCase());
        nItem.save();
    }
    
    public static boolean a(final Campfire campfire, final ItemStack itemStack, final int n) {
        if (n == -1) {
            return false;
        }
        campfire.setItem(n, itemStack);
        campfire.update();
        return true;
    }
    
    public static void a(final Campfire campfire, final int n) {
        if (n == -1) {
            return;
        }
        campfire.getBlock().getWorld().dropItemNaturally(campfire.getBlock().getLocation(), campfire.getItem(n));
        campfire.setItem(n, new ItemStack(Material.AIR));
        campfire.update();
    }
    
    public static Integer b(final Campfire campfire) {
        for (int i = 0; i < 4; ++i) {
            if (campfire.getItem(i) == null) {
                return i;
            }
        }
        return null;
    }
    
    public static Integer c(final Campfire campfire) {
        for (int i = 0; i < 4; ++i) {
            if (campfire.getItem(i) != null) {
                return i;
            }
        }
        return null;
    }
    
    public static boolean d(final Campfire campfire) {
        for (int i = 0; i < 4; ++i) {
            if (campfire.getItem(i) != null && campfire.getItem(i).getType().isEdible()) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean e(final Campfire campfire) {
        for (int i = 0; i < 4; ++i) {
            if (campfire.getItem(i) != null) {
                return true;
            }
        }
        return false;
    }
    
    @EventHandler
    private void a(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        if (blockPlaceEvent.getBlockAgainst().getType() == Material.CAMPFIRE) {
            if (blockPlaceEvent.getItemInHand().getType() == Material.CAMPFIRE) {
                return;
            }
            if (blockPlaceEvent.getPlayer().isSneaking()) {
                return;
            }
            if (blockPlaceEvent.getItemInHand().getType() != Material.FLINT_AND_STEEL) {
                blockPlaceEvent.setCancelled(true);
                return;
            }
        }
        if (blockPlaceEvent.getBlock().getType() == Material.CAMPFIRE) {
            if (blockPlaceEvent.getBlockAgainst().getType() == Material.CAMPFIRE && !blockPlaceEvent.getPlayer().isSneaking() && blockPlaceEvent.getItemInHand().getType() != Material.FLINT_AND_STEEL) {
                blockPlaceEvent.setCancelled(true);
            }
            final Campfire campfire = (Campfire)blockPlaceEvent.getBlock().getState();
            if (blockPlaceEvent.getItemInHand().getType() == Material.CAMPFIRE) {
                if (R.dV) {
                    final CampfireUnlitEvent campfireUnlitEvent = new CampfireUnlitEvent(campfire, blockPlaceEvent.getPlayer());
                    Bukkit.getPluginManager().callEvent((Event)campfireUnlitEvent);
                    if (!campfireUnlitEvent.isCancelled()) {
                        a(campfireUnlitEvent.getCampfire());
                    }
                }
            }
            else if (blockPlaceEvent.getItemInHand().getType() == Material.FLINT_AND_STEEL) {
                final CampfireLitEvent campfireLitEvent = new CampfireLitEvent(campfire, blockPlaceEvent.getPlayer());
                Bukkit.getPluginManager().callEvent((Event)campfireLitEvent);
                if (campfireLitEvent.isCancelled() || e(campfire)) {
                    blockPlaceEvent.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final PlayerItemHeldEvent playerItemHeldEvent) {
        final ItemStack item = playerItemHeldEvent.getPlayer().getInventory().getItem(playerItemHeldEvent.getNewSlot());
        if (item == null) {
            return;
        }
        if (item.getType() != Material.CAMPFIRE) {
            return;
        }
        a(item, playerItemHeldEvent.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void a(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY || playerInteractEvent.useItemInHand() == Event$Result.DENY) {
            return;
        }
        final ItemStack item = playerInteractEvent.getItem();
        final EquipmentSlot hand = playerInteractEvent.getHand();
        if (item != null && item.getType() == Material.CAMPFIRE) {
            a(item, playerInteractEvent.getPlayer());
        }
        if (playerInteractEvent.getClickedBlock() != null && playerInteractEvent.getClickedBlock().getType() == Material.CAMPFIRE && !playerInteractEvent.getPlayer().isSneaking()) {
            final Block clickedBlock = playerInteractEvent.getClickedBlock();
            if (((org.bukkit.block.data.type.Campfire)clickedBlock.getBlockData()).isLit()) {
                return;
            }
            final Campfire campfire = (Campfire)clickedBlock.getState();
            if (playerInteractEvent.getAction() == Action.LEFT_CLICK_AIR || playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK) {
                if (hand != EquipmentSlot.HAND) {
                    return;
                }
                if (!ProtectionPlugins.canRemoveItemToCampfire(playerInteractEvent)) {
                    return;
                }
                final Integer c = c(campfire);
                if (c == null) {
                    return;
                }
                final CampfireRemoveItemEvent campfireRemoveItemEvent = new CampfireRemoveItemEvent(campfire, campfire.getItem((int)c), playerInteractEvent.getPlayer());
                Bukkit.getPluginManager().callEvent((Event)campfireRemoveItemEvent);
                if (!campfireRemoveItemEvent.isCancelled()) {
                    a(campfire, c);
                }
            }
            else if (R.dW) {
                if (item == null) {
                    return;
                }
                if (item.getType() == Material.FLINT_AND_STEEL || item.getType() == Material.ENDER_PEARL || item.getType() == Material.SPLASH_POTION || item.getType() == Material.ARMOR_STAND || item.getType() == Material.ITEM_FRAME || item.getType().toString().contains("EGG")) {
                    return;
                }
                final ItemStack clone = item.clone();
                clone.setAmount(1);
                if (!ProtectionPlugins.canMoveItemToCampfire(playerInteractEvent)) {
                    return;
                }
                final Integer b = b(campfire);
                if (b != null) {
                    final CampfirePutItemEvent campfirePutItemEvent = new CampfirePutItemEvent(campfire, clone, playerInteractEvent.getPlayer());
                    Bukkit.getPluginManager().callEvent((Event)campfirePutItemEvent);
                    if (!campfirePutItemEvent.isCancelled() && a(campfirePutItemEvent.getCampfire(), clone, b)) {
                        playerInteractEvent.setCancelled(true);
                        item.setAmount(item.getAmount() - 1);
                        playerInteractEvent.getPlayer().getInventory().setItem(hand, item);
                    }
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        if (blockBreakEvent.getBlock().getType() != Material.CAMPFIRE) {
            return;
        }
        if (!R.dX) {
            return;
        }
        if (blockBreakEvent.getPlayer().getGameMode() == GameMode.CREATIVE) {
            return;
        }
        blockBreakEvent.setDropItems(false);
        rR.a(blockBreakEvent.getBlock().getLocation(), new ItemStack(Material.CAMPFIRE));
    }
    
    static {
        pF.b = "1132902";
    }
}
