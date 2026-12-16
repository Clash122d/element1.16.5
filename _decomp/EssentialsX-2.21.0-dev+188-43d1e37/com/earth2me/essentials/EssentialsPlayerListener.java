// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Set;
import java.util.HashSet;
import java.util.function.Predicate;
import org.bukkit.event.block.BlockReceiveGameEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.List;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import org.bukkit.block.data.type.Bed;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.command.PluginCommand;
import java.util.regex.Pattern;
import java.util.Map;
import org.bukkit.command.CommandSender;
import net.ess3.provider.FormattedCommandAliasProvider;
import org.bukkit.command.FormattedCommandAlias;
import net.ess3.provider.KnownCommandsProvider;
import org.bukkit.command.Command;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.Objects;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerEggThrowEvent;
import com.earth2me.essentials.utils.VersionUtil;
import net.ess3.provider.TickCountProvider;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.Date;
import org.bukkit.BanEntry;
import org.bukkit.BanList;
import org.bukkit.event.player.PlayerLoginEvent;
import com.earth2me.essentials.paperlib.PaperLib;
import com.earth2me.essentials.textreader.IText;
import com.earth2me.essentials.textreader.TextPager;
import com.earth2me.essentials.textreader.KeywordReplacer;
import java.io.IOException;
import com.earth2me.essentials.textreader.TextInput;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.utils.CommonPlaceholders;
import com.earth2me.essentials.libs.kyori.adventure.text.ComponentLike;
import org.bukkit.event.Event;
import net.essentialsx.api.v2.events.AsyncUserDataLoadEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import net.ess3.api.events.AfkStatusChangeEvent;
import java.util.Collection;
import org.bukkit.entity.HumanEntity;
import java.util.ArrayList;
import net.ess3.provider.InventoryViewProvider;
import com.earth2me.essentials.utils.FormatUtil;
import java.lang.management.ManagementFactory;
import java.text.NumberFormat;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.Location;
import com.earth2me.essentials.utils.LocationUtil;
import org.bukkit.event.player.PlayerMoveEvent;
import java.util.Iterator;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.DateUtil;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerRespawnEvent;
import net.ess3.provider.providers.BukkitCommandSendListenerProvider;
import net.ess3.provider.CommandSendListenerProvider;
import net.ess3.provider.providers.PaperCommandSendListenerProvider;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.ess3.api.IEssentials;
import org.bukkit.event.Listener;

public class EssentialsPlayerListener implements Listener, FakeAccessor
{
    private final transient IEssentials ess;
    private final ConcurrentHashMap<UUID, Integer> pendingMotdTasks;
    
    public EssentialsPlayerListener(final IEssentials parent) {
        this.pendingMotdTasks = new ConcurrentHashMap<UUID, Integer>();
        this.ess = parent;
    }
    
