// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import java.util.Collection;
import com.sk89q.worldguard.util.command.CommandFilter;
import java.util.Set;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import com.sk89q.worldguard.session.MoveType;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import com.sk89q.worldedit.util.Location;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.bukkit.util.Materials;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;
import org.bukkit.command.CommandSender;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import java.util.Iterator;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.World;
import com.sk89q.worldguard.util.profile.Profile;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.util.Events;
import com.sk89q.worldguard.bukkit.event.player.ProcessPlayerEvent;
import com.sk89q.worldguard.util.Entities;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.session.handler.GameModeFlag;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.regex.Pattern;
import java.util.logging.Logger;
import org.bukkit.event.Listener;

public class WorldGuardPlayerListener implements Listener
{
    private static final Logger log;
    private static final Pattern opPattern;
    private WorldGuardPlugin plugin;
    
    public WorldGuardPlayerListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        final PluginManager pm = this.plugin.getServer().getPluginManager();
        pm.registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onPlayerGameModeChange(final PlayerGameModeChangeEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(localPlayer.getWorld());
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().getIfPresent(localPlayer);
        if (session != null) {
            final GameModeFlag handler = session.getHandler(GameModeFlag.class);
            if (handler != null && wcfg.useRegions && !WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, localPlayer.getWorld())) {
                final GameMode expected = handler.getSetGameMode();
                if (handler.getOriginalGameMode() != null && expected != null && expected != BukkitAdapter.adapt(event.getNewGameMode())) {
                    WorldGuardPlayerListener.log.info("Game mode change on " + player.getName() + " has been blocked due to the region GAMEMODE flag");
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final World world = player.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(localPlayer.getWorld());
        if (cfg.activityHaltToggle) {
            player.sendMessage(ChatColor.YELLOW + "Intensive server activity has been HALTED.");
            int removed = 0;
            for (final Entity entity : world.getEntities()) {
                if (Entities.isIntensiveEntity(BukkitAdapter.adapt(entity))) {
                    entity.remove();
                    ++removed;
                }
            }
            if (removed > 10) {
                WorldGuardPlayerListener.log.info("Halt-Act: " + removed + " entities (>10) auto-removed from " + player.getWorld());
            }
        }
        if (wcfg.fireSpreadDisableToggle) {
            player.sendMessage(ChatColor.YELLOW + "Fire spread is currently globally disabled for this world.");
        }
        Events.fire(new ProcessPlayerEvent(player));
        WorldGuard.getInstance().getExecutorService().submit(() -> WorldGuard.getInstance().getProfileCache().put(new Profile(player.getUniqueId(), player.getName())));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerChat(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(localPlayer.getWorld());
        if (wcfg.useRegions) {
            final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
            final ApplicableRegionSet chatFrom = query.getApplicableRegions(localPlayer.getLocation());
            if (!chatFrom.testState(localPlayer, Flags.SEND_CHAT)) {
                final String message = chatFrom.queryValue(localPlayer, (Flag<String>)Flags.DENY_MESSAGE);
                RegionProtectionListener.formatAndSendDenyMessage("chat", localPlayer, message);
                event.setCancelled(true);
                return;
            }
            boolean anyRemoved = false;
            final Iterator<Player> i = event.getRecipients().iterator();
            while (i.hasNext()) {
                final Player rPlayer = i.next();
                final LocalPlayer rLocal = this.plugin.wrapPlayer(rPlayer);
                if (!query.testState(rLocal.getLocation(), rLocal, Flags.RECEIVE_CHAT)) {
                    i.remove();
                    anyRemoved = true;
                }
            }
            if (anyRemoved && event.getRecipients().isEmpty() && wcfg.regionCancelEmptyChatEvents) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerLogin(final PlayerLoginEvent event) {
        final Player player = event.getPlayer();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        String hostKey = cfg.hostKeys.get(player.getUniqueId().toString());
        if (hostKey == null) {
            hostKey = cfg.hostKeys.get(player.getName().toLowerCase());
        }
        if (hostKey != null) {
            String hostname = event.getHostname();
            final int colonIndex = hostname.indexOf(58);
            if (colonIndex != -1) {
                hostname = hostname.substring(0, colonIndex);
            }
            if (!hostname.equals(hostKey) && (!cfg.hostKeysAllowFMLClients || (!hostname.equals(hostKey + "\u0000FML\u0000") && !hostname.equals(hostKey + "\u0000FML2\u0000")))) {
                event.disallow(PlayerLoginEvent.Result.KICK_OTHER, "You did not join with the valid host key!");
                WorldGuardPlayerListener.log.warning("WorldGuard host key check: " + player.getName() + " joined with '" + hostname + "' but '" + hostKey + "' was expected. Kicked!");
                return;
            }
        }
        if (cfg.deopOnJoin) {
            player.setOp(false);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            this.handleBlockRightClick(event);
        }
        else if (event.getAction() == Action.PHYSICAL) {
            this.handlePhysicalInteract(event);
        }
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (wcfg.removeInfiniteStacks && !this.plugin.hasPermission((CommandSender)player, "worldguard.override.infinite-stack")) {
            final int slot = player.getInventory().getHeldItemSlot();
            final ItemStack heldItem = player.getInventory().getItem(slot);
            if (heldItem != null && heldItem.getAmount() < 0) {
                player.getInventory().setItem(slot, (ItemStack)null);
                player.sendMessage(ChatColor.RED + "Infinite stack removed.");
            }
        }
    }
    
    private void handleBlockRightClick(final PlayerInteractEvent event) {
        if (event.useItemInHand() == Event.Result.DENY) {
            return;
        }
        final Block block = event.getClickedBlock();
        final World world = block.getWorld();
        final Material type = block.getType();
        final Player player = event.getPlayer();
        final ItemStack item = event.getItem();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (Materials.isInventoryBlock(type) && wcfg.removeInfiniteStacks && !this.plugin.hasPermission((CommandSender)player, "worldguard.override.infinite-stack")) {
            for (int slot = 0; slot < 40; ++slot) {
                final ItemStack heldItem = player.getInventory().getItem(slot);
                if (heldItem != null && heldItem.getAmount() < 0) {
                    player.getInventory().setItem(slot, (ItemStack)null);
                    player.sendMessage(ChatColor.RED + "Infinite stack in slot #" + slot + " removed.");
                }
            }
        }
        if (wcfg.useRegions) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(block.getLocation()));
            final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
            if (item != null && item.getType().getKey().toString().equals(wcfg.regionWand) && this.plugin.hasPermission((CommandSender)player, "worldguard.region.wand")) {
                if (set.size() > 0) {
                    player.sendMessage(ChatColor.YELLOW + "\u041c\u043e\u0436\u0435\u0442\u0435 \u043b\u0438 \u0432\u044b \u0437\u0434\u0435\u0441\u044c \u0441\u0442\u0440\u043e\u0438\u0442\u044c? " + (set.testState(localPlayer, Flags.BUILD) ? "\u0414\u0430" : "\u041d\u0435\u0442"));
                    final StringBuilder str = new StringBuilder();
                    final Iterator<ProtectedRegion> it = set.iterator();
                    while (it.hasNext()) {
                        str.append(it.next().getId());
                        if (it.hasNext()) {
                            str.append(", ");
                        }
                    }
                    localPlayer.print("§2\u041e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u044b \u0440\u0435\u0433\u0438\u043e\u043d\u044b:§b " + (Object)str);
                }
                else {
                    localPlayer.print("\u0418\u043d\u0444\u043e.: \u0417\u0434\u0435\u0441\u044c \u043d\u0435\u0442 \u043f\u0440\u0438\u0432\u0430\u0442\u043d\u044b\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432!");
                }
                event.setUseItemInHand(Event.Result.DENY);
            }
        }
    }
    
    private void handlePhysicalInteract(final PlayerInteractEvent event) {
        if (event.useInteractedBlock() == Event.Result.DENY) {
            return;
        }
        final Player player = event.getPlayer();
        final Block block = event.getClickedBlock();
        final Material type = block.getType();
        final World world = player.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (type == Material.FARMLAND && wcfg.disablePlayerCropTrampling) {
            event.setCancelled(true);
            return;
        }
        if (type == Material.TURTLE_EGG && wcfg.disablePlayerTurtleEggTrampling) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(localPlayer.getWorld());
        if (wcfg.useRegions) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation());
            final Location spawn = set.queryValue(localPlayer, (Flag<Location>)Flags.SPAWN_LOC);
            if (spawn != null) {
                event.setRespawnLocation(BukkitAdapter.adapt(spawn));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onItemHeldChange(final PlayerItemHeldEvent event) {
        final Player player = event.getPlayer();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(player.getWorld()));
        if (wcfg.removeInfiniteStacks && !this.plugin.hasPermission((CommandSender)player, "worldguard.override.infinite-stack")) {
            final int newSlot = event.getNewSlot();
            final ItemStack heldItem = player.getInventory().getItem(newSlot);
            if (heldItem != null && heldItem.getAmount() < 0) {
                player.getInventory().setItem(newSlot, (ItemStack)null);
                player.sendMessage(ChatColor.RED + "Infinite stack removed.");
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPlayerTeleport(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(localPlayer.getWorld());
        if (wcfg.useRegions && cfg.usePlayerTeleports) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(event.getTo()));
            final ApplicableRegionSet setFrom = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(BukkitAdapter.adapt(event.getFrom()));
            if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
                if (!WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, localPlayer.getWorld())) {
                    boolean cancel = false;
                    String message = null;
                    if (!setFrom.testState(localPlayer, Flags.ENDERPEARL)) {
                        cancel = true;
                        message = setFrom.queryValue(localPlayer, (Flag<String>)Flags.EXIT_DENY_MESSAGE);
                    }
                    else if (!set.testState(localPlayer, Flags.ENDERPEARL)) {
                        cancel = true;
                        message = set.queryValue(localPlayer, (Flag<String>)Flags.ENTRY_DENY_MESSAGE);
                    }
                    if (cancel) {
                        if (message != null && !message.isEmpty()) {
                            player.sendMessage(message);
                        }
                        event.setCancelled(true);
                        return;
                    }
                }
            }
            else if (event.getCause() == PlayerTeleportEvent.TeleportCause.CHORUS_FRUIT && !WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, localPlayer.getWorld())) {
                boolean cancel = false;
                String message = null;
                if (!setFrom.testState(localPlayer, Flags.CHORUS_TELEPORT)) {
                    cancel = true;
                    message = setFrom.queryValue(localPlayer, (Flag<String>)Flags.EXIT_DENY_MESSAGE);
                }
                else if (!set.testState(localPlayer, Flags.CHORUS_TELEPORT)) {
                    cancel = true;
                    message = set.queryValue(localPlayer, (Flag<String>)Flags.ENTRY_DENY_MESSAGE);
                }
                if (cancel) {
                    if (message != null && !message.isEmpty()) {
                        player.sendMessage(message);
                    }
                    event.setCancelled(true);
                    return;
                }
            }
            if (null != WorldGuard.getInstance().getPlatform().getSessionManager().get(localPlayer).testMoveTo(localPlayer, BukkitAdapter.adapt(event.getTo()), MoveType.TELEPORT)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(localPlayer.getWorld());
        if (wcfg.useRegions && !WorldGuard.getInstance().getPlatform().getSessionManager().hasBypass(localPlayer, localPlayer.getWorld())) {
            final ApplicableRegionSet set = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().getApplicableRegions(localPlayer.getLocation());
            final Set<String> allowedCommands = set.queryValue(localPlayer, (Flag<Set<String>>)Flags.ALLOWED_CMDS);
            final Set<String> blockedCommands = set.queryValue(localPlayer, (Flag<Set<String>>)Flags.BLOCKED_CMDS);
            final CommandFilter test = new CommandFilter(allowedCommands, blockedCommands);
            if (!test.apply(event.getMessage())) {
                final String message = set.queryValue(localPlayer, (Flag<String>)Flags.DENY_MESSAGE);
                RegionProtectionListener.formatAndSendDenyMessage("use " + event.getMessage(), localPlayer, message);
                event.setCancelled(true);
                return;
            }
        }
        if (cfg.blockInGameOp && WorldGuardPlayerListener.opPattern.matcher(event.getMessage()).matches()) {
            player.sendMessage(ChatColor.RED + "/op and /deop can only be used in console (as set by a WG setting).");
            event.setCancelled(true);
        }
    }
    
    static {
        log = Logger.getLogger(WorldGuardPlayerListener.class.getCanonicalName());
        opPattern = Pattern.compile("^/(?:minecraft:)?(?:bukkit:)?(?:de)?op(?:\\s.*)?$", 2);
    }
}
