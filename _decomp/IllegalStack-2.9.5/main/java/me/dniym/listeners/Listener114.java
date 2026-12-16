// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntitySpawnEvent;
import main.java.me.dniym.timers.fTimer;
import org.bukkit.entity.FishHook;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.Location;
import org.bukkit.entity.EnderPearl;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.block.BlockState;
import org.bukkit.event.world.PortalCreateEvent;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.entity.VillagerReplenishTradeEvent;
import org.bukkit.entity.WanderingTrader;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import main.java.me.dniym.enums.Msg;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.inventory.Merchant;
import org.bukkit.entity.Villager;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import java.util.Iterator;
import io.netty.util.internal.ThreadLocalRandom;
import org.bukkit.entity.ZombieVillager;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityTransformEvent;
import org.bukkit.event.EventHandler;
import main.java.me.dniym.enums.Protections;
import org.bukkit.event.block.BlockDispenseArmorEvent;
import org.bukkit.plugin.Plugin;
import java.util.Collection;
import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import main.java.me.dniym.IllegalStack;
import org.bukkit.Material;
import java.util.HashSet;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.block.BlockFace;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;

public class Listener114 implements Listener
{
    final Logger LOGGER;
    private static final BlockFace[] faces;
    HashMap<UUID, Long> lastTrade;
    HashSet<Material> consumables;
    IllegalStack plugin;
    