    private static boolean isEntityPickupEvent() {
        try {
            Class.forName("org.bukkit.event.entity.EntityPickupItemEvent");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    private static boolean isCommandSendEvent() {
        try {
            Class.forName("org.bukkit.event.player.PlayerCommandSendEvent");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    private static boolean isPaperCommandSendEvent() {
        try {
            Class.forName("com.destroystokyo.paper.event.brigadier.AsyncPlayerSendCommandsEvent");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    private static boolean isArrowPickupEvent() {
        try {
            Class.forName("org.bukkit.event.player.PlayerPickupArrowEvent");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    private static boolean isGameEventEvent() {
        try {
            Class.forName("org.bukkit.event.block.BlockReceiveGameEvent");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    public void registerEvents() {
        this.ess.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.ess);
        if (isArrowPickupEvent()) {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new ArrowPickupListener(), (Plugin)this.ess);
        }
        if (isGameEventEvent()) {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new SculkListener1_17(), (Plugin)this.ess);
        }
        if (isEntityPickupEvent()) {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new PickupListener1_12(), (Plugin)this.ess);
        }
        else {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new PickupListenerPre1_12(), (Plugin)this.ess);
        }
        if (isPaperCommandSendEvent()) {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new PaperCommandSendListenerProvider(new CommandSendFilter()), (Plugin)this.ess);
        }
        else if (isCommandSendEvent()) {
            this.ess.getServer().getPluginManager().registerEvents((Listener)new BukkitCommandSendListenerProvider(new CommandSendFilter()), (Plugin)this.ess);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        this.updateCompass(user);
        user.setDisplayNick();
        if (this.ess.getSettings().isTeleportInvulnerability()) {
            user.enableInvulnerabilityAfterTeleport();
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerChat(final AsyncPlayerChatEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        if (user.isMuted()) {
            event.setCancelled(true);
            final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
            if (dateDiff == null) {
                if (user.hasMuteReason()) {
                    user.sendTl("voiceSilencedReason", user.getMuteReason());
                }
                else {
                    user.sendTl("voiceSilenced", new Object[0]);
                }
            }
            else if (user.hasMuteReason()) {
                user.sendTl("voiceSilencedReasonTime", dateDiff, user.getMuteReason());
            }
            else {
                user.sendTl("voiceSilencedTime", dateDiff);
            }
            this.ess.getLogger().info(AdventureUtil.miniToLegacy(I18n.tlLiteral("mutedUserSpeaks", user.getName(), event.getMessage())));
        }
        try {
            final Iterator<Player> it = event.getRecipients().iterator();
            while (it.hasNext()) {
                final User u = this.ess.getUser(it.next());
                if (u.isIgnoredPlayer(user)) {
                    it.remove();
                }
            }
        }
        catch (final UnsupportedOperationException ex) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "Ignore could not block chat due to custom chat plugin event.", ex);
            }
            else {
                this.ess.getLogger().info("Ignore could not block chat due to custom chat plugin event.");
            }
        }
        user.updateActivityOnChat(true);
        user.setDisplayNick();
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerMove(final PlayerMoveEvent event) {
        if (event.getFrom().getBlockX() == event.getTo().getBlockX() && event.getFrom().getBlockZ() == event.getTo().getBlockZ() && event.getFrom().getBlockY() == event.getTo().getBlockY()) {
            return;
        }
        final User user = this.ess.getUser(event.getPlayer());
        if (user.isFreeze()) {
            final Location from = event.getFrom();
            final Location to = event.getTo().clone();
            to.setX(from.getX());
            to.setY(from.getY());
            to.setZ(from.getZ());
            try {
                event.setTo(LocationUtil.getSafeDestination(this.ess, to));
            }
            catch (final Exception ex) {
                event.setTo(to);
            }
            return;
        }
        if (!this.ess.getSettings().cancelAfkOnMove() && !this.ess.getSettings().getFreezeAfkPlayers()) {
            return;
        }
        if (!user.isAfk() || !this.ess.getSettings().getFreezeAfkPlayers()) {
            final Location afk = user.getAfkPosition();
            if (afk == null || !event.getTo().getWorld().equals((Object)afk.getWorld()) || afk.distanceSquared(event.getTo()) > 9.0) {
                user.updateActivityOnMove(true);
            }
            return;
        }
        final Location from = event.getFrom();
        final Location origTo = event.getTo();
        final Location to2 = origTo.clone();
        if (origTo.getY() >= from.getBlockY() + 1) {
            user.updateActivityOnMove(true);
            return;
        }
        to2.setX(from.getX());
        to2.setY(from.getY());
        to2.setZ(from.getZ());
        try {
            if (event.getPlayer().getAllowFlight()) {
                throw new Exception();
            }
            event.setTo(LocationUtil.getSafeDestination(this.ess, to2));
        }
        catch (final Exception ex2) {
            event.setTo(to2);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        final Integer pendingId = this.pendingMotdTasks.remove(user.getUUID());
        if (pendingId != null) {
            this.ess.getScheduler().cancelTask((int)pendingId);
        }
        if (this.hideJoinQuitMessages() || (this.ess.getSettings().allowSilentJoinQuit() && user.isAuthorized("essentials.silentquit"))) {
            event.setQuitMessage((String)null);
        }
        else if (this.ess.getSettings().isCustomQuitMessage() && event.getQuitMessage() != null) {
            final Player player = event.getPlayer();
            final String msg = this.ess.getSettings().getCustomQuitMessage().replace("{PLAYER}", player.getDisplayName()).replace("{USERNAME}", player.getName()).replace("{ONLINE}", NumberFormat.getInstance().format(this.ess.getOnlinePlayers().size() - 1)).replace("{UPTIME}", DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime())).replace("{PREFIX}", FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getPrefix(player))).replace("{SUFFIX}", FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getSuffix(player)));
            event.setQuitMessage(msg.isEmpty() ? null : msg);
        }
        user.startTransaction();
        if (this.ess.getSettings().removeGodOnDisconnect() && user.isGodModeEnabled()) {
            user.setGodModeEnabled(false);
        }
        if (user.isVanished()) {
            user.setLeavingHidden(true);
            user.setVanished(false);
        }
        user.setLogoutLocation();
        if (user.isRecipeSee()) {
            this.ess.provider(InventoryViewProvider.class).getTopInventory(user.getBase().getOpenInventory()).clear();
        }
        final ArrayList<HumanEntity> viewers = new ArrayList<HumanEntity>(user.getBase().getInventory().getViewers());
        for (final HumanEntity viewer : viewers) {
            if (viewer instanceof Player) {
                final User uviewer = this.ess.getUser((Player)viewer);
                if (!uviewer.isInvSee()) {
                    continue;
                }
                uviewer.getBase().closeInventory();
            }
        }
        user.updateActivity(false, AfkStatusChangeEvent.Cause.QUIT);
        if (!user.isHidden()) {
            user.setLastLogout(System.currentTimeMillis());
        }
        user.stopTransaction();
        user.dispose();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final String joinMessage = event.getJoinMessage();
        this.ess.runTaskAsynchronously(() -> this.delayedJoin(event.getPlayer(), joinMessage));
        if (this.hideJoinQuitMessages() || this.ess.getSettings().allowSilentJoinQuit() || this.ess.getSettings().isCustomJoinMessage()) {
            event.setJoinMessage((String)null);
        }
    }
    
    private boolean hideJoinQuitMessages() {
        return this.ess.getSettings().hasJoinQuitMessagePlayerCount() && this.ess.getServer().getOnlinePlayers().size() > this.ess.getSettings().getJoinQuitMessagePlayerCount();
    }
    
    public void delayedJoin(final Player player, final String message) {
        if (!player.isOnline()) {
            return;
        }
        this.ess.getBackup().onPlayerJoin();
        final User dUser = this.ess.getUser(player);
        dUser.update(player);
        dUser.startTransaction();
        if (dUser.isNPC()) {
            dUser.setNPC(false);
        }
        final long currentTime = System.currentTimeMillis();
        dUser.checkMuteTimeout(currentTime);
        dUser.updateActivity(false, AfkStatusChangeEvent.Cause.JOIN);
        dUser.stopTransaction();
        class DelayJoinTask implements Runnable
        {
            @Override
            public void run() {
                final User user = EssentialsPlayerListener.this.ess.getUser(player);
                if (!user.getBase().isOnline()) {
                    return;
                }
                user.startTransaction();
                final String lastAccountName = user.getLastAccountName();
                user.setLastAccountName(user.getBase().getName());
                user.setLastLogin(currentTime);
                user.setDisplayNick();
                EssentialsPlayerListener.this.updateCompass(user);
                user.setLeavingHidden(false);
                final boolean newUsername = EssentialsPlayerListener.this.ess.getSettings().isCustomNewUsernameMessage() && lastAccountName != null && !lastAccountName.equals(user.getBase().getName());
                if (!EssentialsPlayerListener.this.ess.getVanishedPlayersNew().isEmpty() && !user.isAuthorized("essentials.vanish.see")) {
                    for (final String p : EssentialsPlayerListener.this.ess.getVanishedPlayersNew()) {
                        final Player toVanish = EssentialsPlayerListener.this.ess.getServer().getPlayerExact(p);
                        if (toVanish != null && toVanish.isOnline()) {
                            user.getBase().hidePlayer(toVanish);
                            if (!EssentialsPlayerListener.this.ess.getSettings().isDebug()) {
                                continue;
                            }
                            EssentialsPlayerListener.this.ess.getLogger().info("Hiding vanished player: " + p);
                        }
                    }
                }
                if (user.isAuthorized("essentials.sleepingignored")) {
                    user.getBase().setSleepingIgnored(true);
                }
                String effectiveMessage;
                if (EssentialsPlayerListener.this.ess.getSettings().allowSilentJoinQuit() && (user.isAuthorized("essentials.silentjoin") || user.isAuthorized("essentials.silentjoin.vanish"))) {
                    if (user.isAuthorized("essentials.silentjoin.vanish")) {
                        user.setVanished(true);
                    }
                    effectiveMessage = null;
                }
                else if (message == null || EssentialsPlayerListener.this.hideJoinQuitMessages()) {
                    effectiveMessage = null;
                }
                else if (EssentialsPlayerListener.this.ess.getSettings().isCustomJoinMessage()) {
                    final String msg = (newUsername ? EssentialsPlayerListener.this.ess.getSettings().getCustomNewUsernameMessage() : EssentialsPlayerListener.this.ess.getSettings().getCustomJoinMessage()).replace("{PLAYER}", player.getDisplayName()).replace("{USERNAME}", player.getName()).replace("{UNIQUE}", NumberFormat.getInstance().format(EssentialsPlayerListener.this.ess.getUsers().getUserCount())).replace("{ONLINE}", NumberFormat.getInstance().format(EssentialsPlayerListener.this.ess.getOnlinePlayers().size())).replace("{UPTIME}", DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime())).replace("{PREFIX}", FormatUtil.replaceFormat(EssentialsPlayerListener.this.ess.getPermissionsHandler().getPrefix(player))).replace("{SUFFIX}", FormatUtil.replaceFormat(EssentialsPlayerListener.this.ess.getPermissionsHandler().getSuffix(player))).replace("{OLDUSERNAME}", (lastAccountName == null) ? "" : lastAccountName);
                    if (!msg.isEmpty()) {
                        EssentialsPlayerListener.this.ess.getServer().broadcastMessage(msg);
                    }
                    effectiveMessage = (msg.isEmpty() ? null : msg);
                }
                else if (EssentialsPlayerListener.this.ess.getSettings().allowSilentJoinQuit()) {
                    EssentialsPlayerListener.this.ess.getServer().broadcastMessage(message);
                    effectiveMessage = message;
                }
                else {
                    effectiveMessage = message;
                }
                EssentialsPlayerListener.this.ess.runTaskAsynchronously(() -> EssentialsPlayerListener.this.ess.getServer().getPluginManager().callEvent((Event)new AsyncUserDataLoadEvent(user, effectiveMessage)));
                if (EssentialsPlayerListener.this.ess.getSettings().getMotdDelay() >= 0) {
                    final int motdDelay = EssentialsPlayerListener.this.ess.getSettings().getMotdDelay() / 50;
                    final DelayMotdTask motdTask = new DelayMotdTask(user);
                    if (motdDelay > 0) {
                        EssentialsPlayerListener.this.pendingMotdTasks.put(user.getUUID(), EssentialsPlayerListener.this.ess.scheduleSyncDelayedTask(motdTask, motdDelay));
                    }
                    else {
                        motdTask.run();
                    }
                }
                if (!EssentialsPlayerListener.this.ess.getSettings().isCommandDisabled("mail") && user.isAuthorized("essentials.mail")) {
                    if (user.getUnreadMailAmount() == 0) {
                        if (EssentialsPlayerListener.this.ess.getSettings().isNotifyNoNewMail()) {
                            user.sendTl("noNewMail", new Object[0]);
                        }
                    }
                    else {
                        user.notifyOfMail();
                    }
                }
                if (user.isAuthorized("essentials.updatecheck")) {
                    EssentialsPlayerListener.this.ess.runTaskAsynchronously(() -> {
                        EssentialsPlayerListener.this.ess.getUpdateChecker().getVersionMessages(false, false, user.getSource());
                        final Component[] array;
                        int i = 0;
                        for (int length = array.length; i < length; ++i) {
                            final Component component = array[i];
                            user.sendComponent(component);
                        }
                        return;
                    });
                }
                if (user.isAuthorized("essentials.fly.safelogin")) {
                    user.getBase().setFallDistance(0.0f);
                    if (LocationUtil.shouldFly(EssentialsPlayerListener.this.ess, user.getLocation())) {
                        user.getBase().setAllowFlight(true);
                        user.getBase().setFlying(true);
                        if (EssentialsPlayerListener.this.ess.getSettings().isSendFlyEnableOnJoin()) {
                            user.sendTl("flyMode", CommonPlaceholders.enableDisable(user.getSource(), true), user.getDisplayName());
                        }
                    }
                }
                if (!user.isAuthorized("essentials.speed")) {
                    user.getBase().setFlySpeed(0.1f);
                    user.getBase().setWalkSpeed(0.2f);
                }
                if (user.isSocialSpyEnabled() && !user.isAuthorized("essentials.socialspy")) {
                    user.setSocialSpyEnabled(false);
                    EssentialsPlayerListener.this.ess.getLogger().log(Level.INFO, "Set socialspy to false for {0} because they had it enabled without permission.", user.getName());
                }
                if (user.isGodModeEnabled() && !user.isAuthorized("essentials.god")) {
                    user.setGodModeEnabled(false);
                    EssentialsPlayerListener.this.ess.getLogger().log(Level.INFO, "Set god mode to false for {0} because they had it enabled without permission.", user.getName());
                }
                user.setConfirmingClearCommand(null);
                user.getConfirmingPayments().clear();
                user.stopTransaction();
            }
            
            class DelayMotdTask implements Runnable
            {
                private final User user = player;
                
                @Override
                public void run() {
                    EssentialsPlayerListener.this.pendingMotdTasks.remove(this.user.getUUID());
                    IText tempInput = null;
                    if (!EssentialsPlayerListener.this.ess.getSettings().isCommandDisabled("motd")) {
                        try {
                            tempInput = new TextInput(this.user.getSource(), "motd", true, EssentialsPlayerListener.this.ess);
                        }
                        catch (final IOException ex) {
                            if (EssentialsPlayerListener.this.ess.getSettings().isDebug()) {
                                EssentialsPlayerListener.this.ess.getLogger().log(Level.WARNING, ex.getMessage(), ex);
                            }
                            else {
                                EssentialsPlayerListener.this.ess.getLogger().log(Level.WARNING, ex.getMessage());
                            }
                        }
                    }
                    final IText input = tempInput;
                    if (input != null && !input.getLines().isEmpty() && this.user.isAuthorized("essentials.motd")) {
                        final IText output = new KeywordReplacer(input, this.user.getSource(), EssentialsPlayerListener.this.ess);
                        final TextPager pager = new TextPager(output, true);
                        pager.showPage("1", null, "motd", this.user.getSource());
                    }
                }
            }
        }
        this.ess.scheduleSyncDelayedTask(new DelayJoinTask());
    }
    
    private void updateCompass(final User user) {
        if (this.ess.getSettings().isCompassTowardsHomePerm() && !user.isAuthorized("essentials.home.compass")) {
            return;
        }
        final Location loc = user.getHome(user.getLocation());
        if (loc == null) {
            PaperLib.getBedSpawnLocationAsync(user.getBase(), false).thenAccept(location -> {
                if (location != null) {
                    user.getBase().setCompassTarget(location);
                }
            });
            return;
        }
        user.getBase().setCompassTarget(loc);
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerLoginBanned(final PlayerLoginEvent event) {
        if (event.getResult() == PlayerLoginEvent.Result.KICK_BANNED) {
            BanEntry banEntry = this.ess.getServer().getBanList(BanList.Type.NAME).getBanEntry(event.getPlayer().getName());
            if (banEntry != null) {
                final Date banExpiry = banEntry.getExpiration();
                if (banExpiry != null) {
                    final String expiry = DateUtil.formatDateDiff(banExpiry.getTime());
                    event.setKickMessage(AdventureUtil.miniToLegacy(I18n.tlLiteral("tempbanJoin", expiry, banEntry.getReason())));
                }
                else {
                    event.setKickMessage(AdventureUtil.miniToLegacy(I18n.tlLiteral("banJoin", banEntry.getReason())));
                }
            }
            else {
                banEntry = this.ess.getServer().getBanList(BanList.Type.IP).getBanEntry(event.getAddress().getHostAddress());
                if (banEntry != null) {
                    event.setKickMessage(AdventureUtil.miniToLegacy(I18n.tlLiteral("banIpJoin", banEntry.getReason())));
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerLogin(final PlayerLoginEvent event) {
        if (event.getResult() == PlayerLoginEvent.Result.KICK_FULL) {
            final User kfuser = this.ess.getUser(event.getPlayer());
            kfuser.update(event.getPlayer());
            if (kfuser.isAuthorized("essentials.joinfullserver")) {
                event.allow();
                return;
            }
            if (this.ess.getSettings().isCustomServerFullMessage()) {
                event.disallow(PlayerLoginEvent.Result.KICK_FULL, I18n.tlLiteral("serverFull", new Object[0]));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerTeleport(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        if (player.hasMetadata("NPC") || (event.getCause() != PlayerTeleportEvent.TeleportCause.PLUGIN && event.getCause() != PlayerTeleportEvent.TeleportCause.COMMAND)) {
            return;
        }
        final User user = this.ess.getUser(player);
        if (this.ess.getSettings().registerBackInListener() && user.isAuthorized("essentials.back.onteleport")) {
            user.setLastLocation();
        }
        if (this.ess.getSettings().isTeleportInvulnerability()) {
            user.enableInvulnerabilityAfterTeleport();
        }
        final TickCountProvider tickCountProvider = this.ess.provider(TickCountProvider.class);
        if (tickCountProvider != null && this.ess.getSettings().isWorldChangePreserveFlying() && VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_17_R01) && user.isAuthorized("essentials.fly") && event.getFrom().getWorld() != event.getTo().getWorld() && player.getAllowFlight()) {
            final int tick = player.isFlying() ? tickCountProvider.getTickCount() : (-tickCountProvider.getTickCount());
            user.setFlightTick(tick);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerEggThrow(final PlayerEggThrowEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        final ItemStack stack = new ItemStack(Material.EGG, 1);
        if (user.hasUnlimited(stack)) {
            Inventories.addItem(user.getBase(), stack);
            user.getBase().updateInventory();
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerBucketEmpty(final PlayerBucketEmptyEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        if (user.hasUnlimited(new ItemStack(event.getBucket()))) {
            event.getItemStack().setType(event.getBucket());
            final IEssentials ess = this.ess;
            final Player base = user.getBase();
            Objects.requireNonNull(base);
            ess.scheduleSyncDelayedTask(base::updateInventory);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        final String cmd = event.getMessage().split(" ")[0].replace("/", "").toLowerCase(Locale.ENGLISH);
        final int argStartIndex = event.getMessage().indexOf(" ");
        final String args = (argStartIndex == -1) ? "" : event.getMessage().substring(argStartIndex);
        if (this.ess.getServer().getPluginCommand(cmd) == null) {
            final Command knownCommand = this.ess.provider(KnownCommandsProvider.class).getKnownCommands().get(cmd);
            if (knownCommand instanceof FormattedCommandAlias) {
                final FormattedCommandAlias command = (FormattedCommandAlias)knownCommand;
                for (final String fullCommand : this.ess.provider(FormattedCommandAliasProvider.class).createCommands(command, (CommandSender)event.getPlayer(), args.split(" "))) {
                    this.handlePlayerCommandPreprocess(event, fullCommand);
                }
                return;
            }
        }
        this.handlePlayerCommandPreprocess(event, cmd + args);
    }
    
    public void handlePlayerCommandPreprocess(final PlayerCommandPreprocessEvent event, final String effectiveCommand) {
        final Player player = event.getPlayer();
        final String cmd = effectiveCommand.split(" ")[0].replace("/", "").toLowerCase(Locale.ENGLISH);
        final PluginCommand pluginCommand = this.ess.getServer().getPluginCommand(cmd);
        if ((this.ess.getSettings().getSocialSpyCommands().contains(cmd) || this.ess.getSettings().getSocialSpyCommands().contains("*")) && (pluginCommand == null || (!pluginCommand.getName().equals("msg") && !pluginCommand.getName().equals("r")))) {
            final User user = this.ess.getUser(player);
            if (!user.isAuthorized("essentials.chat.spy.exempt")) {
                final String playerName = this.ess.getSettings().isSocialSpyDisplayNames() ? player.getDisplayName() : player.getName();
                for (final User spyer : this.ess.getOnlineUsers()) {
                    if (spyer.isSocialSpyEnabled() && !player.equals((Object)spyer.getBase())) {
                        final Component base = (user.isMuted() && this.ess.getSettings().getSocialSpyListenMutedPlayers()) ? spyer.tlComponent("socialSpyMutedPrefix", new Object[0]) : spyer.tlComponent("socialSpyPrefix", new Object[0]);
                        spyer.sendComponent(base.append(AdventureUtil.legacyToAdventure(playerName)).append(Component.text(": " + event.getMessage())));
                    }
                }
            }
        }
        final User user = this.ess.getUser(player);
        if (user.isMuted() && (this.ess.getSettings().getMuteCommands().contains(cmd) || this.ess.getSettings().getMuteCommands().contains("*"))) {
            event.setCancelled(true);
            final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
            if (dateDiff == null) {
                if (user.hasMuteReason()) {
                    user.sendTl("voiceSilencedReason", user.getMuteReason());
                }
                else {
                    user.sendTl("voiceSilenced", new Object[0]);
                }
            }
            else if (user.hasMuteReason()) {
                user.sendTl("voiceSilencedReasonTime", dateDiff, user.getMuteReason());
            }
            else {
                user.sendTl("voiceSilencedTime", dateDiff);
            }
            this.ess.getLogger().info(AdventureUtil.miniToLegacy(I18n.tlLiteral("mutedUserSpeaks", player.getName(), event.getMessage())));
            return;
        }
        boolean broadcast = true;
        boolean update = true;
        if (pluginCommand != null) {
            final String name = pluginCommand.getName();
            switch (name) {
                case "afk": {
                    update = false;
                }
                case "vanish": {
                    broadcast = false;
                    break;
                }
            }
        }
        if (update) {
            user.updateActivityOnInteract(broadcast);
        }
        if (this.ess.getSettings().isCommandCooldownsEnabled() && !user.isAuthorized("essentials.commandcooldowns.bypass") && (pluginCommand == null || !user.isAuthorized("essentials.commandcooldowns.bypass." + pluginCommand.getName()))) {
            final int argStartIndex = effectiveCommand.indexOf(" ");
            final String args = (argStartIndex == -1) ? "" : (" " + effectiveCommand.substring(argStartIndex));
            final String fullCommand = (pluginCommand == null) ? effectiveCommand : (pluginCommand.getName() + args);
            boolean cooldownFound = false;
            for (final Map.Entry<Pattern, Long> entry : user.getCommandCooldowns().entrySet()) {
                if (entry.getValue() <= System.currentTimeMillis()) {
                    user.clearCommandCooldown(entry.getKey());
                }
                else {
                    if (!entry.getKey().matcher(fullCommand).matches()) {
                        continue;
                    }
                    final String commandCooldownTime = DateUtil.formatDateDiff(entry.getValue());
                    user.sendTl("commandCooldown", commandCooldownTime);
                    cooldownFound = true;
                    event.setCancelled(true);
                }
            }
            if (!cooldownFound) {
                final Map.Entry<Pattern, Long> cooldownEntry = this.ess.getSettings().getCommandCooldownEntry(fullCommand);
                if (cooldownEntry != null) {
                    if (this.ess.getSettings().isDebug()) {
                        this.ess.getLogger().info("Applying " + cooldownEntry.getValue() + "ms cooldown on /" + fullCommand + " for" + user.getName() + ".");
                    }
                    final Date expiry = new Date(System.currentTimeMillis() + cooldownEntry.getValue());
                    user.addCommandCooldown(cooldownEntry.getKey(), expiry, this.ess.getSettings().isCommandCooldownPersistent(fullCommand));
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerChangedWorldFlyReset(final PlayerChangedWorldEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        if (this.ess.getSettings().isWorldChangeFlyResetEnabled() && user.getBase().getGameMode() != GameMode.CREATIVE && user.getBase().getGameMode() != GameMode.SPECTATOR && !user.isAuthorized("essentials.fly")) {
            user.getBase().setFallDistance(0.0f);
            user.getBase().setAllowFlight(false);
        }
        if (this.ess.getSettings().isWorldChangeSpeedResetEnabled()) {
            if (!user.isAuthorized("essentials.speed")) {
                user.getBase().setFlySpeed(0.1f);
                user.getBase().setWalkSpeed(0.2f);
            }
            else {
                if (user.getBase().getFlySpeed() > this.ess.getSettings().getMaxFlySpeed() && !user.isAuthorized("essentials.speed.bypass")) {
                    user.getBase().setFlySpeed((float)this.ess.getSettings().getMaxFlySpeed());
                }
                else {
                    user.getBase().setFlySpeed(user.getBase().getFlySpeed() * 0.99999f);
                }
                if (user.getBase().getWalkSpeed() > this.ess.getSettings().getMaxWalkSpeed() && !user.isAuthorized("essentials.speed.bypass")) {
                    user.getBase().setWalkSpeed((float)this.ess.getSettings().getMaxWalkSpeed());
                }
            }
        }
        final TickCountProvider tickCountProvider = this.ess.provider(TickCountProvider.class);
        final int flightTick = user.getFlightTick();
        if (tickCountProvider != null && Math.abs(flightTick) == tickCountProvider.getTickCount() && user.isAuthorized("essentials.fly")) {
            user.getBase().setAllowFlight(true);
            if (flightTick > 0) {
                user.getBase().setFlying(true);
            }
        }
        user.setFlightTick(-1);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerChangedWorld(final PlayerChangedWorldEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        final String newWorld = event.getPlayer().getLocation().getWorld().getName();
        user.setDisplayNick();
        this.updateCompass(user);
        if (this.ess.getSettings().getNoGodWorlds().contains(newWorld) && user.isGodModeEnabledRaw()) {
            user.sendTl("noGodWorldWarning", new Object[0]);
        }
        if (!user.getWorld().getName().equals(newWorld)) {
            user.sendTl("currentWorld", newWorld);
        }
        if (user.isVanished()) {
            user.setVanished(user.isAuthorized("essentials.vanish"));
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        boolean updateActivity = true;
        User user;
        switch (event.getAction()) {
            case RIGHT_CLICK_BLOCK: {
                if (event.isCancelled() || !MaterialUtil.isBed(event.getClickedBlock().getType()) || !this.ess.getSettings().getUpdateBedAtDaytime()) {
                    break;
                }
                if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_13_2_R01) && ((Bed)event.getClickedBlock().getBlockData()).isOccupied()) {
                    break;
                }
                final User player = this.ess.getUser(event.getPlayer());
                if (player.isAuthorized("essentials.sethome.bed") && player.getWorld().getEnvironment().equals((Object)World.Environment.NORMAL)) {
                    player.getBase().setBedSpawnLocation(event.getClickedBlock().getLocation());
                    if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_15_R01)) {
                        player.sendTl("bedSet", player.getLocation().getWorld().getName(), player.getLocation().getBlockX(), player.getLocation().getBlockY(), player.getLocation().getBlockZ());
                    }
                }
                break;
            }
            case LEFT_CLICK_AIR:
                Label_0299: {
                    if (!event.getPlayer().isFlying()) {
                        break Label_0299;
                    }
                    user = this.ess.getUser(event.getPlayer());
                    if (user.isFlyClickJump()) {
                        this.useFlyClickJump(user);
                        break;
                    }
                    break Label_0299;
                }
            case LEFT_CLICK_BLOCK: {
                if (event.getItem() != null && event.getItem().getType() != Material.AIR) {
                    user = this.ess.getUser(event.getPlayer());
                    if (user.hasPowerTools() && user.arePowerToolsEnabled() && this.usePowertools(user, event.getItem().getType())) {
                        event.setCancelled(true);
                    }
                    break;
                }
                break;
            }
            case PHYSICAL: {
                updateActivity = false;
                break;
            }
        }
        if (updateActivity) {
            this.ess.getUser(event.getPlayer()).updateActivityOnInteract(true);
        }
    }
    
    private void useFlyClickJump(final User user) {
        try {
            final Location otarget = LocationUtil.getTarget((LivingEntity)user.getBase());
            class DelayedClickJumpTask implements Runnable
            {
                @Override
                public void run() {
                    final Location loc = user.getLocation();
                    loc.setX(otarget.getX());
                    loc.setZ(otarget.getZ());
                    while (LocationUtil.isBlockDamaging(loc.getWorld(), loc.getBlockX(), loc.getBlockY() - 1, loc.getBlockZ())) {
                        loc.setY(loc.getY() + 1.0);
                    }
                    PaperLib.teleportAsync((Entity)user.getBase(), loc, PlayerTeleportEvent.TeleportCause.PLUGIN);
                }
            }
            this.ess.scheduleSyncDelayedTask(new DelayedClickJumpTask());
        }
        catch (final Exception ex) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.WARNING, ex.getMessage(), ex);
            }
        }
    }
    
    private boolean usePowertools(final User user, final Material material) {
        final List<String> commandList = user.getPowertool(material);
        if (commandList == null || commandList.isEmpty()) {
            return false;
        }
        boolean used = false;
        for (final String command : commandList) {
            if (command.contains("{player}")) {
                continue;
            }
            if (command.startsWith("c:")) {
                used = true;
                user.getBase().chat(command.substring(2));
            }
            else {
                used = true;
                class PowerToolUseTask implements Runnable
                {
                    @Override
                    public void run() {
                        user.getBase().chat("/" + command);
                        EssentialsPlayerListener.this.ess.getLogger().log(Level.INFO, String.format("[PT] %s issued server command: /%s", user.getName(), command));
                    }
                }
                this.ess.scheduleSyncDelayedTask(new PowerToolUseTask());
            }
        }
        return used;
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onInventoryClickEvent(final InventoryClickEvent event) {
        Player refreshPlayer = null;
        final InventoryViewProvider provider = this.ess.provider(InventoryViewProvider.class);
        final Inventory top = provider.getTopInventory(event.getView());
        final InventoryType type = top.getType();
        Inventory clickedInventory;
        if (event.getRawSlot() < 0) {
            clickedInventory = null;
        }
        else {
            clickedInventory = ((event.getRawSlot() < top.getSize()) ? top : provider.getBottomInventory(event.getView()));
        }
        final User user = this.ess.getUser((Player)event.getWhoClicked());
        if (type == InventoryType.PLAYER) {
            final InventoryHolder invHolder = top.getHolder();
            if (invHolder instanceof HumanEntity) {
                final User invOwner = this.ess.getUser((Player)invHolder);
                if (user.isInvSee() && (!user.isAuthorized("essentials.invsee.modify") || invOwner.isAuthorized("essentials.invsee.preventmodify") || !invOwner.getBase().isOnline())) {
                    event.setCancelled(true);
                    refreshPlayer = user.getBase();
                }
            }
        }
        else if (type == InventoryType.ENDER_CHEST) {
            if (user.isEnderSee() && !user.isAuthorized("essentials.enderchest.modify")) {
                event.setCancelled(true);
                refreshPlayer = user.getBase();
            }
        }
        else if (type == InventoryType.WORKBENCH) {
            if (user.isRecipeSee()) {
                event.setCancelled(true);
                refreshPlayer = user.getBase();
            }
        }
        else if (type == InventoryType.CHEST && top.getSize() == 9) {
            final InventoryHolder invHolder = top.getHolder();
            if (invHolder instanceof HumanEntity && user.isInvSee() && event.getClick() != ClickType.MIDDLE) {
                event.setCancelled(true);
                refreshPlayer = user.getBase();
            }
        }
        else if (clickedInventory != null && clickedInventory.getType() == InventoryType.PLAYER && this.ess.getSettings().isDirectHatAllowed() && event.getClick() == ClickType.LEFT && event.getSlot() == 39 && event.getCursor().getType() != Material.AIR && event.getCursor().getType().getMaxDurability() == 0 && !MaterialUtil.isSkull(event.getCursor().getType()) && user.isAuthorized("essentials.hat") && !user.isAuthorized("essentials.hat.prevent-type." + event.getCursor().getType().name().toLowerCase()) && !this.isPreventBindingHat(user, (PlayerInventory)clickedInventory)) {
            event.setCancelled(true);
            final PlayerInventory inv = (PlayerInventory)clickedInventory;
            final ItemStack head = inv.getHelmet();
            inv.setHelmet(event.getCursor());
            event.setCursor(head);
        }
        if (refreshPlayer != null) {
            final IEssentials ess = this.ess;
            final Player obj = refreshPlayer;
            Objects.requireNonNull(obj);
            ess.scheduleSyncDelayedTask(obj::updateInventory, 1L);
        }
    }
    
    private boolean isPreventBindingHat(final User user, final PlayerInventory inventory) {
        if (VersionUtil.getServerBukkitVersion().isHigherThan(VersionUtil.v1_9_4_R01)) {
            final ItemStack head = inventory.getHelmet();
            return head != null && head.getEnchantments().containsKey(Enchantment.BINDING_CURSE) && !user.isAuthorized("essentials.hat.ignore-binding");
        }
        return false;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onInventoryCloseEvent(final InventoryCloseEvent event) {
        Player refreshPlayer = null;
        final InventoryViewProvider provider = this.ess.provider(InventoryViewProvider.class);
        final Inventory top = provider.getTopInventory(event.getView());
        final InventoryType type = top.getType();
        if (type == InventoryType.PLAYER) {
            final User user = this.ess.getUser((Player)event.getPlayer());
            user.setInvSee(false);
            refreshPlayer = user.getBase();
        }
        else if (type == InventoryType.ENDER_CHEST) {
            final User user = this.ess.getUser((Player)event.getPlayer());
            user.setEnderSee(false);
            refreshPlayer = user.getBase();
        }
        else if (type == InventoryType.WORKBENCH) {
            final User user = this.ess.getUser((Player)event.getPlayer());
            if (user.isRecipeSee()) {
                user.setRecipeSee(false);
                provider.getTopInventory(event.getView()).clear();
                refreshPlayer = user.getBase();
            }
        }
        else if (type == InventoryType.CHEST && top.getSize() == 9) {
            final InventoryHolder invHolder = top.getHolder();
            if (invHolder instanceof HumanEntity) {
                final User user2 = this.ess.getUser((Player)event.getPlayer());
                user2.setInvSee(false);
                refreshPlayer = user2.getBase();
            }
        }
        if (refreshPlayer != null) {
            final IEssentials ess = this.ess;
            final Player obj = refreshPlayer;
            Objects.requireNonNull(obj);
            ess.scheduleSyncDelayedTask(obj::updateInventory, 1L);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPlayerFishEvent(final PlayerFishEvent event) {
        final User user = this.ess.getUser(event.getPlayer());
        user.updateActivityOnInteract(true);
    }
    
    public void getUser(final Player player) {
        this.ess.getUser(player);
    }
    
    private static final class ArrowPickupListener implements Listener
    {
        @EventHandler(priority = EventPriority.LOW)
        public void onArrowPickup(final PlayerPickupArrowEvent event) {
            if (event.getItem().hasMetadata("ess_fireball_proj")) {
                event.setCancelled(true);
            }
        }
    }
    
    private final class PickupListenerPre1_12 implements Listener
    {
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onPlayerPickupItem(final PlayerPickupItemEvent event) {
            if (event.getItem().hasMetadata("ess_fireball_proj")) {
                event.setCancelled(true);
            }
            else if (EssentialsPlayerListener.this.ess.getSettings().getDisableItemPickupWhileAfk() && EssentialsPlayerListener.this.ess.getUser(event.getPlayer()).isAfk()) {
                event.setCancelled(true);
            }
        }
    }
    
    private final class PickupListener1_12 implements Listener
    {
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onPlayerPickupItem(final EntityPickupItemEvent event) {
            if (EssentialsPlayerListener.this.ess.getSettings().getDisableItemPickupWhileAfk() && event.getEntity() instanceof Player && EssentialsPlayerListener.this.ess.getUser((Player)event.getEntity()).isAfk()) {
                event.setCancelled(true);
            }
        }
    }
    
    private final class SculkListener1_17 implements Listener
    {
        @EventHandler
        public void onGameEvent(final BlockReceiveGameEvent event) {
            if (event.getEntity() instanceof Player && EssentialsPlayerListener.this.ess.getUser((Player)event.getEntity()).isVanished()) {
                event.setCancelled(true);
            }
        }
    }
    
    private final class CommandSendFilter implements CommandSendListenerProvider.Filter
    {
        @Override
        public Predicate<String> apply(final Player player) {
            final User user = EssentialsPlayerListener.this.ess.getUser(player);
            final Set<PluginCommand> checked = new HashSet<PluginCommand>();
            final Set<PluginCommand> toRemove = new HashSet<PluginCommand>();
            return label -> {
                if (this.isEssentialsCommand(label)) {
                    final PluginCommand command = EssentialsPlayerListener.this.ess.getServer().getPluginCommand(label);
                    if (!checked.contains(command)) {
                        checked.add(command);
                        String string;
                        if (command.getName().equals("r")) {
                            string = "essentials.msg";
                        }
                        else {
                            string = "essentials." + command.getName();
                        }
                        if (!user.isAuthorized(string)) {
                            toRemove.add(command);
                        }
                    }
                    return toRemove.contains(command);
                }
                else {
                    return false;
                }
            };
        }
        
        private boolean isEssentialsCommand(final String label) {
            final PluginCommand command = EssentialsPlayerListener.this.ess.getServer().getPluginCommand(label);
            return command != null && (command.getPlugin() == EssentialsPlayerListener.this.ess || command.getPlugin().getClass().getName().startsWith("com.earth2me.essentials") || command.getPlugin().getClass().getName().startsWith("net.essentialsx")) && (EssentialsPlayerListener.this.ess.getSettings().isCommandOverridden(label) || EssentialsPlayerListener.this.ess.getAlternativeCommandsHandler().getAlternative(label) == null);
        }
    }
}
