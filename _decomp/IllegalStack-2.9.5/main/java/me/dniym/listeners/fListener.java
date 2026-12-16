// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.apache.logging.log4j.LogManager;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.enchantments.EnchantmentOffer;
import org.bukkit.event.enchantment.PrepareItemEnchantEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.vehicle.VehicleExitEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.entity.FishHook;
import main.java.me.dniym.fishing.FishAttempt;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Arrays;
import org.bukkit.event.block.BlockPistonExtendEvent;
import main.java.me.dniym.timers.fTimer;
import org.bukkit.entity.EnderDragon;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.entity.Zombie;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.util.Vector;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.ItemFrame;
import io.netty.util.internal.ThreadLocalRandom;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.event.block.BlockPistonRetractEvent;
import java.util.List;
import java.util.ArrayList;
import main.java.me.dniym.utils.SlimefunCompat;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.inventory.InventoryOpenEvent;
import main.java.me.dniym.checks.BadAttributeCheck;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.enchantment.EnchantItemEvent;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Chunk;
import org.bukkit.ChatColor;
import java.nio.charset.Charset;
import org.bukkit.inventory.meta.BookMeta;
import main.java.me.dniym.utils.SpigotMethods;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.block.Dispenser;
import org.bukkit.block.Dropper;
import main.java.me.dniym.utils.NBTStuff;
import org.bukkit.block.Hopper;
import org.bukkit.entity.minecart.HopperMinecart;
import org.bukkit.block.BlockState;
import org.bukkit.block.DoubleChest;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import main.java.me.dniym.checks.CheckUtils;
import org.bukkit.block.Container;
import org.bukkit.block.data.Directional;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Tameable;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.TraderLlama;
import org.bukkit.entity.Llama;
import org.bukkit.entity.ChestedHorse;
import org.bukkit.entity.Donkey;
import org.bukkit.entity.Mule;
import org.bukkit.entity.Vex;
import org.spigotmc.event.entity.EntityMountEvent;
import main.java.me.dniym.timers.sTimer;
import org.bukkit.block.Sign;
import org.bukkit.World;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.ListIterator;
import main.java.me.dniym.checks.IllegalEnchantCheck;
import main.java.me.dniym.checks.OverstackedItemCheck;
import org.bukkit.inventory.ItemStack;
import main.java.me.dniym.checks.IrritatingLegacyChecks;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import main.java.me.dniym.checks.RemoveItemTypesCheck;
import org.bukkit.event.player.PlayerDropItemEvent;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.actions.IllegalStackAction;
import main.java.me.dniym.enums.Protections;
import org.bukkit.entity.Entity;
import org.bukkit.Tag;
import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.block.Block;
import main.java.me.dniym.IllegalStack;
import org.bukkit.entity.Player;
import java.util.HashMap;
import main.java.me.dniym.logging.Log;
import org.apache.logging.log4j.Logger;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import java.util.Set;
import java.util.UUID;
import java.util.HashSet;
import org.bukkit.event.Listener;

public class fListener implements Listener
{
    private static final HashSet<UUID> chestOffense;
    private static final Set<Material> airBlocks;
    private static final HashSet<Material> passThrough;
    private static final BlockFace[] faces;
    private static final Logger LOGGER;
    private static Log log;
    private static fListener instance;
    private static Boolean is114;
    private static Material portal;
    private static Material endPortal;
    private static Boolean is18;
    private static int hasPassengers;
    private final HashMap<Player, Long> spamCheck;
    private final Set<Material> blacklist;
    private final Set<Material> pistonCheck;
    private final Material book;
    private final HashMap<Player, Long> swapDelay;
    private final Set<Material> glassBlocks;
    private final HashSet<Player> itemWatcher;
    private static final HashSet<Material> unbreakable;
    IllegalStack plugin;
    HashMap<Block, Long> movedTNT;
    private boolean is118;
    private boolean is117;
    private Boolean is116;
    private Boolean is115;
    private Boolean is1152;
    private Boolean is1142;
    private Boolean is1143;
    private Boolean is1144;
    private Boolean is113;
    private Boolean is19;
    private Boolean is112;
    private Boolean is110;
    private HashMap<UUID, Location> teleGlitch;
    
    public fListener(final IllegalStack plugin) {
        this.spamCheck = new HashMap<Player, Long>();
        this.blacklist = new HashSet<Material>();
        this.pistonCheck = new HashSet<Material>();
        this.swapDelay = new HashMap<Player, Long>();
        this.glassBlocks = new HashSet<Material>();
        this.itemWatcher = new HashSet<Player>();
        this.movedTNT = new HashMap<Block, Long>();
        this.is118 = false;
        this.is117 = false;
        this.is116 = false;
        this.is115 = false;
        this.is1152 = false;
        this.is1142 = false;
        this.is1143 = false;
        this.is1144 = false;
        this.is113 = false;
        this.is19 = false;
        this.is112 = false;
        this.is110 = false;
        this.teleGlitch = new HashMap<UUID, Location>();
        this.plugin = plugin;
        setInstance(this);
        this.setLog(new Log(plugin));
        final String ver = IllegalStack.getVersion().toLowerCase();
        if (ver.equalsIgnoreCase("v1_13_R2")) {
            fListener.LOGGER.warn("Using 1.13.2 with IllegalStack creates a issue with placed shulkers..  Placed/Dispensed blocks will NOT be checked for Overstacked Items or Illegal Enchants!");
            IllegalStack.setDisablePaperShulkerCheck(true);
        }
        if (ver.equalsIgnoreCase("v1_13_R1")) {
            fListener.LOGGER.warn("You are running a very unstable server version, if you wish to run 1.13, please use 1.13.2 otherwise protections can not be guaranteed!");
        }
        if (ver.equalsIgnoreCase("v1_13_R2")) {
            this.setIs113(true);
        }
        if (ver.equalsIgnoreCase("v1_12_R2") || ver.equalsIgnoreCase("v1_12_R1")) {
            this.setIs112(true);
        }
        if (ver.startsWith("v1_18")) {
            this.setIs118(true);
        }
        if (ver.startsWith("v1_17")) {
            this.setIs117(true);
        }
        if (ver.startsWith("v1_16")) {
            this.setIs116(true);
        }
        if (ver.startsWith("v1_15")) {
            this.is115(true);
        }
        if (ver.startsWith("v1_15_r1")) {
            this.is1152 = true;
        }
        if (ver.startsWith("v1_14")) {
            this.setIs114(true);
        }
        if (ver.equalsIgnoreCase("v1_14_r4")) {
            this.setIs114(true);
            this.setIs1144(true);
        }
        if (ver.equalsIgnoreCase("v1_14_R2")) {
            this.setIs114(true);
            this.setIs1142(true);
        }
        if (ver.equalsIgnoreCase("v1_14_R3")) {
            this.setIs114(true);
            this.setIs1143(true);
        }
        if (ver.contains("v1_8")) {
            this.setIs18(true);
        }
        if (ver.contains("v1_9")) {
            this.setIs19(true);
        }
        if (ver.contains("v1_10")) {
            this.setIs110(true);
        }
        this.blacklist.add(Material.POWERED_RAIL);
        this.blacklist.add(Material.ACTIVATOR_RAIL);
        this.blacklist.add(Material.DETECTOR_RAIL);
        for (final Material m : Material.values()) {
            if (m.name().toLowerCase().contains("sign")) {
                getPassThrough().add(m);
            }
            if (!m.isSolid() && !m.name().toLowerCase().contains("glass") && !m.name().toLowerCase().contains("door") && !m.name().toLowerCase().contains("fence")) {
                if (!m.name().toLowerCase().contains("portal")) {
                    getPassThrough().add(m);
                }
            }
        }
        getPassThrough().addAll((Collection<?>)getAirBlocks());
        getAirBlocks().add(Material.AIR);
        for (final Material m : Material.values()) {
            if (m.name().contains("GLASS")) {
                this.getGlassBlocks().add(m);
            }
        }
        if (Material.matchMaterial("CAVE_AIR") != null) {
            getAirBlocks().add(Material.CAVE_AIR);
            getAirBlocks().add(Material.VOID_AIR);
        }
        fListener.endPortal = Material.matchMaterial("END_PORTAL");
        if (fListener.endPortal == null) {
            fListener.endPortal = Material.matchMaterial("ENDER_PORTAL");
        }
        this.setPortal(Material.matchMaterial("PORTAL"));
        if (getPortal() == null) {
            this.setPortal(Material.matchMaterial("NETHER_PORTAL"));
        }
        getUnbreakable().add(fListener.endPortal);
        getUnbreakable().add(Material.BEDROCK);
        final String[] array;
        final String[] mats = array = new String[] { "ENDER_PORTAL_FRAME", "END_PORTAL_FRAME", "COMMAND", "COMMAND_BLOCK", "COMMAND_CHAIN", "CHAIN_COMMAND_BLOCK", "COMMAND_REPEATING", "REPEATING_COMMAND_BLOCK", "STRUCTURE_BLOCK", "BARRIER" };
        for (final String mat : array) {
            final Material testMaterial = Material.matchMaterial(mat);
            if (testMaterial != null) {
                getUnbreakable().add(testMaterial);
            }
        }
        if (!ver.contains("v1_14") && !ver.contains("v1_15") && !ver.contains("v1_16") && !ver.contains("v1_17") && !ver.contains("v1_18") && !ver.contains("V1_19") && !ver.contains("v1_20")) {
            if (ver.contains("v1_13")) {
                fListener.LOGGER.info("MC Version 1.13+ detected!");
                this.blacklist.addAll(Tag.CARPETS.getValues());
                this.blacklist.add(Material.matchMaterial("RAIL"));
                this.pistonCheck.add(Material.matchMaterial("PISTON"));
                this.pistonCheck.add(Material.matchMaterial("PISTON_HEAD"));
                this.pistonCheck.add(Material.matchMaterial("MOVING_PISTON"));
                this.book = Material.WRITABLE_BOOK;
            }
            else {
                fListener.LOGGER.info("MC Version < 1.13 detected!");
                this.blacklist.add(Material.matchMaterial("POWERED_RAIL"));
                this.blacklist.add(Material.matchMaterial("DETECTOR_RAIL"));
                this.blacklist.add(Material.matchMaterial("ACTIVATOR_RAIL"));
                this.blacklist.add(Material.matchMaterial("RAILS"));
                this.blacklist.add(Material.matchMaterial("CARPET"));
                this.book = Material.matchMaterial("BOOK_AND_QUILL");
                this.pistonCheck.add(Material.matchMaterial("PISTON_MOVING_PIECE"));
                final Set<Material> removeCheck = new HashSet<Material>();
                removeCheck.add(Material.matchMaterial("PISTON_BASE"));
                removeCheck.add(Material.matchMaterial("PISTON_STICKY_BASE"));
            }
            this.blacklist.add(Material.DETECTOR_RAIL);
        }
        else {
            fListener.LOGGER.info("MC Version {} detected!", (Object)ver);
            this.pistonCheck.add(Material.PISTON);
            this.pistonCheck.add(Material.MOVING_PISTON);
            this.blacklist.add(Material.RAIL);
            this.blacklist.addAll(Tag.CARPETS.getValues());
            this.blacklist.add(Material.ACTIVATOR_RAIL);
            this.blacklist.add(Material.DETECTOR_RAIL);
            this.book = Material.WRITABLE_BOOK;
        }
    }
    
    public static void punishPlayer(final Player player, final Entity rightClicked) {
        if (!Protections.PunishForChestsOnMobs.isEnabled()) {
            return;
        }
        if (fListener.chestOffense.contains(player.getUniqueId()) && IllegalStackAction.isCompleted(Protections.PunishForChestsOnMobs, rightClicked, player)) {
            getLog().append(Msg.StaffChestPunishment.getValue(player, rightClicked), Protections.PunishForChestsOnMobs);
            rightClicked.eject();
            rightClicked.remove();
            player.getInventory().clear();
            player.kickPlayer(Msg.PlayerKickForChestMsg.getValue());
        }
        else {
            fListener.chestOffense.add(player.getUniqueId());
        }
    }
    
    public static Log getLog() {
        return fListener.log;
    }
    
    public void setLog(final Log log) {
        fListener.log = log;
    }
    
    public static fListener getInstance() {
        return fListener.instance;
    }
    
    public static void setInstance(final fListener instance) {
        fListener.instance = instance;
    }
    
    public static Set<Material> getAirBlocks() {
        return fListener.airBlocks;
    }
    
    public static BlockFace[] getFaces() {
        return fListener.faces;
    }
    
    public static Material getPortal() {
        return fListener.portal;
    }
    
    public void setPortal(final Material portal) {
        fListener.portal = portal;
    }
    
    public static Boolean getIs114() {
        return fListener.is114;
    }
    
    public void setIs114(final Boolean is114) {
        fListener.is114 = is114;
    }
    
    public static HashSet<Material> getPassThrough() {
        return fListener.passThrough;
    }
    
    public static Boolean is18() {
        return fListener.is18;
    }
    
