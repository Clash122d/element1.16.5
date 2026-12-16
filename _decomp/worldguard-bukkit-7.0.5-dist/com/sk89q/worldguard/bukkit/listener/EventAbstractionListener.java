// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.inventory.Inventory;
import org.bukkit.Effect;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.block.Chest;
import org.bukkit.block.DoubleChest;
import javax.annotation.Nullable;
import org.bukkit.event.block.CauldronLevelChangeEvent;
import org.bukkit.event.player.PlayerTakeLecternBookEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.entity.AreaEffectCloudApplyEvent;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.event.entity.LingeringPotionSplashEvent;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.Dispenser;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.potion.PotionEffect;
import org.bukkit.event.entity.PotionSplashEvent;
import com.sk89q.worldguard.bukkit.listener.debounce.legacy.AbstractEventDebounce;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.minecart.HopperMinecart;
import org.bukkit.block.Hopper;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.vehicle.VehicleDamageEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerShearEntityEvent;
import org.bukkit.event.entity.EntityTameEvent;
import org.bukkit.event.player.PlayerUnleashEntityEvent;
import org.bukkit.event.entity.EntityUnleashEvent;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Firework;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.World;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.GameMode;
import org.bukkit.event.entity.ExpBottleEvent;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.UseEntityEvent;
import com.sk89q.worldguard.bukkit.util.Entities;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.block.BlockExpEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.entity.Painting;
import org.bukkit.entity.ItemFrame;
import com.sk89q.worldguard.bukkit.event.entity.DestroyEntityEvent;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import com.sk89q.worldguard.config.WorldConfiguration;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockFertilizeEvent;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.block.EntityBlockFormEvent;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import com.sk89q.worldguard.bukkit.util.Blocks;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import com.sk89q.worldguard.bukkit.event.block.UseBlockEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.entity.Creeper;
import org.bukkit.event.entity.EntityExplodeEvent;
import com.sk89q.worldguard.protection.flags.Flags;
import org.bukkit.entity.Item;
import org.bukkit.metadata.Metadatable;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.bukkit.event.entity.SpawnEntityEvent;
import org.bukkit.util.Vector;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.world.StructureGrowEvent;
import com.sk89q.worldguard.bukkit.util.Materials;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.BlockBurnEvent;
import com.sk89q.worldguard.bukkit.event.inventory.UseItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.block.Block;
import com.sk89q.worldguard.bukkit.event.block.PlaceBlockEvent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.block.BlockState;
import java.util.List;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Cancellable;
import com.sk89q.worldguard.bukkit.util.Events;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.event.block.BreakBlockEvent;
import com.sk89q.worldguard.bukkit.cause.Cause;
import org.bukkit.event.block.BlockBreakEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.bukkit.listener.debounce.BlockPistonExtendKey;
import com.sk89q.worldguard.bukkit.listener.debounce.BlockPistonRetractKey;
import com.sk89q.worldguard.bukkit.listener.debounce.EventDebounce;
import com.sk89q.worldguard.bukkit.listener.debounce.legacy.InventoryMoveItemEventDebounce;
import com.sk89q.worldguard.bukkit.listener.debounce.legacy.EntityEntityEventDebounce;
import com.sk89q.worldguard.bukkit.listener.debounce.legacy.BlockEntityEventDebounce;

public class EventAbstractionListener extends AbstractListener
{
    private final BlockEntityEventDebounce interactDebounce;
    private final EntityEntityEventDebounce pickupDebounce;
    private final BlockEntityEventDebounce entityBreakBlockDebounce;
    private final InventoryMoveItemEventDebounce moveItemDebounce;
    private final EventDebounce<BlockPistonRetractKey> pistonRetractDebounce;
    private final EventDebounce<BlockPistonExtendKey> pistonExtendDebounce;
    private static final boolean HAS_SNAPSHOT_INVHOLDER;
    
