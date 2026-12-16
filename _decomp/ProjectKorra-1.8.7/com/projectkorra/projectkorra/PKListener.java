// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import com.projectkorra.projectkorra.chiblocking.elementcraft.SpiritualStrike;
import com.projectkorra.projectkorra.chiblocking.elementcraft.Smoke;
import com.projectkorra.projectkorra.chiblocking.elementcraft.Paralysis;
import com.projectkorra.projectkorra.chiblocking.elementcraft.DressingWounds;
import com.projectkorra.projectkorra.chiblocking.elementcraft.Uppercut;
import com.projectkorra.projectkorra.plantbending.elementcraft.WoodHarvesting;
import com.projectkorra.projectkorra.plantbending.elementcraft.PoisonousThorn;
import com.projectkorra.projectkorra.plantbending.elementcraft.PoisonCloud;
import com.projectkorra.projectkorra.plantbending.elementcraft.NatureForces;
import com.projectkorra.projectkorra.plantbending.elementcraft.LeavesShield;
import com.projectkorra.projectkorra.plantbending.elementcraft.Ivy;
import com.projectkorra.projectkorra.plantbending.elementcraft.Harvest;
import com.projectkorra.projectkorra.plantbending.elementcraft.Blackthorn;
import com.projectkorra.projectkorra.plantbending.elementcraft.BarbedShot;
import com.projectkorra.projectkorra.waterbending.elementcraft.HealingWater;
import com.projectkorra.projectkorra.waterbending.elementcraft.FreezingWave;
import com.projectkorra.projectkorra.waterbending.elementcraft.PoisonousGeyser;
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterRiser;
import com.projectkorra.projectkorra.airbending.elementcraft.Hurricane;
import com.projectkorra.projectkorra.airbending.elementcraft.AirJet;
import com.projectkorra.projectkorra.airbending.elementcraft.AirWave;
import com.projectkorra.projectkorra.airbending.elementcraft.CloudBridge;
import com.projectkorra.projectkorra.airbending.elementcraft.AirDash;
import com.projectkorra.projectkorra.airbending.elementcraft.AirPush;
import com.projectkorra.projectkorra.airbending.elementcraft.AirRunning;
import com.projectkorra.projectkorra.airbending.elementcraft.AirRazor;
import com.projectkorra.projectkorra.firebending.elementcraft.Armageddon;
import com.projectkorra.projectkorra.firebending.elementcraft.FlameOfFury;
import com.projectkorra.projectkorra.firebending.elementcraft.FireMan;
import com.projectkorra.projectkorra.firebending.elementcraft.FireSpirits;
import com.projectkorra.projectkorra.firebending.elementcraft.Meteorit;
import com.projectkorra.projectkorra.firebending.elementcraft.FireRocket;
import com.projectkorra.projectkorra.firebending.elementcraft.FireBullet;
import com.projectkorra.projectkorra.earthbending.elementcraft.Seism;
import com.projectkorra.projectkorra.earthbending.elementcraft.WolfPit;
import com.projectkorra.projectkorra.earthbending.elementcraft.DiggingTunnels;
import com.projectkorra.projectkorra.earthbending.elementcraft.SubterraneanVision;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthenWall;
import com.projectkorra.projectkorra.earthbending.elementcraft.SandArmor;
import com.projectkorra.projectkorra.earthbending.elementcraft.SandTrap;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthTrembling;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import com.projectkorra.projectkorra.event.SkillItemDropEvent;
import com.projectkorra.projectkorra.event.SkillItemInventoryClickEvent;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import org.bukkit.event.entity.EntityAirChangeEvent;
import io.papermc.paper.event.packet.PlayerChunkUnloadEvent;
import io.papermc.paper.event.packet.PlayerChunkLoadEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.EntityType;
import org.bukkit.projectiles.ProjectileSource;
import com.projectkorra.projectkorra.waterbending.elementcraft.SnowballShoot;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import com.projectkorra.projectkorra.chiblocking.AcrobatStance;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.ability.AvatarAbility;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.player.PlayerItemHeldEvent;
import com.projectkorra.projectkorra.firebending.elementcraft.FireClip;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterUnity;
import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import com.projectkorra.projectkorra.chiblocking.Smokescreen;
import com.projectkorra.projectkorra.chiblocking.HighJump;
import com.projectkorra.projectkorra.firebending.WallOfFire;
import com.projectkorra.projectkorra.firebending.Illumination;
import com.projectkorra.projectkorra.firebending.FireJet;
import com.projectkorra.projectkorra.firebending.FireBlast;
import com.projectkorra.projectkorra.firebending.Blaze;
import com.projectkorra.projectkorra.earthbending.Collapse;
import com.projectkorra.projectkorra.earthbending.RaiseEarth;
import com.projectkorra.projectkorra.waterbending.SnowballStrike;
import com.projectkorra.projectkorra.waterbending.combo.IceBullet;
import java.util.HashSet;
import com.projectkorra.projectkorra.event.PlayerSwingEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import com.projectkorra.projectkorra.firebending.FireManipulation;
import com.projectkorra.projectkorra.firebending.combustion.Combustion;
import com.projectkorra.projectkorra.firebending.lightning.Lightning;
import com.projectkorra.projectkorra.firebending.FireShield;
import com.projectkorra.projectkorra.firebending.FireBurst;
import com.projectkorra.projectkorra.firebending.BlazeRing;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlowAdm;
import com.projectkorra.projectkorra.earthbending.metal.Extraction;
import com.projectkorra.projectkorra.earthbending.EarthTunnelAdm;
import com.projectkorra.projectkorra.earthbending.EarthTunnel;
import com.projectkorra.projectkorra.earthbending.CollapseWall;
import com.projectkorra.projectkorra.earthbending.RaiseEarthWall;
import com.projectkorra.projectkorra.earthbending.Catapult;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArms;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChangeAdm;
import com.projectkorra.projectkorra.waterbending.OctopusFormAdm;
import com.projectkorra.projectkorra.waterbending.OctopusForm;
import com.projectkorra.projectkorra.waterbending.ice.IceSpikeBlast;
import com.projectkorra.projectkorra.waterbending.ice.IceBlast;
import com.projectkorra.projectkorra.airbending.AirShieldAdm;
import com.projectkorra.projectkorra.airbending.AirShield;
import com.projectkorra.projectkorra.airbending.AirSwipe;
import com.projectkorra.projectkorra.airbending.AirSuction;
import com.projectkorra.projectkorra.airbending.AirBlast;
import com.projectkorra.projectkorra.airbending.TornadoAdm;
import com.projectkorra.projectkorra.airbending.Tornado;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.airbending.AirScooter;
import com.projectkorra.projectkorra.waterbending.passive.FastSwim;
import com.projectkorra.projectkorra.earthbending.passive.FerroControl;
import com.projectkorra.projectkorra.util.BlockSource;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.object.Preset;
import org.bukkit.event.player.PlayerQuitEvent;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.PlayerJumpEvent;
import com.projectkorra.projectkorra.firebending.passive.FirePassive;
import com.projectkorra.projectkorra.util.PassiveHandler;
import com.projectkorra.projectkorra.airbending.AirSpout;
import com.projectkorra.projectkorra.waterbending.WaterSpoutAdm;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.waterbending.elementcraft.FrostShell;
import org.bukkit.persistence.PersistentDataContainer;
import com.projectkorra.projectkorra.waterbending.elementcraft.IcePrison;
import io.papermc.paper.event.entity.EntityMoveEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import com.projectkorra.projectkorra.waterbending.healing.HealingWaters;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.entity.Arrow;
import org.bukkit.block.Furnace;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.block.TileState;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.firebending.elementcraft.FireUnity;
import org.bukkit.event.player.PlayerMoveEvent;
import com.projectkorra.projectkorra.earthbending.EarthSmash;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import org.bukkit.event.entity.PlayerDeathEvent;
import com.projectkorra.projectkorra.chiblocking.passive.ChiPassive;
import com.projectkorra.projectkorra.chiblocking.RapidPunch;
import com.projectkorra.projectkorra.chiblocking.SwiftKick;
import com.projectkorra.projectkorra.chiblocking.QuickStrike;
import com.projectkorra.projectkorra.chiblocking.Paralyze;
import com.projectkorra.projectkorra.ability.ChiAbility;
import org.bukkit.metadata.MetadataValue;
import com.projectkorra.projectkorra.firebending.FireBlastCharged;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.minelink.ctplus.event.CombatCancelFlightEvent;
import com.projectkorra.projectkorra.util.FlightHandler;
import com.projectkorra.projectkorra.earthbending.EarthArmor;
import com.projectkorra.projectkorra.firebending.HeatControl;
import com.projectkorra.projectkorra.chiblocking.passive.Acrobatics;
import com.projectkorra.projectkorra.waterbending.passive.HydroSink;
import com.projectkorra.projectkorra.airbending.passive.GracefulDescent;
import com.projectkorra.projectkorra.airbending.AirBurst;
import com.projectkorra.projectkorra.earthbending.combo.EarthPillars;
import com.projectkorra.projectkorra.earthbending.Shockwave;
import com.projectkorra.projectkorra.airbending.flight.FlightMultiAbility;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import com.projectkorra.projectkorra.util.StatisticsMethods;
import com.projectkorra.projectkorra.util.Statistic;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.event.EntityBendingDeathEvent;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.event.HorizontalVelocityChangeEvent;
import org.bukkit.event.entity.EntityTeleportEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.event.entity.SlimeSplitEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.Bukkit;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import java.util.function.Predicate;
import org.bukkit.event.block.BlockExplodeEvent;
import com.projectkorra.projectkorra.earthbending.metal.MetalClips;
import java.util.Arrays;
import org.bukkit.event.entity.EntityDeathEvent;
import com.projectkorra.projectkorra.earthbending.EarthGrab;
import com.projectkorra.projectkorra.chiblocking.WarriorStance;
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterProtection;
import com.projectkorra.projectkorra.util.TempArmor;
import com.projectkorra.projectkorra.airbending.elementcraft.AirUnity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.TreeType;
import org.bukkit.block.data.BlockData;
import org.bukkit.plugin.Plugin;
import org.bukkit.block.data.type.Sapling;
import java.util.Collection;
import java.util.function.BiFunction;
import java.util.HashMap;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.block.BlockDropItemEvent;
import java.util.concurrent.ThreadLocalRandom;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthUnity;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityCombustEvent;
import com.projectkorra.projectkorra.earthbending.lava.LavaSurge;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import com.projectkorra.rpg.RPGMethods;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import com.projectkorra.projectkorra.airbending.Suffocate;
import com.projectkorra.projectkorra.waterbending.blood.Bloodbending;
import com.projectkorra.projectkorra.util.MovementHandler;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.block.BlockFace;
import org.bukkit.event.block.BlockFormEvent;
import com.projectkorra.projectkorra.waterbending.WaterManipulation;
import com.projectkorra.projectkorra.waterbending.WaterBubble;
import com.projectkorra.projectkorra.earthbending.passive.EarthPassive;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.event.block.BlockFromToEvent;
import com.projectkorra.projectkorra.earthbending.Tremorsense;
import com.projectkorra.projectkorra.earthbending.passive.DensityShift;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import com.projectkorra.projectkorra.waterbending.SurgeWave;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChange;
import com.projectkorra.projectkorra.earthbending.EarthBlast;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.waterbending.SurgeWallAdm;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.waterbending.SurgeWall;
import org.bukkit.block.Block;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.BlockStateMeta;
import java.util.ArrayList;
import org.bukkit.block.Container;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.inventory.PlayerInventory;
import java.util.Optional;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.potion.PotionEffect;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.InventoryView;
import org.bukkit.event.inventory.InventoryType;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import java.util.function.Consumer;
import org.bukkit.NamespacedKey;
import java.util.UUID;
import java.util.List;
import java.util.Set;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;
import org.bukkit.event.Listener;

public class PKListener implements Listener
{
    @Generated
    private static final Logger log;
    private static final Map<Entity, Ability> BENDING_ENTITY_DEATH;
    private static final Map<Player, String> BENDING_PLAYER_DEATH;
    private static final Set<Player> PLAYER_DROPPED_ITEM;
    private static final List<UUID> RIGHT_CLICK_INTERACT;
    private static final Map<Player, Integer> JUMPS;
    private static final NamespacedKey FIREUNITY_LAVA_CD_KEY;
    private static final NamespacedKey FIREUNITY_FURNACE_KEY;
    private static final Map<String, Consumer<Player>> ABILITY_BY_LMB;
    private final ProjectKorra plugin;
    
    public PKListener(final ProjectKorra plugin) {
        this.plugin = plugin;
    }
    
    public static Map<Player, String> getBendingPlayerDeath() {
        return PKListener.BENDING_PLAYER_DEATH;
    }
    
    public static List<UUID> getRightClickInteract() {
        return PKListener.RIGHT_CLICK_INTERACT;
    }
    