    @EventHandler
    public void OnItemDrop(final PlayerDropItemEvent e) {
        if (Protections.RemoveItemTypes.isEnabled() && RemoveItemTypesCheck.shouldRemove(e.getItemDrop().getItemStack().getType())) {
            e.setCancelled(true);
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                getLog().append(Msg.ItemTypeRemovedPlayerOnDrop.getValue(e.getPlayer(), e.getItemDrop().getItemStack().getType().name()), Protections.RemoveItemTypes);
                e.getPlayer().getInventory().remove(e.getItemDrop().getItemStack());
            }, 2L, (Entity)e.getPlayer());
        }
    }
    
    @EventHandler
    public void ShulkerPlaceCheck(final BlockPlaceEvent e) {
        if (IllegalStack.isDisablePaperShulkerCheck() || Protections.IgnoreAllShulkerPlaceChecks.isEnabled()) {
            return;
        }
        boolean cancel = false;
        if (Protections.RemoveItemTypes.isEnabled() && RemoveItemTypesCheck.shouldRemove(e.getBlockPlaced().getType())) {
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                getLog().append(Msg.ItemTypeRemovedPlayerOnPlace.getValue(e.getPlayer(), e.getBlockPlaced().getType().name()), Protections.RemoveItemTypes);
                e.getBlockPlaced().setType(Material.AIR);
                return;
            }, 2L, (Entity)e.getPlayer());
        }
        if (IllegalStack.hasShulkers()) {
            if (!IllegalStack.isBlockMetaData()) {
                if (e.getItemInHand().getItemMeta() instanceof BlockStateMeta) {
                    final BlockStateMeta sbm = (BlockStateMeta)e.getItemInHand().getItemMeta();
                    if (sbm.getBlockState() instanceof ShulkerBox) {
                        final ShulkerBox shulker = (ShulkerBox)sbm.getBlockState();
                        for (final ItemStack is : shulker.getInventory().getContents()) {
                            if (is != null) {
                                boolean overstacked = false;
                                boolean illegalEnchanted = false;
                                Protections prot = null;
                                if (Protections.RemoveOverstackedItems.isEnabled()) {
                                    overstacked = IrritatingLegacyChecks.CheckContainer(is, e.getPlayer().getLocation());
                                    prot = Protections.RemoveOverstackedItems;
                                }
                                if (Protections.FixIllegalEnchantmentLevels.isEnabled()) {
                                    illegalEnchanted = IrritatingLegacyChecks.isIllegallyEnchanted(is);
                                    prot = Protections.FixIllegalEnchantmentLevels;
                                }
                                if (overstacked || illegalEnchanted || RemoveItemTypesCheck.shouldRemove(is, null)) {
                                    if (!overstacked && !illegalEnchanted) {
                                        prot = Protections.RemoveItemTypes;
                                    }
                                    final Protections p = prot;
                                    if (IllegalStackAction.isCompleted(prot, e.getPlayer(), e.getBlock(), e.getItemInHand())) {
                                        cancel = true;
                                        Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                                            e.getPlayer().getInventory().removeItem(new ItemStack[] { e.getItemInHand() });
                                            getLog().append(Msg.ShulkerPlace.getValue(e.getPlayer(), e.getBlockPlaced().getLocation()), p);
                                            return;
                                        }, 2L, (Entity)e.getPlayer());
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            else if (e.getBlockPlaced().getState() instanceof ShulkerBox) {
                final ShulkerBox c = (ShulkerBox)e.getBlock().getState();
                for (final ItemStack is2 : c.getInventory()) {
                    if (is2 == null) {
                        continue;
                    }
                    if (Protections.RemoveOverstackedItems.isEnabled()) {
                        OverstackedItemCheck.CheckContainer(is2, c);
                    }
                    if (Protections.FixIllegalEnchantmentLevels.isEnabled()) {
                        IllegalEnchantCheck.isIllegallyEnchanted(is2, c);
                    }
                    if (Protections.RemoveItemTypes.getTxtSet().isEmpty()) {
                        continue;
                    }
                    RemoveItemTypesCheck.CheckForIllegalTypes(is2, c);
                }
            }
        }
        if (cancel) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onCommand(final PlayerCommandPreprocessEvent e) {
        if (e.getMessage().startsWith("/") && e.getPlayer().isSleeping() && Protections.PreventCommandsInBed.isEnabled() && IllegalStackAction.isCompleted(Protections.PreventCommandsInBed, e.getPlayer())) {
            e.setCancelled(true);
            e.getPlayer().sendMessage(Msg.PlayerCommandSleepMsg.getValue());
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent e) {
        this.swapDelay.remove(e.getPlayer());
        this.spamCheck.remove(e.getPlayer());
        this.teleGlitch.remove(e.getPlayer().getUniqueId());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSignPlace(final BlockPlaceEvent e) {
        if (Protections.PreventTripwireDupe.isEnabled(e.getBlock().getWorld()) && e.getBlock().getType() == Material.TRIPWIRE_HOOK) {
            for (final BlockFace face : BlockFace.values()) {
                if ((Tag.TRAPDOORS.getValues().contains(e.getBlock().getRelative(face).getType()) || Tag.DOORS.getValues().contains(e.getBlock().getRelative(face).getType())) && IllegalStackAction.isCompleted(Protections.PreventTripwireDupe, e.getPlayer(), e.getBlockPlaced(), e.getItemInHand())) {
                    e.setCancelled(true);
                    e.getPlayer().getInventory().removeItem(new ItemStack[] { e.getItemInHand() });
                    getLog().append(Msg.BlockedTripwireDupe.getValue(e.getPlayer(), e.getPlayer().getLocation().toString()), Protections.PreventTripwireDupe);
                }
            }
        }
        if ((Protections.BlockBuildingAboveNether.isEnabled() || Protections.BlockPlayersAboveNether.isEnabled()) && !e.getPlayer().isOp()) {
            if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getPlayer().getWorld().getName())) {
                return;
            }
            final Location l = e.getBlock().getLocation();
            if (l.getY() >= Protections.NetherYLevel.getIntValue() && l.getY() >= Protections.NetherYLevel.getIntValue() && l.getBlockY() >= Protections.NetherYLevel.getIntValue() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                e.setCancelled(IllegalStackAction.isCompleted(Protections.BlockPlayersAboveNether, e.getPlayer(), e.getBlockPlaced(), e.getItemInHand()));
            }
        }
        if (Protections.DisableInWorlds.isWhitelisted(e.getBlock().getWorld().getName())) {
            return;
        }
        final boolean isSign = e.getBlockPlaced().getState() instanceof Sign;
        if (Protections.RemoveBooksNotMatchingCharset.isEnabled() && isSign && !Protections.BookAuthorWhitelist.isWhitelisted(e.getPlayer().getName())) {
            sTimer.checkSign(e.getBlock(), e.getPlayer());
        }
    }
    
    @EventHandler
    public void onEntityMount(final EntityMountEvent e) {
        if (e.getMount() instanceof Player) {
            return;
        }
        if (Protections.PreventVexTrapping.isEnabled(e.getEntity().getLocation()) && e.getEntity() instanceof Vex) {
            final Vex v = (Vex)e.getEntity();
            v.eject();
            v.getCollidableExemptions().add(e.getMount().getUniqueId());
            e.setCancelled(true);
        }
        if (Protections.PreventHeadInsideBlock.isEnabled() && e.getEntity() instanceof Player) {
            final Player driver = (Player)e.getEntity();
            if (e.getMount().getLocation().getBlock().getRelative(BlockFace.UP).getType().isSolid() && IllegalStackAction.isCompleted(Protections.PreventHeadInsideBlock, e.getMount(), driver, e.getMount().getLocation().getBlock().getRelative(BlockFace.UP))) {
                getLog().append(Msg.HeadInsideSolidBlock.getValue(driver, e.getMount()), Protections.PreventHeadInsideBlock);
                e.getMount().eject();
                e.getMount().remove();
            }
        }
        if (Protections.DisableRidingExploitableMobs.isEnabled()) {
            if (IllegalStack.hasChestedAnimals()) {
                if (e.getMount() instanceof Mule || e.getMount() instanceof Donkey || e.getMount() instanceof ChestedHorse || (IllegalStack.hasTraders() && (e.getMount() instanceof Llama || e.getMount() instanceof TraderLlama))) {
                    if (!IllegalStackAction.isCompleted(Protections.DisableRidingExploitableMobs, e.getEntity(), null, null, e.getMount(), null)) {
                        return;
                    }
                    e.setCancelled(true);
                    e.getMount().eject();
                    ((Tameable)e.getMount()).setTamed(false);
                    if (e.getMount() instanceof ChestedHorse) {
                        ((ChestedHorse)e.getMount()).setCarryingChest(false);
                    }
                    if (e.getEntity() instanceof Player) {
                        e.getEntity().sendMessage(Msg.PlayerDisabledRidingChestedMsg.getValue());
                    }
                }
            }
            else if (e.getMount() instanceof Horse && IllegalStackAction.isCompleted(Protections.DisableRidingExploitableMobs, e.getEntity(), null, null, e.getMount(), null)) {
                e.getMount().eject();
                ((Horse)e.getMount()).setTamed(false);
                if (e.getEntity() instanceof Player) {
                    e.getEntity().sendMessage(Msg.PlayerDisabledRidingChestedMsg.getValue());
                }
                e.setCancelled(true);
            }
        }
        if (Protections.PreventMinecartsInBoats.isEnabled()) {
            if (e.getEntity() == null || e.getMount() == null) {
                return;
            }
            if (e.getEntity() instanceof Minecart && e.getMount() instanceof Boat && IllegalStackAction.isCompleted(Protections.PreventMinecartsInBoats, e.getEntity(), e.getMount())) {
                getLog().append(Msg.MinecartMount.getValue(e.getEntity(), e.getMount()), Protections.PreventMinecartsInBoats);
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onBucketPour(final PlayerBucketEmptyEvent e) {
        if (Protections.PreventEndPortalDestruction.isEnabled()) {
            final boolean above112 = Material.matchMaterial("END_PORTAL") != null;
            for (final BlockFace face : BlockFace.values()) {
                final Block adj = e.getBlockClicked().getRelative(face);
                if ((above112 && adj.getType() == Material.END_PORTAL) || (!above112 && adj.getType() == fListener.endPortal)) {
                    e.setCancelled(true);
                    getLog().append(Msg.StaffEndPortalProtected.getValue(e.getBlockClicked().getLocation().toString()), Protections.PreventEndPortalDestruction);
                }
            }
        }
    }
    
    @EventHandler
    public void onDispenserDispense(final BlockDispenseEvent e) {
        if (IllegalStack.isDisablePaperShulkerCheck()) {
            return;
        }
        if (Protections.PreventShulkerCrash.isEnabled() && (e.getBlock().getLocation().getY() >= 255.0 || e.getBlock().getLocation().getY() <= 0.0) && e.getItem().getType().name().endsWith("SHULKER_BOX")) {
            e.setCancelled(true);
        }
        if (Protections.PreventShulkerCrash2.isEnabled() && e.getItem().getType() == Material.FLINT_AND_STEEL && e.getBlock().getState().getBlockData() instanceof Directional) {
            final Directional d = (Directional)e.getBlock().getState().getBlockData();
            if (d.getFacing() == BlockFace.DOWN) {
                e.setCancelled(true);
                getLog().append(Msg.StaffMsgDispenerFlint.getValue(e.getItem().getType().name(), e.getBlock().getLocation()), Protections.PreventShulkerCrash2);
                Scheduler.runTaskLater((Plugin)this.plugin, () -> e.getBlock().breakNaturally(), 4L, e.getBlock().getLocation());
            }
        }
        if (!Protections.RemoveItemTypes.getTxtSet().isEmpty() && RemoveItemTypesCheck.shouldRemove(e.getItem(), e.getBlock().getState()) && IllegalStackAction.isCompleted(Protections.RemoveItemTypes, e.getItem(), e.getBlock()) && IllegalStack.hasContainers()) {
            final Container c = (Container)e.getBlock().getState();
            for (final ItemStack itemStack : c.getInventory()) {
                if (itemStack != null && itemStack.getType() == e.getItem().getType()) {
                    Scheduler.runTaskLater((Plugin)this.plugin, () -> e.getBlock().breakNaturally(), 4L, e.getBlock().getLocation());
                }
            }
            e.setCancelled(true);
            return;
        }
        if (Protections.RemoveOverstackedItems.isEnabled() && !is18()) {
            if (IllegalStack.hasContainers()) {
                if (CheckUtils.CheckEntireContainer((Container)e.getBlock().getState())) {
                    e.getItem().setType(Material.AIR);
                    e.setCancelled(true);
                    return;
                }
            }
            else if (IrritatingLegacyChecks.CheckContainer(e.getBlock())) {
                getLog().append2(Msg.ShulkerPlace.getValue(e.getItem().getType().name(), e.getBlock().getLocation()));
                e.setCancelled(true);
            }
        }
        if (Protections.PreventEndPortalDestruction.isEnabled()) {
            if (Material.matchMaterial("END_PORTAL") != null) {
                if (e.getBlock().getState().getBlockData() instanceof Directional) {
                    final Directional d = (Directional)e.getBlock().getState().getBlockData();
                    if (e.getBlock().getRelative(d.getFacing()).getType() == Material.END_PORTAL) {
                        e.setCancelled(true);
                        getLog().append2(Msg.StaffEndPortalProtected.getValue(e.getBlock().getLocation().toString()));
                    }
                }
            }
            else {
                for (final BlockFace face : BlockFace.values()) {
                    if (e.getBlock().getRelative(face).getType() == fListener.endPortal) {
                        e.setCancelled(true);
                        getLog().append2(Msg.StaffEndPortalProtected.getValue(e.getBlock().getLocation().toString()));
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onHopperXfer(final InventoryMoveItemEvent e) {
        if (Protections.IgnoreAllHopperChecks.isEnabled() || e.getItem() == null || e.getItem().getType() == Material.AIR) {
            return;
        }
        if (CheckUtils.CheckEntireInventory(e.getSource())) {
            e.setCancelled(true);
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                if (e.getSource().getHolder() instanceof DoubleChest) {
                    e.getSource().getHolder().getInventory().remove(e.getItem());
                }
                else if (e.getSource().getHolder().getInventory() instanceof BlockState) {
                    final BlockState bs = (BlockState)e.getSource().getHolder();
                    bs.getBlock().breakNaturally();
                }
            }, 2L, e.getSource().getLocation());
            return;
        }
        if (!Protections.DisableInWorlds.getTxtSet().isEmpty()) {
            HopperMinecart hm = null;
            HopperMinecart hm2 = null;
            Hopper h = null;
            Hopper h2 = null;
            if (e.getSource().getHolder() instanceof HopperMinecart) {
                hm = (HopperMinecart)e.getSource().getHolder();
            }
            else if (e.getSource().getHolder() instanceof Hopper) {
                h = (Hopper)e.getSource().getHolder();
            }
            if (e.getDestination().getHolder() instanceof HopperMinecart) {
                hm2 = (HopperMinecart)e.getDestination().getHolder();
            }
            else if (e.getDestination().getHolder() instanceof Hopper) {
                h2 = (Hopper)e.getDestination().getHolder();
            }
            World wld = null;
            if (hm != null) {
                wld = hm.getWorld();
            }
            else if (hm2 != null) {
                wld = hm2.getWorld();
            }
            else if (h != null) {
                wld = h.getWorld();
            }
            else if (h2 != null) {
                wld = h2.getWorld();
            }
            if (wld != null && Protections.DisableInWorlds.isWhitelisted(wld.getName())) {
                return;
            }
        }
        if (Protections.BlockLoopedDroppers.isEnabled() && e.getSource().getHolder() instanceof Hopper && e.getItem().getType().getMaxStackSize() <= 1) {
            if (!NBTStuff.hasSpigotNBT() && !IllegalStack.isNbtAPI()) {
                Protections.BlockLoopedDroppers.setEnabled(false);
                fListener.LOGGER.error("Protection BlockLoopedDroppers was enabled, however NBT API 2.0+ was not detected on the server, this protection requires NBTApi (https://www.spigotmc.org/resources/nbt-api.7939/) if you are running spigot < 1.13 to function so it has been automatically disabled.");
                return;
            }
            final Hopper h3 = (Hopper)e.getSource().getHolder();
            Dropper drop = null;
            Dispenser disp = null;
            boolean shouldCancel = false;
            if (e.getDestination().getHolder() instanceof Dropper) {
                drop = (Dropper)e.getDestination().getHolder();
            }
            else if (e.getDestination().getHolder() instanceof Dispenser) {
                disp = (Dispenser)e.getDestination().getHolder();
            }
            if (drop != null || disp != null) {
                ItemStack updatedStack = NBTStuff.updateTimeStamp(e.getItem(), Protections.BlockLoopedDroppers);
                if (updatedStack != null) {
                    e.setItem(updatedStack);
                    return;
                }
                updatedStack = NBTStuff.checkTimestamp(e.getItem(), Protections.BlockLoopedDroppers);
                if (updatedStack == null) {
                    shouldCancel = true;
                }
                else {
                    e.setItem(updatedStack);
                }
            }
            if (shouldCancel) {
                if (disp != null) {
                    disp.getBlock().setType(Material.AIR);
                }
                if (drop != null) {
                    drop.getBlock().setType(Material.AIR);
                }
                e.setItem(new ItemStack(Material.AIR, 1));
                getLog().append2(Msg.StaffMsgDropperExploit.getValue(h3.getLocation().toString()));
                e.setCancelled(true);
            }
        }
        if (Protections.PreventHoppersToUnloadedChunks.isEnabled() && e.getSource().getType() == InventoryType.HOPPER && e.getDestination().getType() == InventoryType.HOPPER) {
            HopperMinecart hm = null;
            HopperMinecart hm2 = null;
            Hopper h = null;
            Hopper h2 = null;
            if (e.getSource().getHolder() instanceof HopperMinecart) {
                hm = (HopperMinecart)e.getSource().getHolder();
            }
            else {
                h = (Hopper)e.getSource().getHolder();
            }
            if (e.getDestination().getHolder() instanceof HopperMinecart) {
                hm2 = (HopperMinecart)e.getDestination().getHolder();
            }
            else {
                h2 = (Hopper)e.getDestination().getHolder();
            }
            Chunk c1;
            if (hm != null) {
                c1 = hm.getLocation().getChunk();
            }
            else {
                c1 = h.getChunk();
            }
            Chunk c2;
            if (hm2 != null) {
                c2 = hm2.getLocation().getChunk();
            }
            else {
                c2 = h2.getChunk();
            }
            if (c1 != c2 && (!c1.isLoaded() || !c2.isLoaded())) {
                e.setCancelled(true);
            }
        }
        if (Protections.RemoveAllRenamedItems.isEnabled() && e.getDestination().getType() == InventoryType.PLAYER) {
            final Player p = (Player)e.getDestination().getHolder();
            if (!p.hasPermission("IllegalStack.RenameBypass") && e.getItem().hasItemMeta() && e.getItem().getItemMeta().hasDisplayName()) {
                getLog().append2(Msg.RemovedRenamedItem.getValue(p, e.getItem()));
                p.getInventory().removeItem(new ItemStack[] { e.getItem() });
            }
        }
        if (Protections.RemoveItemsMatchingName.isEnabled() && e.getDestination().getType() == InventoryType.PLAYER) {
            if (SpigotMethods.isNPC((LivingEntity)e.getDestination().getHolder())) {
                return;
            }
            final Player p = (Player)e.getDestination().getHolder();
            final ItemStack is = e.getItem();
            if (Protections.BlockEnchantingInstead.isEnabled() || Protections.BlockRepairsInstead.isEnabled()) {
                return;
            }
            if (is != null && is.hasItemMeta()) {
                final ItemMeta im = is.getItemMeta();
                if (Protections.RemoveItemsMatchingName.loreNameMatch(im)) {
                    if (Protections.ItemNamesToRemove.notifyOnly()) {
                        getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + p.getName() + "with item: " + is.getType().name());
                    }
                    else {
                        getLog().append2(Msg.NamedItemRemovalPlayer.getValue(p, is.getType().name()));
                        e.setCancelled(true);
                        p.getInventory().removeItem(new ItemStack[] { is });
                    }
                }
            }
        }
        final ItemStack is2 = e.getItem();
        if (is2.hasItemMeta() && is2.getItemMeta() instanceof BookMeta) {
            int pageCount = 0;
            final BookMeta bm = (BookMeta)is2.getItemMeta();
            if (bm.getAuthor() != null && Protections.BookAuthorWhitelist.isWhitelisted(bm.getAuthor())) {
                return;
            }
            if (Protections.LimitNumberOfPages.getIntValue() > 0 && bm.getPageCount() > Protections.LimitNumberOfPages.getIntValue()) {
                e.setCancelled(true);
            }
            if (Protections.RemoveBooksNotMatchingCharset.isEnabled()) {
                for (final String page : bm.getPages()) {
                    if (!Charset.forName(Protections.ValidCharset.getTxtValue()).newEncoder().canEncode(ChatColor.stripColor(page))) {
                        ++pageCount;
                    }
                }
                if (pageCount >= Protections.PageCountThreshold.getIntValue()) {
                    e.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler
    public void onEnchant(final EnchantItemEvent e) {
        if (Protections.BlockEnchantingInstead.isEnabled()) {
            final ItemStack is = e.getItem();
            if (NBTStuff.hasNbtTag("IllegalStack", is, "NoEnchant", Protections.BlockEnchantingInstead)) {
                e.setCancelled(true);
                getLog().append2(Msg.PlayerEnchantBlocked.getValue(e.getEnchanter().getName()));
                return;
            }
            if (is.hasItemMeta()) {
                final ItemMeta im = is.getItemMeta();
                if (Protections.RemoveItemsMatchingName.loreNameMatch(im)) {
                    e.setCancelled(true);
                    getLog().append2(Msg.PlayerEnchantBlocked.getValue(e.getEnchanter().getName()));
                }
            }
        }
    }
    
    @EventHandler
    public void onCraftPrep(final PrepareItemCraftEvent e) {
        OverstackedItemCheck.CheckStorageInventory((Inventory)e.getInventory(), (Player)e.getView().getPlayer());
        IllegalEnchantCheck.CheckStorageInventory((Inventory)e.getInventory(), (Player)e.getView().getPlayer());
        BadAttributeCheck.CheckStorageInventory(e.getInventory(), (Player)e.getView().getPlayer());
    }
    
    @EventHandler
    public void onShulkerCheck(final InventoryOpenEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if (e.getPlayer() instanceof Player) {
            if (SpigotMethods.isNPC((LivingEntity)e.getPlayer())) {
                return;
            }
            final Player p = (Player)e.getPlayer();
            if (Protections.PreventCommandsInBed.isEnabled() && e.getPlayer().isSleeping()) {
                e.setCancelled(true);
                return;
            }
            if (Protections.PreventNestedShulkers.isEnabled() && IllegalStack.hasShulkers()) {
                final Set<ItemStack> remove = new HashSet<ItemStack>();
                try {
                    if (e.getInventory().getType() == InventoryType.SHULKER_BOX || (e.getView().getTitle() != null && e.getView().getTitle().toLowerCase().contains("shulker"))) {
                        for (final ItemStack is : e.getInventory().getContents()) {
                            if (is != null && is.getType().name().contains("SHULKER_BOX")) {
                                remove.add(is);
                            }
                        }
                    }
                }
                catch (final IllegalStateException ex) {
                    return;
                }
                int removed = 0;
                if (!remove.isEmpty()) {
                    for (final ItemStack is2 : remove) {
                        e.getInventory().remove(is2);
                        ++removed;
                    }
                }
                if (removed > 0) {
                    if (Protections.PreventNestedShulkers.notifyOnly()) {
                        getLog().notify(Protections.PreventNestedShulkers, " Triggered by: " + e.getPlayer().getName());
                    }
                    else {
                        getLog().append2(Msg.ShulkerClick.getValue(e.getPlayer().getName()));
                    }
                }
            }
            if (Protections.FixIllegalEnchantmentLevels.isThirdPartyInventory(e.getView())) {
                return;
            }
            for (final ItemStack is2 : e.getInventory().getContents()) {
                Label_1641: {
                    if (is2 != null) {
                        if (Protections.FixIllegalEnchantmentLevels.isEnabled() && !is2.getEnchantments().isEmpty() && !mcMMOListener.ismcMMOActive(p)) {
                            if (!Protections.OnlyFunctionInWorlds.getTxtSet().isEmpty() && !Protections.OnlyFunctionInWorlds.getTxtSet().contains(p.getWorld().getName())) {
                                break Label_1641;
                            }
                            if (Protections.AllowBypass.isEnabled() && p.hasPermission("illegalstack.enchantbypass")) {
                                break Label_1641;
                            }
                            final HashSet<Enchantment> replace = new HashSet<Enchantment>();
                            for (final Enchantment en : is2.getEnchantments().keySet()) {
                                if (is2.getEnchantmentLevel(en) > en.getMaxLevel()) {
                                    if (SlimefunCompat.isValid(is2, en)) {
                                        continue;
                                    }
                                    if (IllegalStack.isEpicRename() && (en == Enchantment.LURE || en == Enchantment.ARROW_INFINITE) && is2.getEnchantmentLevel(en) == 4341) {
                                        continue;
                                    }
                                    if (Protections.EnchantedItemWhitelist.isWhitelisted(is2)) {
                                        break;
                                    }
                                    if (Protections.CustomEnchantOverride.isAllowedEnchant(en, is2.getEnchantmentLevel(en))) {
                                        continue;
                                    }
                                    if (en.canEnchantItem(is2)) {
                                        getLog().append2(Msg.IllegalEnchantLevel.getValue(p, is2, en));
                                    }
                                    else {
                                        getLog().append2(Msg.IllegalEnchantType.getValue(p, is2, en));
                                    }
                                    replace.add(en);
                                }
                                else {
                                    if (en.canEnchantItem(is2)) {
                                        continue;
                                    }
                                    if (SlimefunCompat.isValid(is2, en)) {
                                        continue;
                                    }
                                    replace.add(en);
                                    getLog().append2(Msg.IllegalEnchantType.getValue(p, is2, en));
                                }
                            }
                            for (final Enchantment en : replace) {
                                is2.removeEnchantment(en);
                                if (en.canEnchantItem(is2)) {
                                    is2.addEnchantment(en, en.getMaxLevel());
                                }
                            }
                        }
                        if (Protections.RemoveOverstackedItems.isEnabled()) {
                            if (!p.isOp() && Protections.RemoveItemTypes.isWhitelisted(is2)) {
                                if (Protections.RemoveItemTypes.notifyOnly()) {
                                    getLog().notify(Protections.RemoveItemTypes, " Triggered by: " + e.getPlayer().getName() + " with item: " + is2.getType().name());
                                }
                                else {
                                    getLog().append2(Msg.ItemTypeRemovedPlayer.getValue(p, is2));
                                    e.getInventory().remove(is2);
                                }
                            }
                            if (is2.getAmount() > is2.getMaxStackSize()) {
                                if (!Protections.IllegalStackMode.isEnabled()) {
                                    if (!Protections.AllowStack.isWhitelisted(is2.getType().name(), p)) {
                                        break Label_1641;
                                    }
                                    if (Protections.AllowStack.isThirdPartyInventory(e.getView())) {
                                        break Label_1641;
                                    }
                                    if (Protections.FixOverstackedItemInstead.isEnabled()) {
                                        is2.setAmount(is2.getType().getMaxStackSize());
                                        getLog().append2(Msg.IllegalStackShorten.getValue(p, is2));
                                        break Label_1641;
                                    }
                                    p.getInventory().remove(is2);
                                    getLog().append2(Msg.IllegalStackItemScan.getValue(p, is2));
                                    break Label_1641;
                                }
                                else {
                                    if (Protections.AllowStack.isWhitelisted(is2.getType().name(), p)) {
                                        break Label_1641;
                                    }
                                    if (Protections.AllowStackForGroup.isWhitelisted(is2.getType().name()) && p.hasPermission("illegalstack.overstack")) {
                                        break Label_1641;
                                    }
                                    if (Protections.AllowStack.isThirdPartyInventory(e.getView())) {
                                        break Label_1641;
                                    }
                                    if (Protections.RemoveOverstackedItems.notifyOnly()) {
                                        getLog().notify(Protections.RemoveOverstackedItems, " Triggered by: " + e.getPlayer().getName() + " with item: " + is2.getType().name());
                                    }
                                    else if (Protections.FixOverstackedItemInstead.isEnabled()) {
                                        is2.setAmount(is2.getType().getMaxStackSize());
                                        getLog().append2(Msg.IllegalStackShorten.getValue((Player)e.getPlayer(), is2));
                                    }
                                    else {
                                        e.getInventory().remove(is2);
                                        getLog().append2(Msg.IllegalStackItemScan.getValue((Player)e.getPlayer(), is2));
                                    }
                                }
                            }
                            if (Protections.RemoveBooksNotMatchingCharset.isEnabled() && is2 != null && is2.hasItemMeta() && is2.getItemMeta() instanceof BookMeta) {
                                final BookMeta bm = (BookMeta)is2.getItemMeta();
                                if (bm.getAuthor() != null && Protections.BookAuthorWhitelist.isWhitelisted(bm.getAuthor())) {
                                    return;
                                }
                                String author;
                                if (bm.getAuthor() == null) {
                                    author = "UNKNOWN";
                                }
                                else {
                                    author = bm.getAuthor();
                                }
                                if (Protections.LimitNumberOfPages.getIntValue() > 0 && bm.getPageCount() > Protections.LimitNumberOfPages.getIntValue()) {
                                    getLog().append2(Msg.TooManyPages.getValue(e.getPlayer().getName()));
                                    e.getInventory().removeItem(new ItemStack[] { is2 });
                                    e.setCancelled(true);
                                }
                                if (Protections.RemoveBooksNotMatchingCharset.isEnabled()) {
                                    int InvalidPages = 0;
                                    for (final String page : bm.getPages()) {
                                        if (!Charset.forName(Protections.ValidCharset.getTxtValue()).newEncoder().canEncode(ChatColor.stripColor(page))) {
                                            ++InvalidPages;
                                        }
                                    }
                                    if (InvalidPages >= Protections.PageCountThreshold.getIntValue()) {
                                        if (Protections.RemoveBooksNotMatchingCharset.notifyOnly()) {
                                            getLog().notify(Protections.RemoveBooksNotMatchingCharset, " Triggered by: " + author);
                                        }
                                        else {
                                            getLog().append2(Msg.BookRemoved.getValue(author));
                                            bm.setPages((List)new ArrayList());
                                            is2.setItemMeta((ItemMeta)bm);
                                            e.getInventory().removeItem(new ItemStack[] { is2 });
                                            e.setCancelled(true);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPistonBreak(final BlockPistonRetractEvent event) {
        if (Protections.DisableInWorlds.isWhitelisted(event.getBlock().getWorld().getName())) {
            return;
        }
        if (Protections.PreventEndCrystalLagMachine.isEnabled()) {
            int count = 0;
            final ArrayList<Entity> remove = new ArrayList<Entity>();
            for (final Block b : event.getBlocks()) {
                final Block next = b.getRelative(event.getDirection());
                for (final Entity ent : b.getWorld().getNearbyEntities(next.getLocation(), 1.0, 1.0, 1.0)) {
                    if (ent instanceof EnderCrystal || ent instanceof ArmorStand) {
                        if (Protections.PreventEndCrystalLagMachine.isThirdPartyObject(ent)) {
                            continue;
                        }
                        ++count;
                        remove.add(ent);
                    }
                }
            }
            if (count > 1 && !remove.isEmpty()) {
                event.setCancelled(true);
                getLog().append2(Msg.StoppedPushableEntity.getValue(remove.get(0).getLocation(), ""));
                for (final Entity ec : remove) {
                    ec.remove();
                }
            }
        }
        if (Protections.PreventIndirectTNTPowerDupe.isEnabled()) {
            for (final Block b2 : event.getBlocks()) {
                if (this.getIs112()) {
                    if (b2.getType() != Material.TNT) {
                        continue;
                    }
                    b2.setType(Material.AIR);
                }
                else {
                    if (b2.getType() != Material.TNT) {
                        continue;
                    }
                    this.movedTNT.put(b2, System.currentTimeMillis() + ThreadLocalRandom.current().nextLong(213L, 1132L));
                }
            }
        }
        if (Protections.PreventItemFramePistonDupe.isEnabled()) {
            final Set<Entity> removed = new HashSet<Entity>();
            final BlockFace[] faces = { BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH };
            final BlockFace dir = event.getDirection();
            for (final Entity ent2 : event.getBlock().getWorld().getNearbyEntities(event.getBlock().getRelative(dir.getOppositeFace()).getLocation(), 1.1, 1.1, 1.1)) {
                if (ent2 instanceof ItemFrame) {
                    removed.add(ent2);
                }
            }
            for (final Entity ent2 : removed) {
                final ItemFrame frame = (ItemFrame)ent2;
                String contents = "nothing";
                final ItemStack is = frame.getItem();
                if (is.getType() != Material.AIR) {
                    contents = is.getType().name();
                }
                if (Protections.PreventItemFramePistonDupe.notifyOnly()) {
                    getLog().notify(Protections.PreventItemFramePistonDupe, " Triggered @" + frame.getLocation());
                }
                else {
                    getLog().append2(Msg.ItemFrameRemoveOnExtend + " @" + frame.getLocation());
                    frame.setItem((ItemStack)null);
                    ent2.remove();
                }
            }
            removed.clear();
            if (event.isSticky()) {
                for (final Block b3 : event.getBlocks()) {
                    for (final BlockFace face : faces) {
                        final Block moved = b3.getRelative(face);
                        if (moved.getType() == Material.AIR) {
                            for (final Entity ent3 : moved.getWorld().getNearbyEntities(moved.getLocation(), 1.0, 1.0, 1.0)) {
                                if (ent3 instanceof ItemFrame) {
                                    if (removed.contains(ent3)) {
                                        continue;
                                    }
                                    final ItemFrame frame2 = (ItemFrame)ent3;
                                    String contents2 = "nothing";
                                    final ItemStack is2 = frame2.getItem();
                                    if (is2 != null) {
                                        contents2 = is2.getType().name();
                                    }
                                    if (Protections.PreventItemFramePistonDupe.notifyOnly()) {
                                        getLog().notify(Protections.PreventItemFramePistonDupe, " Triggered @" + frame2.getLocation());
                                    }
                                    else {
                                        getLog().append2(Msg.ItemFrameRemoveOnRetract + " @" + frame2.getLocation());
                                        frame2.setItem((ItemStack)null);
                                        removed.add(ent3);
                                    }
                                }
                            }
                            for (final Entity ent3 : removed) {
                                ent3.remove();
                            }
                        }
                    }
                }
            }
        }
        if (Protections.PreventHoppersToUnloadedChunks.isEnabled()) {
            final Location l1 = event.getBlock().getLocation();
            for (final Block r : event.getBlocks()) {
                final Location l2 = r.getLocation();
                if (l1.getChunk() != l2.getChunk() && (!l1.getChunk().isLoaded() || !l2.getChunk().isLoaded())) {
                    event.setCancelled(true);
                }
            }
        }
        if (Protections.PreventRailDupe.isEnabled()) {
            final StringBuilder types = new StringBuilder();
            for (final Block b4 : event.getBlocks()) {
                if (this.blacklist.contains(b4.getType())) {
                    types.append(" ").append(b4.getType().name());
                    if (Protections.PreventRailDupe.notifyOnly()) {
                        continue;
                    }
                    if (!Protections.BreakExploitMachines.isEnabled() && b4.getType() != Material.AIR) {
                        b4.getWorld().dropItemNaturally(b4.getLocation(), new ItemStack(b4.getType(), 1));
                    }
                    b4.setType(Material.AIR);
                    event.setCancelled(true);
                }
            }
            if (types.length() > 0) {
                if (Protections.PreventRailDupe.notifyOnly()) {
                    getLog().notify(Protections.PreventRailDupe, " Triggered @" + event.getBlock().getLocation() + " blocks affected: " + (Object)types);
                }
                else {
                    getLog().append2(Msg.PistonRetractionDupe.getValue(event.getBlock().getLocation(), types.toString()));
                    if (!Protections.BreakExploitMachines.isEnabled() && event.getBlock().getType() != Material.AIR) {
                        event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), new ItemStack(event.getBlock().getType(), 1));
                    }
                    event.getBlock().setType(Material.AIR);
                }
            }
        }
    }
    
    @EventHandler
    public void onBookCreate(final PlayerEditBookEvent e) {
        if (Protections.DisableInWorlds.getTxtSet().contains(e.getPlayer().getWorld().getName())) {
            return;
        }
        if (Protections.DisableBookWriting.isEnabled()) {
            if (!Protections.BookAuthorWhitelist.getTxtSet().isEmpty()) {
                if (Protections.BookAuthorWhitelist.isWhitelisted(e.getPlayer().getName())) {
                    return;
                }
                if (e.getNewBookMeta() != null && e.getNewBookMeta().getAuthor() != null && Protections.BookAuthorWhitelist.isWhitelisted(e.getNewBookMeta().getAuthor())) {
                    return;
                }
            }
            if (!Protections.DisableBookWriting.notifyOnly()) {
                e.getPlayer().sendMessage(Msg.PlayerDisabledBookMsg.getValue(e.getPlayer(), ""));
                final BookMeta bm = e.getNewBookMeta();
                final List<String> pages = new ArrayList<String>();
                pages.add(ChatColor.RED + "*DISABLED BOOK*");
                bm.setAuthor(e.getPlayer().getName());
                e.setSigning(true);
                bm.setPages((List)pages);
                e.setNewBookMeta(bm);
                final Player player = e.getPlayer();
                Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                    player.getInventory().iterator();
                    final ListIterator listIterator;
                    while (listIterator.hasNext()) {
                        final ItemStack is = (ItemStack)listIterator.next();
                        if (is != null && (is.getType() == this.book || is.getType() == Material.WRITTEN_BOOK)) {
                            final BookMeta bm2 = (BookMeta)is.getItemMeta();
                            if (bm2.getAuthor() != null && Protections.BookAuthorWhitelist.isWhitelisted(bm2.getAuthor())) {
                                continue;
                            }
                            else {
                                bm2.getPages().iterator();
                                final Iterator iterator;
                                while (iterator.hasNext()) {
                                    final String page = iterator.next();
                                    if (page != null && !page.isEmpty()) {
                                        if (!is18() && player.getInventory().getItemInOffHand().equals((Object)is)) {
                                            player.getInventory().setItemInOffHand(new ItemStack(Material.AIR, 1));
                                        }
                                        else {
                                            player.getInventory().removeItem(new ItemStack[] { is });
                                        }
                                    }
                                }
                            }
                        }
                        if (is != null && is.getType() == Material.WRITTEN_BOOK) {
                            final BookMeta bm3 = (BookMeta)is.getItemMeta();
                            if (Protections.BookAuthorWhitelist.isWhitelisted(bm3.getAuthor())) {
                                continue;
                            }
                            else {
                                bm3.getPages().iterator();
                                final Iterator iterator2;
                                while (iterator2.hasNext()) {
                                    final String page2 = iterator2.next();
                                    if (page2.contains(ChatColor.RED + "*DISABLED BOOK*")) {
                                        player.getInventory().removeItem(new ItemStack[] { is });
                                    }
                                }
                            }
                        }
                    }
                }, 12L, (Entity)player);
            }
            else {
                getLog().notify(Protections.DisableBookWriting, " Triggered by" + e.getPlayer());
            }
        }
    }
    
    @EventHandler
    public void EndGatewayTeleportProtection(final VehicleMoveEvent e) {
        if (fListener.hasPassengers == -1) {
            try {
                e.getVehicle().getPassengers();
                fListener.hasPassengers = 1;
            }
            catch (final NoSuchMethodError noSuchMethodError) {}
            fListener.hasPassengers = 0;
        }
        if (fListener.hasPassengers == 0 || Protections.DisableInWorlds.isWhitelisted(e.getVehicle().getWorld().getName())) {
            return;
        }
        if (e.getFrom().getBlockX() == e.getTo().getBlockX() && e.getFrom().getBlockY() == e.getTo().getBlockY() && e.getFrom().getBlockZ() == e.getTo().getBlockZ()) {
            return;
        }
        Player driver = null;
        for (final Entity ent : e.getVehicle().getPassengers()) {
            if (ent instanceof Player) {
                driver = (Player)ent;
            }
        }
        if (driver == null) {
            return;
        }
        if (Protections.PreventHeadInsideBlock.isEnabled() && driver.getEyeLocation().getBlock().getType().isSolid()) {
            getLog().append2(Msg.HeadInsideSolidBlock.getValue(driver, (Entity)e.getVehicle()));
            e.getVehicle().eject();
            e.getVehicle().remove();
        }
        if (!Protections.PreventEndGatewayCrashExploit.isEnabled()) {
            return;
        }
        if (e.getFrom().getWorld().getEnvironment() == World.Environment.THE_END && e.getTo().getWorld().getEnvironment() == World.Environment.THE_END && e.getFrom().getBlock() != e.getTo().getBlock()) {
            for (final BlockFace face : BlockFace.values()) {
                final Block next = e.getVehicle().getLocation().getBlock().getRelative(face);
                if (next.getType() == Material.END_GATEWAY) {
                    e.getVehicle().eject();
                    e.getVehicle().remove();
                    getLog().append2(Msg.StaffMsgEndGatewayVehicleRemoved.getValue(driver, (Entity)e.getVehicle()));
                }
            }
        }
    }
    
    @EventHandler
    public void onEntityTeleport(final EntityPortalEvent e) {
        if (e.getTo() == null || e.getFrom() == null || e.getEntity() == null) {
            return;
        }
        if (Protections.DisableInWorlds.isWhitelisted(e.getTo().getWorld().getName())) {
            return;
        }
        String whiteLiString = "";
        for (final String s : Protections.DisableInWorlds.getTxtSet()) {
            whiteLiString += s;
        }
        final boolean blockNether = Protections.BlockNonPlayersInNetherPortal.isEnabled();
        final boolean blockEnd = Protections.BlockNonPlayersInEndPortal.isEnabled();
        if (!(e.getEntity() instanceof Player)) {
            final World wTo = e.getTo().getWorld();
            final World wFrom = e.getFrom().getWorld();
            final double randY = ThreadLocalRandom.current().nextDouble(0.0, 1.0);
            if (blockNether && (wFrom.getEnvironment() == World.Environment.NETHER || wTo.getEnvironment() == World.Environment.NETHER)) {
                boolean allowed = !Protections.NetherWhiteListMode.isEnabled() || Protections.NetherWhiteList.isWhitelisted(e.getEntity().getType().name());
                if (!Protections.NetherWhiteListMode.isEnabled() && Protections.NetherWhiteList.isWhitelisted(e.getEntity().getType().name())) {
                    allowed = false;
                }
                if (!allowed) {
                    if (Protections.BlockNonPlayersInNetherPortal.notifyOnly()) {
                        getLog().notify(Protections.BlockNonPlayersInNetherPortal, " Triggered by" + e.getEntity().getType().name() + " @" + e.getEntity().getLocation());
                    }
                    else {
                        e.setCancelled(true);
                        final Vector v = e.getEntity().getVelocity().multiply(-2);
                        e.getEntity().setVelocity(v);
                        if (Protections.NotifyBlockedPortalAttempts.isEnabled()) {
                            getLog().append(Msg.NetherPortalBlock.getValue(e.getEntity().getLocation(), e.getEntity().getName()), Protections.BlockNonPlayersInNetherPortal);
                            fListener.LOGGER.warn("Nether Portal Blocked Item: {} leaving world: {} entering: {} is world {} whitelisted? whitelist = {}", (Object)e.getEntity().getType().name(), (Object)e.getFrom().getWorld().getName(), (Object)e.getTo().getWorld().getName(), (Object)Protections.DisableInWorlds.isWhitelisted(e.getTo().getWorld().getName()), (Object)whiteLiString);
                        }
                    }
                }
            }
            if (blockEnd && (wFrom.getEnvironment() == World.Environment.THE_END || wTo.getEnvironment() == World.Environment.THE_END)) {
                boolean allowed = !Protections.EndWhiteListMode.isEnabled() || Protections.EndWhiteList.isWhitelisted(e.getEntity().getType().name());
                if (!Protections.EndWhiteListMode.isEnabled() && Protections.EndWhiteList.isWhitelisted(e.getEntity().getType().name())) {
                    allowed = false;
                }
                if (!allowed) {
                    if (Protections.BlockNonPlayersInEndPortal.notifyOnly()) {
                        getLog().notify(Protections.BlockNonPlayersInEndPortal, " Triggered by" + e.getEntity().getType().name() + " @" + e.getEntity().getLocation());
                    }
                    else {
                        e.setCancelled(true);
                        final Vector v = e.getEntity().getVelocity().multiply(-2);
                        v.setX(ThreadLocalRandom.current().nextDouble(-1.0, 1.0));
                        v.setZ(ThreadLocalRandom.current().nextDouble(-1.0, 1.0));
                        v.setY(randY);
                        e.getEntity().setVelocity(v);
                        if (Protections.NotifyBlockedPortalAttempts.isEnabled()) {
                            getLog().append2(Msg.EndPortalBlock.getValue(e.getEntity().getLocation(), e.getEntity().getName()));
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onChunkLoad(final ChunkLoadEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getChunk().getWorld().getName())) {
            return;
        }
        if (Protections.RemoveExistingGlitchedMinecarts.isEnabled()) {
            final Chunk chunk = e.getChunk();
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                if (!chunk.isLoaded()) {
                    return;
                }
                else {
                    e.getChunk().getEntities();
                    final Entity[] array;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final Entity ent = array[i];
                        if (ent instanceof Minecart) {
                            final Block b = ent.getLocation().getBlock();
                            if (b.getType().isSolid()) {
                                if (Protections.RemoveExistingGlitchedMinecarts.notifyOnly()) {
                                    getLog().notify(Protections.RemoveExistingGlitchedMinecarts, " Triggered @" + b.getLocation());
                                }
                                else {
                                    getLog().append2(Msg.MinecartGlitch1.getValue(b.getLocation(), b.getType().name()));
                                    ent.remove();
                                }
                            }
                        }
                    }
                    return;
                }
            }, 250L, e.getChunk().getBlock(0, 0, 0).getLocation());
        }
        if (Protections.DestroyBadSignsonChunkLoad.isEnabled()) {
            final String id = e.getChunk().getX() + "" + e.getChunk().getZ();
            sTimer.checkChunk(id, e.getChunk().getTileEntities());
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void creatureSpawnEvent(final CreatureSpawnEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getLocation().getWorld().getName())) {
            return;
        }
        if (Protections.PreventZombieItemPickup.isEnabled() && e.getEntity() instanceof Zombie) {
            final Zombie z = (Zombie)e.getEntity();
            z.setCanPickupItems(false);
        }
    }
    
    @EventHandler
    public void onEntityDeath(final EntityDeathEvent event) {
        if (event.getEntity() instanceof EnderDragon && Protections.BlockNonPlayersInEndPortal.isEnabled() && event.getEntity().getWorld().getEnvironment() == World.Environment.THE_END) {
            fTimer.setEndScanFinish(System.currentTimeMillis() + 30000L);
            fTimer.setDragon(event.getEntity().getWorld());
        }
        getInstance();
        if (fListener.is18 || !Protections.PreventLootingExploit.isEnabled()) {
            return;
        }
        if (event.getEntity().getKiller() == null || event.getEntity().getKiller() == null || event.getEntity() instanceof Player) {
            return;
        }
        final Player killer = event.getEntity().getKiller();
        final ItemStack offHand = killer.getInventory().getItemInOffHand();
        final ItemStack mainHand = killer.getInventory().getItemInMainHand();
        boolean nerf = false;
        if (offHand == null || offHand.getType() == Material.AIR) {
            return;
        }
        if (offHand.containsEnchantment(Enchantment.LOOT_BONUS_MOBS) && mainHand.containsEnchantment(Enchantment.LOOT_BONUS_MOBS)) {
            nerf = (mainHand.getEnchantmentLevel(Enchantment.LOOT_BONUS_MOBS) >= offHand.getEnchantmentLevel(Enchantment.LOOT_BONUS_MOBS) || true);
        }
        if (nerf) {
            for (final ItemStack is : event.getDrops()) {
                is.setAmount(1);
            }
        }
    }
    
    @EventHandler
    public void onPistonBreak(final BlockPistonExtendEvent event) {
        if (Protections.DisableInWorlds.isWhitelisted(event.getBlock().getWorld().getName())) {
            return;
        }
        if (Protections.PreventEndCrystalLagMachine.isEnabled()) {
            int count = 0;
            final ArrayList<Entity> remove = new ArrayList<Entity>();
            for (final Block b : event.getBlocks()) {
                for (final Entity ent : b.getWorld().getNearbyEntities(b.getLocation(), 0.5, 0.5, 0.5)) {
                    if (ent instanceof EnderCrystal || ent instanceof ArmorStand) {
                        if (Protections.PreventEndCrystalLagMachine.isThirdPartyObject(ent)) {
                            continue;
                        }
                        ++count;
                        remove.add(ent);
                    }
                }
            }
            final Block next = event.getBlock().getRelative(event.getDirection());
            for (final Entity ent2 : next.getWorld().getNearbyEntities(next.getLocation(), 0.5, 0.5, 0.5)) {
                if (ent2 instanceof EnderCrystal || ent2 instanceof ArmorStand) {
                    if (Protections.PreventEndCrystalLagMachine.isThirdPartyObject(ent2)) {
                        continue;
                    }
                    ++count;
                    remove.add(ent2);
                }
            }
            if (count > 1 && !remove.isEmpty()) {
                event.setCancelled(true);
                getLog().append2(Msg.StoppedPushableEntity.getValue(remove.get(0).getLocation(), ""));
                for (final Entity ec : remove) {
                    ec.remove();
                }
            }
        }
        if (Protections.PreventArmorStandLagMachine.isEnabled() && event.getDirection() == BlockFace.UP) {
            final Block above = event.getBlock().getRelative(BlockFace.UP);
            for (final Entity ent3 : above.getWorld().getNearbyEntities(above.getLocation().clone().add(0.5, 0.0, 0.5), 0.0, 1.5, 0.0)) {
                if (ent3 instanceof ArmorStand) {
                    if (Protections.PreventEndCrystalLagMachine.isThirdPartyObject(ent3)) {
                        continue;
                    }
                    if (Protections.BreakExploitMachines.isEnabled()) {
                        event.getBlock().setType(Material.AIR);
                    }
                    getLog().append2(Msg.StoppedPushableArmorStand.getValue(ent3.getLocation(), ""));
                    event.setCancelled(true);
                    return;
                }
            }
            if (!event.isCancelled()) {
                for (final Block b2 : event.getBlocks()) {
                    for (final Entity ent2 : b2.getWorld().getNearbyEntities(b2.getLocation().clone().add(0.5, 0.0, 0.5), 0.0, 1.5, 0.0)) {
                        if (ent2 instanceof ArmorStand) {
                            if (Protections.PreventEndCrystalLagMachine.isThirdPartyObject(ent2)) {
                                continue;
                            }
                            if (Protections.BreakExploitMachines.isEnabled()) {
                                event.getBlock().setType(Material.AIR);
                            }
                            getLog().append2(Msg.StoppedPushableArmorStand.getValue(ent2.getLocation(), ""));
                            event.setCancelled(true);
                            return;
                        }
                    }
                }
            }
        }
        if (Protections.PreventMinecartGlitch.isEnabled()) {
            final List<Block> bList = event.getBlocks();
            final BlockFace dir = event.getDirection();
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                bList.iterator();
                final Iterator iterator17;
                while (iterator17.hasNext()) {
                    final Block b6 = iterator17.next();
                    final Block next2 = b6.getRelative(dir);
                    if (next2.getType() != Material.AIR && !Protections.MinecartBlockWhiteList.isWhitelisted(next2.getType().name())) {
                        if (getInstance().blacklist.contains(next2.getType())) {
                            continue;
                        }
                        else {
                            next2.getWorld().getNearbyEntities(next2.getLocation().clone().add(0.5, 0.5, 0.5), 0.4, 0.4, 0.4).iterator();
                            final Iterator iterator18;
                            while (iterator18.hasNext()) {
                                final Entity ent5 = iterator18.next();
                                if (ent5 instanceof Minecart) {
                                    if (Protections.PreventMinecartGlitch.notifyOnly()) {
                                        getLog().notify(Protections.PreventMinecartGlitch, " Triggered @" + ent5.getLocation());
                                    }
                                    else {
                                        getLog().append2(Msg.MinecartGlitch2.getValue(ent5.getLocation(), ""));
                                        ent5.remove();
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }, 50L, event.getBlock().getLocation());
        }
        if (Protections.PreventCactusDupe.isEnabled()) {
            final BlockFace dir2 = event.getDirection();
            final Block head = event.getBlock().getRelative(dir2);
            final Block next = head.getRelative(dir2);
            final List<Material> growable = this.loadGrowables();
            final List<Material> substrate = this.loadSubstrates();
            for (final Block b3 : event.getBlocks()) {
                if (substrate.contains(b3.getType())) {
                    final Block above2 = b3.getRelative(BlockFace.UP);
                    if (!growable.contains(above2.getType())) {
                        continue;
                    }
                    if (!Protections.PreventCactusDupe.notifyOnly()) {
                        event.setCancelled(true);
                        if (!Protections.BreakExploitMachines.isEnabled()) {
                            final World w = event.getBlock().getWorld();
                            w.dropItemNaturally(event.getBlock().getLocation(), new ItemStack(event.getBlock().getType(), 1));
                            w.dropItemNaturally(above2.getLocation(), new ItemStack(above2.getType(), 1));
                            w.dropItemNaturally(b3.getLocation(), new ItemStack(b3.getType(), 1));
                        }
                        getLog().append2(Msg.ZeroTickGlitch.getValue(event.getBlock().getLocation(), above2.getType().name() + ", " + b3.getType().name() + ", " + event.getBlock().getType().name()));
                        b3.setType(Material.AIR);
                        above2.setType(Material.AIR);
                        event.getBlock().setType(Material.AIR);
                        return;
                    }
                    getLog().notify(Protections.PreventCactusDupe, " Triggered @" + event.getBlock().getLocation());
                }
            }
            for (final BlockFace face : getFaces()) {
                final Block adj = head.getRelative(face);
                final Block adj2 = next.getRelative(face);
                Material found = null;
                if (adj.getType() == Material.CACTUS || adj.getType() == Material.CHORUS_PLANT) {
                    if (Protections.PreventCactusDupe.notifyOnly()) {
                        getLog().notify(Protections.PreventCactusDupe, " Triggered @" + adj.getLocation());
                    }
                    else {
                        if (!Protections.BreakExploitMachines.isEnabled()) {
                            adj.getWorld().dropItemNaturally(adj.getLocation(), new ItemStack(adj.getType(), 1));
                        }
                        found = adj.getType();
                        adj.setType(Material.AIR);
                    }
                }
                else if (adj2.getType() == Material.CACTUS || adj2.getType() == Material.CHORUS_PLANT) {
                    if (Protections.PreventCactusDupe.notifyOnly()) {
                        getLog().notify(Protections.PreventCactusDupe, " Triggered @" + adj2.getLocation());
                    }
                    else {
                        if (!Protections.BreakExploitMachines.isEnabled()) {
                            adj2.getWorld().dropItemNaturally(adj2.getLocation(), new ItemStack(adj2.getType(), 1));
                        }
                        found = adj2.getType();
                        adj2.setType(Material.AIR);
                    }
                }
                final Block above3 = head.getRelative(BlockFace.UP);
                if (!this.is1152 && substrate.contains(above3.getType()) && growable.contains(above3.getRelative(BlockFace.UP).getType())) {
                    found = above3.getType();
                    above3.setType(Material.AIR);
                }
                if (found != null) {
                    event.setCancelled(true);
                    if (!Protections.BreakExploitMachines.isEnabled()) {
                        event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), new ItemStack(event.getBlock().getType(), 1));
                    }
                    event.getBlock().setType(Material.AIR);
                    getLog().append2(Msg.ZeroTickGlitch.getValue(event.getBlock().getLocation(), found.name()));
                    break;
                }
            }
        }
        if (Protections.PreventHoppersToUnloadedChunks.isEnabled()) {
            final Location l1 = event.getBlock().getLocation();
            for (final Block r : event.getBlocks()) {
                final Location l2 = r.getLocation();
                if (l1.getChunk() != l2.getChunk() && (!l1.getChunk().isLoaded() || !l2.getChunk().isLoaded())) {
                    event.setCancelled(true);
                }
            }
        }
        if (Protections.PreventItemFramePistonDupe.isEnabled()) {
            final Set<Entity> removed = new HashSet<Entity>();
            final BlockFace[] faces = { BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH };
            final BlockFace dir3 = event.getDirection();
            for (final Entity ent2 : event.getBlock().getWorld().getNearbyEntities(event.getBlock().getRelative(dir3.getOppositeFace()).getLocation(), 1.0, 1.0, 1.0)) {
                if (ent2 instanceof ItemFrame) {
                    removed.add(ent2);
                }
            }
            for (final Entity ent2 : removed) {
                final ItemFrame frame = (ItemFrame)ent2;
                String contents = "nothing";
                final ItemStack is = frame.getItem();
                if (is.getType() != Material.AIR) {
                    contents = is.getType().name();
                }
                if (Protections.PreventItemFramePistonDupe.notifyOnly()) {
                    getLog().notify(Protections.PreventItemFramePistonDupe, " Triggered @" + frame.getLocation() + " with contents: " + contents);
                }
                else {
                    getLog().append2(Msg.ItemFrameRemoveOnExtend.getValue(frame.getLocation(), contents));
                    frame.setItem((ItemStack)null);
                    ent2.remove();
                }
            }
            removed.clear();
            for (final Block b4 : event.getBlocks()) {
                for (final BlockFace face : faces) {
                    final Block moved = b4.getRelative(face);
                    if (moved.getType() == Material.AIR) {
                        for (final Entity ent4 : moved.getWorld().getNearbyEntities(moved.getLocation(), 1.0, 1.0, 1.0)) {
                            if (ent4 instanceof ItemFrame) {
                                if (removed.contains(ent4)) {
                                    continue;
                                }
                                final ItemFrame frame2 = (ItemFrame)ent4;
                                String contents2 = "nothing";
                                final ItemStack is2 = frame2.getItem();
                                if (is2 != null) {
                                    contents2 = is2.getType().name();
                                }
                                if (Protections.PreventItemFramePistonDupe.notifyOnly()) {
                                    getLog().notify(Protections.PreventItemFramePistonDupe, " Triggered @" + frame2.getLocation() + " with contents: " + contents2);
                                }
                                else {
                                    getLog().append2(Msg.ItemFrameRemoveOnExtend.getValue(frame2.getLocation(), contents2));
                                    frame2.setItem((ItemStack)null);
                                    removed.add(ent4);
                                }
                            }
                        }
                        if (!Protections.PreventItemFramePistonDupe.notifyOnly()) {
                            for (final Entity ent4 : removed) {
                                ent4.remove();
                            }
                        }
                    }
                }
            }
        }
        if (Protections.PreventIndirectTNTPowerDupe.isEnabled()) {
            for (final Block b5 : event.getBlocks()) {
                if (this.getIs112()) {
                    if (b5.getType() != Material.TNT) {
                        continue;
                    }
                    if (Protections.PreventIndirectTNTPowerDupe.notifyOnly()) {
                        continue;
                    }
                    b5.setType(Material.AIR);
                }
                else {
                    if (b5.getType() != Material.TNT) {
                        continue;
                    }
                    this.movedTNT.put(b5, System.currentTimeMillis() + ThreadLocalRandom.current().nextLong(213L, 1132L));
                }
            }
        }
        if (Protections.PreventRailDupe.isEnabled()) {
            final StringBuilder types = new StringBuilder();
            for (final Block b2 : event.getBlocks()) {
                if (this.blacklist.contains(b2.getType())) {
                    types.append(" ").append(b2.getType().name());
                    if (Protections.PreventRailDupe.notifyOnly()) {
                        continue;
                    }
                    if (!Protections.BreakExploitMachines.isEnabled()) {
                        b2.getWorld().dropItemNaturally(b2.getLocation(), new ItemStack(b2.getType(), 1));
                    }
                    b2.setType(Material.AIR);
                    event.setCancelled(true);
                }
            }
            if (types.length() > 0) {
                if (Protections.PreventRailDupe.notifyOnly()) {
                    getLog().notify(Protections.PreventRailDupe, " Triggered @" + event.getBlock().getLocation() + " affected blocks: " + (Object)types);
                }
                else {
                    getLog().append2(Msg.PistonRetractionDupe.getValue(event.getBlock().getLocation(), types.toString()));
                    if (!Protections.BreakExploitMachines.isEnabled()) {
                        event.getBlock().getWorld().dropItemNaturally(event.getBlock().getLocation(), new ItemStack(event.getBlock().getType(), 1));
                    }
                    event.getBlock().setType(Material.AIR);
                }
            }
        }
    }
    
    private List<Material> loadSubstrates() {
        Material[] subs = { Material.SAND, Material.RED_SAND, Material.END_STONE };
        if (this.is114() || this.is115()) {
            subs = new Material[] { Material.DIRT, Material.GRASS_BLOCK, Material.COARSE_DIRT, Material.RED_SAND, Material.SAND, Material.GRAVEL, Material.MYCELIUM, Material.PODZOL, Material.END_STONE };
        }
        return Arrays.asList(subs);
    }
    
    private List<Material> loadGrowables() {
        Material[] grows = { Material.CACTUS, Material.CHORUS_FLOWER };
        getInstance();
        if (getIs114() || getInstance().is115()) {
            grows = new Material[] { Material.BAMBOO, Material.SUGAR_CANE, Material.CACTUS, Material.CHORUS_FLOWER };
        }
        return Arrays.asList(grows);
    }
    
    @EventHandler
    public void CMIShulkerFix(final InventoryClickEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getWhoClicked().getWorld().getName())) {
            return;
        }
        if (SpigotMethods.isNPC((LivingEntity)e.getWhoClicked())) {
            return;
        }
        if (Protections.BlockCMIShulkerStacking.isEnabled() && Protections.PreventNestedShulkers.isEnabled() && IllegalStack.hasShulkers() && IllegalStack.isCMI()) {
            try {
                if (e.getView().getTitle().toLowerCase().contains("shulker")) {}
            }
            catch (final IllegalStateException ex) {
                return;
            }
            if (e.isShiftClick()) {
                final Inventory inv = e.getWhoClicked().getOpenInventory().getTopInventory();
                if (inv.getType() != InventoryType.SHULKER_BOX && e.getView().getTitle().toLowerCase().contains("shulker") && e.getCurrentItem() != null && e.getCurrentItem().getType().name().contains("SHULKER_BOX")) {
                    if (Protections.PreventNestedShulkers.notifyOnly()) {
                        getLog().notify(Protections.PreventNestedShulkers, " Triggered by: " + e.getWhoClicked().getName());
                    }
                    else {
                        e.getWhoClicked().sendMessage(Msg.PlayerCMIShulkerNest.getValue());
                        e.setCancelled(true);
                    }
                }
            }
            if (e.getClickedInventory() != null && e.getClickedInventory().getType() != InventoryType.SHULKER_BOX && e.getView().getTitle().toLowerCase().contains("shulker") && e.getCursor() != null && e.getCursor().getType().name().contains("SHULKER_BOX")) {
                if (Protections.PreventNestedShulkers.notifyOnly()) {
                    getLog().notify(Protections.PreventNestedShulkers, " Triggered by:" + e.getWhoClicked().getName());
                }
                else {
                    e.getWhoClicked().sendMessage(Msg.PlayerCMIShulkerNest.getValue());
                    e.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler
    public void onHopperTransfer(final InventoryMoveItemEvent e) {
        if (Protections.IgnoreAllHopperChecks.isEnabled()) {
            return;
        }
        if (Protections.RemoveItemsMatchingName.isEnabled() && e.getSource() instanceof Hopper) {
            if (Protections.BlockEnchantingInstead.isEnabled() || Protections.BlockRepairsInstead.isEnabled()) {
                return;
            }
            final Hopper h = (Hopper)e.getSource();
            final ItemStack is = e.getItem();
            if (is != null && is.hasItemMeta()) {
                final ItemMeta im = is.getItemMeta();
                boolean loreFound = false;
                boolean nameFound = false;
                for (final String s : Protections.RemoveItemsMatchingName.getLoreNameList().keySet()) {
                    if (Protections.RemoveItemsMatchingName.getLoreNameList().get(s) && im.hasLore()) {
                        for (final String line : im.getLore()) {
                            if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                                if (!line.equals(s)) {
                                    continue;
                                }
                                loreFound = true;
                            }
                            else {
                                if (!ChatColor.stripColor(line).contains(s)) {
                                    continue;
                                }
                                loreFound = true;
                            }
                        }
                    }
                    else if (im.hasDisplayName()) {
                        if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                            if (im.getDisplayName().equals(s)) {
                                nameFound = true;
                            }
                        }
                        else if (ChatColor.stripColor(im.getDisplayName()).contains(s)) {
                            nameFound = true;
                        }
                    }
                    if (loreFound || nameFound) {
                        if (Protections.ItemNamesToRemove.notifyOnly()) {
                            getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + is.getType().name() + " @" + h.getLocation());
                        }
                        else {
                            getLog().append2(Msg.NamedItemRemovalHopper.getValue(h.getLocation(), is.getType().name()));
                            h.getInventory().removeItem(new ItemStack[] { is });
                        }
                        return;
                    }
                }
            }
        }
        if (Protections.PreventOverStackedItemInHoppers.isEnabled()) {
            if (e.getSource() instanceof Hopper) {
                final Hopper h = (Hopper)e.getSource();
                if (Protections.DisableInWorlds.isWhitelisted(h.getWorld().getName())) {
                    return;
                }
            }
            if (e.getItem() != null && e.getItem().getAmount() > e.getItem().getMaxStackSize()) {
                if (Protections.AllowStack.isWhitelisted(e.getItem().getType().name())) {
                    return;
                }
                e.setCancelled(true);
                e.getSource().removeItem(new ItemStack[] { e.getItem() });
            }
        }
    }
    
    @EventHandler
    public void onBlockExplode(final BlockExplodeEvent e) {
        if (Protections.PreventBedExplosions.isEnabled() && ((e.getYield() == 0.2f && e.getBlock().getLocation().getWorld().getName().toUpperCase().contains("_NETHER")) || e.getBlock().getLocation().getWorld().getName().toUpperCase().contains("_THE_END"))) {
            e.blockList().clear();
            e.setYield(0.0f);
            e.setCancelled(true);
            getLog().append(Msg.StaffMsgBedExplosion.getValue(e.getBlock().getLocation().toString()), Protections.PreventBedExplosions);
        }
    }
    
    @EventHandler
    public void onTntExplode(final EntityExplodeEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getEntity().getWorld().getName())) {
            return;
        }
        if (Protections.PreventRecordDupe.isEnabled() && e.getEntity() instanceof TNTPrimed) {
            final TNTPrimed primed = (TNTPrimed)e.getEntity();
            if (primed.getSource() instanceof Skeleton) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onPistonExplode(final EntityExplodeEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getEntity().getWorld().getName())) {
            return;
        }
        if (Protections.PreventBedrockDestruction.isEnabled()) {
            final HashSet<Block> remove = new HashSet<Block>();
            for (final Block b : e.blockList()) {
                if (this.pistonCheck.contains(b.getType())) {
                    for (final BlockFace face : BlockFace.values()) {
                        if (b.getRelative(face).getType() == Material.BEDROCK) {
                            remove.add(b);
                            b.setType(Material.AIR);
                            for (final BlockFace face2 : fListener.faces) {
                                final Block next = b.getRelative(face2);
                                if (this.pistonCheck.contains(next.getType())) {
                                    next.setType(Material.AIR);
                                }
                            }
                            getLog().append2(Msg.PistonHeadRemoval.getValue(b.getLocation(), ""));
                        }
                    }
                }
            }
            if (!remove.isEmpty()) {
                e.blockList().removeAll(remove);
                for (final Block b : remove) {
                    Scheduler.runTaskLater((Plugin)this.plugin, () -> b.setType(Material.AIR), 5L, b.getLocation());
                }
            }
        }
    }
    
    @EventHandler
    public void onDupeCheck(final PlayerPickupItemEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if (Protections.PreventRecipeDupe.isEnabled()) {
            final Player p = e.getPlayer();
            if (p.getOpenInventory().getTopInventory() instanceof CraftingInventory) {
                boolean empty = true;
                final CraftingInventory ca = (CraftingInventory)p.getOpenInventory().getTopInventory();
                for (int i = 0; i < 4; ++i) {
                    final ItemStack is = ca.getMatrix()[i];
                    if (is != null) {
                        empty = false;
                    }
                }
                if (!empty) {
                    e.setCancelled(true);
                    if (!this.spamCheck.containsKey(p)) {
                        this.spamCheck.put(p, 0L);
                    }
                    if (System.currentTimeMillis() >= this.spamCheck.get(p)) {
                        this.spamCheck.put(p, System.currentTimeMillis() + 15000L);
                        p.closeInventory();
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onCreativeSet(final InventoryCreativeEvent e) {
        if ((Protections.RemoveCustomAttributes.isEnabled() || Protections.BlockBadItemsFromCreativeTab.isEnabled()) && e.getCursor() != null && e.getCursor().getType() != Material.AIR) {
            if (Protections.RemoveOverstackedItems.isEnabled() && OverstackedItemCheck.CheckContainer(e.getCursor(), e.getInventory())) {
                e.setResult(Event.Result.DENY);
            }
            if (Protections.FixIllegalEnchantmentLevels.isEnabled() && IllegalEnchantCheck.isIllegallyEnchanted(e.getCursor(), e.getInventory())) {
                e.setResult(Event.Result.DENY);
            }
            if (!Protections.RemoveItemTypes.getTxtSet().isEmpty() && RemoveItemTypesCheck.CheckForIllegalTypes(e.getCursor(), e.getInventory())) {
                e.setResult(Event.Result.DENY);
            }
            if (Protections.RemoveCustomAttributes.isEnabled()) {
                if (Protections.AllowBypass.isEnabled() && e.getWhoClicked() instanceof Player && e.getWhoClicked().hasPermission("illegalstack.enchantbypass")) {
                    return;
                }
                if (BadAttributeCheck.hasBadAttributes(e.getCursor(), e.getInventory())) {
                    e.setResult(Event.Result.DENY);
                }
            }
        }
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent e) {
        if (SpigotMethods.isNPC((LivingEntity)e.getPlayer())) {
            return;
        }
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if (Protections.PreventPortalTraps.isEnabled()) {
            final Player p = e.getPlayer();
            Block exit = p.getLocation().getBlock();
            if (exit.getType() == getPortal()) {
                for (final BlockFace face : getFaces()) {
                    exit = exit.getRelative(face);
                    if (exit.getType() == getPortal()) {
                        break;
                    }
                }
                boolean valid = false;
                for (int i = 0; i < 5; ++i) {
                    for (final BlockFace face2 : getFaces()) {
                        final Block next = exit.getRelative(face2);
                        if (getPassThrough().contains(next.getType()) && getPassThrough().contains(next.getRelative(BlockFace.UP).getType())) {
                            valid = true;
                            break;
                        }
                    }
                    if (!valid) {
                        p.getLocation().getBlock().breakNaturally();
                        getLog().append2(Msg.StaffMsgBlockedPortalLogin.getValue(p, p.getLocation().toString()));
                        return;
                    }
                }
            }
        }
        if (IllegalStack.isNbtAPI() && Protections.CheckGroundForBadShulkerAtLogin.isEnabled()) {
            for (final Entity ent : e.getPlayer().getLocation().getChunk().getEntities()) {
                if (ent instanceof Item) {
                    final Item itm = (Item)ent;
                    if (itm.getItemStack().getType().name().contains("SHULKER_BOX")) {
                        final int tagSize = NBTStuff.isBadShulker(itm.getItemStack());
                        if (tagSize > 0) {
                            getLog().append2(Msg.StaffBadShulkerRemoved.getValue(itm.getLocation(), tagSize));
                            itm.remove();
                        }
                    }
                }
            }
        }
        for (int j = 0; j < e.getPlayer().getInventory().getSize(); ++j) {
            final ItemStack is = e.getPlayer().getInventory().getItem(j);
            if (is != null) {
                final Player p2 = e.getPlayer();
                if (Protections.RemoveAllRenamedItems.isEnabled() && !p2.hasPermission("IllegalStack.RenameBypass") && is != null && is.hasItemMeta() && is.getItemMeta().hasDisplayName()) {
                    getLog().append2(Msg.RemovedRenamedItem.getValue(p2, is));
                    p2.getInventory().removeItem(new ItemStack[] { is });
                }
                if (Protections.RemoveItemsMatchingName.isEnabled()) {
                    if (Protections.BlockEnchantingInstead.isEnabled() || Protections.BlockRepairsInstead.isEnabled()) {
                        return;
                    }
                    final HashMap<String, Boolean> target = Protections.RemoveItemsMatchingName.getLoreNameList();
                    boolean found = false;
                    if (is != null && is.hasItemMeta()) {
                        final ItemMeta im = is.getItemMeta();
                        for (final String s : target.keySet()) {
                            if (target.get(s) && im.hasLore()) {
                                for (final String line : im.getLore()) {
                                    if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                                        if (!line.equals(s)) {
                                            continue;
                                        }
                                        found = true;
                                    }
                                    else {
                                        if (!ChatColor.stripColor(line).contains(s)) {
                                            continue;
                                        }
                                        found = true;
                                    }
                                }
                            }
                            else if (im.hasDisplayName()) {
                                if (Protections.NameLoreStrictMatchMode.isEnabled()) {
                                    if (im.getDisplayName().equals(s)) {
                                        found = true;
                                    }
                                }
                                else if (im.getDisplayName().contains(s)) {
                                    found = true;
                                }
                            }
                            if (found) {
                                if (Protections.RemoveItemsMatchingName.notifyOnly()) {
                                    getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + e.getPlayer().getName() + " item was: " + is.getType().name());
                                }
                                else {
                                    getLog().append2(Msg.NamedItemRemovalPlayer.getValue(e.getPlayer(), is.getType().name()));
                                    e.getPlayer().getInventory().removeItem(new ItemStack[] { is });
                                }
                                return;
                            }
                        }
                    }
                }
                if (Protections.DestroyInvalidShulkers.isEnabled()) {
                    final int tagSize2 = NBTStuff.isBadShulker(is);
                    if (tagSize2 > 0) {
                        getLog().append2(Msg.StaffBadShulkerRemoved.getValue(e.getPlayer(), tagSize2));
                        e.getPlayer().getInventory().setItem(j, new ItemStack(Material.AIR));
                    }
                }
                if (Protections.FixIllegalEnchantmentLevels.isEnabled() && !mcMMOListener.ismcMMOActive(p2)) {
                    if (is == null) {
                        continue;
                    }
                    if (is.getEnchantments().isEmpty()) {
                        continue;
                    }
                    if (!Protections.OnlyFunctionInWorlds.getTxtSet().isEmpty() && !Protections.OnlyFunctionInWorlds.getTxtSet().contains(p2.getWorld().getName())) {
                        continue;
                    }
                    if (Protections.AllowBypass.isEnabled() && p2.hasPermission("illegalstack.enchantbypass")) {
                        continue;
                    }
                    final HashSet<Enchantment> replace = new HashSet<Enchantment>();
                    for (final Enchantment en : is.getEnchantments().keySet()) {
                        if (is.getEnchantmentLevel(en) > en.getMaxLevel()) {
                            if (SlimefunCompat.isValid(is, en)) {
                                continue;
                            }
                            if (IllegalStack.isEpicRename() && (en == Enchantment.LURE || en == Enchantment.ARROW_INFINITE) && is.getEnchantmentLevel(en) == 4341) {
                                continue;
                            }
                            if (Protections.EnchantedItemWhitelist.isWhitelisted(is)) {
                                break;
                            }
                            if (Protections.CustomEnchantOverride.isAllowedEnchant(en, is.getEnchantmentLevel(en))) {
                                continue;
                            }
                            if (en.canEnchantItem(is)) {
                                getLog().append2(Msg.IllegalEnchantLevel.getValue(e.getPlayer(), is, en));
                            }
                            else {
                                getLog().append2(Msg.IllegalEnchantType.getValue(e.getPlayer(), is, en));
                            }
                            replace.add(en);
                        }
                        else {
                            if (en.canEnchantItem(is)) {
                                continue;
                            }
                            if (SlimefunCompat.isValid(is, en)) {
                                continue;
                            }
                            replace.add(en);
                            getLog().append2(Msg.IllegalEnchantType.getValue(e.getPlayer(), is, en));
                        }
                    }
                    for (final Enchantment en : replace) {
                        is.removeEnchantment(en);
                        if (en.canEnchantItem(is)) {
                            is.addEnchantment(en, en.getMaxLevel());
                        }
                    }
                }
                if (Protections.RemoveOverstackedItems.isEnabled()) {
                    if (!p2.isOp() && Protections.RemoveItemTypes.isWhitelisted(is)) {
                        if (Protections.RemoveItemTypes.notifyOnly()) {
                            getLog().notify(Protections.RemoveItemTypes, " Triggered by: " + e.getPlayer().getName() + " with item: " + is.getType().name());
                        }
                        else {
                            getLog().append2(Msg.ItemTypeRemovedPlayer.getValue(p2, is));
                            p2.getInventory().remove(is);
                        }
                    }
                    if (Protections.RemoveOverstackedItems.isEnabled() && is != null && is.getAmount() > is.getMaxStackSize()) {
                        if (!Protections.IllegalStackMode.isEnabled()) {
                            if (Protections.AllowStack.isWhitelisted(is.getType().name(), p2)) {
                                if (Protections.FixOverstackedItemInstead.isEnabled()) {
                                    is.setAmount(is.getType().getMaxStackSize());
                                    getLog().append2(Msg.IllegalStackShorten.getValue(p2, is));
                                }
                                else {
                                    p2.getInventory().remove(is);
                                    getLog().append2(Msg.IllegalStackLogin.getValue(p2, is));
                                }
                            }
                        }
                        else if (!Protections.AllowStack.isWhitelisted(is.getType().name(), p2)) {
                            if (!Protections.AllowStackForGroup.isWhitelisted(is.getType().name()) || !e.getPlayer().hasPermission("illegalstack.overstack")) {
                                if (Protections.RemoveOverstackedItems.notifyOnly()) {
                                    getLog().notify(Protections.RemoveOverstackedItems, " Triggered by: " + p2.getName() + " item was: " + is.getType().name());
                                }
                                else if (Protections.FixOverstackedItemInstead.isEnabled()) {
                                    getLog().append2(Msg.IllegalStackShorten.getValue(p2, is));
                                    is.setAmount(is.getType().getMaxStackSize());
                                }
                                else {
                                    getLog().append2(Msg.IllegalStackLogin.getValue(p2, is));
                                    p2.getInventory().remove(is);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onInventoryDrag(final InventoryDragEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        ItemStack is = e.getCursor();
        if (is == null || is.getType() == Material.AIR) {
            is = e.getOldCursor();
        }
        if (is == null || is.getType() == Material.AIR) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        if (Protections.FixIllegalEnchantmentLevels.isEnabled() && !mcMMOListener.ismcMMOActive(p)) {
            if (!Protections.OnlyFunctionInWorlds.getTxtSet().isEmpty() && !Protections.OnlyFunctionInWorlds.getTxtSet().contains(p.getWorld().getName())) {
                return;
            }
            if (!is.getEnchantments().isEmpty()) {
                if (Protections.AllowBypass.isEnabled() && p.hasPermission("illegalstack.enchantbypass")) {
                    return;
                }
                final HashSet<Enchantment> replace = new HashSet<Enchantment>();
                for (final Enchantment en : is.getEnchantments().keySet()) {
                    if (is.getEnchantmentLevel(en) > en.getMaxLevel()) {
                        if (SlimefunCompat.isValid(is, en)) {
                            continue;
                        }
                        if (IllegalStack.isEpicRename() && (en == Enchantment.LURE || en == Enchantment.ARROW_INFINITE) && is.getEnchantmentLevel(en) == 4341) {
                            continue;
                        }
                        if (Protections.EnchantedItemWhitelist.isWhitelisted(is)) {
                            break;
                        }
                        if (Protections.CustomEnchantOverride.isAllowedEnchant(en, is.getEnchantmentLevel(en))) {
                            continue;
                        }
                        if (en.canEnchantItem(is)) {
                            getLog().append2(Msg.IllegalEnchantLevel.getValue(p, is, en));
                        }
                        else {
                            getLog().append2(Msg.IllegalEnchantType.getValue(p, is, en));
                        }
                        replace.add(en);
                    }
                    else {
                        if (en.canEnchantItem(is)) {
                            continue;
                        }
                        if (SlimefunCompat.isValid(is, en)) {
                            continue;
                        }
                        replace.add(en);
                        getLog().append2(Msg.IllegalEnchantType.getValue(p, is, en));
                    }
                }
                for (final Enchantment en : replace) {
                    is.removeEnchantment(en);
                    if (en.canEnchantItem(is)) {
                        is.addEnchantment(en, en.getMaxLevel());
                    }
                }
            }
        }
        if (Protections.RemoveOverstackedItems.isEnabled() && p != null && is != null && is.getAmount() > is.getMaxStackSize()) {
            if (Protections.AllowStack.isThirdPartyInventory(e.getView())) {
                return;
            }
            if (!Protections.IllegalStackMode.isEnabled()) {
                if (!Protections.AllowStack.isWhitelisted(is.getType().name(), p)) {
                    return;
                }
                if (Protections.FixOverstackedItemInstead.isEnabled()) {
                    is.setAmount(is.getType().getMaxStackSize());
                    getLog().append2(Msg.IllegalStackShorten.getValue(p, is));
                }
                else {
                    e.setCancelled(true);
                    p.getInventory().remove(is);
                    is.setAmount(1);
                    is.setType(Material.AIR);
                    getLog().append2(Msg.IllegalStackOnClick.getValue(p, is));
                }
            }
            else {
                if (Protections.AllowStack.isWhitelisted(is.getType().name(), p)) {
                    return;
                }
                if (Protections.AllowStackForGroup.isWhitelisted(is.getType().name()) && p.hasPermission("illegalstack.overstack")) {
                    return;
                }
                if (Protections.RemoveOverstackedItems.notifyOnly()) {
                    getLog().notify(Protections.RemoveOverstackedItems, " Triggered by: " + p.getName() + " item was: " + is.getType());
                }
                else if (Protections.FixOverstackedItemInstead.isEnabled()) {
                    getLog().append2(Msg.IllegalStackShorten.getValue(p, is));
                    is.setAmount(is.getType().getMaxStackSize());
                }
                else {
                    getLog().append2(Msg.IllegalStackOnClick.getValue(p, is));
                    p.getInventory().remove(is);
                }
            }
        }
    }
    
    @EventHandler
    public void onInventoryPickup(final InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        if (SpigotMethods.isNPC((LivingEntity)e.getWhoClicked())) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        if (p != null && Protections.DisableInWorlds.isWhitelisted(e.getWhoClicked().getWorld().getName())) {
            return;
        }
        ItemStack is = e.getCurrentItem();
        if (is != null && is.hasItemMeta() && is.getItemMeta() instanceof BookMeta) {
            final BookMeta bm = (BookMeta)is.getItemMeta();
            if (bm.getAuthor() != null && Protections.BookAuthorWhitelist.isWhitelisted(bm.getAuthor())) {
                return;
            }
            if (Protections.LimitNumberOfPages.getIntValue() > 0 && bm.getPageCount() > Protections.LimitNumberOfPages.getIntValue()) {
                getLog().append2(Msg.TooManyPages.getValue(e.getWhoClicked().getName()));
                e.getWhoClicked().getInventory().removeItem(new ItemStack[] { is });
                e.setCancelled(true);
            }
            if (Protections.RemoveBooksNotMatchingCharset.isEnabled()) {
                int InvalidPages = 0;
                for (final String page : bm.getPages()) {
                    if (!Charset.forName(Protections.ValidCharset.getTxtValue()).newEncoder().canEncode(ChatColor.stripColor(page))) {
                        ++InvalidPages;
                    }
                }
                if (InvalidPages >= Protections.PageCountThreshold.getIntValue()) {
                    String author = "Unknown";
                    if (bm != null && bm.getAuthor() != null && bm.getAuthor().isEmpty()) {
                        author = bm.getAuthor();
                    }
                    if (!Protections.RemoveBooksNotMatchingCharset.notifyOnly()) {
                        getLog().append2(Msg.BookRemoved.getValue(author));
                        bm.setPages((List)new ArrayList());
                        is.setItemMeta((ItemMeta)bm);
                        e.getInventory().removeItem(new ItemStack[] { is });
                        e.setCancelled(true);
                        return;
                    }
                    getLog().notify(Protections.RemoveBooksNotMatchingCharset, " Triggered by: " + author);
                }
            }
        }
        if (Protections.RemoveItemsMatchingName.isEnabled() && p != null) {
            if (Protections.BlockEnchantingInstead.isEnabled() || Protections.BlockRepairsInstead.isEnabled()) {
                return;
            }
            if (e.isShiftClick() && e.getCurrentItem() != null && is.hasItemMeta()) {
                final ItemMeta im = is.getItemMeta();
                if (Protections.RemoveItemsMatchingName.loreNameMatch(im)) {
                    if (!Protections.RemoveItemsMatchingName.notifyOnly()) {
                        getLog().append2(Msg.NamedItemRemovalPlayer.getValue(p, is.getType().name()));
                        e.setCancelled(true);
                        e.setResult(Event.Result.DENY);
                        e.setCurrentItem(new ItemStack(Material.AIR));
                        return;
                    }
                    getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + p.getName() + " item was: " + is.getType().name());
                }
            }
            if (e.getCursor() != null && e.getCursor().hasItemMeta()) {
                is = e.getCursor();
                if (is.hasItemMeta()) {
                    final ItemMeta im = is.getItemMeta();
                    if (Protections.RemoveAllRenamedItems.isEnabled() && !p.hasPermission("IllegalStack.RenameBypass") && is != null && is.hasItemMeta() && is.getItemMeta().hasDisplayName()) {
                        getLog().append2(Msg.RemovedRenamedItem.getValue(p, is));
                        e.setResult(Event.Result.DENY);
                        e.getCursor().setType(Material.AIR);
                        e.getCursor().setAmount(0);
                        e.setCursor(new ItemStack(Material.AIR, 1));
                    }
                    if (Protections.RemoveItemsMatchingName.loreNameMatch(im)) {
                        if (!Protections.RemoveItemsMatchingName.notifyOnly()) {
                            getLog().append2(Msg.NamedItemRemovalPlayer.getValue(p, is.getType().name()));
                            e.setCancelled(true);
                            e.setResult(Event.Result.DENY);
                            e.getCursor().setType(Material.AIR);
                            e.getCursor().setAmount(0);
                            e.setCursor(new ItemStack(Material.AIR, 1));
                            return;
                        }
                        getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + p.getName() + " item was: " + is.getType().name());
                    }
                }
            }
            final ItemStack[] contents = p.getInventory().getContents();
            for (int length = contents.length, i = 0; i < length; ++i) {
                final ItemStack is2 = is = contents[i];
                if (is != null) {
                    ItemStack isRemove = null;
                    if (Protections.RemoveAllRenamedItems.isEnabled() && !p.hasPermission("IllegalStack.RenameBypass") && is != null && is.hasItemMeta() && is.getItemMeta().hasDisplayName()) {
                        getLog().append2(Msg.RemovedRenamedItem.getValue(p, is));
                        e.setResult(Event.Result.DENY);
                        e.getCursor().setType(Material.AIR);
                        e.getCursor().setAmount(0);
                        e.setCursor(new ItemStack(Material.AIR, 1));
                        isRemove = is;
                        Scheduler.runTaskLater((Plugin)this.plugin, () -> p.getInventory().removeItem(new ItemStack[] { isRemove }), 12L, (Entity)p);
                    }
                    if (Protections.FixIllegalEnchantmentLevels.isEnabled() && !mcMMOListener.ismcMMOActive(p)) {
                        if (!Protections.OnlyFunctionInWorlds.getTxtSet().isEmpty() && !Protections.OnlyFunctionInWorlds.getTxtSet().contains(p.getWorld().getName())) {
                            continue;
                        }
                        if (!is.getEnchantments().isEmpty()) {
                            if (Protections.AllowBypass.isEnabled() && p.hasPermission("illegalstack.enchantbypass")) {
                                continue;
                            }
                            final HashSet<Enchantment> replace = new HashSet<Enchantment>();
                            for (final Enchantment en : is.getEnchantments().keySet()) {
                                if (is.getEnchantmentLevel(en) > en.getMaxLevel()) {
                                    if (SlimefunCompat.isValid(is, en)) {
                                        continue;
                                    }
                                    if (IllegalStack.isEpicRename() && (en == Enchantment.LURE || en == Enchantment.ARROW_INFINITE) && is.getEnchantmentLevel(en) == 4341) {
                                        continue;
                                    }
                                    if (Protections.EnchantedItemWhitelist.isWhitelisted(is)) {
                                        break;
                                    }
                                    if (Protections.CustomEnchantOverride.isAllowedEnchant(en, is.getEnchantmentLevel(en))) {
                                        continue;
                                    }
                                    if (en.canEnchantItem(is)) {
                                        getLog().append2(Msg.IllegalEnchantLevel.getValue(p, is, en));
                                    }
                                    else {
                                        getLog().append2(Msg.IllegalEnchantType.getValue(p, is, en));
                                    }
                                    replace.add(en);
                                }
                                else {
                                    if (en.canEnchantItem(is)) {
                                        continue;
                                    }
                                    if (SlimefunCompat.isValid(is, en)) {
                                        continue;
                                    }
                                    replace.add(en);
                                    getLog().append2(Msg.IllegalEnchantType.getValue(p, is, en));
                                }
                            }
                            for (final Enchantment en : replace) {
                                is.removeEnchantment(en);
                                if (en.canEnchantItem(is)) {
                                    is.addEnchantment(en, en.getMaxLevel());
                                }
                            }
                        }
                    }
                    if (is != null && is.hasItemMeta()) {
                        final ItemMeta im2 = is.getItemMeta();
                        final boolean found = Protections.RemoveItemsMatchingName.loreNameMatch(im2);
                        if (found) {
                            if (Protections.RemoveItemsMatchingName.notifyOnly()) {
                                getLog().notify(Protections.RemoveItemsMatchingName, " Triggered by: " + p.getName() + " item was: " + is.getType().name());
                            }
                            else {
                                getLog().append2(Msg.NamedItemRemovalPlayer.getValue(p, is.getType().name()));
                                e.setCancelled(true);
                                final ItemStack isRemove2 = is;
                                Scheduler.runTaskLater((Plugin)this.plugin, () -> p.getInventory().removeItem(new ItemStack[] { isRemove }), 12L, (Entity)p);
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (Protections.RemoveOverstackedItems.isEnabled() && p != null) {
            is = e.getCurrentItem();
            if (is != null && is.getAmount() > is.getMaxStackSize()) {
                if (Protections.AllowStack.isThirdPartyInventory(e.getView())) {
                    return;
                }
                if (!Protections.IllegalStackMode.isEnabled()) {
                    if (!Protections.AllowStack.isWhitelisted(is.getType().name(), p)) {
                        return;
                    }
                    if (Protections.FixOverstackedItemInstead.isEnabled()) {
                        is.setAmount(is.getType().getMaxStackSize());
                        getLog().append2(Msg.IllegalStackShorten.getValue(p, is));
                    }
                    else {
                        e.setCancelled(true);
                        p.getInventory().remove(is);
                        is.setAmount(1);
                        is.setType(Material.AIR);
                        getLog().append2(Msg.IllegalStackOnClick.getValue(p, is));
                    }
                }
                else {
                    if (Protections.AllowStack.isWhitelisted(is.getType().name(), p)) {
                        return;
                    }
                    if (Protections.AllowStackForGroup.isWhitelisted(is.getType().name()) && p.hasPermission("illegalstack.overstack")) {
                        return;
                    }
                    if (Protections.RemoveOverstackedItems.notifyOnly()) {
                        getLog().notify(Protections.RemoveOverstackedItems, " Triggered by: " + p.getName() + " item was: " + is.getType());
                    }
                    else if (Protections.FixOverstackedItemInstead.isEnabled()) {
                        getLog().append2(Msg.IllegalStackShorten.getValue(p, is));
                        is.setAmount(is.getType().getMaxStackSize());
                    }
                    else {
                        getLog().append2(Msg.IllegalStackOnClick.getValue(p, is));
                        p.getInventory().remove(is);
                    }
                    for (final ItemStack is2 : p.getInventory().getContents()) {
                        if (is2 != null) {
                            if (!p.isOp() && Protections.RemoveItemTypes.isWhitelisted(is)) {
                                if (Protections.RemoveItemTypes.notifyOnly()) {
                                    getLog().notify(Protections.RemoveItemTypes, " Triggered by: " + p.getName() + " with item: " + is.getType().name());
                                }
                                else {
                                    getLog().append2(Msg.ItemTypeRemovedPlayer.getValue(p, is));
                                    p.getInventory().remove(is);
                                }
                            }
                            if (is2 != null && is2.getAmount() > is2.getMaxStackSize() && !Protections.IllegalStackMode.isEnabled()) {
                                if (Protections.AllowStack.isWhitelisted(is2.getType().name(), p)) {
                                    if (Protections.RemoveOverstackedItems.notifyOnly()) {
                                        getLog().notify(Protections.RemoveOverstackedItems, " Triggered by: " + p.getName() + " item was: " + is.getType());
                                    }
                                    else if (Protections.FixOverstackedItemInstead.isEnabled()) {
                                        is2.setAmount(is2.getType().getMaxStackSize());
                                        getLog().append2(Msg.IllegalStackShorten.getValue(p, is2));
                                    }
                                    else {
                                        p.getInventory().remove(is2);
                                        getLog().append2(Msg.IllegalStackItemScan.getValue(p, is2));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onBookEditAttempt(final PlayerInteractEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if ((e.getAction() == Action.LEFT_CLICK_AIR || e.getAction() == Action.LEFT_CLICK_BLOCK) && this.getItemWatcher().contains(e.getPlayer())) {
            final ItemStack is = e.getItem();
            if (is == null || is.getType() == Material.AIR) {
                this.getItemWatcher().remove(e.getPlayer());
                e.getPlayer().sendMessage(Msg.StaffEnchantBypassCancel.getValue());
                return;
            }
            Protections.EnchantedItemWhitelist.validate(is.serialize().toString(), (CommandSender)e.getPlayer());
            this.getItemWatcher().remove(e.getPlayer());
        }
        if (Protections.DisableBookWriting.isEnabled()) {
            if (Protections.BookAuthorWhitelist.isWhitelisted(e.getPlayer().getName())) {
                return;
            }
            boolean wasOffhand = false;
            if (!is18() && e.getPlayer().getInventory().getItemInOffHand().equals((Object)e.getItem())) {
                wasOffhand = true;
            }
            if (e.hasItem() && e.getItem().getType() == this.book) {
                if (Protections.DisableBookWriting.notifyOnly()) {
                    getLog().notify(Protections.DisableBookWriting, " Triggered by: " + e.getPlayer().getName());
                }
                else {
                    e.setCancelled(true);
                    e.getPlayer().sendMessage(Msg.PlayerDisabledBookMsg.getValue(e.getPlayer(), ""));
                    getLog().append2(Msg.StaffMsgBookRemoved.getValue(e.getPlayer(), ""));
                    final ItemStack remove = e.getItem();
                    final Player player = e.getPlayer();
                    final boolean offhandRemove = wasOffhand;
                    Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                        player.getInventory().removeItem(new ItemStack[] { remove });
                        if (!is18() && offhandRemove) {
                            player.getInventory().setItemInOffHand(new ItemStack(Material.AIR, 1));
                        }
                    }, 12L, (Entity)player);
                }
            }
        }
    }
    
    @EventHandler
    public void onStringShear(final BlockFromToEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getBlock().getWorld().getName()) || !Protections.PreventStringDupe.isEnabled()) {
            return;
        }
        if (e.getToBlock().getType() == Material.TRIPWIRE) {
            e.setCancelled(true);
            e.getToBlock().setType(Material.AIR);
            getLog().append(Msg.BlockedStringDupe.getValue(e.getBlock().getLocation(), ""), Protections.PreventStringDupe);
        }
    }
    
    @EventHandler
    public void onFish2(final PlayerInteractEvent e) {
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if ((Protections.KickForAutoClickerFishing.isEnabled() || Protections.WatchForAutoFishMod.isEnabled()) && e.hasBlock() && e.getAction() == Action.RIGHT_CLICK_BLOCK) {
            final Player p = e.getPlayer();
            boolean fishing = false;
            if (is18()) {
                if (p.getItemInHand() != null && p.getItemInHand().getType() == Material.FISHING_ROD) {
                    fishing = true;
                }
            }
            else if (!is18() && p.getInventory().getItemInOffHand() != null && p.getInventory().getItemInOffHand().getType() == Material.FISHING_ROD) {
                fishing = true;
            }
            else if (p.getInventory().getItemInMainHand() != null && p.getInventory().getItemInMainHand().getType() == Material.FISHING_ROD) {
                fishing = true;
            }
            if (fishing) {
                final FishAttempt fa = FishAttempt.findPlayer(p);
                fa.addAttempt();
                if (Protections.WatchForAutoFishMod.isEnabled() && Protections.WarnPlayerThenKickInsteadOfNotify.isEnabled()) {
                    final FishHook hook = FishAttempt.findHook(p);
                    if (hook != null && fa.isBlackListedSpot(hook.getLocation()) && Protections.WatchForAutoFishMod.notifyOnly()) {
                        hook.remove();
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onFish(final PlayerFishEvent e) {
        if (e.getPlayer() == null) {
            return;
        }
        if (Protections.DisableInWorlds.isWhitelisted(e.getPlayer().getWorld().getName())) {
            return;
        }
        if (Protections.KickForAutoClickerFishing.isEnabled() || Protections.WatchForAutoFishMod.isEnabled()) {
            final FishAttempt fa = FishAttempt.findPlayer(e.getPlayer());
            FishHook hook = null;
            if (Protections.WatchForAutoFishMod.isEnabled()) {
                if (!this.is114() || !this.is115()) {
                    hook = FishAttempt.findHook(e.getPlayer());
                }
                else {
                    hook = e.getHook();
                }
                if (hook == null) {
                    return;
                }
                if (fa.isBlackListedSpot(hook.getLocation())) {
                    if (Protections.KickForAutoClickerFishing.notifyOnly()) {
                        getLog().notify(Protections.KickForAutoClickerFishing, " Triggered by: " + e.getPlayer().getName());
                    }
                    else {
                        e.setCancelled(true);
                        hook.remove();
                        e.setExpToDrop(0);
                    }
                    return;
                }
                if (e.getCaught() != null) {
                    fa.fishCaught(hook.getLocation());
                }
            }
            boolean kickMode = false;
            int threshold = Protections.MaxFishToNotifyStaffThenBlock.getIntValue();
            if (Protections.WarnPlayerThenKickInsteadOfNotify.isEnabled()) {
                kickMode = true;
                threshold = Protections.MaxFishAllowedBeforeKick.getIntValue();
            }
            if (threshold == 1) {
                threshold = 2;
            }
            final boolean sameSpot = fa.getSameSpotCount() >= threshold - 1;
            final boolean spamming = fa.getCount() > 10;
            boolean shouldKick = false;
            String message = Msg.PlayerKickMsgFishing.getValue();
            if (sameSpot && Protections.WatchForAutoFishMod.isEnabled()) {
                if (kickMode) {
                    if (fa.getSameSpotCount() >= threshold) {
                        message = Msg.PlayerKickMsgFishMod.getValue();
                        fListener.LOGGER.info(" - Kicked {} for suspected fishing mod, warning issued last attempt.", (Object)e.getPlayer().getName());
                        shouldKick = true;
                        fa.reset();
                    }
                    else if (e.getCaught() != null && !Protections.KickForAutoClickerFishing.notifyOnly()) {
                        e.getPlayer().sendMessage(Msg.PlayerKickMsgFishMod.getValue());
                    }
                }
                else {
                    if (Protections.WatchForAutoFishMod.notifyOnly()) {
                        getLog().notify(Protections.WatchForAutoFishMod, " Triggered by: " + e.getPlayer().getName());
                    }
                    else {
                        getLog().append2(Msg.StaffAutoFishingNotice.getValue(e.getPlayer(), fa.getSameSpotCount(), e.getPlayer().getLocation()));
                        e.setCancelled(true);
                        e.setExpToDrop(0);
                        if (hook != null) {
                            hook.remove();
                            fa.blackList(hook.getLocation());
                        }
                    }
                    fa.reset();
                }
            }
            if (spamming && Protections.KickForAutoClickerFishing.isEnabled()) {
                if (Protections.KickForAutoClickerFishing.notifyOnly()) {
                    getLog().notify(Protections.KickForAutoClickerFishing, " Triggered by: " + e.getPlayer().getName());
                }
                else {
                    getLog().append2(Msg.StaffSpamFishingNotice.getValue(e.getPlayer(), fa.getCount(), e.getPlayer().getLocation()));
                    e.setCancelled(true);
                    e.setExpToDrop(0);
                    shouldKick = true;
                }
                fa.setCount(0);
            }
            final String msg = message;
            if (shouldKick) {
                Scheduler.runTaskLater((Plugin)this.plugin, () -> e.getPlayer().kickPlayer(msg), 1L, (Entity)e.getPlayer());
            }
        }
    }
    
    @EventHandler
    public void onTNTPrime(final EntitySpawnEvent e) {
        if (e.getEntity() instanceof Item && RemoveItemTypesCheck.shouldRemove(((Item)e.getEntity()).getItemStack(), null)) {
            e.setCancelled(true);
        }
        if (!(e.getEntity() instanceof TNTPrimed)) {
            return;
        }
        if (Protections.DisableInWorlds.isWhitelisted(e.getEntity().getWorld().getName())) {
            return;
        }
        final Block bLoc = e.getEntity().getLocation().getBlock();
        final HashSet<Block> expired = new HashSet<Block>();
        for (final Block b : this.movedTNT.keySet()) {
            if (b.equals(bLoc) && b.isBlockIndirectlyPowered()) {
                e.setCancelled(true);
            }
            if (System.currentTimeMillis() >= this.movedTNT.get(b)) {
                expired.add(b);
            }
        }
        for (final Block b : expired) {
            this.movedTNT.remove(b);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityInteract(final PlayerInteractAtEntityEvent e) {
        if (Protections.DisableChestsOnMobs.isEnabled() && !IllegalStack.hasProtocolLib() && e.getRightClicked() != null) {
            ItemStack is = null;
            if (is18()) {
                is = e.getPlayer().getItemInHand();
            }
            else {
                is = e.getPlayer().getInventory().getItemInOffHand();
                if (is == null || is.getType() != Material.CHEST) {
                    is = e.getPlayer().getInventory().getItemInMainHand();
                }
            }
            if (is == null || is.getType() != Material.CHEST) {
                return;
            }
            if (!IllegalStack.hasChestedAnimals()) {
                if (e.getRightClicked() instanceof Horse) {
                    final Horse horse = (Horse)e.getRightClicked();
                    if (horse.isCarryingChest()) {
                        horse.setCarryingChest(false);
                        e.getPlayer().sendMessage(Msg.PlayerDisabledHorseChestMsg.getValue());
                        getLog().append2(Msg.ChestRemoved.getValue(e.getPlayer(), (Entity)horse));
                        fListener.LOGGER.warn("ProtocolLib was NOT found on this server and DisableChestsOnMobs protection is turned on.. It may still be possible for players to dupe using horses/donkeys on your server using a hacked client.  It is highly recommended that you install ProtocolLib for optimal protection!");
                        punishPlayer(e.getPlayer(), e.getRightClicked());
                    }
                    else {
                        e.setCancelled(true);
                        Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                            e.getPlayer().sendMessage(Msg.PlayerDisabledHorseChestMsg.getValue());
                            getLog().append2(Msg.ChestPrevented.getValue(e.getPlayer(), (Entity)horse));
                            horse.setCarryingChest(false);
                            punishPlayer(e.getPlayer(), e.getRightClicked());
                        }, 2L, (Entity)e.getPlayer());
                    }
                }
            }
            else if (e.getRightClicked() instanceof ChestedHorse) {
                final ChestedHorse horse2 = (ChestedHorse)e.getRightClicked();
                horse2.setCarryingChest(false);
                e.setCancelled(true);
                final Horse horse;
                Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                    e.getPlayer().sendMessage(Msg.PlayerDisabledHorseChestMsg.getValue());
                    getLog().append2(Msg.ChestPrevented.getValue(e.getPlayer(), (Entity)horse));
                    horse.setCarryingChest(false);
                    fListener.LOGGER.warn("ProtocolLib was NOT found on this server and DisableChestsOnMobs protection is turned on.. It may still be possible for players to dupe using horses/donkeys on your server using a hacked client.  It is highly recommended that you install ProtocolLib for optimal protection!");
                    punishPlayer(e.getPlayer(), e.getRightClicked());
                }, 2L, (Entity)e.getPlayer());
            }
        }
    }
    
    @EventHandler
    public void NetherCeilingExploitTPCheck(final PlayerTeleportEvent e) {
        if (Protections.PreventPearlGlassPhasing.isEnabled()) {
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                if (this.getTeleGlitch().containsKey(e.getPlayer().getUniqueId())) {
                    final Location corrected = this.getTeleGlitch().get(e.getPlayer().getUniqueId());
                    corrected.setDirection(e.getTo().getDirection());
                    if (Scheduler.FOLIA) {
                        e.getPlayer().teleportAsync(corrected);
                    }
                    else {
                        e.getPlayer().teleport(corrected);
                    }
                    this.getTeleGlitch().remove(e.getPlayer().getUniqueId());
                    if (Protections.TeleportCorrectionNotify.isEnabled()) {
                        getLog().append2(Msg.CorrectedPlayerLocation.getValue(e.getPlayer(), corrected));
                    }
                }
                return;
            }, 5L, (Entity)e.getPlayer());
        }
        if (Protections.BlockPlayersAboveNether.isEnabled() && !Protections.DamagePlayersAboveNether.isEnabled()) {
            if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getTo().getWorld().getName())) {
                return;
            }
            if (!e.getFrom().getWorld().getName().toLowerCase().contains("nether") && e.getFrom().getWorld().getEnvironment() != World.Environment.NETHER) {
                return;
            }
            final Location l = e.getTo();
            if (l.getY() >= Protections.NetherYLevel.getIntValue() && !e.getPlayer().isOp() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                e.setCancelled(true);
                getLog().append2(Msg.StaffMsgNetherBlock.getValue(e.getPlayer(), l.toString()));
                e.getPlayer().sendMessage(Msg.PlayerNetherBlock.getValue(e.getPlayer().getName()));
            }
        }
    }
    
    @EventHandler
    public void VehicleEnterEvent(final VehicleEnterEvent e) {
        if (Protections.BlockPlayersAboveNether.isEnabled() && e.getEntered() instanceof Player) {
            if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getVehicle().getWorld().getName())) {
                return;
            }
            final Location l = e.getVehicle().getLocation();
            if (l.getY() >= Protections.NetherYLevel.getIntValue() && l.getY() >= Protections.NetherYLevel.getIntValue() && l.getBlockY() >= Protections.NetherYLevel.getIntValue() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                e.setCancelled(true);
                e.getVehicle().remove();
                getLog().append2(Msg.StaffMsgNetherCart.getValue((Player)e.getEntered(), l.toString()));
            }
        }
    }
    
    @EventHandler
    public void onVehicleExitEvent(final VehicleExitEvent e) {
        if (Protections.BlockPlayersAboveNether.isEnabled() && e.getExited() instanceof Player && !Protections.DamagePlayersAboveNether.isEnabled()) {
            if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getVehicle().getWorld().getName())) {
                return;
            }
            final Location l = e.getVehicle().getLocation();
            if (l.getY() >= Protections.NetherYLevel.getIntValue() && l.getY() >= Protections.NetherYLevel.getIntValue() && l.getBlockY() >= Protections.NetherYLevel.getIntValue() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                e.setCancelled(true);
                e.getVehicle().remove();
                getLog().append2(Msg.StaffMsgNetherCart.getValue((Player)e.getExited(), l.toString()));
            }
        }
    }
    
    @EventHandler
    public void NetherCeilingMovementCheck(final PlayerMoveEvent e) {
        if (e.getFrom().getBlockX() != e.getTo().getBlockX() || e.getFrom().getBlockY() != e.getTo().getBlockY() || e.getFrom().getBlockZ() != e.getTo().getBlockZ()) {
            if (e.getPlayer().isOp()) {
                return;
            }
            if (Protections.KillPlayersBelowNether.isEnabled() && (e.getPlayer().isFlying() || (IllegalStack.hasElytra() && e.getPlayer().isGliding()))) {
                if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getTo().getWorld().getName())) {
                    return;
                }
                final Location l = e.getTo();
                if (l.getY() < 0.0 && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                    e.getPlayer().setFlying(false);
                    if (IllegalStack.hasElytra()) {
                        e.getPlayer().setGliding(false);
                    }
                    if (e.getPlayer().getGameMode() != GameMode.SURVIVAL) {
                        e.getPlayer().setGameMode(GameMode.SURVIVAL);
                    }
                    if (e.getPlayer().isInvulnerable()) {
                        e.getPlayer().setInvulnerable(false);
                    }
                    e.setCancelled(true);
                    getLog().append2(Msg.StaffMsgUnderNether.getValue(e.getPlayer(), e.getPlayer().getLocation().toString()));
                    Scheduler.runTaskLater((Plugin)this.plugin, () -> e.getPlayer().damage(9999.0), 12L, (Entity)e.getPlayer());
                    return;
                }
            }
            if (!Protections.DamagePlayersAboveNether.isEnabled() && Protections.BlockPlayersAboveNether.isEnabled()) {
                if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getTo().getWorld().getName())) {
                    return;
                }
                final Location l = e.getTo();
                if (l.getY() >= Protections.NetherYLevel.getIntValue() && e.getFrom().getBlockY() >= Protections.NetherYLevel.getIntValue() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                    if (e.getPlayer().hasPermission("illegalstack.notify")) {
                        return;
                    }
                    e.setCancelled(true);
                    if (Protections.EnsureSafeTeleportLocationIfAboveCeiling.isEnabled()) {
                        final int x = e.getFrom().getBlockX();
                        final int z = e.getFrom().getBlockZ();
                        final BlockFace[] faces = { BlockFace.EAST, BlockFace.WEST, BlockFace.NORTH, BlockFace.SOUTH };
                        for (int y = Protections.NetherYLevel.getIntValue(); y > Protections.NetherYLevel.getIntValue() - 17; --y) {
                            Block b = e.getFrom().getWorld().getBlockAt(x, y, z);
                            if (b.getType() != Material.BEDROCK) {
                                b.setType(Material.AIR);
                                for (final BlockFace face : faces) {
                                    if (b.getRelative(face).getType() != Material.BEDROCK) {
                                        b.getRelative(face).setType(Material.NETHERRACK);
                                    }
                                }
                                b = b.getRelative(BlockFace.DOWN);
                                if (b.getType() != Material.BEDROCK) {
                                    b.setType(Material.AIR);
                                    for (final BlockFace face : faces) {
                                        if (b.getRelative(face).getType() != Material.BEDROCK) {
                                            b.getRelative(face).setType(Material.NETHERRACK);
                                        }
                                    }
                                    if (b.getRelative(BlockFace.DOWN).getType() != Material.BEDROCK) {
                                        b.getRelative(BlockFace.DOWN).setType(Material.NETHERRACK);
                                    }
                                    final Location loc = b.getLocation();
                                    getLog().append2(Msg.StaffMsgNetherFix.getValue(e.getPlayer(), loc.toString()));
                                    e.setCancelled(true);
                                    Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                                        if (Scheduler.FOLIA) {
                                            e.getPlayer().teleportAsync(loc);
                                        }
                                        else {
                                            e.getPlayer().teleport(loc);
                                        }
                                    }, 12L, (Entity)e.getPlayer());
                                    return;
                                }
                            }
                        }
                    }
                    else if (Scheduler.FOLIA) {
                        e.getPlayer().teleportAsync(e.getPlayer().getLocation().subtract(0.0, 3.0, 0.0));
                    }
                    else {
                        e.getPlayer().teleport(e.getPlayer().getLocation().subtract(0.0, 3.0, 0.0));
                    }
                    e.setCancelled(true);
                    getLog().append2(Msg.StaffMsgNetherBlock.getValue(e.getPlayer(), l.toString()));
                    e.getPlayer().sendMessage(Msg.PlayerNetherBlock.getValue(e.getPlayer().getName()));
                }
            }
        }
    }
    
    @EventHandler
    public void onSpawnerMine(final BlockBreakEvent e) {
        if (Protections.PreventBedrockDestruction.isEnabled() && e.getBlock().getType() == Material.OBSIDIAN && e.getBlock().getWorld().getEnvironment() == World.Environment.THE_END) {
            final Location bLoc = e.getBlock().getLocation().clone().add(0.5, 0.5, 0.5);
            for (final Entity ent : e.getBlock().getWorld().getNearbyEntities(bLoc, 0.1, 3.1, 0.1)) {
                if (ent instanceof EnderCrystal) {
                    ent.remove();
                }
            }
        }
        if ((Protections.BlockBuildingAboveNether.isEnabled() || Protections.BlockPlayersAboveNether.isEnabled()) && !e.getPlayer().isOp()) {
            if (Protections.ExcludeNetherWorldFromHeightCheck.getTxtSet().contains(e.getPlayer().getWorld().getName())) {
                return;
            }
            final Location l = e.getBlock().getLocation();
            if (l.getY() >= Protections.NetherYLevel.getIntValue() && l.getY() >= Protections.NetherYLevel.getIntValue() && l.getBlockY() >= Protections.NetherYLevel.getIntValue() && (l.getWorld().getName().toLowerCase().contains("nether") || l.getWorld().getEnvironment() == World.Environment.NETHER)) {
                e.setCancelled(IllegalStackAction.isCompleted(Protections.BlockPlayersAboveNether, e.getPlayer(), e.getBlock()));
            }
        }
        if (Protections.ResetSpawnersOfType.getTxtSet().isEmpty()) {
            return;
        }
        if (e.getBlock().getType() == Material.SPAWNER) {
            final BlockState bs = e.getBlock().getState();
            final CreatureSpawner spawner = (CreatureSpawner)bs;
            if (Protections.ResetSpawnersOfType.isWhitelisted(spawner.getSpawnedType().name())) {
                final EntityType oldType = spawner.getSpawnedType();
                spawner.setSpawnedType(EntityType.PIG);
                bs.setBlockData(spawner.getBlockData());
                bs.update(true);
                getLog().append2(Msg.StaffMsgSpawnerReset.getValue(e.getPlayer(), oldType));
            }
        }
    }
    
    @EventHandler
    public void onEnchantItemPrep(final PrepareItemEnchantEvent e) {
        if (!Protections.PreventRNGEnchant.isEnabled()) {
            return;
        }
        final EnchantmentOffer[] newOffers = new EnchantmentOffer[e.getOffers().length];
        for (int i = 0; i < e.getOffers().length; ++i) {
            if (e.getOffers().length <= 1 || !ThreadLocalRandom.current().nextBoolean()) {
                final EnchantmentOffer eo = e.getOffers()[i];
                if (eo != null) {
                    int min = eo.getCost() - ThreadLocalRandom.current().nextInt(1, 3);
                    if (min <= 0) {
                        min = 1 + ThreadLocalRandom.current().nextInt(eo.getCost() + 1, eo.getCost() + 3);
                    }
                    final int oldCost = eo.getCost();
                    eo.setCost(ThreadLocalRandom.current().nextInt(min, min + 5));
                    newOffers[i] = eo;
                }
            }
        }
        for (int i = 0; i < newOffers.length; ++i) {
            if (newOffers[i] != null) {
                e.getOffers()[i] = newOffers[i];
            }
        }
    }
    
    @EventHandler
    public void onEnchantItem(final EnchantItemEvent e) {
        if (!Protections.PreventRNGEnchant.isEnabled()) {
            return;
        }
        final Player p = e.getEnchanter();
        final int rndXp = ThreadLocalRandom.current().nextInt(-6, 5);
        final float oldXp = p.getExp();
        p.giveExp(rndXp);
        String enchants = "";
        for (final Enchantment enc : e.getEnchantsToAdd().keySet()) {
            if (enc == null) {
                continue;
            }
            enchants = enc.getName() + " - " + e.getEnchantsToAdd().get(enc) + ", ";
        }
    }
    
    @EventHandler
    public void onEntityTarget(final EntityTargetEvent e) {
        if (Protections.PreventVexTrapping.isEnabled(e.getEntity().getLocation()) && e.getEntity() instanceof Vex) {
            final Vex v = (Vex)e.getEntity();
            if (v.isInsideVehicle()) {
                v.getVehicle().removePassenger(e.getEntity());
                getLog().append(Msg.VexEjected.getValue(v.getLocation().toString()), Protections.PreventVexTrapping);
            }
        }
    }
    
    public Boolean is113() {
        return this.is113;
    }
    
    public void setIs113(final Boolean is113) {
        this.is113 = is113;
    }
    
    public void setIs18(final Boolean is18) {
        fListener.is18 = is18;
    }
    
    public Boolean is114() {
        return getIs114();
    }
    
    public void setIs19(final Boolean is19) {
        this.is19 = is19;
    }
    
    public void setIs110(final Boolean is110) {
        this.is110 = is110;
    }
    
    public Boolean getIs112() {
        return this.is112;
    }
    
    public void setIs112(final Boolean is112) {
        this.is112 = is112;
    }
    
    public void setIs1142(final Boolean is1142) {
        this.is1142 = is1142;
    }
    
    public void setIs1143(final Boolean is1143) {
        this.is1143 = is1143;
    }
    
    public HashSet<Player> getItemWatcher() {
        return this.itemWatcher;
    }
    
    public void setIs1144(final Boolean is1144) {
        this.is1144 = is1144;
    }
    
    public HashMap<Player, Long> getSwapDelay() {
        return this.swapDelay;
    }
    
    public Boolean is115() {
        return this.is115;
    }
    
    public void is115(final Boolean is115) {
        this.is115 = is115;
    }
    
    public Set<Material> getGlassBlocks() {
        return this.glassBlocks;
    }
    
    public HashMap<UUID, Location> getTeleGlitch() {
        return this.teleGlitch;
    }
    
    public void setTeleGlitch(final HashMap<UUID, Location> teleGlitch) {
        this.teleGlitch = teleGlitch;
    }
    
    public Boolean getIs116() {
        return this.is116;
    }
    
    public void setIs116(final Boolean is116) {
        this.is116 = is116;
    }
    
    public boolean isAtLeast113() {
        return Material.matchMaterial("CAVE_AIR") != null;
    }
    
    public boolean isAtLeast114() {
        return Material.matchMaterial("COMPOSTER") != null;
    }
    
    public boolean isIs117() {
        return this.is117;
    }
    
    public void setIs117(final boolean is117) {
        this.is117 = is117;
    }
    
    public void setIs118(final boolean is118) {
        this.is118 = is118;
    }
    
    public static HashSet<Material> getUnbreakable() {
        return fListener.unbreakable;
    }
    
    static {
        chestOffense = new HashSet<UUID>();
        airBlocks = new HashSet<Material>();
        passThrough = new HashSet<Material>();
        faces = new BlockFace[] { BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH };
        LOGGER = LogManager.getLogger("IllegalStack/" + fListener.class.getSimpleName());
        fListener.log = null;
        fListener.is114 = false;
        fListener.portal = null;
        fListener.endPortal = null;
        fListener.is18 = false;
        fListener.hasPassengers = -1;
        unbreakable = new HashSet<Material>();
    }
}
