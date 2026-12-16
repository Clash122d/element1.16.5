// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.duel;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.FireworkMeta;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.entity.PlayerDeathEvent;
import java.util.GregorianCalendar;
import me.realized.duels.util.NumberUtil;
import me.realized.duels.data.MatchData;
import net.md_5.bungee.api.chat.ClickEvent;
import me.realized.duels.util.StringUtil;
import me.realized.duels.util.TextBuilder;
import java.util.Set;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.AvatarAbility;
import com.projectkorra.projectkorra.ability.MultiAbility;
import java.util.HashSet;
import me.realized.duels.util.Log;
import com.projectkorra.projectkorra.chiblocking.StanceAbility;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import me.realized.duels.data.UserData;
import org.bukkit.Location;
import java.util.Collections;
import me.realized.duels.kit.KitImpl;
import org.bukkit.event.Event;
import me.realized.duels.api.match.Match;
import me.realized.duels.api.event.match.MatchStartEvent;
import java.util.logging.Level;
import me.realized.duels.util.ModifierUtils;
import me.realized.duels.setting.MatchOption;
import me.realized.duels.util.function.Pair;
import java.util.HashMap;
import ru.elementcraft.rtp.Main;
import org.bukkit.GameMode;
import java.util.Arrays;
import me.realized.duels.queue.Queue;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.setting.Settings;
import me.realized.duels.util.compat.Titles;
import java.util.List;
import me.realized.duels.player.PlayerInfo;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import me.realized.duels.util.inventory.InventoryUtil;
import me.realized.duels.util.PlayerUtil;
import me.realized.duels.arena.MatchImpl;
import java.util.Iterator;
import me.realized.duels.api.event.match.MatchEndEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.realized.duels.arena.ArenaImpl;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.realized.duels.hook.hooks.MyPetHook;
import me.realized.duels.hook.hooks.worldguard.WorldGuardHook;
import me.realized.duels.hook.hooks.McMMOHook;
import me.realized.duels.hook.hooks.EssentialsHook;
import me.realized.duels.hook.hooks.VaultHook;
import me.realized.duels.hook.hooks.PvPManagerHook;
import me.realized.duels.hook.hooks.CombatTagPlusHook;
import me.realized.duels.teleport.Teleport;
import me.realized.duels.queue.QueueManager;
import me.realized.duels.request.RequestManagerImpl;
import me.realized.duels.player.PlayerInfoManager;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.data.UserManagerImpl;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import java.util.Calendar;
import me.realized.duels.util.Loadable;

public class DuelManager implements Loadable
{
    private static final Calendar GREGORIAN_CALENDAR;
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final ConfigurationProvider<DuelsConfiguration> configurationProvider;
    private final UserManagerImpl userDataManager;
    private final ArenaManagerImpl arenaManager;
    private final PlayerInfoManager playerManager;
    private final RequestManagerImpl requestManager;
    private QueueManager queueManager;
    private Teleport teleport;
    private CombatTagPlusHook combatTagPlus;
    private PvPManagerHook pvpManager;
    private VaultHook vault;
    private EssentialsHook essentials;
    private McMMOHook mcMMO;
    private WorldGuardHook worldGuard;
    private MyPetHook myPet;
    private int durationCheckTask;
    
    public DuelManager(final DuelsPlugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.configurationProvider = plugin.getDuelsConfigurationProvider();
        this.userDataManager = plugin.getUserManager();
        this.arenaManager = plugin.getArenaManager();
        this.playerManager = plugin.getPlayerManager();
        this.requestManager = plugin.getRequestManager();
        plugin.doSyncAfter(() -> Bukkit.getPluginManager().registerEvents((Listener)new DuelListener(), (Plugin)plugin), 1L);
    }
    