    public static Map<Player, Integer> getJumpStatistics() {
        return PKListener.JUMPS;
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onAbilityStart(final AbilityStartEvent event) {
        final InventoryView openInventory = event.getBendingPlayer().getPlayer().getOpenInventory();
        if (openInventory.getTopInventory().getType() != InventoryType.CRAFTING) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    void onAbilityDamage(final AbilityDamageEntityEvent event) {
        final Player player = event.getAbility().getPlayer();
        final PotionEffect potionEffect = player.getPotionEffect(PotionEffectType.INCREASE_DAMAGE);
        if (potionEffect == null) {
            return;
        }
        final Double damageModifier = GeneralConfig.getInstance().getMagicDamageIncreasePerStrengthLevel().computeIfAbsent(potionEffect.getAmplifier(), level -> 1.0 + level * 0.2);
        event.setDamage(event.getDamage() * damageModifier);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryDrag(final InventoryDragEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final ItemStack dragged = event.getOldCursor();
        if (!GeneralMethods.isMagicItem(dragged)) {
            return;
        }
        for (final int rawSlot : event.getRawSlots()) {
            final Inventory targetInventory = event.getView().getInventory(rawSlot);
            if (targetInventory == null) {
                return;
            }
            boolean isMagicItem = true;
            final int slot = event.getView().convertSlot(rawSlot);
            final boolean isInPlayerInventory = this.isPlayerInventory(targetInventory, player);
            if (isInPlayerInventory) {
                final ItemStack itemStack = player.getInventory().getItem(slot);
                isMagicItem = GeneralMethods.isMagicItem(itemStack);
            }
            if (isMagicItem) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void checkInventoryAbility(final InventoryClickEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final Inventory inventory = event.getInventory();
        final ItemStack current = event.getCurrentItem();
        final ItemStack cursor = event.getCursor();
        final Inventory clickedInventory = event.getClickedInventory();
        final PlayerInventory playerInventory = player.getInventory();
        if (clickedInventory != null) {
            if (!this.isPlayerInventory(clickedInventory, player)) {
                if (cursor != null && GeneralMethods.getAbilityNameFromItem(cursor).isPresent()) {
                    event.setCancelled(true);
                    return;
                }
                if (event.getHotbarButton() >= 0 && event.getHotbarButton() <= 8) {
                    final ItemStack hotbarItem = playerInventory.getItem(event.getHotbarButton());
                    if (hotbarItem != null && GeneralMethods.getAbilityNameFromItem(hotbarItem).isPresent()) {
                        event.setCancelled(true);
                        return;
                    }
                }
            }
            final boolean isShiftLeft = event.getClick() == ClickType.SHIFT_LEFT;
            final boolean isShiftRight = event.getClick() == ClickType.SHIFT_RIGHT;
            final boolean isShiftClick = isShiftLeft || isShiftRight;
            final boolean isMagicItem = GeneralMethods.isMagicItem(current);
            if (isShiftClick && isMagicItem) {
                event.setCancelled(true);
                if (!this.isPlayerInventory(inventory, player)) {
                    return;
                }
                final int from = (event.getSlot() < 9) ? 9 : 0;
                for (int to = (event.getSlot() < 9) ? 36 : 9, slot = from; slot < to; ++slot) {
                    final ItemStack itemStack = playerInventory.getItem(slot);
                    if (itemStack == null || itemStack.getType().isAir()) {
                        playerInventory.setItem(slot, current);
                        event.setCurrentItem((ItemStack)null);
                        break;
                    }
                }
                return;
            }
        }
        final Optional<String> currentAbility = (current != null) ? GeneralMethods.getAbilityNameFromItem(current) : Optional.empty();
        final Optional<String> cursorAbility = (cursor != null) ? GeneralMethods.getAbilityNameFromItem(cursor) : Optional.empty();
        if (currentAbility.isPresent() && cursorAbility.isPresent() && current.getType() == cursor.getType() && currentAbility.get().equals(cursorAbility.get())) {
            event.setCancelled(true);
            return;
        }
        if (event.getClick() == ClickType.DOUBLE_CLICK && cursorAbility.isPresent()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    void onHopper(final InventoryPickupItemEvent event) {
        final Item item = event.getItem();
        final ItemStack itemStack = item.getItemStack();
        if (!GeneralMethods.isMagicItem(itemStack)) {
            return;
        }
        event.setCancelled(true);
    }
    
    private boolean isPlayerInventory(final Inventory inventory, final Player player) {
        return inventory.equals(player.getInventory()) || inventory.getType() == InventoryType.CRAFTING;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onContainerBreak(final BlockBreakEvent event) {
        if (!event.isDropItems()) {
            return;
        }
        final Block block = event.getBlock();
        final BlockState state = block.getState();
        if (!(state instanceof Container)) {
            return;
        }
        final Container blockContainer = (Container)state;
        final List<ItemStack> itemsToDrop = new ArrayList<ItemStack>();
        final Iterator iterator = block.getDrops().iterator();
        ItemStack itemStack = null;
        while (iterator.hasNext()) {
            itemStack = (ItemStack)iterator.next();
            if (itemStack.hasItemMeta()) {
                final ItemMeta itemMeta2 = itemStack.getItemMeta();
                if (!(itemMeta2 instanceof BlockStateMeta)) {
                    continue;
                }
                final BlockStateMeta itemMeta = (BlockStateMeta)itemMeta2;
                final BlockState blockState = itemMeta.getBlockState();
                if (!(blockState instanceof Container)) {
                    continue;
                }
                final Container itemContainer = (Container)blockState;
                itemContainer.getInventory().setContents(blockContainer.getInventory().getContents());
                itemMeta.setBlockState((BlockState)itemContainer);
                itemStack.setItemMeta((ItemMeta)itemMeta);
                itemsToDrop.add(itemStack);
            }
        }
        if (itemsToDrop.isEmpty()) {
            return;
        }
        event.setDropItems(false);
        itemsToDrop.forEach(itemStack -> block.getWorld().dropItemNaturally(block.getLocation(), itemStack));
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockBreak(final BlockBreakEvent event) {
        final Block block = event.getBlock();
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final String abilityName = bPlayer.getBoundAbilityName();
        if (bPlayer.isElementToggled(Element.WATER) && bPlayer.isToggled()) {
            CoreAbility ability;
            if (abilityName != null && abilityName.equalsIgnoreCase("Surge")) {
                ability = CoreAbility.getAbility(SurgeWall.class);
            }
            else if (abilityName != null && abilityName.equalsIgnoreCase("SurgeAdm")) {
                ability = CoreAbility.getAbility(SurgeWallAdm.class);
            }
            else if (abilityName != null && abilityName.equalsIgnoreCase("Torrent")) {
                ability = CoreAbility.getAbility(Torrent.class);
            }
            else {
                ability = CoreAbility.getAbility(abilityName);
            }
            if (ability instanceof final WaterAbility waterAbility) {
                if (!waterAbility.allowBreakPlants() && WaterAbility.isPlantbendable(player, block, false) && !abilityName.equalsIgnoreCase("Surge") && !abilityName.equalsIgnoreCase("SurgeAdm")) {
                    event.setCancelled(true);
                    return;
                }
            }
        }
        final EarthBlast blast = EarthBlast.getBlastFromSource(block);
        if (blast != null) {
            blast.remove();
        }
        if (PhaseChange.isFrozenTempBlock(block)) {
            if (PhaseChange.thaw(block)) {
                event.setCancelled(true);
            }
        }
        else if (SurgeWall.getWallBlocks().containsKey(block)) {
            event.setCancelled(true);
        }
        else if (!SurgeWave.canThaw(block)) {
            SurgeWave.thaw(block);
            event.setCancelled(true);
        }
        else if (LavaFlow.isLavaFlowBlock(block)) {
            LavaFlow.removeBlock(block);
        }
        else if (EarthAbility.getMovedEarth().containsKey(block)) {
            EarthAbility.removeRevertIndex(block);
        }
        else if (TempBlockManager.isTempBlock(block)) {
            event.setCancelled(true);
            TempBlockManager.revertBlock(block, Material.AIR);
        }
        else if (DensityShift.isPassiveSand(block)) {
            DensityShift.revertSand(block);
        }
        final Tremorsense tremorsense = CoreAbility.getAbility(player, Tremorsense.class);
        if (tremorsense != null) {
            tremorsense.onBlockBreak(event);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockFlowTo(final BlockFromToEvent event) {
        final Block toblock = event.getToBlock();
        final Block fromblock = event.getBlock();
        if (TempBlockManager.isTempBlock(fromblock) || TempBlockManager.isTempBlock(toblock)) {
            event.setCancelled(true);
            return;
        }
        if (ElementalAbility.isLava(fromblock)) {
            event.setCancelled(!EarthPassive.canFlowFromTo(fromblock, toblock));
        }
        final boolean isWater = ElementalAbility.isWater(fromblock);
        if (isWater) {
            event.setCancelled(!WaterBubble.isAir(toblock));
            if (!event.isCancelled()) {
                event.setCancelled(!WaterManipulation.canFlowFromTo(fromblock, toblock));
            }
        }
        if ((isWater || ElementalAbility.isLava(fromblock)) && !event.isCancelled() && TempBlockManager.isTempBlock(event.getToBlock())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockForm(final BlockFormEvent event) {
        if (TempBlockManager.isTempBlock(event.getBlock())) {
            event.setCancelled(true);
        }
        if (!WaterManipulation.canPhysicsChange(event.getBlock())) {
            event.setCancelled(true);
        }
        if (!EarthPassive.canPhysicsChange(event.getBlock())) {
            event.setCancelled(true);
        }
        if (event.getBlock().getType().toString().equals("CONCRETE_POWDER")) {
            final BlockFace[] faces = { BlockFace.UP, BlockFace.DOWN, BlockFace.EAST, BlockFace.WEST, BlockFace.NORTH, BlockFace.SOUTH };
            boolean marked = true;
            for (final BlockFace face : faces) {
                final Block b = event.getBlock().getRelative(face);
                if (b.getType() == Material.WATER && !TempBlockManager.isTempBlock(b)) {
                    marked = false;
                    break;
                }
            }
            if (marked) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockIgnite(final BlockIgniteEvent event) {
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockMeltEvent(final BlockFadeEvent event) {
        final Block block = event.getBlock();
        if (block.getType() == Material.FIRE) {
            return;
        }
        if (!event.isCancelled()) {
            event.setCancelled(!WaterManipulation.canPhysicsChange(block));
        }
        if (!event.isCancelled()) {
            event.setCancelled(!EarthPassive.canPhysicsChange(block));
        }
        if (!event.isCancelled()) {
            event.setCancelled(PhaseChange.isFrozenTempBlock(block));
        }
        if (!event.isCancelled()) {
            event.setCancelled(!SurgeWave.canThaw(block));
        }
        if (!event.isCancelled()) {
            event.setCancelled(!Torrent.canThaw(block));
        }
        if (BlazeArc.getIgnitedBlocks().containsKey(block)) {
            BlazeArc.removeBlock(block);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockPhysics(final BlockPhysicsEvent event) {
        final Block block = event.getBlock();
        if (!WaterManipulation.canPhysicsChange(block) || !EarthPassive.canPhysicsChange(block) || EarthAbility.getPreventPhysicsBlocks().contains(block)) {
            event.setCancelled(true);
        }
        if (!event.isCancelled() && (block.getType() == Material.SAND || block.getType() == Material.GRAVEL || block.getType() == Material.ANVIL || block.getType() == Material.DRAGON_EGG) && TempBlockManager.isTempBlock(block.getRelative(BlockFace.DOWN)) && block.getRelative(BlockFace.DOWN).getType() == Material.AIR) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onBlockPlace(final BlockPlaceEvent event) {
        final Player player = event.getPlayer();
        if (MovementHandler.isStopped((Entity)player) || Bloodbending.isBloodbent((Entity)player) || Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        if (TempBlockManager.isTempBlock(event.getBlock())) {
            TempBlockManager.removeBlock(event.getBlock());
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onElementChange(final PlayerChangeElementEvent event) {
        final Player player = event.getTarget();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        PassiveManager.registerPassives(player);
        final boolean chatEnabled = ConfigManager.languageConfig.get().getBoolean("Chat.Enable");
        if (chatEnabled) {
            final Element element = event.getElement();
            String prefix = "";
            if (bPlayer == null) {
                return;
            }
            if (bPlayer.getElements().size() > 1) {
                prefix = Element.AVATAR.getPrefix();
            }
            else if (element != null) {
                prefix = element.getPrefix();
            }
            else {
                prefix = String.valueOf(ChatColor.WHITE) + ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Chat.Prefixes.Nonbender"));
            }
            player.setDisplayName(player.getName());
            player.setDisplayName(prefix + String.valueOf(ChatColor.RESET) + player.getDisplayName());
        }
        if (event.getResult() == PlayerChangeElementEvent.Result.REMOVE && GeneralMethods.hasRPG()) {
            RPGMethods.revokeAvatar(player.getUniqueId());
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityChangeBlockEvent(final EntityChangeBlockEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
            return;
        }
        if (entity instanceof final FallingBlock fallingBlock) {
            if (LavaSurge.getAllFallingBlocks().contains(fallingBlock)) {
                LavaSurge.getAllFallingBlocks().remove(fallingBlock);
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityCombust(final EntityCombustEvent event) {
        final Entity entity = event.getEntity();
        final Block block = entity.getLocation().getBlock();
        if (entity instanceof LivingEntity && BlazeArc.getIgnitedBlocks().containsKey(block)) {
            new FireDamageTimer(entity, BlazeArc.getIgnitedBlocks().get(block));
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEntityDamageByBlock(final EntityDamageByBlockEvent event) {
        final Block block = event.getDamager();
        if (block == null) {
            return;
        }
        if (TempBlockManager.isTempBlock(block)) {
            if (EarthAbility.isEarthbendable(block, true, false, true) && GeneralMethods.isSolid(block)) {
                event.setCancelled(true);
            }
            else if (!TempBlockManager.getTempBlock(block).isSuffocate()) {
                event.setCancelled(true);
            }
        }
        if (!event.isCancelled()) {
            final Entity entity = event.getEntity();
            if (entity instanceof final Player player) {
                ProjectKorra.getSkillUpgradeService().ifHasLevel(player, EarthUnity.class, 2, () -> {
                    if (ThreadLocalRandom.current().nextBoolean()) {
                        event.setCancelled(true);
                    }
                });
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onBlockDropsEvent(final BlockDropItemEvent event) {
        if (!GeneralMethods.FORTUNE_AFFECTED.contains(event.getBlockState().getType())) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(event.getPlayer(), EarthUnity.class, 5, () -> {
            final Player player = event.getPlayer();
            final ItemStack tool = player.getInventory().getItemInMainHand();
            if (tool.getType() != Material.AIR) {
                final int fortune = tool.getEnchantmentLevel(Enchantment.LOOT_BONUS_BLOCKS);
                final ItemStack toolCopy = tool.clone();
                toolCopy.removeEnchantment(Enchantment.LOOT_BONUS_BLOCKS);
                if (fortune >= 0) {
                    toolCopy.addUnsafeEnchantment(Enchantment.LOOT_BONUS_BLOCKS, fortune + 1);
                }
                else {
                    toolCopy.addEnchantment(Enchantment.LOOT_BONUS_BLOCKS, 1);
                }
                final Collection bonusDrops = event.getBlockState().getBlock().getDrops(toolCopy, (Entity)player);
                final HashMap<Material, Integer> bonusCounts = new HashMap<Material, Integer>();
                bonusDrops.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final ItemStack stack = iterator.next();
                    bonusCounts.merge(stack.getType(), stack.getAmount(), Integer::sum);
                }
                event.getItems().forEach(drop -> Optional.ofNullable((Object)bonusCounts.get(drop.getItemStack().getType())).ifPresent(amount -> drop.getItemStack().setAmount((int)amount)));
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void onSaplingPlace(final BlockPlaceEvent event) {
        final Block block = event.getBlock();
        final Material type = block.getType();
        final BlockData data = event.getBlock().getBlockData();
        if (data instanceof Sapling) {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(event.getPlayer(), EarthUnity.class, 3, () -> {
                final BlockState before = block.getState();
                this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                    final TreeType treeType = this.getTreeType(type);
                    block.setType(Material.AIR);
                    final boolean success = block.getWorld().generateTree(block.getLocation(), treeType);
                    if (!success) {
                        block.setType(type);
                        block.setBlockData(data);
                        before.update(true, false);
                    }
                }, 1L);
            });
        }
    }
    
    private TreeType getTreeType(final Material saplingType) {
        return switch (saplingType) {
            case OAK_SAPLING -> TreeType.TREE;
            case BIRCH_SAPLING -> TreeType.BIRCH;
            case SPRUCE_SAPLING -> TreeType.REDWOOD;
            case JUNGLE_SAPLING -> TreeType.JUNGLE;
            case ACACIA_SAPLING -> TreeType.ACACIA;
            case DARK_OAK_SAPLING -> TreeType.DARK_OAK;
            default -> null;
        };
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    void onEffectApply(final EntityPotionEffectEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (event.getAction() != EntityPotionEffectEvent.Action.ADDED && event.getAction() != EntityPotionEffectEvent.Action.CHANGED) {
            return;
        }
        final PotionEffect newEffect = event.getNewEffect();
        if (newEffect == null || !newEffect.getType().equals((Object)PotionEffectType.SLOW)) {
            return;
        }
        if (event.getCause() == EntityPotionEffectEvent.Cause.PLUGIN) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, EarthUnity.class, 4, () -> {
            final int amp = newEffect.getAmplifier();
            if (amp > 0) {
                event.setCancelled(true);
                final PotionEffect reduced = new PotionEffect(PotionEffectType.SLOW, newEffect.getDuration(), amp - 1, newEffect.isAmbient(), newEffect.hasParticles(), newEffect.hasIcon());
                player.addPotionEffect(reduced);
            }
        });
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityDamageEvent(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL && entity instanceof Player) {
            final Player player = (Player)entity;
            ProjectKorra.getSkillUpgradeService().ifHasLevel(player, AirUnity.class, 2, () -> event.setCancelled(true));
        }
        if (event.getCause() == EntityDamageEvent.DamageCause.FIRE && BlazeArc.getIgnitedBlocks().containsKey(entity.getLocation().getBlock())) {
            new FireDamageTimer(entity, BlazeArc.getIgnitedBlocks().get(entity.getLocation().getBlock()));
        }
        if (FireDamageTimer.isEnflamed(entity) && event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) {
            event.setCancelled(true);
            FireDamageTimer.dealFlameDamage(entity);
            FireDamageTimer.dealFlameDamage(entity);
        }
        if (entity instanceof final LivingEntity livingEntity) {
            if (TempArmor.hasTempArmor(livingEntity)) {
                event.setDamage(EntityDamageEvent.DamageModifier.ARMOR, 0.0);
            }
        }
        if (entity instanceof final Player player) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                return;
            }
            for (final CoreAbility activeAbility : bPlayer.getActiveAbilities()) {
                if (activeAbility instanceof final WaterProtection waterProtection) {
                    final boolean isProtected = waterProtection.tryProtect(event);
                    if (!isProtected) {
                        continue;
                    }
                    event.setCancelled(true);
                }
            }
            final WarriorStance warriorStance = CoreAbility.getAbility(player, WarriorStance.class);
            if (warriorStance != null) {
                event.setDamage(event.getFinalDamage() * warriorStance.getDamageMultiplier());
            }
            if (CoreAbility.hasAbility(player, EarthGrab.class)) {
                final EarthGrab abil = CoreAbility.getAbility(player, EarthGrab.class);
                abil.remove();
            }
            if (bPlayer.isElementToggled(Element.FIRE)) {
                return;
            }
            if (bPlayer.getBoundAbilityName().equalsIgnoreCase("HeatControl") && (event.getCause() == EntityDamageEvent.DamageCause.FIRE || event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK)) {
                player.setFireTicks(0);
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityDeath(final EntityDeathEvent event) {
        if (TempArmor.hasTempArmor(event.getEntity())) {
            final TempArmor armor = TempArmor.getVisibleTempArmor(event.getEntity());
            event.getDrops().removeAll(Arrays.asList(armor.getNewArmor()));
            if (MetalClips.isControlled(event.getEntity())) {
                event.getDrops().add(new ItemStack(Material.IRON_INGOT, MetalClips.getTargetToAbility().get(event.getEntity()).getMetalClipsCount()));
            }
            for (final TempArmor tempArmor : TempArmor.getTempArmorList(event.getEntity())) {
                tempArmor.revert();
            }
        }
        final CoreAbility[] cookingFireCombos = { CoreAbility.getAbility("JetBlast"), CoreAbility.getAbility("FireWheel"), CoreAbility.getAbility("FireSpin"), CoreAbility.getAbility("FireKick") };
        if (PKListener.BENDING_ENTITY_DEATH.containsKey(event.getEntity())) {
            final CoreAbility coreAbility = PKListener.BENDING_ENTITY_DEATH.get(event.getEntity());
            for (final CoreAbility fireCombo : cookingFireCombos) {
                if (fireCombo != null) {
                    if (coreAbility.getName().equalsIgnoreCase(fireCombo.getName())) {
                        final List<ItemStack> drops = event.getDrops();
                        final List<ItemStack> newDrops = new ArrayList<ItemStack>();
                        for (ItemStack cooked : drops) {
                            final Material material = cooked.getType();
                            switch (material) {
                                case BEEF: {
                                    cooked = new ItemStack(Material.COOKED_BEEF, 1);
                                    break;
                                }
                                case COD: {
                                    final ItemStack salmon = new ItemStack(Material.COD, 1, (short)1);
                                    if (cooked.getDurability() == salmon.getDurability()) {
                                        cooked = new ItemStack(Material.COOKED_COD, 1, (short)1);
                                        break;
                                    }
                                    cooked = new ItemStack(Material.COOKED_COD, 1);
                                    break;
                                }
                                case CHICKEN: {
                                    cooked = new ItemStack(Material.COOKED_CHICKEN, 1);
                                    break;
                                }
                                case PORKCHOP: {
                                    cooked = new ItemStack(Material.COOKED_PORKCHOP, 1);
                                    break;
                                }
                                case MUTTON: {
                                    cooked = new ItemStack(Material.COOKED_MUTTON);
                                    break;
                                }
                                case RABBIT: {
                                    cooked = new ItemStack(Material.COOKED_RABBIT);
                                    break;
                                }
                            }
                            newDrops.add(cooked);
                        }
                        event.getDrops().clear();
                        event.getDrops().addAll(newDrops);
                        break;
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBlockExplodeEvent(final BlockExplodeEvent event) {
        event.blockList().removeIf(TempBlockManager::isTempBlock);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityExplodeEvent(final EntityExplodeEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
            return;
        }
        final Iterator<Block> iterator = event.blockList().iterator();
        while (iterator.hasNext()) {
            final Block block = iterator.next();
            if (TempBlockManager.isTempBlock(block)) {
                iterator.remove();
            }
            final EarthBlast blast = EarthBlast.getBlastFromSource(block);
            if (blast != null) {
                blast.remove();
            }
            if (PhaseChange.isFrozenTempBlock(block)) {
                PhaseChange.thaw(block);
            }
            if (SurgeWall.getWallBlocks().containsKey(block)) {
                block.setType(Material.AIR);
            }
            if (!SurgeWave.canThaw(block)) {
                SurgeWave.thaw(block);
            }
            if (EarthAbility.getMovedEarth().containsKey(block)) {
                EarthAbility.removeRevertIndex(block);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityInteractEvent(final EntityInteractEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityProjectileLaunchEvent(final ProjectileLaunchEvent event) {
        final Entity entity = (Entity)event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityShootBowEvent(final EntityShootBowEvent event) {
        final Entity entity = (Entity)event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
            return;
        }
        final LivingEntity entity2 = event.getEntity();
        if (entity2 instanceof final Player player) {
            final Entity projectile2 = event.getProjectile();
            if (projectile2 instanceof final AbstractArrow projectile) {
                ProjectKorra.getSkillUpgradeService().ifHasLevel(player, AirUnity.class, 5, () -> {
                    final Vector originProjectileVelocity = projectile.getVelocity();
                    final Location originProjectileLocation = projectile.getLocation();
                    Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> player.getWorld().spawn(originProjectileLocation, (Class)projectile.getClass(), abstractArrow -> {
                        abstractArrow.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
                        abstractArrow.setPickupRule(AbstractArrow.PickupRule.DISALLOWED);
                        abstractArrow.getItemStack().setAmount(0);
                        abstractArrow.addScoreboardTag("disable_pickup");
                        abstractArrow.setVelocity(originProjectileVelocity);
                        abstractArrow.setShooter((ProjectileSource)player);
                    }), 5L);
                });
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onArrowPickup(final PlayerPickupArrowEvent event) {
        if (event.getArrow().getScoreboardTags().contains("disable_pickup")) {
            event.setCancelled(true);
            event.getArrow().remove();
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntitySlimeSplitEvent(final SlimeSplitEvent event) {
        final Entity entity = (Entity)event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntitySuffocatedByTempBlocks(final EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.SUFFOCATION) {
            final TempBlock tempBlock = TempBlockManager.getTempBlock(event.getEntity().getLocation().add(0.0, 1.0, 0.0).getBlock());
            if (tempBlock != null && !tempBlock.isSuffocate()) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityTarget(final EntityTargetEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityTargetLiving(final EntityTargetLivingEntityEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onEntityTeleportEvent(final EntityTeleportEvent event) {
        final Entity entity = event.getEntity();
        if (MovementHandler.isStopped(entity) || Bloodbending.isBloodbent(entity) || Suffocate.isBreathbent(entity) || MetalClips.isControlled((LivingEntity)entity)) {
            event.setCancelled(true);
        }
        if (entity instanceof LivingEntity && TempArmor.hasTempArmor((LivingEntity)entity)) {
            for (final TempArmor armor : TempArmor.getTempArmorList((LivingEntity)entity)) {
                armor.revert();
            }
        }
        if (entity instanceof final Player player) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
            if (bendingPlayer == null) {
                return;
            }
            for (final String abilityName : CoreAbility.getRemoveOnTeleportAbilities()) {
                final CoreAbility activeAbility = CoreAbility.getAbility(player, abilityName);
                if (activeAbility == null) {
                    continue;
                }
                activeAbility.remove();
            }
        }
    }
    
    @EventHandler
    public void onHorizontalCollision(final HorizontalVelocityChangeEvent e) {
        if (e.getEntity() instanceof LivingEntity && e.getEntity().getEntityId() != e.getInstigator().getEntityId()) {
            final double minimumDistance = this.plugin.getConfig().getDouble("Properties.HorizontalCollisionPhysics.WallDamageMinimumDistance");
            final double maxDamage = this.plugin.getConfig().getDouble("Properties.HorizontalCollisionPhysics.WallDamageCap");
            final double damage = ((e.getDistanceTraveled() - minimumDistance < 0.0) ? 0.0 : (e.getDistanceTraveled() - minimumDistance)) / e.getDifference().length();
            if (damage > 0.0) {
                DamageHandler.damageEntity(e.getEntity(), Math.min(damage, maxDamage), e.getAbility());
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onInventoryClick(final InventoryClickEvent event) {
        for (final MetalClips clips : CoreAbility.getAbilities(MetalClips.class)) {
            if (clips.getTargetEntity() != null && clips.getTargetEntity().getEntityId() == event.getWhoClicked().getEntityId()) {
                event.setCancelled(true);
                break;
            }
        }
        for (int i = 0; i < 4; ++i) {
            if (event.getSlot() == 36 + i && TempArmor.hasTempArmor((LivingEntity)event.getWhoClicked())) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityBendingDeath(final EntityBendingDeathEvent event) {
        if (event.getAbility() == null) {
            return;
        }
        PKListener.BENDING_ENTITY_DEATH.put(event.getEntity(), event.getAbility());
        if (event.getEntity() instanceof final Player player2) {
            if (ConfigManager.languageConfig.get().getBoolean("DeathMessages.Enabled")) {
                final Ability ability = event.getAbility();
                if (ability == null) {
                    return;
                }
                PKListener.BENDING_PLAYER_DEATH.put(player2, String.valueOf(ability.getElement().getColor()) + ability.getName());
                final Player player = (Player)event.getEntity();
                new BukkitRunnable() {
                    public void run() {
                        PKListener.BENDING_PLAYER_DEATH.remove(player);
                    }
                }.runTaskLater((Plugin)ProjectKorra.plugin, 20L);
            }
            if (event.getAttacker() == null) {
                return;
            }
            StatisticsMethods.addStatisticAbility(event.getAttacker().getUniqueId(), CoreAbility.getAbility(event.getAbility().getName()), Statistic.PLAYER_KILLS, 1L);
        }
        if (event.getAttacker() == null) {
            return;
        }
        StatisticsMethods.addStatisticAbility(event.getAttacker().getUniqueId(), CoreAbility.getAbility(event.getAbility().getName()), Statistic.TOTAL_KILLS, 1L);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final String e = (bPlayer == null || bPlayer.getElements().isEmpty()) ? "Nonbender" : ((bPlayer.getElements().size() > 1) ? "Avatar" : bPlayer.getElements().get(0).getName());
        final String element = ConfigManager.languageConfig.get().getString("Chat.Prefixes." + e);
        final ChatColor c = (bPlayer == null || bPlayer.getElements().isEmpty()) ? ChatColor.WHITE : ((bPlayer.getElements().size() > 1) ? Element.AVATAR.getColor() : bPlayer.getElements().get(0).getColor());
        event.setFormat(event.getFormat().replace((CharSequence)"{element}", String.valueOf(c) + element + String.valueOf(ChatColor.RESET)).replace((CharSequence)"{ELEMENT}", String.valueOf(c) + element + String.valueOf(ChatColor.RESET)).replace((CharSequence)"{elementcolor}", String.valueOf(c)).replace((CharSequence)"{ELEMENTCOLOR}", String.valueOf(c)));
        if (!ConfigManager.languageConfig.get().getBoolean("Chat.Enable")) {
            return;
        }
        ChatColor color = ChatColor.WHITE;
        if (bPlayer == null) {
            return;
        }
        if (player.hasPermission("bending.avatar") || bPlayer.getElements().size() > 1) {
            color = ChatColor.valueOf(ConfigManager.languageConfig.get().getString("Chat.Colors.Avatar"));
        }
        else {
            for (final Element element_ : Element.getMainElements()) {
                if (bPlayer.hasElement(element_)) {
                    color = element_.getColor();
                    break;
                }
            }
        }
        String format = ConfigManager.languageConfig.get().getString("Chat.Format");
        format = format.replace("<message>", "%2$s");
        format = format.replace((CharSequence)"<name>", String.valueOf(color) + player.getDisplayName() + String.valueOf(ChatColor.RESET));
        event.setFormat(format);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                return;
            }
            if (bPlayer.isChiBlocked()) {
                return;
            }
            if (FlightMultiAbility.getFlyingPlayers().contains(player.getUniqueId())) {
                final FlightMultiAbility fma = CoreAbility.getAbility(player, FlightMultiAbility.class);
                fma.cancel("taking damage");
            }
            if (bPlayer.hasElement(Element.EARTH) && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
                if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Shockwave")) {
                    new Shockwave(player, true);
                }
                else if (bPlayer.getBoundAbilityName().equalsIgnoreCase("Catapult")) {
                    new EarthPillars(player, true);
                }
            }
            if (bPlayer.hasElement(Element.AIR) && event.getCause() == EntityDamageEvent.DamageCause.FALL && bPlayer.getBoundAbilityName().equalsIgnoreCase("AirBurst")) {
                new AirBurst(player, true);
            }
            if (bPlayer.hasElement(Element.AIR) && event.getCause() == EntityDamageEvent.DamageCause.FALL && bPlayer.canBendPassive(CoreAbility.getAbility(GracefulDescent.class)) && bPlayer.canUsePassive(CoreAbility.getAbility(GracefulDescent.class), true) && CoreAbility.getAbility(GracefulDescent.class).isEnabled() && PassiveManager.hasPassive(player, CoreAbility.getAbility(GracefulDescent.class))) {
                event.setDamage(0.0);
                event.setCancelled(true);
            }
            else if (bPlayer.hasElement(Element.EARTH) && event.getCause() == EntityDamageEvent.DamageCause.FALL && bPlayer.canBendPassive(CoreAbility.getAbility(DensityShift.class)) && bPlayer.canUsePassive(CoreAbility.getAbility(DensityShift.class), true) && CoreAbility.getAbility(DensityShift.class).isEnabled() && PassiveManager.hasPassive(player, CoreAbility.getAbility(DensityShift.class))) {
                if (DensityShift.softenLanding(player)) {
                    event.setDamage(0.0);
                    event.setCancelled(true);
                }
            }
            else if (bPlayer.hasElement(Element.WATER) && event.getCause() == EntityDamageEvent.DamageCause.FALL && bPlayer.canBendPassive(CoreAbility.getAbility(HydroSink.class)) && bPlayer.canUsePassive(CoreAbility.getAbility(HydroSink.class)) && CoreAbility.getAbility(HydroSink.class).isEnabled() && PassiveManager.hasPassive(player, CoreAbility.getAbility(HydroSink.class)) && HydroSink.applyNoFall(player)) {
                event.setDamage(0.0);
                event.setCancelled(true);
            }
            if (bPlayer.hasElement(Element.CHI) && event.getCause() == EntityDamageEvent.DamageCause.FALL && bPlayer.canBendPassive(CoreAbility.getAbility(Acrobatics.class)) && bPlayer.canUsePassive(CoreAbility.getAbility(Acrobatics.class)) && CoreAbility.getAbility(Acrobatics.class).isEnabled() && PassiveManager.hasPassive(player, CoreAbility.getAbility(Acrobatics.class))) {
                final double eventDamage = event.getDamage();
                final double newDamage = event.getDamage() * Acrobatics.getFallReductionFactor();
                final double finalDamage = eventDamage - newDamage;
                event.setDamage(finalDamage);
                if (finalDamage <= 0.4) {
                    event.setCancelled(true);
                }
            }
            if (event.getCause() == EntityDamageEvent.DamageCause.FALL) {
                final FlightHandler.Flight flight = ProjectKorra.flightHandler.getInstance(player);
                if (flight != null && flight.getPlayer() == flight.getSource()) {
                    event.setCancelled(true);
                }
            }
            if (bPlayer.canBendPassive(CoreAbility.getAbility(HeatControl.class)) && bPlayer.hasElement(Element.FIRE) && bPlayer.canUsePassive(CoreAbility.getAbility(HeatControl.class)) && (event.getCause() == EntityDamageEvent.DamageCause.FIRE || event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK)) {
                event.setCancelled(!HeatControl.canBurn(player));
            }
            if (bPlayer.hasElement(Element.EARTH) && event.getCause() == EntityDamageEvent.DamageCause.SUFFOCATION && TempBlockManager.isTempBlock(player.getEyeLocation().getBlock())) {
                event.setDamage(0.0);
                event.setCancelled(true);
            }
            if (CoreAbility.getAbility(player, EarthArmor.class) != null) {
                final EarthArmor eartharmor = CoreAbility.getAbility(player, EarthArmor.class);
                eartharmor.updateAbsorbtion();
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCombatCancelFlightEvent(final CombatCancelFlightEvent e) {
        if (ProjectKorra.flightHandler.getInstance(e.getPlayer()) == null) {
            return;
        }
        e.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerDamageByPlayer(final EntityDamageByEntityEvent e) {
        final Entity source = e.getDamager();
        final Entity entity = e.getEntity();
        final FireBlastCharged fireball = FireBlastCharged.getFireball(source);
        if (fireball != null) {
            e.setCancelled(true);
            fireball.dealDamage(entity);
            return;
        }
        if (MovementHandler.isStopped(e.getDamager())) {
            final MovementHandler movementHandler = (MovementHandler)e.getDamager().getMetadata("movement:stop").get(0).value();
            final CoreAbility coreAbility = movementHandler.getAbility();
            if (movementHandler.isBlockAbilities() && !(coreAbility instanceof EarthGrab)) {
                e.setCancelled(true);
                return;
            }
        }
        if (entity instanceof final Player player) {
            Suffocate.remove(player);
        }
        if (source instanceof final Player sourcePlayer) {
            final BendingPlayer sourceBPlayer = BendingPlayer.getBendingPlayer(sourcePlayer);
            if (sourceBPlayer == null) {
                return;
            }
            final String boundAbil = sourceBPlayer.getBoundAbilityName();
            if (sourceBPlayer.getBoundAbility() != null) {
                if (!sourceBPlayer.isOnCooldown(boundAbil) && sourceBPlayer.canBendPassive(sourceBPlayer.getBoundAbility()) && e.getCause() == EntityDamageEvent.DamageCause.ENTITY_ATTACK && sourceBPlayer.getBoundAbility() instanceof ChiAbility && sourceBPlayer.canCurrentlyBendWithWeapons() && sourceBPlayer.isElementToggled(Element.CHI)) {
                    final boolean canCancel = sourceBPlayer.isToggled();
                    boolean shouldCancel = false;
                    if (boundAbil.equalsIgnoreCase("Paralyze")) {
                        new Paralyze(sourcePlayer, entity);
                    }
                    else if (boundAbil.equalsIgnoreCase("QuickStrike")) {
                        new QuickStrike(sourcePlayer, entity);
                        shouldCancel = canCancel;
                    }
                    else if (boundAbil.equalsIgnoreCase("SwiftKick")) {
                        new SwiftKick(sourcePlayer, entity);
                        shouldCancel = canCancel;
                    }
                    else if (boundAbil.equalsIgnoreCase("RapidPunch")) {
                        new RapidPunch(sourcePlayer, entity);
                        shouldCancel = canCancel;
                    }
                    if (shouldCancel) {
                        e.setCancelled(true);
                    }
                }
            }
            else if (e.getCause() == EntityDamageEvent.DamageCause.ENTITY_ATTACK && sourceBPlayer.canCurrentlyBendWithWeapons() && sourceBPlayer.isElementToggled(Element.CHI) && entity instanceof Player) {
                final Player targetPlayer = (Player)entity;
                if (ChiPassive.willChiBlock(sourcePlayer, targetPlayer)) {
                    ChiPassive.blockChi(targetPlayer);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerDeath(final PlayerDeathEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        if (event.getKeepInventory() && TempArmor.hasTempArmor((LivingEntity)event.getEntity())) {
            for (final TempArmor armor : TempArmor.getTempArmorList((LivingEntity)event.getEntity())) {
                armor.revert();
            }
        }
        if (event.getEntity().getKiller() != null && PKListener.BENDING_PLAYER_DEATH.containsKey(event.getEntity())) {
            String message = ConfigManager.languageConfig.get().getString("DeathMessages.Default");
            final String ability = PKListener.BENDING_PLAYER_DEATH.get(event.getEntity());
            final String tempAbility = ChatColor.stripColor(ability).replaceAll(" ", "");
            final CoreAbility coreAbil = CoreAbility.getAbility(tempAbility);
            Element element = null;
            final boolean isAvatarAbility = false;
            if (coreAbil != null) {
                element = coreAbil.getElement();
            }
            if (HorizontalVelocityTracker.hasBeenDamagedByHorizontalVelocity((Entity)event.getEntity()) && Arrays.asList(HorizontalVelocityTracker.abils).contains(tempAbility)) {
                if (ConfigManager.languageConfig.get().contains("Abilities." + element.getName() + "." + tempAbility + ".HorizontalVelocityDeath")) {
                    message = ConfigManager.languageConfig.get().getString("Abilities." + element.getName() + "." + tempAbility + ".HorizontalVelocityDeath");
                }
            }
            else if (element != null) {
                if (element instanceof final Element.SubElement subElement) {
                    element = subElement.getParentElement();
                }
                if (ConfigManager.languageConfig.get().contains("Abilities." + element.getName() + "." + tempAbility + ".DeathMessage")) {
                    message = ConfigManager.languageConfig.get().getString("Abilities." + element.getName() + "." + tempAbility + ".DeathMessage");
                }
                else if (ConfigManager.languageConfig.get().contains("Abilities." + element.getName() + ".Combo." + tempAbility + ".DeathMessage")) {
                    message = ConfigManager.languageConfig.get().getString("Abilities." + element.getName() + ".Combo." + tempAbility + ".DeathMessage");
                }
            }
            else if (ConfigManager.languageConfig.get().contains("Abilities.Avatar.Combo." + tempAbility + ".DeathMessage")) {
                message = ConfigManager.languageConfig.get().getString("Abilities.Avatar.Combo." + tempAbility + ".DeathMessage");
            }
            message = message.replace("{victim}", event.getEntity().getName()).replace("{attacker}", event.getEntity().getKiller().getName()).replace("{ability}", ability);
            event.setDeathMessage(message);
            PKListener.BENDING_PLAYER_DEATH.remove(event.getEntity());
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerInteraction(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (!PKListener.RIGHT_CLICK_INTERACT.contains(player.getUniqueId())) {
                final UUID uuid = player.getUniqueId();
                PKListener.RIGHT_CLICK_INTERACT.add(uuid);
                new BukkitRunnable() {
                    public void run() {
                        PKListener.RIGHT_CLICK_INTERACT.remove(uuid);
                    }
                }.runTaskLater((Plugin)this.plugin, 5L);
            }
            if (event.getHand() == EquipmentSlot.HAND && bPlayer.canCurrentlyBendWithWeapons()) {
                if (event.getClickedBlock() != null) {
                    ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.RIGHT_CLICK_BLOCK);
                }
                else {
                    ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.RIGHT_CLICK);
                }
            }
            if (bPlayer.getBoundAbilityName().equalsIgnoreCase("EarthSmash")) {
                new EarthSmash(player, com.projectkorra.projectkorra.util.ClickType.RIGHT_CLICK);
            }
            Vector eyesDirection = player.getEyeLocation().getDirection();
            eyesDirection = eyesDirection.multiply(1.5);
            final Location location = player.getEyeLocation().clone().add(eyesDirection);
            EarthGrab.getAbilitiesByHitLocation(location).forEach(EarthGrab::damageTrap);
        }
        if (MovementHandler.isStopped((Entity)player) || Bloodbending.isBloodbent((Entity)player) || Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMoveLight(final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, FireUnity.class, 1, () -> {
            final Block blockUnder = player.getLocation().getBlock().getRelative(BlockFace.DOWN);
            if (EarthAbility.isEarthbendable(player, blockUnder) || blockUnder.getType() == Material.SNOW_BLOCK) {
                if (blockUnder.getType() != Material.GLOWSTONE) {
                    final FileConfiguration config = ConfigManager.getConfig();
                    final int minLight = config.getInt("Abilities.Fire.FireUnity.MinLightLevel", 8);
                    final int revertTime = config.getInt("Abilities.Fire.FireUnity.TempBlockRevertTime", 5000);
                    final int lightLevel = blockUnder.getRelative(BlockFace.UP).getLightLevel();
                    if (lightLevel < minLight) {
                        TempBlockManager.createTempBlock(blockUnder, Material.GLOWSTONE).setRevertTime(revertTime);
                    }
                }
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFurnacePlace(final BlockPlaceEvent event) {
        final Player player = event.getPlayer();
        final Block placedBlock = event.getBlockPlaced();
        if (placedBlock.getType() != Material.FURNACE) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, FireUnity.class, 2, () -> {
            final TileState state = (TileState)placedBlock.getState();
            state.getPersistentDataContainer().set(PKListener.FIREUNITY_FURNACE_KEY, PersistentDataType.BYTE, (Object)1);
            state.update();
        });
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onFurnaceBurn(final FurnaceBurnEvent event) {
        final Block block = event.getBlock();
        if (block.getType() != Material.FURNACE) {
            return;
        }
        final Furnace state = (Furnace)block.getState();
        if (state.getPersistentDataContainer().has(PKListener.FIREUNITY_FURNACE_KEY, PersistentDataType.BYTE)) {
            final FileConfiguration config = ConfigManager.getConfig();
            final double speed = config.getDouble("Abilities.Fire.FireUnity.FurnaceSpeed", 2.0);
            state.setCookSpeedMultiplier(speed);
            state.update();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onShootArrow(final EntityShootBowEvent event) {
        final LivingEntity entity = event.getEntity();
        if (entity instanceof final Player player) {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(player, FireUnity.class, 5, () -> {
                final Entity patt66582$temp = event.getProjectile();
                if (patt66582$temp instanceof final Arrow arrow) {
                    arrow.setFireTicks(1200);
                }
            });
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onFireDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            if (event.getCause() == EntityDamageEvent.DamageCause.FIRE || event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK || event.getCause() == EntityDamageEvent.DamageCause.HOT_FLOOR || event.getCause() == EntityDamageEvent.DamageCause.LAVA) {
                ProjectKorra.getSkillUpgradeService().ifHasLevel(player, FireUnity.class, 3, () -> event.setDamage(event.getDamage() / 2.0));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onLavaDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (event.getCause() != EntityDamageEvent.DamageCause.LAVA) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, FireUnity.class, 4, () -> {
            final FileConfiguration config = ConfigManager.getConfig();
            final int duration = config.getInt("Abilities.Fire.FireUnity.LavaImmunityDuration", 3);
            final int cooldown = config.getInt("Abilities.Fire.FireUnity.LavaImmunityCooldown", 5);
            final long now = System.currentTimeMillis();
            long lastStart = 0L;
            if (player.getPersistentDataContainer().has(PKListener.FIREUNITY_LAVA_CD_KEY, PersistentDataType.LONG)) {
                lastStart = (long)player.getPersistentDataContainer().get(PKListener.FIREUNITY_LAVA_CD_KEY, PersistentDataType.LONG);
            }
            final long immunityEnd = lastStart + duration * 1000L;
            final long nextAllowed = lastStart + cooldown * 1000L;
            if (now < immunityEnd) {
                event.setCancelled(true);
            }
            else if (now >= nextAllowed) {
                player.getPersistentDataContainer().set(PKListener.FIREUNITY_LAVA_CD_KEY, PersistentDataType.LONG, (Object)now);
                event.setCancelled(true);
            }
        });
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerInteractEntity(final PlayerInteractAtEntityEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer.canCurrentlyBendWithWeapons()) {
            ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.RIGHT_CLICK_ENTITY);
        }
        if (event.getRightClicked().hasMetadata("temparmorstand")) {
            event.setCancelled(true);
            return;
        }
        if (MovementHandler.isStopped((Entity)player) || Bloodbending.isBloodbent((Entity)player) || Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        if (bPlayer.getBoundAbilityName().equalsIgnoreCase("HealingWaters") && event.getHand().equals((Object)EquipmentSlot.HAND)) {
            final HealingWaters instance = CoreAbility.getAbility(player, HealingWaters.class);
            if (instance != null && instance.charged) {
                instance.click();
                event.setCancelled(true);
                return;
            }
        }
        if (!PKListener.RIGHT_CLICK_INTERACT.contains(player.getUniqueId())) {
            final Entity rightClicked = event.getRightClicked();
            if (rightClicked instanceof final Player target) {
                if (FlightMultiAbility.getFlyingPlayers().contains(player.getUniqueId())) {
                    final FlightMultiAbility fma = CoreAbility.getAbility(player, FlightMultiAbility.class);
                    fma.requestCarry(target);
                    final UUID uuid = player.getUniqueId();
                    PKListener.RIGHT_CLICK_INTERACT.add(uuid);
                    new BukkitRunnable() {
                        public void run() {
                            PKListener.RIGHT_CLICK_INTERACT.remove(uuid);
                        }
                    }.runTaskLater((Plugin)this.plugin, 5L);
                }
                else if (FlightMultiAbility.getFlyingPlayers().contains(target.getUniqueId())) {
                    FlightMultiAbility.acceptCarryRequest(player, target);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerItemDamage(final PlayerItemDamageEvent event) {
        if (TempArmor.hasTempArmor((LivingEntity)event.getPlayer())) {
            final TempArmor armor = TempArmor.getVisibleTempArmor((LivingEntity)event.getPlayer());
            for (final ItemStack i : armor.getNewArmor()) {
                if (i != null && event.getItem().isSimilar(i)) {
                    event.setCancelled(true);
                    break;
                }
            }
        }
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        PKListener.JUMPS.put(player, player.getStatistic(org.bukkit.Statistic.JUMP));
        GeneralMethods.createBendingPlayer(player, player.getName());
        if (ProjectKorra.isStatisticsEnabled()) {
            ProjectKorra.statistics.load(player.getUniqueId());
        }
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
            PassiveManager.registerPassives(player);
            GeneralMethods.removeUnusableAbilities(player.getName());
            return;
        }, 5L);
        if (ConfigManager.languageConfig.get().getBoolean("Chat.Branding.JoinMessage.Enabled")) {
            Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
                final ChatColor color = ChatColor.valueOf(ConfigManager.languageConfig.get().getString("Chat.Branding.Color").toUpperCase());
                final String topBorder = ConfigManager.languageConfig.get().getString("Chat.Branding.Borders.TopBorder");
                final String bottomBorder = ConfigManager.languageConfig.get().getString("Chat.Branding.Borders.BottomBorder");
                if (!topBorder.isEmpty()) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', topBorder));
                }
                player.sendMessage(String.valueOf(color) + "This server is running ProjectKorra version " + ProjectKorra.plugin.getDescription().getVersion() + " for bending! Find out more at http://www.projectkorra.com!");
                if (!bottomBorder.isEmpty()) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', bottomBorder));
                }
            }, 80L);
        }
    }
    
    @EventHandler
    public void onPlayerChangeWorld(final PlayerChangedWorldEvent event) {
        PassiveManager.registerPassives(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerKick(final PlayerKickEvent event) {
        PKListener.JUMPS.remove(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    void onMoveInIcePrison(final EntityMoveEvent event) {
        final PersistentDataContainer persistentDataContainer = event.getEntity().getPersistentDataContainer();
        if (!persistentDataContainer.has(IcePrison.icePrisonMoveKey, PersistentDataType.LONG)) {
            return;
        }
        final long ms = (long)persistentDataContainer.get(IcePrison.icePrisonMoveKey, PersistentDataType.LONG);
        if (ms <= System.currentTimeMillis()) {
            return;
        }
        if (event.getFrom().toCenterLocation().add(0.0, -0.5, 0.0).distanceSquared(event.getTo()) < 0.25) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    void onMoveInFrostShell(final EntityMoveEvent event) {
        final PersistentDataContainer persistentDataContainer = event.getEntity().getPersistentDataContainer();
        if (!persistentDataContainer.has(FrostShell.frostShellMoveKey, PersistentDataType.LONG)) {
            return;
        }
        final long ms = (long)persistentDataContainer.get(FrostShell.frostShellMoveKey, PersistentDataType.LONG);
        if (ms <= System.currentTimeMillis()) {
            return;
        }
        if (event.getFrom().toCenterLocation().add(0.0, -0.5, 0.0).distanceSquared(event.getTo()) < 0.25) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    void onMoveInIcePrison(final PlayerMoveEvent event) {
        final PersistentDataContainer persistentDataContainer = event.getPlayer().getPersistentDataContainer();
        if (!persistentDataContainer.has(IcePrison.icePrisonMoveKey, PersistentDataType.LONG)) {
            return;
        }
        final long ms = (long)persistentDataContainer.get(IcePrison.icePrisonMoveKey, PersistentDataType.LONG);
        if (ms <= System.currentTimeMillis()) {
            return;
        }
        if (event.getFrom().toCenterLocation().add(0.0, -0.5, 0.0).distanceSquared(event.getTo()) < 0.25) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    void onMoveInFrostShell(final PlayerMoveEvent event) {
        final PersistentDataContainer persistentDataContainer = event.getPlayer().getPersistentDataContainer();
        if (!persistentDataContainer.has(FrostShell.frostShellMoveKey, PersistentDataType.LONG)) {
            return;
        }
        final long ms = (long)persistentDataContainer.get(FrostShell.frostShellMoveKey, PersistentDataType.LONG);
        if (ms <= System.currentTimeMillis()) {
            return;
        }
        if (event.getFrom().toCenterLocation().add(0.0, -0.5, 0.0).distanceSquared(event.getTo()) < 0.25) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    void onAttackInIcePrison(final EntityDamageByEntityEvent event) {
        final PersistentDataContainer persistentDataContainer = event.getDamager().getPersistentDataContainer();
        if (!persistentDataContainer.has(IcePrison.icePrisonAttackKey, PersistentDataType.LONG)) {
            return;
        }
        final long ms = (long)persistentDataContainer.get(IcePrison.icePrisonAttackKey, PersistentDataType.LONG);
        if (ms <= System.currentTimeMillis()) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerMove(final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (MovementHandler.isStopped((Entity)player)) {
            if (event.getTo().getX() != event.getFrom().getX() || event.getTo().getZ() != event.getFrom().getZ() || event.getTo().getY() > event.getFrom().getY()) {
                event.setCancelled(true);
                return;
            }
        }
        else if (CoreAbility.hasAbilitySuper(player, WaterSpout.class, WaterSpoutAdm.class) || CoreAbility.hasAbility(player, AirSpout.class)) {
            Vector vel = new Vector();
            vel.setX(event.getTo().getX() - event.getFrom().getX());
            vel.setZ(event.getTo().getZ() - event.getFrom().getZ());
            final double currentSpeed = vel.length();
            final double maxSpeed = 0.2;
            if (currentSpeed > 0.2) {
                vel = vel.normalize().multiply(0.2);
                event.getPlayer().setVelocity(vel);
            }
        }
        else if (Bloodbending.isBloodbent((Entity)player)) {
            final BendingPlayer bender = Bloodbending.getBloodbender((Entity)player);
            if (bender.isAvatarState()) {
                event.setCancelled(true);
                return;
            }
            double distance1 = 0.0;
            double distance2 = 0.0;
            final Location loc = Bloodbending.getBloodbendingLocation((Entity)player);
            if (player.getWorld().equals(loc.getWorld())) {
                distance1 = event.getFrom().distanceSquared(loc);
                distance2 = event.getTo().distanceSquared(loc);
            }
            if (distance1 == 0.0 && distance2 == 0.0) {
                return;
            }
            if ((distance1 > distance2 || distance1 < distance2) && !player.getVelocity().equals((Object)Bloodbending.getBloodbendingVector((Entity)player))) {
                player.setVelocity(Bloodbending.getBloodbendingVector((Entity)player));
                return;
            }
        }
        else if (bPlayer != null) {
            if ((event.getTo().getX() != event.getFrom().getX() || event.getTo().getY() != event.getFrom().getY() || event.getTo().getZ() != event.getFrom().getZ()) && (bPlayer.hasElement(Element.AIR) || bPlayer.hasElement(Element.CHI))) {
                PassiveHandler.checkExhaustionPassives(player);
            }
            if (event.getTo().getBlock() != event.getFrom().getBlock()) {
                FirePassive.handle(player);
            }
        }
        if (event.getTo().getY() > event.getFrom().getY() && player.getLocation().getBlock().getType() != Material.VINE && player.getLocation().getBlock().getType() != Material.LADDER) {
            final int current = player.getStatistic(org.bukkit.Statistic.JUMP);
            final int last = (PKListener.JUMPS.get(player) == null) ? -1 : PKListener.JUMPS.get(player);
            if (last != current) {
                PKListener.JUMPS.put(player, current);
                final double yDif = event.getTo().getY() - event.getFrom().getY();
                if ((yDif < 0.035 || yDif > 0.037) && (yDif < 0.116 || yDif > 0.118)) {
                    Bukkit.getServer().getPluginManager().callEvent((Event)new PlayerJumpEvent(player, yDif));
                }
            }
        }
    }
    
    @EventHandler
    public void onPlayerGamemodeChange(final PlayerGameModeChangeEvent event) {
        final Player player = event.getPlayer();
        if (event.getNewGameMode() == GameMode.SPECTATOR) {
            Commands.invincible.add(player.getName());
        }
        else if (event.getNewGameMode() != GameMode.SPECTATOR) {
            Commands.invincible.remove(player.getName());
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (ProjectKorra.isStatisticsEnabled()) {
            ProjectKorra.statistics.store(player.getUniqueId());
        }
        if (bPlayer != null) {
            bPlayer.cancelControlTask();
            ProjectKorra.cooldowns.saveCooldowns(bPlayer.getUUID(), bPlayer.getCooldowns());
            final StoredBendingPlayer storedBendingPlayer = BendingPlayerManager.getStoredBendingPlayer(player.getUniqueId());
            storedBendingPlayer.setToggled(bPlayer.isToggled());
            storedBendingPlayer.setTremorSense(bPlayer.isTremorSensing());
            storedBendingPlayer.setIllumination(bPlayer.isIlluminating());
            storedBendingPlayer.setToggledPassives(bPlayer.getToggledPassiveAbilities());
        }
        Commands.invincible.remove(player.getName());
        Preset.unloadPreset(player);
        if (TempArmor.hasTempArmor((LivingEntity)player)) {
            for (final TempArmor armor : TempArmor.getTempArmorList((LivingEntity)player)) {
                armor.revert();
            }
        }
        if (MetalClips.isControlled((LivingEntity)event.getPlayer())) {
            MetalClips.removeControlledEnitity((LivingEntity)event.getPlayer());
        }
        MultiAbilityManager.remove(player);
        PKListener.JUMPS.remove(player);
        for (final CoreAbility ca : CoreAbility.getAbilities()) {
            final Ability ability = CoreAbility.getAbility(event.getPlayer(), (Class<Ability>)ca.getClass());
            if (ability != null) {
                ability.remove();
            }
        }
        BendingPlayer.removeBendingPlayer(player.getUniqueId());
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerSneak(final PlayerToggleSneakEvent event) {
        final Player p = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(p);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.canCurrentlyBendWithWeapons()) {
            if (p.isSneaking()) {
                ComboManager.addComboAbility(p, com.projectkorra.projectkorra.util.ClickType.SHIFT_UP);
            }
            else {
                ComboManager.addComboAbility(p, com.projectkorra.projectkorra.util.ClickType.SHIFT_DOWN);
            }
        }
        final String abilityName = bPlayer.getBoundAbilityName();
        if (Suffocate.isBreathbent((Entity)p) && (!abilityName.equalsIgnoreCase("AirSwipe") || !abilityName.equalsIgnoreCase("FireBlast") || !abilityName.equalsIgnoreCase("EarthBlast") || !abilityName.equalsIgnoreCase("WaterManipulation")) && !p.isSneaking()) {
            event.setCancelled(true);
        }
        if ((MovementHandler.isStopped((Entity)p) || Bloodbending.isBloodbent((Entity)p)) && !p.isSneaking()) {
            event.setCancelled(true);
            return;
        }
        if (bPlayer.isChiBlocked()) {
            event.setCancelled(true);
            return;
        }
        if (!p.isSneaking()) {
            BlockSource.update(p, com.projectkorra.projectkorra.util.ClickType.SHIFT_DOWN);
        }
        if (PassiveManager.hasPassive(p, CoreAbility.getAbility(FerroControl.class))) {
            new FerroControl(p);
        }
        else if (PassiveManager.hasPassive(p, CoreAbility.getAbility(FastSwim.class))) {
            new FastSwim(p);
        }
        AirScooter.check(p);
        final CoreAbility coreAbil = bPlayer.getBoundAbility();
        final String abil = bPlayer.getBoundAbilityName();
        if (coreAbil == null) {
            return;
        }
        if (!p.isSneaking() && bPlayer.canBendIgnoreCooldowns(coreAbil)) {
            if (coreAbil instanceof AddonAbility) {
                return;
            }
            if (coreAbil instanceof AirAbility && bPlayer.isElementToggled(Element.AIR) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Tornado")) {
                    new Tornado(p);
                }
                else if (abil.equalsIgnoreCase("TornadoAdm")) {
                    new TornadoAdm(p);
                }
                else if (abil.equalsIgnoreCase("AirBlast")) {
                    AirBlast.setOrigin(p);
                }
                else if (abil.equalsIgnoreCase("AirBurst")) {
                    new AirBurst(p, false);
                }
                else if (abil.equalsIgnoreCase("AirSuction")) {
                    AirSuction.setOrigin(p);
                }
                else if (abil.equalsIgnoreCase("AirSwipe")) {
                    new AirSwipe(p, true);
                }
                else if (abil.equalsIgnoreCase("AirShield")) {
                    new AirShield(p);
                }
                else if (abil.equalsIgnoreCase("AirShieldAdm")) {
                    new AirShieldAdm(p);
                }
                else if (abil.equalsIgnoreCase("Suffocate")) {
                    new Suffocate(p);
                }
            }
            if (coreAbil instanceof WaterAbility && bPlayer.isElementToggled(Element.WATER) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Bloodbending")) {
                    new Bloodbending(p);
                }
                else if (abil.equalsIgnoreCase("IceBlast")) {
                    new IceBlast(p);
                }
                else if (abil.equalsIgnoreCase("IceSpike")) {
                    new IceSpikeBlast(p);
                }
                else if (abil.equalsIgnoreCase("OctopusForm")) {
                    OctopusForm.form(p);
                }
                else if (abil.equalsIgnoreCase("OctopusFormAdm")) {
                    new OctopusFormAdm(p);
                }
                else if (abil.equalsIgnoreCase("PhaseChange")) {
                    final PhaseChange pc = CoreAbility.getAbility(p, PhaseChange.class);
                    if (pc == null) {
                        new PhaseChange(p, PhaseChange.PhaseChangeType.MELT);
                    }
                    else {
                        pc.startNewType(PhaseChange.PhaseChangeType.MELT);
                    }
                }
                else if (abil.equalsIgnoreCase("PhaseChangeAdm")) {
                    final PhaseChangeAdm pc2 = CoreAbility.getAbility(p, PhaseChangeAdm.class);
                    if (pc2 == null) {
                        new PhaseChangeAdm(p, PhaseChange.PhaseChangeType.MELT);
                    }
                    else {
                        pc2.startNewType(PhaseChange.PhaseChangeType.MELT);
                    }
                }
                else if (abil.equalsIgnoreCase("WaterManipulation")) {
                    new WaterManipulation(p);
                }
                else if (abil.equalsIgnoreCase("WaterBubble")) {
                    new WaterBubble(p, true);
                }
                else if (abil.equalsIgnoreCase("Surge")) {
                    SurgeWall.form(p);
                }
                else if (abil.equalsIgnoreCase("SurgeAdm")) {
                    SurgeWallAdm.formAdm(p);
                }
                else if (abil.equalsIgnoreCase("Torrent")) {
                    Torrent.create(p);
                }
                else if (abil.equalsIgnoreCase("WaterArms")) {
                    new WaterArms(p);
                }
                if (abil.equalsIgnoreCase("HealingWaters")) {
                    new HealingWaters(p);
                }
            }
            if (coreAbil instanceof EarthAbility && bPlayer.isElementToggled(Element.EARTH) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Catapult")) {
                    new Catapult(p, true);
                }
                else if (abil.equalsIgnoreCase("EarthBlast")) {
                    new EarthBlast(p);
                }
                else if (abil.equalsIgnoreCase("EarthArmor")) {
                    new EarthArmor(p);
                }
                else if (abil.equalsIgnoreCase("RaiseEarth")) {
                    new RaiseEarthWall(p);
                }
                else if (abil.equalsIgnoreCase("Collapse")) {
                    new CollapseWall(p);
                }
                else if (abil.equalsIgnoreCase("Shockwave")) {
                    new Shockwave(p, false);
                }
                else if (abil.equalsIgnoreCase("EarthTunnel")) {
                    new EarthTunnel(p);
                }
                else if (abil.equalsIgnoreCase("EarthTunnelAdm")) {
                    new EarthTunnelAdm(p);
                }
                else if (abil.equalsIgnoreCase("Tremorsense")) {
                    bPlayer.toggleTremorSense();
                }
                else if (abil.equalsIgnoreCase("Extraction")) {
                    new Extraction(p);
                }
                else if (abil.equalsIgnoreCase("LavaFlow")) {
                    new LavaFlow(p, LavaFlow.AbilityType.SHIFT);
                }
                else if (abil.equalsIgnoreCase("LavaFlowAdm")) {
                    new LavaFlowAdm(p, LavaFlow.AbilityType.SHIFT);
                }
                else if (abil.equalsIgnoreCase("EarthSmash")) {
                    new EarthSmash(p, com.projectkorra.projectkorra.util.ClickType.SHIFT_DOWN);
                }
                else if (abil.equalsIgnoreCase("MetalClips")) {
                    final MetalClips clips = CoreAbility.getAbility(p, MetalClips.class);
                    if (clips != null) {
                        if (clips.getTargetEntity() == null) {
                            clips.setMagnetized(true);
                        }
                        else {
                            clips.setControlling(true);
                        }
                    }
                    else {
                        new MetalClips(p, 1);
                    }
                }
                else if (abil.equalsIgnoreCase("EarthGrab")) {
                    new EarthGrab(p, EarthGrab.GrabMode.DRAG);
                }
            }
            if (coreAbil instanceof FireAbility && bPlayer.isElementToggled(Element.FIRE) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Blaze")) {
                    new BlazeRing(p);
                }
                else if (abil.equalsIgnoreCase("FireBlast")) {
                    new FireBlastCharged(p);
                }
                else if (abil.equalsIgnoreCase("HeatControl")) {
                    new HeatControl(p, HeatControl.HeatControlType.COOK);
                }
                else if (abil.equalsIgnoreCase("FireBurst")) {
                    new FireBurst(p);
                }
                else if (abil.equalsIgnoreCase("FireShield")) {
                    new FireShield(p, true);
                }
                else if (abil.equalsIgnoreCase("Lightning")) {
                    new Lightning(p);
                }
                else if (abil.equalsIgnoreCase("Combustion")) {
                    new Combustion(p);
                }
                else if (abil.equalsIgnoreCase("FireManipulation")) {
                    new FireManipulation(p, FireManipulation.FireManipulationType.SHIFT);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerSwapItems(final PlayerSwapHandItemsEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final ItemStack main = event.getMainHandItem();
        final ItemStack off = event.getOffHandItem();
        if (main.getType() == Material.AIR && (off == null || off.getType() == Material.AIR)) {
            ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.OFFHAND_TRIGGER);
        }
    }
    
    @EventHandler
    public void onPlayerSwing(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (PKListener.RIGHT_CLICK_INTERACT.contains(player.getUniqueId())) {
            return;
        }
        final Entity target = GeneralMethods.getTargetedEntity(player, 3.0);
        if (bPlayer.canCurrentlyBendWithWeapons()) {
            if (target != null && !target.equals(player) && target instanceof LivingEntity) {
                ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.LEFT_CLICK_ENTITY);
            }
            else {
                ComboManager.addComboAbility(player, com.projectkorra.projectkorra.util.ClickType.LEFT_CLICK);
            }
        }
        if (Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        if (Bloodbending.isBloodbent((Entity)player) && !bPlayer.getBoundAbilityName().equalsIgnoreCase("AvatarState")) {
            event.setCancelled(true);
            return;
        }
        if (MovementHandler.isStopped((Entity)player)) {
            if (player.hasMetadata("movement:stop")) {
                final MovementHandler movementHandler = (MovementHandler)player.getMetadata("movement:stop").get(0).value();
                final CoreAbility coreAbility = movementHandler.getAbility();
                if (movementHandler.isBlockAbilities() && !(coreAbility instanceof EarthGrab)) {
                    event.setCancelled(true);
                    return;
                }
            }
        }
        else {
            if (bPlayer.isChiBlocked()) {
                event.setCancelled(true);
                return;
            }
            if (GeneralMethods.isInteractable(player.getTargetBlock((Set)new HashSet(), 5))) {
                event.setCancelled(true);
                return;
            }
            if (player.getInventory().getItemInMainHand().getType() == Material.FISHING_ROD) {
                return;
            }
        }
        final IceBullet iceBullet = CoreAbility.getAbility(player, IceBullet.class);
        if (iceBullet != null) {
            new IceBullet.IceBulletLeftClick(player);
        }
        BlockSource.update(player, com.projectkorra.projectkorra.util.ClickType.LEFT_CLICK);
        AirScooter.check(player);
        String abil = bPlayer.getBoundAbilityName();
        final CoreAbility coreAbility2 = bPlayer.getBoundAbility();
        if (coreAbility2 == null && !MultiAbilityManager.hasMultiAbilityBound(player)) {
            return;
        }
        if (bPlayer.canBendIgnoreCooldowns(coreAbility2)) {
            if (coreAbility2 instanceof AddonAbility) {
                return;
            }
            if (coreAbility2 instanceof AirAbility && bPlayer.isElementToggled(Element.AIR) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("AirBlast")) {
                    new AirBlast(player);
                }
                else if (abil.equalsIgnoreCase("AirSuction")) {
                    new AirSuction(player);
                }
                else if (abil.equalsIgnoreCase("AirBurst")) {
                    AirBurst.coneBurst(player);
                }
                else if (abil.equalsIgnoreCase("AirScooter")) {
                    new AirScooter(player);
                }
                else if (abil.equalsIgnoreCase("AirSwipe")) {
                    new AirSwipe(player);
                }
                else if (abil.equalsIgnoreCase("Flight")) {
                    new FlightMultiAbility(player);
                    return;
                }
            }
            if (coreAbility2 instanceof WaterAbility && bPlayer.isElementToggled(Element.WATER) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("SnowballStrike")) {
                    new SnowballStrike(player);
                }
                else if (abil.equalsIgnoreCase("Bloodbending")) {
                    Bloodbending.launch(player);
                }
                else if (abil.equalsIgnoreCase("IceBlast")) {
                    IceBlast.activate(player);
                }
                else if (abil.equalsIgnoreCase("IceSpike")) {
                    IceSpikeBlast.activate(player);
                }
                else if (abil.equalsIgnoreCase("OctopusForm")) {
                    new OctopusForm(player);
                }
                else if (abil.equalsIgnoreCase("OctopusFormAdm")) {
                    final OctopusFormAdm octopusFormAdm = CoreAbility.getAbility(player, OctopusFormAdm.class);
                    if (octopusFormAdm != null) {
                        octopusFormAdm.attack();
                    }
                }
                else if (abil.equalsIgnoreCase("PhaseChange")) {
                    final PhaseChange pc = CoreAbility.getAbility(player, PhaseChange.class);
                    if (pc == null) {
                        new PhaseChange(player, PhaseChange.PhaseChangeType.FREEZE);
                    }
                    else {
                        pc.startNewType(PhaseChange.PhaseChangeType.FREEZE);
                    }
                }
                else if (abil.equalsIgnoreCase("PhaseChangeAdm")) {
                    final PhaseChangeAdm pc2 = CoreAbility.getAbility(player, PhaseChangeAdm.class);
                    if (pc2 == null) {
                        new PhaseChangeAdm(player, PhaseChange.PhaseChangeType.FREEZE);
                    }
                    else {
                        pc2.startNewType(PhaseChange.PhaseChangeType.FREEZE);
                    }
                }
                else if (abil.equalsIgnoreCase("WaterBubble")) {
                    new WaterBubble(player, false);
                }
                else if (abil.equalsIgnoreCase("WaterSpout")) {
                    new WaterSpout(player);
                }
                else if (abil.equalsIgnoreCase("WaterSpoutAdm")) {
                    new WaterSpoutAdm(player);
                }
                else if (abil.equalsIgnoreCase("WaterManipulation")) {
                    WaterManipulation.moveWater(player);
                }
                else if (abil.equalsIgnoreCase("Surge")) {
                    new SurgeWall(player);
                }
                else if (abil.equalsIgnoreCase("SurgeAdm")) {
                    new SurgeWallAdm(player);
                }
                else if (abil.equalsIgnoreCase("Torrent")) {
                    new Torrent(player);
                }
            }
            if (coreAbility2 instanceof EarthAbility && bPlayer.isElementToggled(Element.EARTH) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Catapult")) {
                    new Catapult(player, false);
                }
                else if (abil.equalsIgnoreCase("EarthBlast")) {
                    EarthBlast.throwEarth(player);
                }
                else if (abil.equalsIgnoreCase("RaiseEarth")) {
                    new RaiseEarth(player);
                }
                else if (abil.equalsIgnoreCase("Collapse")) {
                    new Collapse(player);
                }
                else if (abil.equalsIgnoreCase("Shockwave")) {
                    Shockwave.coneShockwave(player);
                }
                else if (abil.equalsIgnoreCase("EarthArmor")) {
                    final EarthArmor armor = CoreAbility.getAbility(player, EarthArmor.class);
                    if (armor != null && armor.isFormed()) {
                        armor.click();
                    }
                }
                else if (abil.equalsIgnoreCase("Tremorsense")) {
                    new Tremorsense(player, true);
                }
                else if (abil.equalsIgnoreCase("MetalClips")) {
                    final MetalClips clips = CoreAbility.getAbility(player, MetalClips.class);
                    if (clips == null) {
                        new MetalClips(player, 0);
                    }
                    else if (clips.getMetalClipsCount() < (player.hasPermission("bending.ability.MetalClips.4clips") ? 4 : 3)) {
                        clips.shootMetal();
                    }
                    else if (clips.getMetalClipsCount() == 4 && clips.isCanUse4Clips()) {
                        clips.crush();
                    }
                }
                else if (abil.equalsIgnoreCase("LavaSurge")) {
                    final LavaSurge surge = CoreAbility.getAbility(player, LavaSurge.class);
                    if (surge != null) {
                        surge.launch();
                    }
                }
                else if (abil.equalsIgnoreCase("LavaFlow")) {
                    new LavaFlow(player, LavaFlow.AbilityType.CLICK);
                }
                else if (abil.equalsIgnoreCase("LavaFlowAdm")) {
                    new LavaFlowAdm(player, LavaFlow.AbilityType.CLICK);
                }
                else if (abil.equalsIgnoreCase("EarthSmash")) {
                    new EarthSmash(player, com.projectkorra.projectkorra.util.ClickType.LEFT_CLICK);
                }
                else if (abil.equalsIgnoreCase("EarthGrab")) {
                    new EarthGrab(player, EarthGrab.GrabMode.PROJECTING);
                }
            }
            if (coreAbility2 instanceof FireAbility && bPlayer.isElementToggled(Element.FIRE) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("Blaze")) {
                    new Blaze(player);
                }
                else if (abil.equalsIgnoreCase("FireBlast")) {
                    new FireBlast(player);
                }
                else if (abil.equalsIgnoreCase("FireJet")) {
                    new FireJet(player);
                }
                else if (abil.equalsIgnoreCase("HeatControl")) {
                    new HeatControl(player, HeatControl.HeatControlType.MELT);
                }
                else if (abil.equalsIgnoreCase("Illumination")) {
                    if (ConfigManager.defaultConfig.get().getBoolean("Abilities.Fire.Illumination.Passive")) {
                        bPlayer.toggleIllumination();
                    }
                    else {
                        new Illumination(player);
                    }
                }
                else if (abil.equalsIgnoreCase("FireBurst")) {
                    FireBurst.coneBurst(player);
                }
                else if (abil.equalsIgnoreCase("FireShield")) {
                    new FireShield(player);
                }
                else if (abil.equalsIgnoreCase("WallOfFire")) {
                    new WallOfFire(player);
                }
                else if (abil.equalsIgnoreCase("Combustion")) {
                    Combustion.explode(player);
                }
                else if (abil.equalsIgnoreCase("FireManipulation")) {
                    if (CoreAbility.hasAbility(player, FireManipulation.class)) {
                        final FireManipulation fireManip = CoreAbility.getAbility(player, FireManipulation.class);
                        if (fireManip.getFireManipulationType() == FireManipulation.FireManipulationType.SHIFT) {
                            fireManip.click();
                        }
                    }
                    else {
                        new FireManipulation(player, FireManipulation.FireManipulationType.CLICK);
                    }
                }
            }
            if (coreAbility2 instanceof ChiAbility && bPlayer.isElementToggled(Element.CHI) && bPlayer.canCurrentlyBendWithWeapons()) {
                if (abil.equalsIgnoreCase("HighJump")) {
                    new HighJump(player);
                }
                else if (abil.equalsIgnoreCase("Smokescreen")) {
                    new Smokescreen(player);
                }
            }
        }
        if (MultiAbilityManager.hasMultiAbilityBound(player)) {
            abil = MultiAbilityManager.getBoundMultiAbility(player);
            if (abil.equalsIgnoreCase("WaterArms")) {
                new WaterArms(player);
            }
            else if (abil.equalsIgnoreCase("Flight")) {
                new FlightMultiAbility(player);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerItemDrop(final PlayerDropItemEvent event) {
        final Player player = event.getPlayer();
        GeneralMethods.getAbilityNameFromItem(event.getItemDrop().getItemStack()).ifPresent(ability -> event.getItemDrop().remove());
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.getBoundAbility() == null) {
            return;
        }
        PKListener.PLAYER_DROPPED_ITEM.add(player);
    }
    
    @EventHandler
    void onBlockForming(final EntityChangeBlockEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final FallingBlock fb) {
            if (fb.getScoreboardTags().contains("preventForming")) {
                event.setCancelled(true);
                fb.remove();
            }
            GeneralMethods.handleEntityBlockChangeEvent(event);
        }
    }
    
    @EventHandler
    void onEntityRemove(final EntityRemoveFromWorldEvent event) {
        GeneralMethods.handleEntityRemoveEvent(event);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteractWaterUnity(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final WaterUnity waterUnity = CoreAbility.getAbility(player, WaterUnity.class);
        if (waterUnity == null) {
            return;
        }
        if (event.getAction() == Action.RIGHT_CLICK_AIR) {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(player, waterUnity, 4, () -> {
                final ItemStack item = event.getItem();
                if (item == null || item.getType() != Material.GLASS_BOTTLE) {
                    return;
                }
                else {
                    item.subtract();
                    final ItemStack waterBottle = new ItemStack(Material.POTION);
                    final PotionMeta potionMeta = (PotionMeta)waterBottle.getItemMeta();
                    potionMeta.setBasePotionData(new PotionData(PotionType.WATER));
                    waterBottle.setItemMeta((ItemMeta)potionMeta);
                    player.getInventory().addItem(new ItemStack[] { waterBottle });
                    return;
                }
            });
        }
        if (event.getAction() == Action.LEFT_CLICK_AIR) {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(player, waterUnity, 5, () -> {
                final ItemStack item2 = event.getItem();
                if (item2 == null) {
                    waterUnity.fish();
                }
            });
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        if (PKListener.PLAYER_DROPPED_ITEM.contains(player)) {
            PKListener.PLAYER_DROPPED_ITEM.remove(player);
            return;
        }
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        if (event.getAction() != Action.LEFT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_AIR) {
            return;
        }
        if (event.getAction() == Action.LEFT_CLICK_BLOCK && event.isCancelled()) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (PKListener.RIGHT_CLICK_INTERACT.contains(player.getUniqueId())) {
            return;
        }
        final PlayerSwingEvent swingEvent = new PlayerSwingEvent(event.getPlayer());
        Bukkit.getPluginManager().callEvent((Event)swingEvent);
        if (swingEvent.isCancelled()) {
            event.setCancelled(true);
            return;
        }
        final String boundAbilityName = bPlayer.getBoundAbilityName();
        if (event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK) {
            PKListener.ABILITY_BY_LMB.getOrDefault(boundAbilityName, __ -> {}).accept(player);
        }
    }
    
    @EventHandler
    public void onPlayerSwingEvent(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final FireClip fireClip = CoreAbility.getAbility(event.getPlayer(), FireClip.class);
        if (fireClip != null && fireClip.isStarted()) {
            FireClip.fireShot(player);
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onItemSwitch(final PlayerItemHeldEvent event) {
        final Player player = event.getPlayer();
        final int previousSlot = event.getPreviousSlot();
        final PlayerInventory inventory = player.getInventory();
        final ItemStack item = inventory.getItem(previousSlot);
        if (item == null || item.getType().isAir()) {
            return;
        }
        NBT.get(item, nbt -> {
            if (!(!nbt.hasTag("elementcraftability"))) {
                final String abilityName = nbt.getString("elementcraftability");
                final CoreAbility ability = CoreAbility.getAbility(player, abilityName);
                if (ability != null) {
                    ability.remove();
                }
            }
        });
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerSwingLowest(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final String abil = bPlayer.getBoundAbilityName();
        final CoreAbility coreAbility = bPlayer.getBoundAbility();
        if (coreAbility == null && !MultiAbilityManager.hasMultiAbilityBound(player)) {
            return;
        }
        if (coreAbility instanceof AvatarAbility && bPlayer.canBend(coreAbility, CanBendQuery.builder().ignoreCooldowns(true).ignoreChiBlocked(true).ignoreBloodBent(true).ignoreParalyze(true).ignoreMetalClips(true).build()) && abil.equalsIgnoreCase("AvatarState")) {
            new AvatarState(player);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onEntityRegainHealthEvent(final EntityRegainHealthEvent e) {
        final Entity entity = e.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer == null) {
            return;
        }
        final CoreAbility ability = CoreAbility.getAbility(AvatarState.class);
        if (ability == null) {
            return;
        }
        if (bendingPlayer.isOnCooldown(ability)) {
            final double health = player.getHealth();
            final double newHealth = health + e.getAmount();
            if (newHealth >= 6.0) {
                e.setAmount(6.0 - health);
            }
        }
    }
    
    @EventHandler
    public void onPlayerInteractEvent(final PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        if (event.getAction() != Action.LEFT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_AIR) {
            return;
        }
        if (event.getAction() == Action.LEFT_CLICK_BLOCK && event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        if (Bloodbending.isBloodbent((Entity)player) && !bPlayer.getBoundAbilityName().equalsIgnoreCase("AvatarState")) {
            event.setCancelled(true);
            return;
        }
        if (MovementHandler.isStopped((Entity)player) && player.hasMetadata("movement:stop")) {
            final MovementHandler movementHandler = (MovementHandler)player.getMetadata("movement:stop").get(0).value();
            final CoreAbility coreAbility = movementHandler.getAbility();
            if (movementHandler.isBlockAbilities() && !(coreAbility instanceof EarthGrab)) {
                event.setCancelled(true);
                return;
            }
        }
        if (bPlayer.isChiBlocked()) {
            event.setCancelled(true);
            return;
        }
        if (GeneralMethods.isInteractable(player.getTargetBlock((Set)new HashSet(), 5))) {
            event.setCancelled(true);
            return;
        }
        if (player.getInventory().getItemInMainHand().getType() == Material.FISHING_ROD) {
            return;
        }
        final String ability = bPlayer.getBoundAbilityName();
        final CoreAbility coreAbility = bPlayer.getBoundAbility();
        if (coreAbility == null && !MultiAbilityManager.hasMultiAbilityBound(player)) {
            return;
        }
        final IceBullet iceBullet = CoreAbility.getAbility(player, IceBullet.class);
        if (iceBullet != null) {
            new IceBullet.IceBulletRightClick(player);
        }
        if (!bPlayer.canBendIgnoreCooldowns(coreAbility)) {
            return;
        }
        if (coreAbility instanceof AddonAbility) {
            return;
        }
        if (coreAbility instanceof AirAbility && bPlayer.isElementToggled(Element.AIR) && bPlayer.canCurrentlyBendWithWeapons() && ability.equalsIgnoreCase("AirSpout")) {
            new AirSpout(player);
            return;
        }
        if (coreAbility instanceof ChiAbility && bPlayer.isElementToggled(Element.CHI) && bPlayer.canCurrentlyBendWithWeapons()) {
            if (ability.equalsIgnoreCase("WarriorStance")) {
                new WarriorStance(player);
                return;
            }
            if (ability.equalsIgnoreCase("AcrobatStance")) {
                new AcrobatStance(player);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerToggleFlight(final PlayerToggleFlightEvent event) {
        final Player player = event.getPlayer();
        if (CoreAbility.hasAbilitySuper(player, Tornado.class, TornadoAdm.class) || Bloodbending.isBloodbent((Entity)player) || Suffocate.isBreathbent((Entity)player) || CoreAbility.hasAbility(player, FireJet.class)) {
            event.setCancelled(player.getGameMode() != GameMode.CREATIVE);
            return;
        }
        if (FlightMultiAbility.getFlyingPlayers().contains(player.getUniqueId()) && player.isFlying()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerToggleGlide(final EntityToggleGlideEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            if (FlightMultiAbility.getFlyingPlayers().contains(player.getUniqueId()) && player.isGliding()) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onProjectileHit(final ProjectileHitEvent event) {
        final Integer id = event.getEntity().getEntityId();
        final Smokescreen smokescreen = Smokescreen.getSnowballs().get(id);
        if (smokescreen != null) {
            final Location loc = event.getEntity().getLocation();
            Smokescreen.playEffect(loc);
            for (final Entity en : GeneralMethods.getEntitiesAroundPoint(loc, smokescreen.getRadius())) {
                smokescreen.applyBlindness(en);
            }
            Smokescreen.getSnowballs().remove(id);
        }
        final ProjectileSource shooter = event.getEntity().getShooter();
        if (shooter instanceof final Player player) {
            final Entity hitEntity = event.getHitEntity();
            final SnowballShoot snowballShootAbility = CoreAbility.getAbility(player, SnowballShoot.class);
            if (snowballShootAbility != null) {
                if (hitEntity instanceof final LivingEntity livingEntity) {
                    snowballShootAbility.shoot(livingEntity);
                }
                snowballShootAbility.remove();
            }
            final SnowballStrike snowballStrikeAbility = CoreAbility.getAbility(player, SnowballStrike.class);
            if (snowballStrikeAbility != null) {
                if (hitEntity instanceof final LivingEntity livingEntity2) {
                    snowballStrikeAbility.shoot(livingEntity2);
                }
                snowballStrikeAbility.remove();
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onFireballHit(final ProjectileHitEvent e) {
        if (e.getEntityType() != EntityType.FIREBALL) {
            return;
        }
        final Fireball fireball = (Fireball)e.getEntity();
        if (!fireball.hasMetadata("elementcraft")) {
            return;
        }
        e.setCancelled(true);
        final Location location = fireball.getLocation();
        final List<Entity> entitiesAroundPoint = GeneralMethods.getEntitiesAroundPoint(location, 3.0);
        final Combustion ability = (Combustion)CoreAbility.getAbility("Combustion");
        if (ability == null || !ability.isEnabled()) {
            fireball.remove();
            return;
        }
        if (!entitiesAroundPoint.isEmpty()) {
            for (final Entity entity : entitiesAroundPoint) {
                if (entity != null) {
                    if (!entity.isValid()) {
                        continue;
                    }
                    DamageHandler.damageEntity(entity, 6.0, ability, false);
                }
            }
        }
        fireball.remove();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamageEventArmorIgnore(final EntityDamageEvent event) {
        DamageHandler.entityDamageCallback(event);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerCommandPreprocessEvent(final PlayerCommandPreprocessEvent e) {
        final Player pl = e.getPlayer();
        if (!TempArmor.hasTempArmor((LivingEntity)pl)) {
            return;
        }
        final String[] commands = e.getMessage().toLowerCase().split(" ");
        if (commands.length < 1) {
            return;
        }
        if (commands[0].equals("/hat") || commands[0].equals("/ehat") || commands[0].equals("/head") || commands[0].equals("/ehead")) {
            if (!pl.hasPermission("essentials.hat")) {
                return;
            }
            pl.sendMessage(String.valueOf(ChatColor.RED) + "\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u043d\u0430\u0434\u0435\u0442\u044c \u043d\u0430 \u0433\u043e\u043b\u043e\u0432\u0443 \u044d\u0442\u043e\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u0434\u0430\u043d\u043d\u044b\u0439 \u043c\u043e\u043c\u0435\u043d\u0442.");
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    void onHungerChange(final FoodLevelChangeEvent event) {
        final HumanEntity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (event.getItem() != null) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, AirUnity.class, 3, () -> {
            if (player.getFoodLevel() > event.getFoodLevel() && ThreadLocalRandom.current().nextBoolean()) {
                event.setCancelled(true);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerChunkLoad(final PlayerChunkLoadEvent event) {
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(event.getPlayer());
        if (bendingPlayer != null) {
            bendingPlayer.addLoadedChunk(event.getChunk());
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerChunkUnload(final PlayerChunkUnloadEvent event) {
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(event.getPlayer());
        if (bendingPlayer != null) {
            bendingPlayer.removeLoadedChunk(event.getChunk());
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.NORMAL)
    void onEntityAirChangeEvent(final EntityAirChangeEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final WaterUnity waterUnity = CoreAbility.getAbility(player, WaterUnity.class);
        if (waterUnity == null) {
            return;
        }
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, waterUnity, 3, () -> {
            final int airLevelBefore = player.getRemainingAir();
            final int airLevelAfter = event.getAmount();
            if (airLevelAfter < airLevelBefore) {
                if (ThreadLocalRandom.current().nextBoolean()) {
                    event.setCancelled(true);
                }
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOW)
    void onSkillItemInventoryClick(final InventoryClickEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final Inventory clickedInventory = event.getClickedInventory();
        if (clickedInventory == null) {
            return;
        }
        final List<ItemStack> itemsToCheck = new ArrayList<ItemStack>();
        if (player.getInventory() == clickedInventory) {
            final ItemStack currentItem = event.getCurrentItem();
            if (currentItem != null) {
                itemsToCheck.add(currentItem);
            }
        }
        final int slot = event.getHotbarButton();
        if (slot != -1) {
            final ItemStack item = player.getInventory().getItem(slot);
            if (item != null) {
                itemsToCheck.add(item);
            }
        }
        for (final ItemStack skillItem : itemsToCheck) {
            final boolean isCancelled = GeneralMethods.getAbilityFromItem(skillItem).map(ability -> {
                if (!(ability instanceof Upgradeable)) {
                    return Boolean.valueOf(false);
                }
                else {
                    final SkillItemInventoryClickEvent skillItemInventoryClickEvent = new SkillItemInventoryClickEvent(player, ability.getSkillConfig(), ability, skillItem);
                    skillItemInventoryClickEvent.callEvent();
                    return Boolean.valueOf(skillItemInventoryClickEvent.isCancelled());
                }
            }).orElse(false);
            if (isCancelled) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOW)
    void onSkillItemDrop(final PlayerDropItemEvent event) {
        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemDrop().getItemStack();
        GeneralMethods.getAbilityFromItem(itemStack).ifPresent(ability -> {
            if (!(!(ability instanceof Upgradeable))) {
                final SkillItemDropEvent skillItemDropEvent = new SkillItemDropEvent(player, ability.getSkillConfig(), ability, itemStack);
                skillItemDropEvent.callEvent();
                if (skillItemDropEvent.isCancelled()) {
                    event.setCancelled(true);
                }
            }
        });
    }
    
    static {
        log = Logger.getLogger(PKListener.class.getName());
        BENDING_ENTITY_DEATH = (Map)FastMap.newMap();
        BENDING_PLAYER_DEATH = (Map)FastMap.newMap();
        PLAYER_DROPPED_ITEM = new HashSet<Player>();
        RIGHT_CLICK_INTERACT = new ArrayList<UUID>();
        JUMPS = (Map)FastMap.newMap();
        FIREUNITY_LAVA_CD_KEY = new NamespacedKey((Plugin)ProjectKorra.plugin, "fireunity");
        FIREUNITY_FURNACE_KEY = new NamespacedKey((Plugin)ProjectKorra.plugin, "fireunity_furnace");
        ABILITY_BY_LMB = new HashMap<String, Consumer<Player>>() {
            {
                this.put("EarthTrembling", EarthTrembling::new);
                this.put("SandTrap", SandTrap::new);
                this.put("SandArmor", SandArmor::new);
                this.put("EarthenWall", EarthenWall::new);
                this.put("SubterraneanVision", SubterraneanVision::new);
                this.put("DiggingTunnels", DiggingTunnels::new);
                this.put("WolfPit", WolfPit::new);
                this.put("Seism", Seism::new);
                this.put("FireBullet", FireBullet::new);
                this.put("FireRocket", FireRocket::new);
                this.put("FireClip", FireClip::new);
                this.put("Meteorit", Meteorit::new);
                this.put("FireSpirits", FireSpirits::new);
                this.put("FireMan", FireMan::new);
                this.put("FlameOfFury", FlameOfFury::new);
                this.put("Armageddon", Armageddon::new);
                this.put(AirRazor.class.getSimpleName(), AirRazor::new);
                this.put(AirRunning.class.getSimpleName(), AirRunning::new);
                this.put(AirPush.class.getSimpleName(), AirPush::new);
                this.put(AirDash.class.getSimpleName(), AirDash::new);
                this.put(CloudBridge.class.getSimpleName(), CloudBridge::new);
                this.put(AirWave.class.getSimpleName(), AirWave::new);
                this.put(AirJet.class.getSimpleName(), AirJet::new);
                this.put(Hurricane.class.getSimpleName(), Hurricane::new);
                this.put(SnowballShoot.class.getSimpleName(), SnowballShoot::new);
                this.put(WaterRiser.class.getSimpleName(), WaterRiser::new);
                this.put(WaterProtection.class.getSimpleName(), WaterProtection::new);
                this.put(PoisonousGeyser.class.getSimpleName(), PoisonousGeyser::new);
                this.put(FreezingWave.class.getSimpleName(), FreezingWave::new);
                this.put(IcePrison.class.getSimpleName(), IcePrison::new);
                this.put(HealingWater.class.getSimpleName(), HealingWater::new);
                this.put(FrostShell.class.getSimpleName(), FrostShell::new);
                this.put("BarbedShot", BarbedShot::new);
                this.put("Blackthorn", Blackthorn::new);
                this.put("Harvest", Harvest::new);
                this.put("Ivy", Ivy::new);
                this.put("LeavesShield", LeavesShield::new);
                this.put("NatureForces", NatureForces::new);
                this.put("PoisonCloud", PoisonCloud::new);
                this.put("PoisonousThorn", PoisonousThorn::new);
                this.put("WoodHarvesting", WoodHarvesting::new);
                this.put("Uppercut", Uppercut::new);
                this.put("DressingWounds", DressingWounds::new);
                this.put("Paralysis", Paralysis::new);
                this.put("Smoke", Smoke::new);
                this.put("SpiritualStrike", SpiritualStrike::new);
            }
        };
    }
}