    public EventAbstractionListener(final WorldGuardPlugin plugin) {
        super(plugin);
        this.interactDebounce = new BlockEntityEventDebounce(10000);
        this.pickupDebounce = new EntityEntityEventDebounce(10000);
        this.entityBreakBlockDebounce = new BlockEntityEventDebounce(10000);
        this.moveItemDebounce = new InventoryMoveItemEventDebounce(30000);
        this.pistonRetractDebounce = EventDebounce.create(5000);
        this.pistonExtendDebounce = EventDebounce.create(5000);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockBreak(final BlockBreakEvent event) {
        Events.fireToCancel((Cancellable)event, new BreakBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getBlock()));
        if (event.isCancelled()) {
            playDenyEffect(event.getPlayer(), event.getBlock().getLocation().add(0.5, 1.0, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockMultiPlace(final BlockMultiPlaceEvent event) {
        final List<Block> placed = (List<Block>)event.getReplacedBlockStates().stream().map(BlockState::getBlock).collect(Collectors.toList());
        final int origAmt = placed.size();
        final PlaceBlockEvent delegateEvent = new PlaceBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getBlock().getWorld(), placed, event.getBlockPlaced().getType());
        Events.fireToCancel((Cancellable)event, delegateEvent);
        if (origAmt != placed.size()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockPlace(final BlockPlaceEvent event) {
        if (event instanceof BlockMultiPlaceEvent) {
            return;
        }
        final BlockState previousState = event.getBlockReplacedState();
        if (previousState.getType() != Material.AIR && previousState.getType() != event.getBlockReplacedState().getType()) {
            Events.fireToCancel((Cancellable)event, new BreakBlockEvent((Event)event, Cause.create(event.getPlayer()), previousState.getLocation(), previousState.getType()));
        }
        if (!event.isCancelled()) {
            final ItemStack itemStack = new ItemStack(event.getBlockPlaced().getType(), 1);
            Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(event.getPlayer()), event.getPlayer().getWorld(), itemStack));
        }
        if (!event.isCancelled()) {
            Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getBlock()));
        }
        if (event.isCancelled()) {
            playDenyEffect(event.getPlayer(), event.getBlockPlaced().getLocation().add(0.5, 0.5, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockBurn(final BlockBurnEvent event) {
        final Block target = event.getBlock();
        final Block[] adjacent = { target.getRelative(BlockFace.NORTH), target.getRelative(BlockFace.SOUTH), target.getRelative(BlockFace.WEST), target.getRelative(BlockFace.EAST), target.getRelative(BlockFace.UP), target.getRelative(BlockFace.DOWN) };
        int found = 0;
        boolean allowed = false;
        for (final Block source : adjacent) {
            if (Materials.isFire(source.getType())) {
                ++found;
                if (Events.fireAndTestCancel(new BreakBlockEvent((Event)event, Cause.create(source), target))) {
                    source.setType(Material.AIR);
                }
                else {
                    allowed = true;
                }
            }
        }
        if (found > 0 && !allowed) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onStructureGrowEvent(final StructureGrowEvent event) {
        final int originalCount = event.getBlocks().size();
        final Player player = event.getPlayer();
        Events.fireBulkEventToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, Cause.create((player == null) ? event.getLocation().getBlock() : player), event.getLocation().getWorld(), event.getBlocks()));
        if (!event.isCancelled() && event.getBlocks().size() != originalCount) {
            event.getLocation().getBlock().setType(Material.AIR);
        }
    }
    
    private void handleFallingBlock(final EntityChangeBlockEvent event, final boolean dropItem) {
        final Entity entity = event.getEntity();
        final Block block = event.getBlock();
        if (entity instanceof FallingBlock) {
            try {
                if (dropItem) {
                    final FallingBlock fallingBlock = (FallingBlock)entity;
                    if (!fallingBlock.getDropItem()) {
                        return;
                    }
                    final Material material = fallingBlock.getBlockData().getMaterial();
                    if (!material.isItem()) {
                        return;
                    }
                    final ItemStack itemStack = new ItemStack(material, 1);
                    final Item item = block.getWorld().dropItem(fallingBlock.getLocation(), itemStack);
                    item.setVelocity(new Vector());
                    if (Events.fireAndTestCancel(new SpawnEntityEvent((Event)event, Cause.create(block, entity), (Entity)item))) {
                        item.remove();
                    }
                }
            }
            finally {
                Cause.untrackParentCause((Metadatable)entity);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityChangeBlock(final EntityChangeBlockEvent event) {
        final Block block = event.getBlock();
        final Entity entity = event.getEntity();
        final Material toType = event.getTo();
        final Material fromType = block.getType();
        final Cause cause = Cause.create(entity);
        if (toType != Material.AIR && fromType != Material.AIR) {
            final boolean trample = fromType == Material.FARMLAND && toType == Material.DIRT;
            final BreakBlockEvent breakDelagate = new BreakBlockEvent((Event)event, cause, block);
            if (trample) {
                breakDelagate.setSilent(true);
                breakDelagate.getRelevantFlags().add(Flags.TRAMPLE_BLOCKS);
            }
            else if (fromType == Material.REDSTONE_ORE) {
                breakDelagate.setSilent(true);
            }
            boolean denied;
            if (!(denied = Events.fireToCancel((Cancellable)event, breakDelagate))) {
                final PlaceBlockEvent placeDelegate = new PlaceBlockEvent((Event)event, cause, block.getLocation(), toType);
                if (trample) {
                    placeDelegate.setSilent(true);
                    placeDelegate.getRelevantFlags().add(Flags.TRAMPLE_BLOCKS);
                }
                else if (fromType == Material.REDSTONE_ORE) {
                    placeDelegate.setSilent(true);
                }
                denied = Events.fireToCancel((Cancellable)event, placeDelegate);
            }
            if (denied && entity instanceof Player) {
                playDenyEffect((Player)entity, block.getLocation());
            }
            this.handleFallingBlock(event, denied);
        }
        else if (toType == Material.AIR) {
            if (entity instanceof FallingBlock) {
                Cause.trackParentCause((Metadatable)entity, block);
                Events.fireToCancel((Cancellable)event, new SpawnEntityEvent((Event)event, Cause.create(block), entity));
            }
            else {
                this.entityBreakBlockDebounce.debounce(block, event.getEntity(), (Cancellable)event, new BreakBlockEvent((Event)event, cause, block));
            }
        }
        else {
            final boolean denied2 = Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, block.getLocation(), toType));
            this.handleFallingBlock(event, denied2);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityExplode(final EntityExplodeEvent event) {
        final Entity entity = event.getEntity();
        Events.fireBulkEventToCancel((Cancellable)event, new BreakBlockEvent((Event)event, Cause.create(entity), event.getLocation().getWorld(), event.blockList(), Material.AIR));
        if (entity instanceof Creeper) {
            Cause.untrackParentCause((Metadatable)entity);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockPistonRetract(final BlockPistonRetractEvent event) {
        if (event.isSticky()) {
            final EventDebounce.Entry entry = this.pistonRetractDebounce.getIfNotPresent(new BlockPistonRetractKey(event), (Cancellable)event);
            if (entry != null) {
                final Block piston = event.getBlock();
                final Cause cause = Cause.create(piston);
                final BlockFace direction = event.getDirection();
                final ArrayList<Block> blocks = new ArrayList<Block>(event.getBlocks());
                final int originalSize = blocks.size();
                Events.fireBulkEventToCancel((Cancellable)event, new BreakBlockEvent((Event)event, cause, event.getBlock().getWorld(), blocks, Material.AIR));
                if (originalSize != blocks.size()) {
                    event.setCancelled(true);
                    return;
                }
                for (final Block b : blocks) {
                    final Location loc = b.getRelative(direction).getLocation();
                    Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, loc, b.getType()));
                }
                entry.setCancelled(event.isCancelled());
                if (event.isCancelled()) {
                    playDenyEffect(piston.getLocation().add(0.5, 1.0, 0.5));
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockPistonExtend(final BlockPistonExtendEvent event) {
        final EventDebounce.Entry entry = this.pistonExtendDebounce.getIfNotPresent(new BlockPistonExtendKey(event), (Cancellable)event);
        if (entry != null) {
            final Cause cause = Cause.create(event.getBlock());
            final List<Block> blocks = new ArrayList<Block>(event.getBlocks());
            final int originalLength = blocks.size();
            Events.fireBulkEventToCancel((Cancellable)event, new BreakBlockEvent((Event)event, cause, event.getBlock().getWorld(), blocks, Material.AIR));
            if (originalLength != blocks.size()) {
                event.setCancelled(true);
                return;
            }
            final BlockFace dir = event.getDirection();
            for (int i = 0; i < blocks.size(); ++i) {
                final Block existing = blocks.get(i);
                if (existing.getPistonMoveReaction() == PistonMoveReaction.MOVE || existing.getPistonMoveReaction() == PistonMoveReaction.PUSH_ONLY || existing.getType() == Material.PISTON || existing.getType() == Material.STICKY_PISTON) {
                    blocks.set(i, existing.getRelative(dir));
                }
            }
            Events.fireBulkEventToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, event.getBlock().getWorld(), blocks, Material.STONE));
            if (blocks.size() != originalLength) {
                event.setCancelled(true);
            }
            entry.setCancelled(event.isCancelled());
            if (event.isCancelled()) {
                playDenyEffect(event.getBlock().getLocation().add(0.5, 1.0, 0.5));
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockDamage(final BlockDamageEvent event) {
        final Block target = event.getBlock();
        if (target.getType() == Material.CAKE) {
            Events.fireToCancel((Cancellable)event, new UseBlockEvent((Event)event, Cause.create(event.getPlayer()), target));
        }
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final ItemStack item = event.getItem();
        final Block clicked = event.getClickedBlock();
        final Cause cause = Cause.create(player);
        Block placed;
        final boolean hasItemInteraction;
        final boolean modifiesWorld;
        switch (event.getAction()) {
            case PHYSICAL: {
                if (event.useInteractedBlock() == Event.Result.DENY) {
                    break;
                }
                if (clicked.getType() == Material.FARMLAND || clicked.getType() == Material.TURTLE_EGG) {
                    final BreakBlockEvent breakDelagate = new BreakBlockEvent((Event)event, cause, clicked);
                    breakDelagate.setSilent(true);
                    breakDelagate.getRelevantFlags().add(Flags.TRAMPLE_BLOCKS);
                    boolean denied;
                    if (!(denied = Events.fireToCancel((Cancellable)event, breakDelagate))) {
                        final PlaceBlockEvent placeDelegate = new PlaceBlockEvent((Event)event, cause, clicked.getLocation(), (clicked.getType() == Material.FARMLAND) ? Material.DIRT : clicked.getType());
                        placeDelegate.setSilent(true);
                        placeDelegate.getRelevantFlags().add(Flags.TRAMPLE_BLOCKS);
                        denied = Events.fireToCancel((Cancellable)event, placeDelegate);
                    }
                    if (denied) {
                        playDenyEffect(player, clicked.getLocation());
                    }
                    return;
                }
                final DelegateEvent firedEvent = new UseBlockEvent((Event)event, cause, clicked).setAllowed(hasInteractBypass(clicked));
                if (clicked.getType() == Material.REDSTONE_ORE) {
                    firedEvent.setSilent(true);
                }
                this.interactDebounce.debounce(clicked, (Entity)event.getPlayer(), (Cancellable)event, firedEvent);
                if (event.useInteractedBlock() == Event.Result.DENY) {
                    playDenyEffect(player, clicked.getLocation().add(0.0, 1.0, 0.0));
                }
                break;
            }
            case RIGHT_CLICK_BLOCK: {
                if (event.useInteractedBlock() != Event.Result.DENY) {
                    placed = clicked.getRelative(event.getBlockFace());
                    handleBlockRightClick(event, Cause.create(event.getPlayer()), item, clicked, placed);
                }
            }
            case LEFT_CLICK_BLOCK:
                Label_0743: {
                    if (event.useInteractedBlock() == Event.Result.DENY) {
                        break Label_0743;
                    }
                    placed = clicked.getRelative(event.getBlockFace());
                    hasItemInteraction = (item != null && isItemAppliedToBlock(item, clicked) && event.getAction() == Action.RIGHT_CLICK_BLOCK);
                    modifiesWorld = (hasItemInteraction || isBlockModifiedOnClick(clicked, event.getAction() == Action.RIGHT_CLICK_BLOCK));
                    if (Events.fireAndTestCancel(new UseBlockEvent((Event)event, cause, clicked).setAllowed(!modifiesWorld))) {
                        event.setUseInteractedBlock(Event.Result.DENY);
                    }
                    for (final Block connected : Blocks.getConnected(clicked)) {
                        if (Events.fireAndTestCancel(new UseBlockEvent((Event)event, Cause.create(event.getPlayer()), connected).setAllowed(!modifiesWorld))) {
                            event.setUseInteractedBlock(Event.Result.DENY);
                            break;
                        }
                    }
                    if (hasItemInteraction && Events.fireAndTestCancel(new PlaceBlockEvent((Event)event, cause, clicked.getLocation(), clicked.getType()))) {
                        event.setUseItemInHand(Event.Result.DENY);
                        event.setUseInteractedBlock(Event.Result.DENY);
                    }
                    if (event.getAction() == Action.LEFT_CLICK_BLOCK && Materials.isFire(placed.getType()) && Events.fireAndTestCancel(new BreakBlockEvent((Event)event, Cause.create(event.getPlayer()), placed))) {
                        event.setUseInteractedBlock(Event.Result.DENY);
                        break;
                    }
                    if (event.isCancelled()) {
                        playDenyEffect(event.getPlayer(), clicked.getLocation().add(0.5, 1.0, 0.5));
                    }
                    break Label_0743;
                }
            case LEFT_CLICK_AIR:
            case RIGHT_CLICK_AIR: {
                if (event.useItemInHand() != Event.Result.DENY && item != null && !item.getType().isBlock() && Events.fireAndTestCancel(new UseItemEvent((Event)event, cause, player.getWorld(), item))) {
                    event.setUseItemInHand(Event.Result.DENY);
                }
                if (item != null && ((BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(player.getWorld()))).blockUseAtFeet.test(item) && Events.fireAndTestCancel(new UseBlockEvent((Event)event, cause, player.getLocation().getBlock()))) {
                    event.setUseInteractedBlock(Event.Result.DENY);
                    break;
                }
                break;
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityBlockForm(final EntityBlockFormEvent event) {
        this.entityBreakBlockDebounce.debounce(event.getBlock(), event.getEntity(), (Cancellable)event, new PlaceBlockEvent((Event)event, Cause.create(event.getEntity()), event.getBlock().getLocation(), event.getNewState().getType()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityInteract(final EntityInteractEvent event) {
        this.interactDebounce.debounce(event.getBlock(), event.getEntity(), (Cancellable)event, new UseBlockEvent((Event)event, Cause.create(event.getEntity()), event.getBlock()).setAllowed(hasInteractBypass(event.getBlock())));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockFertilize(final BlockFertilizeEvent event) {
        if (event.getBlocks().isEmpty()) {
            return;
        }
        final Cause cause = Cause.create(event.getPlayer(), event.getBlock());
        Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, event.getBlock().getWorld(), event.getBlocks()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockIgnite(final BlockIgniteEvent event) {
        final Block block = event.getBlock();
        Cause cause;
        if (event.getPlayer() != null) {
            cause = Cause.create(event.getPlayer());
        }
        else if (event.getIgnitingEntity() != null) {
            cause = Cause.create(event.getIgnitingEntity());
        }
        else if (event.getIgnitingBlock() != null) {
            cause = Cause.create(event.getIgnitingBlock());
        }
        else {
            cause = Cause.unknown();
        }
        Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, block.getLocation(), Material.FIRE));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSignChange(final SignChangeEvent event) {
        Events.fireToCancel((Cancellable)event, new UseBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getBlock()));
        if (event.isCancelled()) {
            playDenyEffect(event.getPlayer(), event.getBlock().getLocation().add(0.5, 0.5, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBedEnter(final PlayerBedEnterEvent event) {
        Events.fireToCancel((Cancellable)event, new UseBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getBed()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerBucketEmpty(final PlayerBucketEmptyEvent event) {
        final Player player = event.getPlayer();
        final Block blockClicked = event.getBlockClicked();
        Block blockAffected;
        if (blockClicked.getBlockData() instanceof Waterlogged) {
            blockAffected = blockClicked;
        }
        else {
            blockAffected = blockClicked.getRelative(event.getBlockFace());
        }
        boolean allowed = false;
        if (event.getBucket() == Material.MILK_BUCKET) {
            allowed = true;
        }
        final ItemStack item = new ItemStack(event.getBucket(), 1);
        final Material blockMaterial = Materials.getBucketBlockMaterial(event.getBucket());
        Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, Cause.create(player), blockAffected.getLocation(), blockMaterial).setAllowed(allowed));
        Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(player), player.getWorld(), item).setAllowed(allowed));
        if (event.isCancelled()) {
            playDenyEffect(event.getPlayer(), blockAffected.getLocation().add(0.5, 0.5, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerBucketFill(final PlayerBucketFillEvent event) {
        final Player player = event.getPlayer();
        final Block blockAffected = event.getBlockClicked().getRelative(event.getBlockFace());
        boolean allowed = false;
        if (event.getItemStack().getType() == Material.MILK_BUCKET) {
            allowed = true;
        }
        final ItemStack item = new ItemStack(event.getBucket(), 1);
        Events.fireToCancel((Cancellable)event, new BreakBlockEvent((Event)event, Cause.create(player), blockAffected).setAllowed(allowed));
        Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(player), player.getWorld(), item).setAllowed(allowed));
        if (event.isCancelled()) {
            playDenyEffect(event.getPlayer(), blockAffected.getLocation().add(0.5, 0.5, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockFromTo(final BlockFromToEvent event) {
        final WorldConfiguration config = AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getBlock().getWorld()));
        if (!config.useRegions || (!config.highFreqFlags && !config.checkLiquidFlow)) {
            return;
        }
        final Block from = event.getBlock();
        final Block to = event.getToBlock();
        final Material fromType = from.getType();
        final Material toType = to.getType();
        if (Materials.isLiquid(fromType) && toType.isSolid()) {
            return;
        }
        if ((Materials.isWater(fromType) && Materials.isWater(toType)) || (Materials.isLava(fromType) && Materials.isLava(toType))) {
            return;
        }
        final Cause cause = Cause.create(from);
        Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, to.getLocation(), from.getType()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCreatureSpawn(final CreatureSpawnEvent event) {
        switch (event.getSpawnReason()) {
            case DISPENSE_EGG:
            case EGG:
            case SPAWNER_EGG: {
                if (AbstractListener.getWorldConfig(BukkitAdapter.adapt(event.getEntity().getWorld())).strictEntitySpawn) {
                    Events.fireToCancel((Cancellable)event, new SpawnEntityEvent((Event)event, Cause.unknown(), (Entity)event.getEntity()));
                    break;
                }
                break;
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onHangingPlace(final HangingPlaceEvent event) {
        Events.fireToCancel((Cancellable)event, new SpawnEntityEvent((Event)event, Cause.create(event.getPlayer()), (Entity)event.getEntity()));
        if (event.isCancelled()) {
            final Block effectBlock = event.getBlock().getRelative(event.getBlockFace());
            playDenyEffect(event.getPlayer(), effectBlock.getLocation().add(0.5, 0.5, 0.5));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onHangingBreak(final HangingBreakEvent event) {
        if (event instanceof HangingBreakByEntityEvent) {
            final Entity remover = ((HangingBreakByEntityEvent)event).getRemover();
            Events.fireToCancel((Cancellable)event, new DestroyEntityEvent((Event)event, Cause.create(remover), (Entity)event.getEntity()));
            if (event.isCancelled() && remover instanceof Player) {
                playDenyEffect((Player)remover, event.getEntity().getLocation());
            }
        }
        else if (event.getCause() == HangingBreakEvent.RemoveCause.EXPLOSION) {
            final DestroyEntityEvent destroyEntityEvent = new DestroyEntityEvent((Event)event, Cause.unknown(), (Entity)event.getEntity());
            destroyEntityEvent.getRelevantFlags().add(Flags.OTHER_EXPLOSION);
            if (event.getEntity() instanceof ItemFrame) {
                destroyEntityEvent.getRelevantFlags().add(Flags.ENTITY_ITEM_FRAME_DESTROY);
            }
            else if (event.getEntity() instanceof Painting) {
                destroyEntityEvent.getRelevantFlags().add(Flags.ENTITY_PAINTING_DESTROY);
            }
            Events.fireToCancel((Cancellable)event, destroyEntityEvent);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onVehicleDestroy(final VehicleDestroyEvent event) {
        Events.fireToCancel((Cancellable)event, new DestroyEntityEvent((Event)event, Cause.create(event.getAttacker()), (Entity)event.getVehicle()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockExp(final BlockExpEvent event) {
        if (event.getExpToDrop() > 0 && Events.fireAndTestCancel(new SpawnEntityEvent((Event)event, Cause.create(event.getBlock()), event.getBlock().getLocation(), EntityType.EXPERIENCE_ORB))) {
            event.setExpToDrop(0);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerFish(final PlayerFishEvent event) {
        if (event.getState() == PlayerFishEvent.State.FISHING) {
            if (Events.fireAndTestCancel(new UseItemEvent((Event)event, Cause.create(event.getPlayer(), event.getHook()), event.getPlayer().getWorld(), event.getPlayer().getInventory().getItemInMainHand()))) {
                event.setCancelled(true);
            }
        }
        else if (event.getState() == PlayerFishEvent.State.CAUGHT_FISH) {
            if (event.getExpToDrop() > 0 && Events.fireAndTestCancel(new SpawnEntityEvent((Event)event, Cause.create(event.getPlayer(), event.getHook()), event.getHook().getLocation(), EntityType.EXPERIENCE_ORB))) {
                event.setExpToDrop(0);
            }
        }
        else if (event.getState() == PlayerFishEvent.State.CAUGHT_ENTITY) {
            final Entity caught = event.getCaught();
            if (caught == null) {
                return;
            }
            if (caught instanceof Item) {
                Events.fireToCancel((Cancellable)event, new DestroyEntityEvent((Event)event, Cause.create(event.getPlayer(), event.getHook()), caught));
            }
            else if (Entities.isConsideredBuildingIfUsed(caught)) {
                Events.fireToCancel((Cancellable)event, new UseEntityEvent((Event)event, Cause.create(event.getPlayer(), event.getHook()), caught));
            }
            else if (Entities.isNonHostile(caught) || caught instanceof Player) {
                Events.fireToCancel((Cancellable)event, new DamageEntityEvent((Event)event, Cause.create(event.getPlayer(), event.getHook()), caught));
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onExpBottle(final ExpBottleEvent event) {
        if (Events.fireAndTestCancel(new SpawnEntityEvent((Event)event, Cause.create(event.getEntity()), event.getEntity().getLocation(), EntityType.EXPERIENCE_ORB))) {
            event.setExperience(0);
            final ProjectileSource shooter = event.getEntity().getShooter();
            if (shooter instanceof Player) {
                final Player player = (Player)shooter;
                if (player.getGameMode() != GameMode.CREATIVE) {
                    player.getInventory().addItem(new ItemStack[] { new ItemStack(Material.EXPERIENCE_BOTTLE, 1) });
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDeath(final EntityDeathEvent event) {
        if (event.getDroppedExp() > 0 && Events.fireAndTestCancel(new SpawnEntityEvent((Event)event, Cause.create(event.getEntity()), event.getEntity().getLocation(), EntityType.EXPERIENCE_ORB))) {
            event.setDroppedExp(0);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        final ItemStack item = (event.getHand() == EquipmentSlot.OFF_HAND) ? player.getInventory().getItemInOffHand() : player.getInventory().getItemInMainHand();
        final Entity entity = event.getRightClicked();
        if (Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(player), world, item))) {
            return;
        }
        final UseEntityEvent useEntityEvent = new UseEntityEvent((Event)event, Cause.create(player), entity);
        final Material matchingItem = Materials.getRelatedMaterial(entity.getType());
        if (matchingItem != null && hasInteractBypass(world, matchingItem)) {
            useEntityEvent.setAllowed(true);
        }
        if (!Events.fireToCancel((Cancellable)event, useEntityEvent) && item.getType() == Material.FLINT_AND_STEEL && entity.getType() == EntityType.CREEPER) {
            Cause.trackParentCause((Metadatable)entity, player);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        if (event instanceof EntityDamageByBlockEvent) {
            final Block attacker = ((EntityDamageByBlockEvent)event).getDamager();
            if (attacker != null) {
                Events.fireToCancel((Cancellable)event, new DamageEntityEvent((Event)event, Cause.create(attacker), event.getEntity()));
            }
        }
        else if (event instanceof EntityDamageByEntityEvent) {
            final EntityDamageByEntityEvent entityEvent = (EntityDamageByEntityEvent)event;
            final Entity damager = entityEvent.getDamager();
            final DamageEntityEvent eventToFire = new DamageEntityEvent((Event)event, Cause.create(damager), event.getEntity());
            if (damager instanceof Firework) {
                eventToFire.getRelevantFlags().add(Flags.FIREWORK_DAMAGE);
            }
            else if (damager instanceof Creeper) {
                eventToFire.getRelevantFlags().add(Flags.CREEPER_EXPLOSION);
            }
            if (Events.fireToCancel((Cancellable)event, eventToFire) && damager instanceof Tameable && damager instanceof Mob) {
                ((Mob)damager).setTarget((LivingEntity)null);
            }
            if (damager instanceof Player) {
                final ItemStack item = ((Player)damager).getInventory().getItemInMainHand();
                if (item.getType() != Material.AIR) {
                    Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(damager), event.getEntity().getWorld(), item));
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityCombust(final EntityCombustEvent event) {
        if (event instanceof EntityCombustByBlockEvent) {
            Events.fireToCancel((Cancellable)event, new DamageEntityEvent((Event)event, Cause.create(event.getEntity().getLocation().getBlock()), event.getEntity()));
        }
        else if (event instanceof EntityCombustByEntityEvent) {
            Events.fireToCancel((Cancellable)event, new DamageEntityEvent((Event)event, Cause.create(((EntityCombustByEntityEvent)event).getCombuster()), event.getEntity()));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityUnleash(final EntityUnleashEvent event) {
        if (event instanceof PlayerUnleashEntityEvent) {
            final PlayerUnleashEntityEvent playerEvent = (PlayerUnleashEntityEvent)event;
            Events.fireToCancel((Cancellable)playerEvent, new UseEntityEvent((Event)playerEvent, Cause.create(playerEvent.getPlayer()), event.getEntity()));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityTame(final EntityTameEvent event) {
        Events.fireToCancel((Cancellable)event, new UseEntityEvent((Event)event, Cause.create(event.getOwner()), (Entity)event.getEntity()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerShearEntity(final PlayerShearEntityEvent event) {
        Events.fireToCancel((Cancellable)event, new UseEntityEvent((Event)event, Cause.create(event.getPlayer()), event.getEntity()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerPickupItem(final PlayerPickupItemEvent event) {
        final Item item = event.getItem();
        this.pickupDebounce.debounce((Entity)event.getPlayer(), (Entity)item, (Cancellable)event, new DestroyEntityEvent((Event)event, Cause.create(event.getPlayer()), (Entity)event.getItem()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerDropItem(final PlayerDropItemEvent event) {
        Events.fireToCancel((Cancellable)event, new SpawnEntityEvent((Event)event, Cause.create(event.getPlayer()), (Entity)event.getItemDrop()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onVehicleDamage(final VehicleDamageEvent event) {
        final Entity attacker = event.getAttacker();
        Events.fireToCancel((Cancellable)event, new DamageEntityEvent((Event)event, Cause.create(attacker), (Entity)event.getVehicle()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerItemConsume(final PlayerItemConsumeEvent event) {
        Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, Cause.create(event.getPlayer()), event.getPlayer().getWorld(), event.getItem()));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryOpen(final InventoryOpenEvent event) {
        final InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof Entity && holder == event.getPlayer()) {
            return;
        }
        handleInventoryHolderUse(event, Cause.create(event.getPlayer()), holder);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryMoveItem(final InventoryMoveItemEvent event) {
        InventoryHolder causeHolder;
        if (EventAbstractionListener.HAS_SNAPSHOT_INVHOLDER) {
            causeHolder = event.getInitiator().getHolder(false);
        }
        else {
            causeHolder = event.getInitiator().getHolder();
        }
        WorldConfiguration wcfg = null;
        if (causeHolder instanceof Hopper && (wcfg = AbstractListener.getWorldConfig(BukkitAdapter.adapt(((Hopper)causeHolder).getWorld()))).ignoreHopperMoveEvents) {
            return;
        }
        if (causeHolder instanceof HopperMinecart && (wcfg = AbstractListener.getWorldConfig(BukkitAdapter.adapt(((HopperMinecart)causeHolder).getWorld()))).ignoreHopperMoveEvents) {
            return;
        }
        final AbstractEventDebounce.Entry entry;
        if ((entry = this.moveItemDebounce.tryDebounce(event)) != null) {
            InventoryHolder sourceHolder;
            InventoryHolder targetHolder;
            if (EventAbstractionListener.HAS_SNAPSHOT_INVHOLDER) {
                sourceHolder = event.getSource().getHolder(false);
                targetHolder = event.getDestination().getHolder(false);
            }
            else {
                sourceHolder = event.getSource().getHolder();
                targetHolder = event.getDestination().getHolder();
            }
            Cause cause;
            if (causeHolder instanceof Entity) {
                cause = Cause.create(causeHolder);
            }
            else if (causeHolder instanceof BlockState) {
                cause = Cause.create(((BlockState)causeHolder).getBlock());
            }
            else {
                cause = Cause.unknown();
            }
            if (causeHolder != null && !causeHolder.equals(sourceHolder)) {
                handleInventoryHolderUse(event, cause, sourceHolder);
            }
            handleInventoryHolderUse(event, cause, targetHolder);
            if (event.isCancelled() && causeHolder instanceof Hopper && wcfg.breakDeniedHoppers) {
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.getPlugin(), () -> ((Hopper)causeHolder).getBlock().breakNaturally());
            }
            else {
                entry.setCancelled(event.isCancelled());
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPotionSplash(final PotionSplashEvent event) {
        final Entity entity = (Entity)event.getEntity();
        final ThrownPotion potion = event.getPotion();
        final World world = entity.getWorld();
        final Cause cause = Cause.create(potion);
        Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, cause, world, potion.getItem()));
        if (!event.isCancelled()) {
            int blocked = 0;
            final int affectedSize = event.getAffectedEntities().size();
            final boolean hasDamageEffect = Materials.hasDamageEffect(potion.getEffects());
            for (final LivingEntity affected : event.getAffectedEntities()) {
                final DelegateEvent delegate = hasDamageEffect ? new DamageEntityEvent((Event)event, cause, (Entity)affected) : new UseEntityEvent((Event)event, cause, (Entity)affected);
                delegate.getRelevantFlags().add(Flags.POTION_SPLASH);
                if (Events.fireAndTestCancel(delegate)) {
                    event.setIntensity(affected, 0.0);
                    ++blocked;
                }
            }
            if (blocked == affectedSize) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockDispense(final BlockDispenseEvent event) {
        final Block dispenserBlock = event.getBlock();
        if (dispenserBlock.getType() == Material.DISPENSER) {
            final Cause cause = Cause.create(event.getBlock());
            final ItemStack item = event.getItem();
            if (Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, cause, dispenserBlock.getWorld(), item))) {
                return;
            }
            final BlockData blockData = dispenserBlock.getBlockData();
            final Dispenser dispenser = (Dispenser)blockData;
            final Block placed = dispenserBlock.getRelative(dispenser.getFacing());
            final Block clicked = placed.getRelative(dispenser.getFacing());
            handleBlockRightClick(event, cause, item, clicked, placed);
            if (item != null && Materials.isShulkerBox(item.getType())) {
                Events.fireToCancel((Cancellable)event, new PlaceBlockEvent((Event)event, cause, placed.getLocation(), item.getType()));
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onLingeringSplash(final LingeringPotionSplashEvent event) {
        final AreaEffectCloud aec = event.getAreaEffectCloud();
        final ThrownPotion potion = event.getEntity();
        final World world = potion.getWorld();
        final Cause cause = Cause.create(event.getEntity());
        Events.fireToCancel((Cancellable)event, new UseItemEvent((Event)event, cause, world, potion.getItem()));
        if (!event.isCancelled()) {
            Events.fireToCancel((Cancellable)event, new SpawnEntityEvent((Event)event, cause, aec.getLocation().add(0.5, 0.0, 0.5), EntityType.AREA_EFFECT_CLOUD));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onLingeringApply(final AreaEffectCloudApplyEvent event) {
        if (!Materials.hasDamageEffect(event.getEntity().getCustomEffects())) {
            return;
        }
        final Cause cause = Cause.create(event.getEntity());
        event.getAffectedEntities().removeIf(victim -> Events.fireAndTestCancel(new DamageEntityEvent((Event)event, cause, (Entity)victim)));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerInteractAtEntity(final PlayerInteractAtEntityEvent event) {
        this.onPlayerInteractEntity((PlayerInteractEntityEvent)event);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockExplode(final BlockExplodeEvent event) {
        final BreakBlockEvent eventToFire = new BreakBlockEvent((Event)event, Cause.create(event.getBlock()), event.getBlock().getLocation().getWorld(), event.blockList(), Material.AIR);
        eventToFire.getRelevantFlags().add(Flags.OTHER_EXPLOSION);
        Events.fireBulkEventToCancel((Cancellable)event, eventToFire);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onTakeLecternBook(final PlayerTakeLecternBookEvent event) {
        final UseBlockEvent useEvent = new UseBlockEvent((Event)event, Cause.create(event.getPlayer()), event.getLectern().getBlock());
        Events.fireToCancel((Cancellable)event, useEvent);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCauldronLevelChange(final CauldronLevelChangeEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        this.interactDebounce.debounce(event.getBlock(), event.getEntity(), (Cancellable)event, new UseBlockEvent((Event)event, Cause.create(event.getEntity()), event.getBlock()).setAllowed(hasInteractBypass(event.getBlock())));
    }
    
    private static <T extends Event & Cancellable> void handleBlockRightClick(final T event, final Cause cause, @Nullable final ItemStack item, final Block clicked, final Block placed) {
        if (item != null && item.getType() == Material.TNT) {
            Events.fireToCancel(event, new UseBlockEvent(event, cause, clicked.getLocation(), Material.TNT));
            Events.fireToCancel(event, new PlaceBlockEvent(event, cause, placed.getLocation(), Material.TNT));
            return;
        }
        if (item != null && Materials.isMinecart(item.getType())) {
            EntityType entityType = Materials.getRelatedEntity(item.getType());
            if (entityType == null) {
                entityType = EntityType.MINECART;
            }
            Events.fireToCancel(event, new SpawnEntityEvent(event, cause, clicked.getLocation().add(0.5, 0.0, 0.5), entityType));
            return;
        }
        if (item != null && Materials.isBoat(item.getType())) {
            Events.fireToCancel(event, new SpawnEntityEvent(event, cause, placed.getLocation().add(0.5, 0.0, 0.5), EntityType.BOAT));
            return;
        }
        if (item != null && item.getType() == Material.ARMOR_STAND) {
            Events.fireToCancel(event, new SpawnEntityEvent(event, cause, placed.getLocation().add(0.5, 0.0, 0.5), EntityType.ARMOR_STAND));
            return;
        }
        if (item != null && item.getType() == Material.END_CRYSTAL) {
            Events.fireToCancel(event, new SpawnEntityEvent(event, cause, placed.getLocation().add(0.5, 0.0, 0.5), EntityType.ENDER_CRYSTAL));
            return;
        }
        if (item != null && Materials.isSpawnEgg(item.getType())) {
            Events.fireToCancel(event, new SpawnEntityEvent(event, cause, placed.getLocation().add(0.5, 0.0, 0.5), Materials.getEntitySpawnEgg(item.getType())));
            return;
        }
        if (item != null && (item.getType() == Material.WATER_BUCKET || item.getType() == Material.LAVA_BUCKET)) {
            Events.fireToCancel(event, new PlaceBlockEvent(event, cause, placed.getLocation(), (item.getType() == Material.WATER_BUCKET) ? Material.WATER : Material.LAVA));
        }
    }
    
    private static <T extends Event & Cancellable> void handleInventoryHolderUse(final T originalEvent, final Cause cause, final InventoryHolder holder) {
        if (originalEvent.isCancelled()) {
            return;
        }
        if (holder instanceof Entity) {
            final Entity entity = (Entity)holder;
            final Material mat = Materials.getRelatedMaterial(entity.getType());
            final UseEntityEvent useEntityEvent = new UseEntityEvent(originalEvent, cause, entity);
            if (mat != null && hasInteractBypass(entity.getWorld(), mat)) {
                useEntityEvent.setAllowed(true);
            }
            Events.fireToCancel(originalEvent, useEntityEvent);
        }
        else if (holder instanceof BlockState) {
            final BlockState block = (BlockState)holder;
            final UseBlockEvent useBlockEvent = new UseBlockEvent(originalEvent, cause, block.getBlock());
            if (hasInteractBypass(block.getWorld(), block.getType())) {
                useBlockEvent.setAllowed(true);
            }
            Events.fireToCancel(originalEvent, useBlockEvent);
        }
        else if (holder instanceof DoubleChest) {
            final InventoryHolder left = ((DoubleChest)holder).getLeftSide();
            final InventoryHolder right = ((DoubleChest)holder).getRightSide();
            if (left instanceof Chest) {
                Events.fireToCancel(originalEvent, new UseBlockEvent(originalEvent, cause, ((Chest)left).getBlock()));
            }
            if (right instanceof Chest) {
                Events.fireToCancel(originalEvent, new UseBlockEvent(originalEvent, cause, ((Chest)right).getBlock()));
            }
        }
    }
    
    private static boolean hasInteractBypass(final Block block) {
        return ((BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(block.getWorld()))).allowAllInteract.test(block);
    }
    
    private static boolean hasInteractBypass(final World world, final Material material) {
        return ((BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(world))).allowAllInteract.test(material);
    }
    
    private static boolean hasInteractBypass(final World world, final ItemStack item) {
        return ((BukkitWorldConfiguration)AbstractListener.getWorldConfig(BukkitAdapter.adapt(world))).allowAllInteract.test(item);
    }
    
    private static boolean isBlockModifiedOnClick(final Block block, final boolean rightClick) {
        return Materials.isBlockModifiedOnClick(block.getType(), rightClick) && !hasInteractBypass(block);
    }
    
    private static boolean isItemAppliedToBlock(final ItemStack item, final Block clicked) {
        return Materials.isItemAppliedToBlock(item.getType(), clicked.getType()) && !hasInteractBypass(clicked) && !hasInteractBypass(clicked.getWorld(), item);
    }
    
    private static void playDenyEffect(final Player player, final Location location) {
        if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().particleEffects) {
            player.playEffect(location, Effect.SMOKE, (Object)BlockFace.UP);
        }
    }
    
    private static void playDenyEffect(final Location location) {
        if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().particleEffects) {
            location.getWorld().playEffect(location, Effect.SMOKE, (Object)BlockFace.UP);
        }
    }
    
    static {
        boolean temp;
        try {
            Inventory.class.getMethod("getHolder", Boolean.TYPE);
            temp = true;
        }
        catch (final NoSuchMethodException e) {
            temp = false;
        }
        HAS_SNAPSHOT_INVHOLDER = temp;
    }
}