    @Override
    public void handleLoad() {
        this.queueManager = this.plugin.getQueueManager();
        this.teleport = this.plugin.getTeleport();
        this.combatTagPlus = this.plugin.getHookManager().getHook(CombatTagPlusHook.class);
        this.pvpManager = this.plugin.getHookManager().getHook(PvPManagerHook.class);
        this.vault = this.plugin.getHookManager().getHook(VaultHook.class);
        this.essentials = this.plugin.getHookManager().getHook(EssentialsHook.class);
        this.mcMMO = this.plugin.getHookManager().getHook(McMMOHook.class);
        this.worldGuard = this.plugin.getHookManager().getHook(WorldGuardHook.class);
        this.myPet = this.plugin.getHookManager().getHook(MyPetHook.class);
        if (this.config.getMaxDuration() > 0) {
            this.durationCheckTask = this.plugin.doSyncRepeat(() -> {
                this.arenaManager.getArenasImpl().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final ArenaImpl arena = iterator.next();
                    final MatchImpl match = arena.getMatch();
                    if (match != null && match.getDurationInMillis() >= this.config.getMaxDuration() * 60 * 1000L) {
                        if (arena.size() <= 1) {
                            continue;
                        }
                        else {
                            match.getAllPlayers().iterator();
                            final Iterator iterator2;
                            while (iterator2.hasNext()) {
                                final Player player = iterator2.next();
                                this.handleTie(player, arena, match, true);
                                this.lang.sendMessage((CommandSender)player, "DUEL.on-end.tie", new Object[0]);
                            }
                            arena.endMatch(null, null, MatchEndEvent.Reason.MAX_TIME_REACHED);
                        }
                    }
                }
            }, 0L, 20L).getTaskId();
        }
    }
    
    @Override
    public void handleUnload() {
        this.plugin.cancelTask(this.durationCheckTask);
        for (final ArenaImpl arena : this.arenaManager.getArenasImpl()) {
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                continue;
            }
            final int size = arena.size();
            final boolean winnerDecided = size == 1;
            if (winnerDecided) {
                final Player winner = arena.first();
                this.lang.sendMessage((CommandSender)winner, "DUEL.on-end.plugin-disable", new Object[0]);
                this.handleWin(winner, arena.getOpponent(winner), arena, match);
            }
            else {
                final boolean ongoing = size > 1;
                for (final Player player : match.getAllPlayers()) {
                    this.lang.sendMessage((CommandSender)player, "DUEL.on-end.plugin-disable", new Object[0]);
                    this.handleTie(player, arena, match, ongoing);
                }
            }
            arena.endMatch(null, null, MatchEndEvent.Reason.PLUGIN_DISABLE);
        }
    }
    
    private void handleTie(final Player player, final ArenaImpl arena, final MatchImpl match, final boolean alive) {
        arena.remove(player);
        if (this.vault != null && match.getBet() > 0) {
            this.vault.add(match.getBet(), player);
        }
        if (this.mcMMO != null) {
            this.mcMMO.enableSkills(player);
        }
        final PlayerInfo info = this.playerManager.get(player);
        final List<ItemStack> items = match.getItems(player);
        if (alive) {
            PlayerUtil.reset(player);
            this.playerManager.remove(player);
            if (info != null) {
                this.teleport.tryTeleport(player, info.getLocation());
                info.restore(player);
            }
            else {
                this.teleport.tryTeleport(player, this.playerManager.getLobby());
            }
            InventoryUtil.addOrDrop(player, items);
        }
        else if (info != null) {
            info.getExtra().addAll(items);
        }
        else {
            InventoryUtil.addOrDrop(player, items);
        }
    }
    
    private void handleWin(final Player player, final Player opponent, final ArenaImpl arena, final MatchImpl match) {
        arena.remove(player);
        final String opponentName = (opponent != null) ? opponent.getName() : this.lang.getMessage("GENERAL.none");
        if (this.vault != null && match.getBet() > 0) {
            final int amount = match.getBet() * 2;
            this.vault.add(amount, player);
            this.lang.sendMessage((CommandSender)player, "DUEL.reward.money.message", "name", opponentName, "money", amount);
            final String title = this.lang.getMessage("DUEL.reward.money.title", "name", opponentName, "money", amount);
            if (title != null) {
                Titles.send(player, title, null, 0, 20, 50);
            }
        }
        if (this.mcMMO != null) {
            this.mcMMO.enableSkills(player);
        }
        final PlayerInfo info = this.playerManager.get(player);
        final List<ItemStack> items = match.getItems();
        if (!player.isDead()) {
            this.playerManager.remove(player);
            if (!match.isOwnInventory() || !this.config.isOwnInventoryDropInventoryItems()) {
                PlayerUtil.reset(player);
            }
            if (info != null) {
                this.teleport.tryTeleport(player, info.getLocation());
                info.restore(player);
            }
            if (InventoryUtil.addOrDrop(player, items)) {
                this.lang.sendMessage((CommandSender)player, "DUEL.reward.items.message", "name", opponentName);
            }
        }
        else {
            info.getExtra().addAll(items);
        }
    }
    
    public void startMatch(final Player first, final Player second, final Settings settings, final Map<UUID, List<ItemStack>> items, final Queue source) {
        final KitImpl kit = settings.getKit();
        if (!settings.isOwnInventory() && kit == null) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.mode-unselected", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (first.isDead() || second.isDead()) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.player-is-dead", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (this.isBlacklistedWorld(first) || this.isBlacklistedWorld(second)) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.in-blacklisted-world", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (this.isTagged(first) || this.isTagged(second)) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.is-tagged", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (this.config.isCancelIfMoved() && (this.notInLoc(first, settings.getBaseLoc(first)) || this.notInLoc(second, settings.getBaseLoc(second)))) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.player-moved", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (this.config.isDuelzoneEnabled() && this.worldGuard != null && (this.notInDz(first, settings.getDuelzone(first)) || this.notInDz(second, settings.getDuelzone(second)))) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.not-in-duelzone", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (this.config.isPreventCreativeMode() && (first.getGameMode() == GameMode.CREATIVE || second.getGameMode() == GameMode.CREATIVE)) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.in-creative-mode", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (Main.api.hasPendingTeleport(first.getUniqueId()) || Main.api.hasPendingTeleport(second.getUniqueId())) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.rtp-in-progress", new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        final ArenaImpl arena = (settings.getArena() != null) ? settings.getArena() : this.arenaManager.randomArena(kit);
        if (arena == null || !arena.isAvailable()) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure." + ((settings.getArena() != null) ? "arena-in-use" : "no-arena-available"), new Object[0]);
            this.refundItems(items, first, second);
            return;
        }
        if (kit != null && !this.arenaManager.isSelectable(kit, arena)) {
            this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.arena-not-applicable", "kit", kit.getName(), "arena", arena.getName());
            this.refundItems(items, first, second);
            return;
        }
        final int bet = settings.getBet();
        if (bet > 0 && this.vault != null && this.vault.getEconomy() != null) {
            if (!this.vault.has(bet, first, second)) {
                this.lang.sendMessage((Collection<? extends CommandSender>)Arrays.asList(first, second), "DUEL.start-failure.not-enough-money", "bet_amount", bet);
                this.refundItems(items, first, second);
                return;
            }
            this.vault.remove(bet, first, second);
        }
        final MatchImpl match = arena.startMatch(kit, settings.getMatchOption(), items, settings.getBet(), source);
        this.addPlayers(match, arena, kit, arena.getPositions(), first, second);
        if (this.config.isCdEnabled()) {
            final Map<UUID, Pair<String, Integer>> info = new HashMap<UUID, Pair<String, Integer>>();
            info.put(first.getUniqueId(), new Pair<String, Integer>(second.getName(), this.getRating(this.userDataManager.get(second))));
            info.put(second.getUniqueId(), new Pair<String, Integer>(first.getName(), this.getRating(this.userDataManager.get(first))));
            arena.startCountdown((kit != null) ? kit.getName() : this.lang.getMessage("GENERAL.none"), info);
        }
        if (settings.getMatchOption() == MatchOption.DOUBLE_MAX_HEARTS) {
            ModifierUtils.increaseMaxHealth(first, 1);
            ModifierUtils.increaseMaxHealth(second, 1);
        }
        this.plugin.log(Level.INFO, "Started match - " + first.getName() + " VS " + second.getName() + ". Used kit: " + ((kit != null) ? kit.getName() : "none") + ". Used option: " + String.valueOf(settings.getMatchOption()));
        final MatchStartEvent event = new MatchStartEvent(match, new Player[] { first, second });
        Bukkit.getPluginManager().callEvent((Event)event);
    }
    
    private void refundItems(final Map<UUID, List<ItemStack>> items, final Player... players) {
        if (items != null) {
            Arrays.stream(players).forEach(player -> InventoryUtil.addOrDrop(player, (Collection<ItemStack>)items.getOrDefault(player.getUniqueId(), Collections.emptyList())));
        }
    }
    
    private boolean isBlacklistedWorld(final Player player) {
        return this.config.getBlacklistedWorlds().contains(player.getWorld().getName());
    }
    
    private boolean isTagged(final Player player) {
        return (this.combatTagPlus != null && this.combatTagPlus.isTagged(player)) || (this.pvpManager != null && this.pvpManager.isTagged(player));
    }
    
    private boolean notInLoc(final Player player, final Location location) {
        if (location == null) {
            return false;
        }
        final Location source = player.getLocation();
        return !source.getWorld().equals(location.getWorld()) || source.getBlockX() != location.getBlockX() || source.getBlockY() != location.getBlockY() || source.getBlockZ() != location.getBlockZ();
    }
    
    private boolean notInDz(final Player player, final String duelzone) {
        return duelzone != null && !duelzone.equals(this.worldGuard.findDuelZone(player));
    }
    
    private int getRating(final UserData user) {
        return (user != null) ? user.getRating() : this.config.getDefaultRating();
    }
    
    private void addPlayers(final MatchImpl match, final ArenaImpl arena, final KitImpl kit, final Map<Integer, Location> locations, final Player... players) {
        int position = 0;
        for (int length = players.length, i = 0; i < length; ++i) {
            final Player player = players[i];
            final BendingPlayer bp = BendingPlayer.getBendingPlayer(player);
            if (bp != null) {
                for (final CoreAbility ability : bp.getActiveAbilities()) {
                    if (match.getMatchOption() == MatchOption.VOID_MAGIC) {
                        ability.remove();
                    }
                    else {
                        if (ability instanceof PassiveAbility) {
                            continue;
                        }
                        if (ability instanceof StanceAbility) {
                            continue;
                        }
                        ability.remove();
                    }
                }
                if (match.getMatchOption() == MatchOption.RANDOM_ABILITIES) {
                    this.createTmpRandomAbilities(bp);
                }
            }
            this.requestManager.removeAutoRequest(player.getUniqueId());
            if (match.getSource() == null) {
                this.queueManager.remove(player);
            }
            if (player.getAllowFlight()) {
                player.setFlying(false);
                player.setAllowFlight(false);
            }
            player.closeInventory();
            this.playerManager.create(player, match.isOwnInventory() && this.config.isOwnInventoryDropInventoryItems());
            this.teleport.tryTeleport(player, locations.get(++position));
            if (kit != null) {
                PlayerUtil.reset(player);
                kit.equip(player);
            }
            Label_0381: {
                if (this.config.isStartCommandsEnabled()) {
                    if (match.getSource() == null) {
                        if (this.config.isStartCommandsQueueOnly()) {
                            break Label_0381;
                        }
                    }
                    try {
                        for (final String command : this.config.getStartCommands()) {
                            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", player.getName()));
                        }
                    }
                    catch (final Exception ex) {
                        Log.warn((Loadable)this, "Error while running match start commands: " + ex.getMessage());
                    }
                }
            }
            if (this.myPet != null) {
                this.myPet.removePet(player);
            }
            if (this.essentials != null) {
                this.essentials.tryUnvanish(player);
            }
            if (this.mcMMO != null) {
                this.mcMMO.disableSkills(player);
            }
            arena.add(player);
        }
    }
    
    private void createTmpRandomAbilities(final BendingPlayer bendingPlayer) {
        final Set<CoreAbility> allowedAbilities = new HashSet<CoreAbility>();
        for (final CoreAbility coreAbility : CoreAbility.getAbilities()) {
            if (!(coreAbility instanceof PassiveAbility) && !(coreAbility instanceof MultiAbility)) {
                if (coreAbility instanceof AvatarAbility) {
                    continue;
                }
                if (!bendingPlayer.canBend(coreAbility, true, true, true, true)) {
                    continue;
                }
                allowedAbilities.add(coreAbility);
            }
        }
        final List<CoreAbility> randomAbilities = new ArrayList<CoreAbility>(allowedAbilities);
        Collections.shuffle(randomAbilities);
        final Map<Integer, String> tmpAbilities = new HashMap<Integer, String>();
        for (int i = 0; i < Math.min(randomAbilities.size(), 9); ++i) {
            tmpAbilities.put(i + 1, randomAbilities.get(i).getName());
        }
        bendingPlayer.setTmpAbilities((Map)tmpAbilities);
    }
    
    private void handleInventories(final MatchImpl match) {
        if (!this.config.isDisplayInventories()) {
            return;
        }
        final String color = this.lang.getMessage("DUEL.inventories.name-color");
        final TextBuilder builder = TextBuilder.of(this.lang.getMessage("DUEL.inventories.message"));
        final Set<Player> players = match.getAllPlayers();
        final Iterator<Player> iterator = players.iterator();
        while (iterator.hasNext()) {
            final Player player = iterator.next();
            builder.add(StringUtil.color(color + player.getName()), ClickEvent.Action.RUN_COMMAND, "/duel _ " + String.valueOf(player.getUniqueId()));
            if (iterator.hasNext()) {
                builder.add(StringUtil.color(color + ", "));
            }
        }
        builder.send(players);
    }
    
    private void handleStats(final MatchImpl match, final UserData winner, final UserData loser, final MatchData matchData) {
        if (winner != null && loser != null) {
            winner.addWin();
            loser.addLoss();
            winner.addMatch(matchData);
            loser.addMatch(matchData);
            int winnerRating = winner.getRating();
            int loserRating = loser.getRating();
            int change = 0;
            if (this.config.isRatingEnabled() && (match.isFromQueue() || !this.config.isRatingQueueOnly())) {
                change = (match.isSameAddress() ? 0 : NumberUtil.getChange(this.config.getKFactor(), winnerRating, loserRating));
                winnerRating += change;
                winnerRating = winner.setRating(winnerRating);
                loserRating -= change;
                loserRating = loser.setRating(loserRating);
            }
            final String message = this.lang.getMessage("DUEL.on-end.opponent-defeat", "winner", winner.getName(), "loser", loser.getName(), "health", matchData.getHealth(), "kit", matchData.getKit(), "parameter", matchData.getMatchOption().getDisplayName(this.configurationProvider), "arena", match.getArena().getName(), "winner_rating", winnerRating, "loser_rating", loserRating, "change", change);
            if (message == null) {
                return;
            }
            if (this.config.isArenaOnlyEndMessage()) {
                match.getArena().broadcast(message);
            }
            else {
                Bukkit.getOnlinePlayers().forEach(player -> player.sendMessage(message));
            }
        }
    }
    
    static {
        GREGORIAN_CALENDAR = new GregorianCalendar();
    }
    
    private class DuelListener implements Listener
    {
        @EventHandler(priority = EventPriority.HIGHEST)
        public void on(final PlayerDeathEvent event) {
            final Player player = event.getEntity();
            final ArenaImpl arena = DuelManager.this.arenaManager.get(player);
            if (arena == null) {
                return;
            }
            if (DuelManager.this.mcMMO != null) {
                DuelManager.this.mcMMO.enableSkills(player);
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (!match.isOwnInventory() || !DuelManager.this.config.isOwnInventoryDropInventoryItems()) {
                event.getDrops().clear();
                event.setKeepLevel(true);
                event.setDroppedExp(0);
                event.setKeepInventory(false);
            }
            arena.remove(player);
            NBT.modifyPersistentData((Entity)player, readWriteNBT -> readWriteNBT.setLong("damageInvulnerableCooldown", Long.valueOf(System.currentTimeMillis() + 5000L)));
            if (arena.size() <= 0) {
                return;
            }
            DuelManager.this.plugin.doSyncAfter(() -> {
                if (arena.size() == 0) {
                    match.getAllPlayers().forEach(matchPlayer -> {
                        DuelManager.this.handleTie(matchPlayer, arena, match, false);
                        DuelManager.this.lang.sendMessage((CommandSender)matchPlayer, "DUEL.on-end.tie", new Object[0]);
                        return;
                    });
                    DuelManager.this.plugin.doSyncAfter(() -> DuelManager.this.handleInventories(match), 1L);
                    arena.endMatch(null, null, MatchEndEvent.Reason.TIE);
                }
                else {
                    final Player winner = arena.first();
                    if (DuelManager.this.config.isSpawnFirework()) {
                        final Firework firework = (Firework)winner.getWorld().spawnEntity(winner.getEyeLocation(), EntityType.FIREWORK);
                        final FireworkMeta meta = firework.getFireworkMeta();
                        meta.addEffect(FireworkEffect.builder().withColor(Color.RED).with(FireworkEffect.Type.BALL_LARGE).withTrail().build());
                        firework.setFireworkMeta(meta);
                    }
                    final double health = Math.ceil(winner.getHealth()) * 0.5;
                    final String kitName = (match.getKit() != null) ? match.getKit().getName() : DuelManager.this.lang.getMessage("GENERAL.none");
                    final long duration = System.currentTimeMillis() - match.getStart();
                    final long time = DuelManager.GREGORIAN_CALENDAR.getTimeInMillis();
                    final MatchData matchData = new MatchData(arena.getName(), winner.getName(), player.getName(), kitName, match.getMatchOption(), time, duration, health);
                    DuelManager.this.handleStats(match, DuelManager.this.userDataManager.get(winner), DuelManager.this.userDataManager.get(player), matchData);
                    DuelManager.this.plugin.doSyncAfter(() -> DuelManager.this.handleInventories(match), 1L);
                    DuelManager.this.plugin.doSyncAfter(() -> {
                        DuelManager.this.handleWin(winner, player, arena, match);
                        Label_0175_3_2: {
                            if (DuelManager.this.config.isEndCommandsEnabled()) {
                                if (!match.isFromQueue()) {
                                    if (!(!DuelManager.this.config.isEndCommandsQueueOnly())) {
                                        break Label_0175_3_2;
                                    }
                                }
                                try {
                                    DuelManager.this.config.getEndCommands().iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final String command = iterator.next();
                                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%winner%", winner.getName()).replace("%loser%", player.getName()).replace("%kit%", kitName).replace("%arena%", arena.getName()).replace("%bet_amount%", String.valueOf(match.getBet())));
                                    }
                                }
                                catch (final Exception ex) {
                                    Log.warn((Loadable)DuelManager.this, "Error while running match end commands: " + ex.getMessage());
                                }
                            }
                        }
                        ModifierUtils.removeMaxHealthModifier(winner);
                        ModifierUtils.removeMaxHealthModifier(player);
                        PassiveManager.registerPassives(player);
                        PassiveManager.registerPassives(winner);
                        final BendingPlayer bp = BendingPlayer.getBendingPlayer(player);
                        if (bp != null) {
                            bp.setTmpAbilities((Map)null);
                        }
                        final BendingPlayer bw = BendingPlayer.getBendingPlayer(winner);
                        if (bw != null) {
                            bw.setTmpAbilities((Map)null);
                        }
                        arena.endMatch(winner, player, MatchEndEvent.Reason.OPPONENT_DEFEAT);
                    }, DuelManager.this.config.getTeleportDelay() * 20L);
                }
            }, 1L);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final EntityDamageEvent event) {
            final Entity entity = event.getEntity();
            if (!(entity instanceof Player)) {
                return;
            }
            final Player player = (Player)entity;
            final boolean hasDamageCooldown = (boolean)NBT.getPersistentData((Entity)player, readableNBT -> (long)readableNBT.getOrDefault("damageInvulnerableCooldown", (Object)0L) > System.currentTimeMillis());
            if (hasDamageCooldown || player.isDead()) {
                event.setCancelled(true);
                return;
            }
            final ArenaImpl arena = DuelManager.this.arenaManager.get(player);
            if (arena == null || !arena.isEndGame()) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler
        public void on(final PlayerQuitEvent event) {
            final Player player = event.getPlayer();
            if (!DuelManager.this.arenaManager.isInMatch(player)) {
                return;
            }
            ModifierUtils.removeMaxHealthModifier(player);
            player.setHealth(0.0);
        }
        
        @EventHandler
        public void onPlayerJoinEvent(final PlayerJoinEvent event) {
            ModifierUtils.removeMaxHealthModifier(event.getPlayer());
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerDropItemEvent event) {
            if (!DuelManager.this.config.isPreventItemDrop() || !DuelManager.this.arenaManager.isInMatch(event.getPlayer())) {
                return;
            }
            event.setCancelled(true);
            DuelManager.this.lang.sendMessage((CommandSender)event.getPlayer(), "DUEL.prevent.item-drop", new Object[0]);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerPickupItemEvent event) {
            if (!DuelManager.this.config.isPreventItemPickup() || !DuelManager.this.arenaManager.isInMatch(event.getPlayer())) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerCommandPreprocessEvent event) {
            final ArenaImpl arena = DuelManager.this.arenaManager.get(event.getPlayer());
            if (arena == null) {
                return;
            }
            final String command = event.getMessage().substring(1).split(" ")[0].toLowerCase();
            Label_0100: {
                if (DuelManager.this.config.isBlockAllCommands()) {
                    if (DuelManager.this.config.getWhitelistedCommands().contains(command)) {
                        break Label_0100;
                    }
                }
                else if (!DuelManager.this.config.getBlacklistedCommands().contains(command)) {
                    break Label_0100;
                }
                this.cancelCommands(event);
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (match.getPlayers().size() <= 1) {
                if (DuelManager.this.config.isBlockAllCommands()) {
                    if (DuelManager.this.config.getWhitelistedSingleCommands().contains(command)) {
                        return;
                    }
                }
                else if (!DuelManager.this.config.getBlacklistedSingleCommands().contains(command)) {
                    return;
                }
                this.cancelCommands(event);
            }
        }
        
        private void cancelCommands(final PlayerCommandPreprocessEvent event) {
            event.setCancelled(true);
            DuelManager.this.lang.sendMessage((CommandSender)event.getPlayer(), "DUEL.prevent.command", "command", event.getMessage());
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerTeleportEvent event) {
            final Player player = event.getPlayer();
            final Location to = event.getTo();
            if (!DuelManager.this.config.isLimitTeleportEnabled() || event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL || event.getCause() == PlayerTeleportEvent.TeleportCause.SPECTATE || !DuelManager.this.arenaManager.isInMatch(player)) {
                return;
            }
            final Location from = event.getFrom();
            if (from.getWorld().equals(to.getWorld()) && from.distance(to) <= DuelManager.this.config.getDistanceAllowed()) {
                return;
            }
            event.setCancelled(true);
            DuelManager.this.lang.sendMessage((CommandSender)player, "DUEL.prevent.teleportation", new Object[0]);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final InventoryOpenEvent event) {
            if (!DuelManager.this.config.isPreventInventoryOpen()) {
                return;
            }
            final Player player = (Player)event.getPlayer();
            if (!DuelManager.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
            DuelManager.this.lang.sendMessage((CommandSender)player, "DUEL.prevent.inventory-open", new Object[0]);
        }
    }
}
