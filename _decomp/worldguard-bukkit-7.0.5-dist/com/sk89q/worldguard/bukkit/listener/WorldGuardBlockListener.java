// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.Location;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.block.BlockSpreadEvent;
import org.bukkit.entity.Snowman;
import org.bukkit.event.block.EntityBlockFormEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.block.BlockRedstoneEvent;
import com.sk89q.worldguard.util.SpongeUtil;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import org.bukkit.event.block.BlockBurnEvent;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import org.bukkit.command.CommandSender;
import org.bukkit.event.block.BlockIgniteEvent;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.Material;
import com.sk89q.worldguard.bukkit.util.Materials;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.config.WorldConfiguration;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardBlockListener implements Listener
{
    private WorldGuardPlugin plugin;
    
    public WorldGuardBlockListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    private WorldConfiguration getWorldConfig(final World world) {
        return WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(world));
    }
    
    private WorldConfiguration getWorldConfig(final Player player) {
        return this.getWorldConfig(player.getWorld());
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockBreak(final BlockBreakEvent event) {
        final Player player = event.getPlayer();
        final WorldConfiguration wcfg = this.getWorldConfig(player);
        if (!wcfg.itemDurability) {
            final ItemStack held = player.getInventory().getItemInMainHand();
            final ItemMeta meta = held.getItemMeta();
            if (meta != null) {
                ((Damageable)meta).setDamage(0);
                held.setItemMeta(meta);
                player.getInventory().setItemInMainHand(held);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockFromTo(final BlockFromToEvent event) {
        final World world = event.getBlock().getWorld();
        final Block blockFrom = event.getBlock();
        final Block blockTo = event.getToBlock();
        final Material fromType = blockFrom.getType();
        final boolean isWater = Materials.isWater(fromType);
        final boolean isLava = fromType == Material.LAVA;
        final boolean isAir = fromType == Material.AIR;
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.simulateSponge && isWater) {
            final int ox = blockTo.getX();
            final int oy = blockTo.getY();
            final int oz = blockTo.getZ();
            for (int cx = -wcfg.spongeRadius; cx <= wcfg.spongeRadius; ++cx) {
                for (int cy = -wcfg.spongeRadius; cy <= wcfg.spongeRadius; ++cy) {
                    for (int cz = -wcfg.spongeRadius; cz <= wcfg.spongeRadius; ++cz) {
                        final Block sponge = world.getBlockAt(ox + cx, oy + cy, oz + cz);
                        if (sponge.getType() == Material.SPONGE && (!wcfg.redstoneSponges || !sponge.isBlockIndirectlyPowered())) {
                            event.setCancelled(true);
                            return;
                        }
                    }
                }
            }
        }
        if (!wcfg.preventWaterDamage.isEmpty()) {
            final Material targetId = blockTo.getType();
            if ((isAir || isWater) && wcfg.preventWaterDamage.contains(BukkitAdapter.asBlockType(targetId).getId())) {
                event.setCancelled(true);
                return;
            }
        }
        if (!wcfg.allowedLavaSpreadOver.isEmpty() && isLava) {
            final Material targetId = blockTo.getRelative(0, -1, 0).getType();
            if (!wcfg.allowedLavaSpreadOver.contains(BukkitAdapter.asBlockType(targetId).getId())) {
                event.setCancelled(true);
                return;
            }
        }
        if (wcfg.highFreqFlags && (isWater || blockFrom.getBlockData() instanceof Waterlogged) && WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(blockFrom.getLocation()), (RegionAssociable)null, Flags.WATER_FLOW) == StateFlag.State.DENY) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.highFreqFlags && isLava && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(blockFrom.getLocation()), (RegionAssociable)null, Flags.LAVA_FLOW))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockIgnite(final BlockIgniteEvent event) {
        final BlockIgniteEvent.IgniteCause cause = event.getCause();
        final Block block = event.getBlock();
        final World world = block.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(world);
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final boolean isFireSpread = cause == BlockIgniteEvent.IgniteCause.SPREAD;
        if (wcfg.preventLightningFire && cause == BlockIgniteEvent.IgniteCause.LIGHTNING) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.preventLavaFire && cause == BlockIgniteEvent.IgniteCause.LAVA) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.disableFireSpread && isFireSpread) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.blockLighter && (cause == BlockIgniteEvent.IgniteCause.FLINT_AND_STEEL || cause == BlockIgniteEvent.IgniteCause.FIREBALL) && event.getPlayer() != null && !this.plugin.hasPermission((CommandSender)event.getPlayer(), "worldguard.override.lighter")) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.fireSpreadDisableToggle && isFireSpread) {
            event.setCancelled(true);
            return;
        }
        if (!wcfg.disableFireSpreadBlocks.isEmpty() && isFireSpread) {
            final int x = block.getX();
            final int y = block.getY();
            final int z = block.getZ();
            if (wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(world.getBlockAt(x, y - 1, z).getType()).getId()) || wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(world.getBlockAt(x + 1, y, z).getType()).getId()) || wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(world.getBlockAt(x - 1, y, z).getType()).getId()) || wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(world.getBlockAt(x, y, z - 1).getType()).getId()) || wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(world.getBlockAt(x, y, z + 1).getType()).getId())) {
                event.setCancelled(true);
                return;
            }
        }
        if (wcfg.useRegions) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(block.getLocation()));
            if (wcfg.highFreqFlags && isFireSpread && !set.testState(null, Flags.FIRE_SPREAD)) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.highFreqFlags && cause == BlockIgniteEvent.IgniteCause.LAVA && !set.testState(null, Flags.LAVA_FIRE)) {
                event.setCancelled(true);
                return;
            }
            if (cause == BlockIgniteEvent.IgniteCause.FIREBALL && event.getPlayer() == null && !set.testState(null, Flags.GHAST_FIREBALL)) {
                event.setCancelled(true);
                return;
            }
            if (cause == BlockIgniteEvent.IgniteCause.LIGHTNING && !set.testState(null, Flags.LIGHTNING)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockBurn(final BlockBurnEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.disableFireSpread) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.fireSpreadDisableToggle) {
            final Block block = event.getBlock();
            event.setCancelled(true);
            this.checkAndDestroyFireAround(block.getWorld(), block.getX(), block.getY(), block.getZ());
            return;
        }
        if (!wcfg.disableFireSpreadBlocks.isEmpty()) {
            final Block block = event.getBlock();
            if (wcfg.disableFireSpreadBlocks.contains(BukkitAdapter.asBlockType(block.getType()).getId())) {
                event.setCancelled(true);
                this.checkAndDestroyFireAround(block.getWorld(), block.getX(), block.getY(), block.getZ());
                return;
            }
        }
        if (wcfg.isChestProtected(BukkitAdapter.adapt(event.getBlock().getLocation()))) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.useRegions) {
            final Block block = event.getBlock();
            final int x = block.getX();
            final int y = block.getY();
            final int z = block.getZ();
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(block.getLocation()));
            if (!set.testState(null, Flags.FIRE_SPREAD)) {
                this.checkAndDestroyFireAround(block.getWorld(), x, y, z);
                event.setCancelled(true);
            }
        }
    }
    
    private void checkAndDestroyFireAround(final World world, final int x, final int y, final int z) {
        this.checkAndDestroyFire(world, x, y, z + 1);
        this.checkAndDestroyFire(world, x, y, z - 1);
        this.checkAndDestroyFire(world, x, y + 1, z);
        this.checkAndDestroyFire(world, x, y - 1, z);
        this.checkAndDestroyFire(world, x + 1, y, z);
        this.checkAndDestroyFire(world, x - 1, y, z);
    }
    
    private void checkAndDestroyFire(final World world, final int x, final int y, final int z) {
        if (Materials.isFire(world.getBlockAt(x, y, z).getType())) {
            world.getBlockAt(x, y, z).setType(Material.AIR);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockPhysics(final BlockPhysicsEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final Material id = event.getBlock().getType();
        if (id == Material.GRAVEL && wcfg.noPhysicsGravel) {
            event.setCancelled(true);
            return;
        }
        if (id == Material.SAND && wcfg.noPhysicsSand) {
            event.setCancelled(true);
            return;
        }
        if (id == Material.NETHER_PORTAL && wcfg.allowPortalAnywhere) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.ropeLadders && event.getBlock().getType() == Material.LADDER && event.getBlock().getRelative(0, 1, 0).getType() == Material.LADDER) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockPlace(final BlockPlaceEvent event) {
        final Block target = event.getBlock();
        final World world = target.getWorld();
        final WorldConfiguration wcfg = this.getWorldConfig(world);
        if (wcfg.simulateSponge && target.getType() == Material.SPONGE) {
            if (wcfg.redstoneSponges && target.isBlockIndirectlyPowered()) {
                return;
            }
            final int ox = target.getX();
            final int oy = target.getY();
            final int oz = target.getZ();
            SpongeUtil.clearSpongeWater(BukkitAdapter.adapt(world), ox, oy, oz);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockRedstoneChange(final BlockRedstoneEvent event) {
        final Block blockTo = event.getBlock();
        final World world = blockTo.getWorld();
        final WorldConfiguration wcfg = this.getWorldConfig(world);
        if (wcfg.simulateSponge && wcfg.redstoneSponges) {
            final int ox = blockTo.getX();
            final int oy = blockTo.getY();
            final int oz = blockTo.getZ();
            for (int cx = -1; cx <= 1; ++cx) {
                for (int cy = -1; cy <= 1; ++cy) {
                    for (int cz = -1; cz <= 1; ++cz) {
                        final Block sponge = world.getBlockAt(ox + cx, oy + cy, oz + cz);
                        if (sponge.getType() == Material.SPONGE && sponge.isBlockIndirectlyPowered()) {
                            SpongeUtil.clearSpongeWater(BukkitAdapter.adapt(world), ox + cx, oy + cy, oz + cz);
                        }
                        else if (sponge.getType() == Material.SPONGE && !sponge.isBlockIndirectlyPowered()) {
                            SpongeUtil.addSpongeWater(BukkitAdapter.adapt(world), ox + cx, oy + cy, oz + cz);
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onLeavesDecay(final LeavesDecayEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.disableLeafDecay) {
            event.setCancelled(true);
            return;
        }
        if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.LEAF_DECAY))) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockForm(final BlockFormEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final Material type = event.getNewState().getType();
        if (!(event instanceof EntityBlockFormEvent)) {
            if (type == Material.ICE) {
                if (wcfg.disableIceFormation) {
                    event.setCancelled(true);
                    return;
                }
                if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.ICE_FORM))) {
                    event.setCancelled(true);
                    return;
                }
            }
            if (type == Material.SNOW) {
                if (wcfg.disableSnowFormation) {
                    event.setCancelled(true);
                    return;
                }
                if (!wcfg.allowedSnowFallOver.isEmpty()) {
                    final Material targetId = event.getBlock().getRelative(0, -1, 0).getType();
                    if (!wcfg.allowedSnowFallOver.contains(BukkitAdapter.asBlockType(targetId).getId())) {
                        event.setCancelled(true);
                        return;
                    }
                }
                if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.SNOW_FALL))) {
                    event.setCancelled(true);
                }
            }
            return;
        }
        if (((EntityBlockFormEvent)event).getEntity() instanceof Snowman && wcfg.disableSnowmanTrails) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockSpread(final BlockSpreadEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final Material newType = event.getNewState().getType();
        if (Materials.isMushroom(newType)) {
            if (wcfg.disableMushroomSpread) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.MUSHROOMS))) {
                event.setCancelled(true);
                return;
            }
        }
        if (newType == Material.GRASS_BLOCK) {
            if (wcfg.disableGrassGrowth) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.GRASS_SPREAD))) {
                event.setCancelled(true);
                return;
            }
        }
        if (newType == Material.MYCELIUM) {
            if (wcfg.disableMyceliumSpread) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.MYCELIUM_SPREAD))) {
                event.setCancelled(true);
                return;
            }
        }
        if (Materials.isVine(newType)) {
            if (wcfg.disableVineGrowth) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.VINE_GROWTH))) {
                event.setCancelled(true);
                return;
            }
        }
        this.handleGrow((Cancellable)event, event.getBlock().getLocation(), newType);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockGrow(final BlockGrowEvent event) {
        final Location loc = event.getBlock().getLocation();
        final Material type = event.getNewState().getType();
        this.handleGrow((Cancellable)event, loc, type);
    }
    
    private void handleGrow(final Cancellable event, final Location loc, final Material type) {
        final WorldConfiguration wcfg = this.getWorldConfig(loc.getWorld());
        if (Materials.isCrop(type)) {
            if (wcfg.disableCropGrowth) {
                event.setCancelled(false);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(loc), (RegionAssociable)null, Flags.CROP_GROWTH))) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockFade(final BlockFadeEvent event) {
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (event.getBlock().getType() == Material.ICE) {
            if (wcfg.disableIceMelting) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.ICE_MELT))) {
                event.setCancelled(true);
            }
        }
        else if (event.getBlock().getType() == Material.FROSTED_ICE) {
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.FROSTED_ICE_MELT))) {
                event.setCancelled(true);
            }
        }
        else if (event.getBlock().getType() == Material.SNOW) {
            if (wcfg.disableSnowMelting) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.SNOW_MELT))) {
                event.setCancelled(true);
            }
        }
        else if (event.getBlock().getType() == Material.FARMLAND) {
            if (wcfg.disableSoilDehydration) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.SOIL_DRY))) {
                event.setCancelled(true);
            }
        }
        else if (Materials.isCoral(event.getBlock().getType())) {
            if (wcfg.disableCoralBlockFade) {
                event.setCancelled(true);
                return;
            }
            if (wcfg.useRegions && !StateFlag.test(WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().queryState(BukkitAdapter.adapt(event.getBlock().getLocation()), (RegionAssociable)null, Flags.CORAL_FADE))) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockExplode(final BlockExplodeEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        if (cfg.activityHaltToggle) {
            event.setCancelled(true);
            return;
        }
        final WorldConfiguration wcfg = this.getWorldConfig(event.getBlock().getWorld());
        if (wcfg.blockOtherExplosions) {
            event.setCancelled(true);
        }
    }
}