    public Listener114(final IllegalStack illegalStack) {
        this.LOGGER = LogManager.getLogger("IllegalStack/" + Listener114.class.getSimpleName());
        this.lastTrade = new HashMap<UUID, Long>();
        this.consumables = new HashSet<Material>();
        this.plugin = illegalStack;
        final Material[] consume = { Material.APPLE, Material.BAKED_POTATO, Material.BEETROOT, Material.BEETROOT_SOUP, Material.BREAD, Material.CARROT, Material.CHORUS_FRUIT, Material.COOKED_CHICKEN, Material.COOKED_COD, Material.COOKED_MUTTON, Material.COOKED_PORKCHOP, Material.COOKED_SALMON, Material.COOKED_RABBIT, Material.COOKIE, Material.DRIED_KELP, Material.GOLDEN_APPLE, Material.ENCHANTED_GOLDEN_APPLE, Material.GOLDEN_CARROT, Material.MELON_SLICE, Material.MUSHROOM_STEW, Material.POISONOUS_POTATO, Material.POTATO, Material.PUFFERFISH, Material.PUMPKIN_PIE, Material.RABBIT_STEW, Material.BEEF, Material.CHICKEN, Material.COD, Material.MUTTON, Material.PORKCHOP, Material.RABBIT, Material.SALMON, Material.ROTTEN_FLESH, Material.SPIDER_EYE, Material.COOKED_BEEF, Material.SUSPICIOUS_STEW, Material.SWEET_BERRIES, Material.TROPICAL_FISH, Material.MILK_BUCKET, Material.POTION };
        this.consumables.addAll((Collection<?>)Arrays.asList(consume));
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onChestDispense(final BlockDispenseArmorEvent e) {
        if (Protections.DisableChestsOnMobs.isEnabled(e.getBlock().getLocation()) && e.getItem().getType() == Material.CHEST) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void OnVillagerTransform(final EntityTransformEvent e) {
        if (Protections.ZombieVillagerTransformChance.getIntValue() < 100 && !Protections.ZombieVillagerTransformChance.isDisabledInWorld(e.getEntity().getWorld())) {
            for (final Entity ent : e.getTransformedEntities()) {
                if (ent instanceof ZombieVillager) {
                    if (Protections.ZombieVillagerTransformChance.getIntValue() <= 0) {
                        e.setCancelled(true);
                        return;
                    }
                    final int roll = ThreadLocalRandom.current().nextInt(1, 100);
                    if (roll > Protections.ZombieVillagerTransformChance.getIntValue()) {
                        e.setCancelled(true);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @EventHandler
    public void OnVillagerInteract(final PlayerInteractEntityEvent e) {
        if (Protections.PreventVillagerSwimExploit.isEnabled(e.getPlayer()) && e.getRightClicked() != null && e.getRightClicked() instanceof Villager && e.getRightClicked() instanceof Merchant) {
            boolean cancel = false;
            final Villager v = (Villager)e.getRightClicked();
            if (v.getLocation().getBlock().getType() == Material.WATER) {
                cancel = true;
            }
            final Block down = v.getLocation().getBlock();
            if (down.getBlockData() instanceof Waterlogged) {
                final Waterlogged wl = (Waterlogged)down.getBlockData();
                if (wl.isWaterlogged()) {
                    cancel = true;
                }
            }
            if (cancel) {
                e.setCancelled(true);
                e.getPlayer().sendMessage(Msg.PlayerSwimExploitMsg.getValue());
            }
        }
    }
    
    @EventHandler
    public void onBlockBreak(final BlockBreakEvent e) {
        if (Protections.SilkTouchBookExploit.isEnabled(e.getPlayer())) {
            final Player p = e.getPlayer();
            if (p != null && p.getInventory().getItemInMainHand() != null) {
                final ItemStack is = p.getInventory().getItemInMainHand();
                if (is.getType() == Material.ENCHANTED_BOOK) {
                    final EnchantmentStorageMeta enchantmentStorageMeta = (EnchantmentStorageMeta)is.getItemMeta();
                    for (final Enchantment enchantment : enchantmentStorageMeta.getStoredEnchants().keySet()) {
                        if (enchantment.equals((Object)Enchantment.SILK_TOUCH)) {
                            if (e.getBlock().getType() == Material.CHEST || e.getBlock().getType() == Material.TRAPPED_CHEST) {
                                return;
                            }
                            e.setCancelled(true);
                            fListener.getLog().append2(Msg.SilkTouchBookBlocked.getValue(p, e.getBlock().getType().name()));
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void LockMerchantTrades(final InventoryOpenEvent e) {
        if (Protections.PreventCommandsInBed.isEnabled(e.getPlayer()) && e.getPlayer().isSleeping()) {
            e.setCancelled(true);
            return;
        }
        if (!Protections.VillagerTradeCheesing.isEnabled(e.getPlayer())) {
            return;
        }
        if (e.getInventory() instanceof MerchantInventory) {
            final MerchantInventory mi = (MerchantInventory)e.getInventory();
            if (mi.getHolder() instanceof WanderingTrader) {
                return;
            }
            if (mi.getHolder() instanceof Villager) {
                final Villager v = (Villager)mi.getHolder();
                if (v.getVillagerExperience() == 0) {
                    v.setVillagerExperience(1);
                }
            }
        }
    }
    
    @EventHandler
    public void PreventVillagerRestock(final VillagerReplenishTradeEvent e) {
        if (!Protections.VillagerTradeCheesing.isEnabled(e.getEntity().getWorld())) {
            return;
        }
        if (Protections.VillagerRestockTime.getIntValue() <= 0 || !fListener.getIs114()) {
            return;
        }
        if (!this.lastTrade.containsKey(e.getEntity().getUniqueId())) {
            this.lastTrade.put(e.getEntity().getUniqueId(), 0L);
        }
        if (System.currentTimeMillis() >= this.lastTrade.get(e.getEntity().getUniqueId())) {
            this.lastTrade.put(e.getEntity().getUniqueId(), System.currentTimeMillis() + 60000L * Protections.VillagerRestockTime.getIntValue());
        }
        else {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onHandSwap(final PlayerSwapHandItemsEvent e) {
        if (!Protections.PreventFoodDupe.isEnabled(e.getPlayer())) {
            return;
        }
        final ItemStack item1 = e.getMainHandItem();
        final ItemStack item2 = e.getOffHandItem();
        if (item1 == null || item2 == null) {
            return;
        }
        if (this.consumables.contains(item1.getType()) && this.consumables.contains(item2.getType()) && item1.getType() == item2.getType()) {
            if (item1.getAmount() == 1 && item2.getAmount() == 1) {
                return;
            }
            e.getPlayer().getInventory().setItemInMainHand(new ItemStack(Material.AIR));
            e.getPlayer().getInventory().setItemInOffHand(new ItemStack(Material.AIR));
            e.setCancelled(true);
            Scheduler.runTaskLater((Plugin)IllegalStack.getPlugin(), () -> {
                e.getPlayer().getInventory().setItemInMainHand(item1);
                e.getPlayer().getInventory().setItemInOffHand(item2);
            }, 3L, (Entity)e.getPlayer());
        }
    }
    
    @EventHandler
    public void onPortal(final PortalCreateEvent event) {
        if (Protections.PreventBedrockDestruction.isEnabled(event.getWorld())) {
            for (final BlockState b : event.getBlocks()) {
                if (fListener.getUnbreakable().contains(b.getType())) {
                    this.LOGGER.info("Portal tried to break an unbreakable block: {}", (Object)b.getType().name());
                    event.setCancelled(true);
                    break;
                }
                if (b.getY() > b.getWorld().getMaxHeight()) {
                    event.setCancelled(true);
                    break;
                }
            }
        }
    }
    
    @EventHandler
    public void onPearlHit(final ProjectileHitEvent e) {
        if (Protections.PreventPearlGlassPhasing.isEnabled(e.getEntity().getLocation())) {
            if (!(e.getEntity() instanceof EnderPearl) || e.getHitBlock() == null || !(e.getEntity().getShooter() instanceof Player) || e.getHitBlockFace() != BlockFace.UP) {
                return;
            }
            for (final BlockFace face : Listener114.faces) {
                final Block next = e.getHitBlock().getRelative(face);
                final Block above = next.getRelative(BlockFace.UP);
                final Player p = (Player)e.getEntity().getShooter();
                if (!fListener.getAirBlocks().contains(above.getType())) {
                    if (fListener.getInstance().getGlassBlocks().contains(above.getType())) {
                        final Location l = e.getHitBlock().getRelative(e.getHitBlockFace()).getLocation().add(0.5, 0.5, 0.5);
                        fListener.getInstance().getTeleGlitch().put(p.getUniqueId(), l);
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onItemSwitch(final PlayerItemHeldEvent e) {
        if (!Protections.PreventFoodDupe.isEnabled(e.getPlayer())) {
            return;
        }
        final ItemStack item1 = e.getPlayer().getInventory().getItem(e.getPreviousSlot());
        final ItemStack item2 = e.getPlayer().getInventory().getItem(e.getNewSlot());
        if (item1 == null || item2 == null) {
            return;
        }
        if (this.consumables.contains(item1.getType()) && this.consumables.contains(item2.getType()) && item1.getType() == item2.getType()) {
            if (item1.getAmount() == 1 && item2.getAmount() == 1) {
                return;
            }
            int tSlot = e.getNewSlot();
            ItemStack tFood = e.getPlayer().getInventory().getItem(tSlot);
            if (tFood == null) {
                tSlot = e.getPreviousSlot();
                tFood = e.getPlayer().getInventory().getItem(tSlot);
            }
            final int slot = tSlot;
            final ItemStack food = tFood;
            e.getPlayer().getInventory().setItem(slot, new ItemStack(Material.AIR));
            Scheduler.runTaskLater((Plugin)IllegalStack.getPlugin(), () -> e.getPlayer().getInventory().setItem(slot, food), 3L, (Entity)e.getPlayer());
        }
    }
    
    @EventHandler
    public void onProjectileLaunch(final ProjectileLaunchEvent e) {
        if (Protections.PreventProjectileExploit2.isEnabled(e.getEntity().getLocation())) {
            if (e.getEntity() instanceof FishHook) {
                return;
            }
            fTimer.trackProjectile(e.getEntity());
        }
    }
    
    @EventHandler
    public void onFallingBlockSpawn(final EntitySpawnEvent e) {
        if (e.getEntity() instanceof Projectile && Protections.PreventProjectileExploit2.isEnabled(e.getEntity().getLocation())) {
            fTimer.trackProjectile((Projectile)e.getEntity());
        }
        if (!(e.getEntity() instanceof FallingBlock) || !Protections.PreventVibratingBlocks.isEnabled(e.getLocation())) {
            return;
        }
        fTimer.trackBlock((FallingBlock)e.getEntity());
    }
    
    static {
        faces = new BlockFace[] { BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH };
    }
}
