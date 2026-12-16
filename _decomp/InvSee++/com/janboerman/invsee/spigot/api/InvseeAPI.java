// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.internal.inventory.Personal;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.Inventory;
import java.util.Collection;
import com.janboerman.invsee.utils.Compat;
import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.concurrent.CompletionStage;
import java.util.logging.Level;
import com.janboerman.invsee.spigot.api.response.OfflineSupportDisabled;
import com.janboerman.invsee.spigot.api.response.ImplementationFault;
import com.janboerman.invsee.spigot.api.response.TargetHasExemptPermission;
import com.janboerman.invsee.spigot.api.response.UnknownTarget;
import com.janboerman.invsee.spigot.api.response.TargetDoesNotExist;
import com.janboerman.invsee.spigot.api.response.InventoryNotCreated;
import org.bukkit.ChatColor;
import com.janboerman.invsee.spigot.api.response.InventoryOpenEventCancelled;
import com.janboerman.invsee.utils.Rethrow;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.janboerman.invsee.utils.Either;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.response.NotOpenedReason;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import org.bukkit.entity.HumanEntity;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import java.util.function.Function;
import java.util.Optional;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.Listener;
import java.util.Iterator;
import com.janboerman.invsee.spigot.api.logging.LogOutput;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import com.janboerman.invsee.utils.CaseInsensitiveMap;
import java.util.concurrent.Executor;
import org.bukkit.entity.Player;
import java.util.function.BiPredicate;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import org.bukkit.plugin.Plugin;

public class InvseeAPI
{
    protected final Plugin plugin;
    protected final InvseePlatform platform;
    protected final NamesAndUUIDs lookup;
    protected final OpenSpectatorsCache openSpectatorsCache;
    protected final Exempt exempt;
    private Title mainInventoryTitle;
    private Title enderInventoryTitle;
    private boolean offlinePlayerSupport;
    private boolean unknownPlayerSupport;
    protected Mirror<PlayerInventorySlot> inventoryMirror;
    protected Mirror<EnderChestSlot> enderchestMirror;
    private LogOptions logOptions;
    private PlaceholderPalette placeholderPalette;
    private final Map<String, CompletableFuture<SpectateResponse<MainSpectatorInventory>>> pendingInventoriesByName;
    private final Map<UUID, CompletableFuture<SpectateResponse<MainSpectatorInventory>>> pendingInventoriesByUuid;
    private final Map<String, CompletableFuture<SpectateResponse<EnderSpectatorInventory>>> pendingEnderChestsByName;
    private final Map<UUID, CompletableFuture<SpectateResponse<EnderSpectatorInventory>>> pendingEnderChestsByUuid;
    private BiPredicate<MainSpectatorInventory, Player> transferInvToLivePlayer;
    private BiPredicate<EnderSpectatorInventory, Player> transferEnderToLivePlayer;
    private final Scheduler scheduler;
    @Deprecated
    public final Executor serverThreadExecutor;
    @Deprecated
    public final Executor asyncExecutor;
    protected final PlayerListener playerListener;
    protected final InventoryListener inventoryListener;
    
    @Deprecated
    public InvseeAPI(final Plugin plugin, final InvseePlatform platform, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache openSpectatorsCache) {
        this.mainInventoryTitle = (target -> target.toString() + "'s inventory");
        this.enderInventoryTitle = (target -> target.toString() + "'s enderchest");
        this.offlinePlayerSupport = true;
        this.unknownPlayerSupport = true;
        this.inventoryMirror = Mirror.defaultPlayerInventory();
        this.enderchestMirror = Mirror.defaultEnderChest();
        this.logOptions = new LogOptions();
        this.placeholderPalette = PlaceholderPalette.empty();
        this.pendingInventoriesByName = Collections.synchronizedMap((Map<String, CompletableFuture<SpectateResponse<MainSpectatorInventory>>>)new CaseInsensitiveMap());
        this.pendingInventoriesByUuid = new ConcurrentHashMap<UUID, CompletableFuture<SpectateResponse<MainSpectatorInventory>>>();
        this.pendingEnderChestsByName = Collections.synchronizedMap((Map<String, CompletableFuture<SpectateResponse<EnderSpectatorInventory>>>)new CaseInsensitiveMap());
        this.pendingEnderChestsByUuid = new ConcurrentHashMap<UUID, CompletableFuture<SpectateResponse<EnderSpectatorInventory>>>();
        this.transferInvToLivePlayer = ((spectatorInv, player) -> true);
        this.transferEnderToLivePlayer = ((spectatorInv, player) -> true);
        this.playerListener = new PlayerListener();
        this.inventoryListener = new InventoryListener();
        this.plugin = Objects.requireNonNull(plugin);
        this.lookup = Objects.requireNonNull(lookup);
        this.platform = Objects.requireNonNull((platform == null) ? this.getPlatform() : platform);
        this.scheduler = Objects.requireNonNull(scheduler);
        this.openSpectatorsCache = Objects.requireNonNull(openSpectatorsCache);
        this.exempt = new Exempt(plugin.getServer());
        this.registerListeners();
        Objects.requireNonNull(scheduler);
        this.serverThreadExecutor = scheduler::executeSyncGlobal;
        Objects.requireNonNull(scheduler);
        this.asyncExecutor = scheduler::executeAsync;
    }
    
    public Scheduler getScheduler() {
        return this.scheduler;
    }
    
    @Deprecated
    protected InvseePlatform getPlatform() {
        return this.platform;
    }
    
    public void shutDown() {
        for (final CompletableFuture<SpectateResponse<MainSpectatorInventory>> future : this.pendingInventoriesByUuid.values()) {
            try {
                future.join();
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        for (final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> future2 : this.pendingEnderChestsByUuid.values()) {
            try {
                future2.join();
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        LogOutput.closeGlobal();
    }
    
    public Map<String, UUID> getUuidCache() {
        return this.lookup.getUuidCache();
    }
    
    public Map<UUID, String> getUserNameCache() {
        return this.lookup.getUserNameCache();
    }
    
    @Deprecated
    public final NamesAndUUIDs namesAndUuidsLookup() {
        return this.lookup;
    }
    
    @Deprecated
    public void registerListeners() {
        final PluginManager pluginManager = this.plugin.getServer().getPluginManager();
        pluginManager.registerEvents((Listener)this.playerListener, this.plugin);
        pluginManager.registerEvents((Listener)this.inventoryListener, this.plugin);
    }
    
    @Deprecated
    public void unregisterListeners() {
        HandlerList.unregisterAll((Listener)this.playerListener);
        HandlerList.unregisterAll((Listener)this.inventoryListener);
    }
    
    public final void setOfflinePlayerSupport(final boolean offlinePlayerSupport) {
        this.offlinePlayerSupport = offlinePlayerSupport;
    }
    
    public final void setUnknownPlayerSupport(final boolean unknownPlayerSupport) {
        this.unknownPlayerSupport = unknownPlayerSupport;
    }
    
    public final boolean offlinePlayerSupport() {
        return this.offlinePlayerSupport;
    }
    
    public final boolean unknownPlayerSupport() {
        return this.unknownPlayerSupport;
    }
    
    public final void setMainInventoryTitle(final Title title) {
        Objects.requireNonNull(title);
        this.mainInventoryTitle = title;
    }
    
    public final void setEnderInventoryTitle(final Title title) {
        Objects.requireNonNull(title);
        this.enderInventoryTitle = title;
    }
    
    public final void setMainInventoryMirror(final Mirror<PlayerInventorySlot> mirror) {
        Objects.requireNonNull(mirror);
        this.inventoryMirror = mirror;
    }
    
    public final void setEnderInventoryMirror(final Mirror<EnderChestSlot> mirror) {
        Objects.requireNonNull(mirror);
        this.enderchestMirror = mirror;
    }
    
    public final void setLogOptions(final LogOptions options) {
        Objects.requireNonNull(options);
        this.logOptions = options.clone();
    }
    
    public final void setPlaceholderPalette(final PlaceholderPalette palette) {
        Objects.requireNonNull(palette);
        this.placeholderPalette = palette;
    }
    
    public CreationOptions<PlayerInventorySlot> mainInventoryCreationOptions(final Player spectator) {
        final boolean bypassExempt = spectator.hasPermission("invseeplusplus.bypass-exempt.invsee");
        return new CreationOptions<PlayerInventorySlot>(this.plugin, this.mainInventoryTitle, this.offlinePlayerSupport, this.inventoryMirror, this.unknownPlayerSupport, bypassExempt, this.logOptions.clone(), this.placeholderPalette);
    }
    
    public CreationOptions<EnderChestSlot> enderInventoryCreationOptions(final Player spectator) {
        final boolean bypassExempt = spectator.hasPermission("invseeplusplus.bypass-exempt.endersee");
        return new CreationOptions<EnderChestSlot>(this.plugin, this.enderInventoryTitle, this.offlinePlayerSupport, this.enderchestMirror, this.unknownPlayerSupport, bypassExempt, this.logOptions.clone(), this.placeholderPalette);
    }
    
    public CreationOptions<PlayerInventorySlot> mainInventoryCreationOptions() {
        return new CreationOptions<PlayerInventorySlot>(this.plugin, this.mainInventoryTitle, this.offlinePlayerSupport, this.inventoryMirror, this.unknownPlayerSupport, false, this.logOptions.clone(), this.placeholderPalette);
    }
    
    public CreationOptions<EnderChestSlot> enderInventoryCreationOptions() {
        return new CreationOptions<EnderChestSlot>(this.plugin, this.enderInventoryTitle, this.offlinePlayerSupport, this.enderchestMirror, this.unknownPlayerSupport, false, this.logOptions.clone(), this.placeholderPalette);
    }
    
    @Deprecated
    public final void setMainInventoryTransferPredicate(final BiPredicate<MainSpectatorInventory, Player> bip) {
        Objects.requireNonNull(bip);
        this.transferInvToLivePlayer = bip;
    }
    
    @Deprecated
    public final void setEnderChestTransferPredicate(final BiPredicate<EnderSpectatorInventory, Player> bip) {
        Objects.requireNonNull(bip);
        this.transferEnderToLivePlayer = bip;
    }
    
    @Deprecated
    public Optional<MainSpectatorInventory> getOpenMainSpectatorInventory(final UUID player) {
        return Optional.ofNullable(this.openSpectatorsCache.getMainSpectatorInventory(player));
    }
    
    @Deprecated
    public Optional<EnderSpectatorInventory> getOpenEnderSpectatorInventory(final UUID player) {
        return Optional.ofNullable(this.openSpectatorsCache.getEnderSpectatorInventory(player));
    }
    
    public final CompletableFuture<Optional<UUID>> fetchUniqueId(final String userName) {
        final CompletableFuture<Optional<UUID>> resolveUUID = this.lookup.resolveUUID(userName);
        final Function<Object, Object> identity = Function.identity();
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return (CompletableFuture<Optional<UUID>>)resolveUUID.thenApplyAsync((Function<? super Optional<UUID>, ?>)identity, scheduler::executeSyncGlobal);
    }
    
    public final CompletableFuture<Optional<String>> fetchUserName(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> resolveUserName = this.lookup.resolveUserName(uniqueId);
        final Function<Object, Object> identity = Function.identity();
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        return (CompletableFuture<Optional<String>>)resolveUserName.thenApplyAsync((Function<? super Optional<String>, ?>)identity, scheduler::executeSyncGlobal);
    }
    
    @Deprecated
    protected void cache(final MainSpectatorInventory spectatorInventory) {
        this.openSpectatorsCache.cache(spectatorInventory, false);
    }
    
    @Deprecated
    protected void cache(final MainSpectatorInventory spectatorInventory, final boolean force) {
        this.openSpectatorsCache.cache(spectatorInventory, force);
    }
    
    @Deprecated
    protected void cache(final EnderSpectatorInventory spectatorInventory) {
        this.openSpectatorsCache.cache(spectatorInventory);
    }
    
    @Deprecated
    protected void cache(final EnderSpectatorInventory spectatorInventory, final boolean force) {
        this.openSpectatorsCache.cache(spectatorInventory, force);
    }
    
    public CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory inventory) {
        return this.platform.saveInventory(inventory);
    }
    
    public final OpenResponse<MainSpectatorInventoryView> spectateInventory(final Player spectator, final HumanEntity target, final CreationOptions<PlayerInventorySlot> options) {
        final SpectateResponse<MainSpectatorInventory> response = this.mainSpectatorInventory(target, options);
        if (response.isSuccess()) {
            return this.platform.openMainSpectatorInventory(spectator, response.getInventory(), options);
        }
        return OpenResponse.closed(NotOpenedReason.notCreated(response.getReason()));
    }
    
    public final SpectateResponse<MainSpectatorInventory> mainSpectatorInventory(final HumanEntity target) {
        return this.mainSpectatorInventory(target, this.mainInventoryCreationOptions());
    }
    
    public final SpectateResponse<MainSpectatorInventory> mainSpectatorInventory(final HumanEntity target, final CreationOptions<PlayerInventorySlot> options) {
        final Target theTarget = Target.byPlayer(target);
        if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingMainInventorySpectated(theTarget)) {
            return SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(theTarget));
        }
        final MainSpectatorInventory inv = this.platform.spectateInventory(target, options);
        this.openSpectatorsCache.cache(inv);
        return SpectateResponse.succeed(inv);
    }
    
    public final CompletableFuture<OpenResponse<MainSpectatorInventoryView>> spectateInventory(final Player spectator, final String targetName, final CreationOptions<PlayerInventorySlot> options) {
        return this.spectateInventory(spectator, this.mainSpectatorInventory(targetName, options), options);
    }
    
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final String targetName) {
        return this.mainSpectatorInventory(targetName, this.mainInventoryCreationOptions());
    }
    
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final String targetName, final CreationOptions<PlayerInventorySlot> options) {
        Objects.requireNonNull(targetName, "targetName cannot be null!");
        Objects.requireNonNull(options, "options cannot be null!");
        final Player targetPlayer = this.plugin.getServer().getPlayerExact(targetName);
        if (targetPlayer != null) {
            final Target target = Target.byPlayer((HumanEntity)targetPlayer);
            if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingMainInventorySpectated(target)) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
            }
            final MainSpectatorInventory spectatorInventory = this.platform.spectateInventory((HumanEntity)targetPlayer, options);
            final UUID uuid = targetPlayer.getUniqueId();
            this.lookup.cacheNameAndUniqueId(uuid, targetName);
            this.openSpectatorsCache.cache(spectatorInventory);
            return CompletableFuture.completedFuture(SpectateResponse.succeed(spectatorInventory));
        }
        else {
            if (!options.isOfflinePlayerSupported()) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.offlineSupportDisabled()));
            }
            final Target target = Target.byUsername(targetName);
            CompletableFuture<Boolean> isExemptedFuture;
            if (options.canBypassExemptedPlayers()) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else if (this.plugin.getServer().getPluginManager().isPluginEnabled("LuckPerms")) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else {
                final Supplier<Boolean> supplier = () -> this.exempt.isExemptedFromHavingMainInventorySpectated(target);
                final Scheduler scheduler = this.scheduler;
                Objects.requireNonNull(scheduler);
                isExemptedFuture = CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
            }
            final CompletableFuture<Optional<UUID>> uuidFuture = this.fetchUniqueId(targetName);
            final CompletableFuture<Either<NotCreatedReason, UUID>> combinedFuture = isExemptedFuture.thenCompose(isExempted -> {
                if (isExempted) {
                    return CompletableFuture.completedFuture(Either.left(NotCreatedReason.targetHasExemptPermission(target)));
                }
                else {
                    return uuidFuture.thenApply(optionalUuid -> {
                        if (optionalUuid.isPresent()) {
                            return Either.right((Object)optionalUuid.get());
                        }
                        else {
                            return (Either<Object, Object>)Either.left(NotCreatedReason.targetDoesNotExists(target));
                        }
                    });
                }
            });
            final CompletableFuture<SpectateResponse<MainSpectatorInventory>> future = combinedFuture.thenCompose(eitherReasonOrUuid -> {
                if (eitherReasonOrUuid.isRight()) {
                    final UUID uuid2 = eitherReasonOrUuid.getRight();
                    return this.mainSpectatorInventory(uuid2, targetName, options);
                }
                else {
                    final NotCreatedReason reason = eitherReasonOrUuid.getLeft();
                    return (CompletableFuture<SpectateResponse<MainSpectatorInventory>>)CompletableFuture.completedFuture(SpectateResponse.fail(reason));
                }
            });
            this.pendingInventoriesByName.put(targetName, future);
            future.whenComplete((result, error) -> this.pendingInventoriesByName.remove(targetName));
            return future;
        }
    }
    
    public final CompletableFuture<OpenResponse<MainSpectatorInventoryView>> spectateInventory(final Player spectator, final UUID targetId, final String targetName, final CreationOptions<PlayerInventorySlot> options) {
        return this.spectateInventory(spectator, this.mainSpectatorInventory(targetId, targetName, options), options);
    }
    
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final UUID playerId, final String playerName) {
        return this.mainSpectatorInventory(playerId, playerName, this.mainInventoryCreationOptions());
    }
    
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options) {
        Objects.requireNonNull(playerId, "player UUID cannot be null!");
        Objects.requireNonNull(playerName, "player name cannot be null!");
        Objects.requireNonNull(options, "creation options cannot be null!");
        final Target gameProfileTarget = Target.byGameProfile(playerId, playerName);
        final String title = options.getTitle().titleFor(gameProfileTarget);
        final Mirror<PlayerInventorySlot> mirror = options.getMirror();
        final boolean offlineSupport = options.isOfflinePlayerSupported();
        final Player targetPlayer = this.plugin.getServer().getPlayer(playerId);
        if (targetPlayer != null) {
            final Target target = Target.byPlayer((HumanEntity)targetPlayer);
            if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingMainInventorySpectated(target)) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
            }
            final MainSpectatorInventory spectatorInventory = this.spectateInventory((HumanEntity)targetPlayer, title, mirror);
            this.lookup.cacheNameAndUniqueId(playerId, playerName);
            this.openSpectatorsCache.cache(spectatorInventory);
            return CompletableFuture.completedFuture(SpectateResponse.succeed(spectatorInventory));
        }
        else {
            if (!offlineSupport) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.offlineSupportDisabled()));
            }
            final Target target = gameProfileTarget;
            CompletableFuture<Boolean> isExemptedFuture;
            if (options.canBypassExemptedPlayers()) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else {
                final Supplier<Boolean> supplier = () -> this.exempt.isExemptedFromHavingMainInventorySpectated(target);
                final Scheduler scheduler = this.scheduler;
                Objects.requireNonNull(scheduler);
                isExemptedFuture = CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
            }
            final CompletableFuture<Optional<NotCreatedReason>> reasonFuture = isExemptedFuture.thenApply(isExempted -> {
                if (isExempted) {
                    return Optional.of(NotCreatedReason.targetHasExemptPermission(target));
                }
                else {
                    return Optional.empty();
                }
            });
            final CompletableFuture<SpectateResponse<MainSpectatorInventory>> combinedFuture = reasonFuture.thenCompose(maybeReason -> {
                if (maybeReason.isPresent()) {
                    return CompletableFuture.completedFuture(SpectateResponse.fail(maybeReason.get()));
                }
                else {
                    final MainSpectatorInventory alreadyOpen = this.openSpectatorsCache.getMainSpectatorInventory(playerId);
                    if (alreadyOpen != null) {
                        return (CompletableFuture<SpectateResponse<SpectatorInventory>>)CompletableFuture.completedFuture(SpectateResponse.succeed(alreadyOpen));
                    }
                    else {
                        return (CompletableFuture<SpectateResponse<SpectatorInventory>>)this.platform.createOfflineInventory(playerId, playerName, options);
                    }
                }
            });
            final CompletableFuture<SpectateResponse<MainSpectatorInventory>> future = combinedFuture.thenApply(eitherReasonOrInventory -> {
                final OpenSpectatorsCache openSpectatorsCache = this.openSpectatorsCache;
                Objects.requireNonNull(openSpectatorsCache);
                eitherReasonOrInventory.ifSuccess(openSpectatorsCache::cache);
                return eitherReasonOrInventory;
            }).handleAsync((success, error) -> {
                if (error == null) {
                    return success;
                }
                else {
                    return (SpectateResponse)Rethrow.unchecked(error);
                }
            }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
            this.pendingInventoriesByUuid.put(playerId, future);
            future.whenComplete((result, error) -> this.pendingInventoriesByUuid.remove(playerId));
            return future;
        }
    }
    
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory enderChest) {
        return this.platform.saveEnderChest(enderChest);
    }
    
    public final OpenResponse<EnderSpectatorInventoryView> spectateEnderChest(final Player spectator, final HumanEntity target, final CreationOptions<EnderChestSlot> options) {
        final SpectateResponse<EnderSpectatorInventory> response = this.enderSpectatorInventory(target, options);
        if (response.isSuccess()) {
            return this.platform.openEnderSpectatorInventory(spectator, response.getInventory(), options);
        }
        return OpenResponse.closed(NotOpenedReason.notCreated(response.getReason()));
    }
    
    public final SpectateResponse<EnderSpectatorInventory> enderSpectatorInventory(final HumanEntity target) {
        return this.enderSpectatorInventory(target, this.enderInventoryCreationOptions());
    }
    
    public final SpectateResponse<EnderSpectatorInventory> enderSpectatorInventory(final HumanEntity target, final CreationOptions<EnderChestSlot> options) {
        final Target theTarget = Target.byPlayer(target);
        if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingEnderchestSpectated(theTarget)) {
            return SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(theTarget));
        }
        final EnderSpectatorInventory inv = this.platform.spectateEnderChest(target, options);
        this.openSpectatorsCache.cache(inv);
        return SpectateResponse.succeed(inv);
    }
    
    public final CompletableFuture<OpenResponse<EnderSpectatorInventoryView>> spectateEnderChest(final Player spectator, final String targetName, final CreationOptions<EnderChestSlot> options) {
        return this.spectateEnderChest(spectator, this.enderSpectatorInventory(targetName, options), options);
    }
    
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final String targetName) {
        return this.enderSpectatorInventory(targetName, this.enderInventoryCreationOptions());
    }
    
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final String targetName, final CreationOptions<EnderChestSlot> options) {
        Objects.requireNonNull(targetName, "targetName cannot be null!");
        Objects.requireNonNull(options, "options cannot be null!");
        final Player targetPlayer = this.plugin.getServer().getPlayerExact(targetName);
        if (targetPlayer != null) {
            final Target target = Target.byPlayer((HumanEntity)targetPlayer);
            if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingEnderchestSpectated(target)) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
            }
            final EnderSpectatorInventory spectatorInventory = this.platform.spectateEnderChest((HumanEntity)targetPlayer, options);
            final UUID uuid = targetPlayer.getUniqueId();
            this.lookup.cacheNameAndUniqueId(uuid, targetName);
            this.openSpectatorsCache.cache(spectatorInventory);
            return CompletableFuture.completedFuture(SpectateResponse.succeed(spectatorInventory));
        }
        else {
            if (!options.isOfflinePlayerSupported()) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.offlineSupportDisabled()));
            }
            final Target target = Target.byUsername(targetName);
            CompletableFuture<Boolean> isExemptedFuture;
            if (options.canBypassExemptedPlayers()) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else if (this.plugin.getServer().getPluginManager().isPluginEnabled("LuckPerms")) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else {
                final Supplier<Boolean> supplier = () -> this.exempt.isExemptedFromHavingEnderchestSpectated(target);
                final Scheduler scheduler = this.scheduler;
                Objects.requireNonNull(scheduler);
                isExemptedFuture = CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
            }
            final CompletableFuture<Optional<UUID>> uuidFuture = this.fetchUniqueId(targetName);
            final CompletableFuture<Either<NotCreatedReason, UUID>> combinedFuture = isExemptedFuture.thenCompose(isExempted -> {
                if (isExempted) {
                    return CompletableFuture.completedFuture(Either.left(NotCreatedReason.targetHasExemptPermission(target)));
                }
                else {
                    return uuidFuture.thenApply(optionalUuid -> {
                        if (optionalUuid.isPresent()) {
                            return Either.right((Object)optionalUuid.get());
                        }
                        else {
                            return (Either<Object, Object>)Either.left(NotCreatedReason.targetDoesNotExists(target));
                        }
                    });
                }
            });
            final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> future = combinedFuture.thenCompose(eitherReasonOrUuid -> {
                if (eitherReasonOrUuid.isRight()) {
                    final UUID uuid2 = eitherReasonOrUuid.getRight();
                    return this.enderSpectatorInventory(uuid2, targetName, options);
                }
                else {
                    final NotCreatedReason reason = eitherReasonOrUuid.getLeft();
                    return (CompletableFuture<SpectateResponse<EnderSpectatorInventory>>)CompletableFuture.completedFuture(SpectateResponse.fail(reason));
                }
            });
            this.pendingEnderChestsByName.put(targetName, future);
            future.whenComplete((result, error) -> this.pendingEnderChestsByName.remove(targetName));
            return future;
        }
    }
    
    public final CompletableFuture<OpenResponse<EnderSpectatorInventoryView>> spectateEnderChest(final Player spectator, final UUID targetId, final String targetName, final CreationOptions<EnderChestSlot> options) {
        return this.spectateEnderChest(spectator, this.enderSpectatorInventory(targetId, targetName, options), options);
    }
    
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final UUID playerId, final String playerName) {
        return this.enderSpectatorInventory(playerId, playerName, this.enderInventoryCreationOptions());
    }
    
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options) {
        Objects.requireNonNull(playerId, "player UUID cannot be null!");
        Objects.requireNonNull(playerName, "player name cannot be null!");
        Objects.requireNonNull(options, "options cannot be null!");
        final Player targetPlayer = this.plugin.getServer().getPlayer(playerId);
        if (targetPlayer != null) {
            final Target target = Target.byPlayer((HumanEntity)targetPlayer);
            if (!options.canBypassExemptedPlayers() && this.exempt.isExemptedFromHavingEnderchestSpectated(target)) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
            }
            final EnderSpectatorInventory spectatorInventory = this.platform.spectateEnderChest((HumanEntity)targetPlayer, options);
            this.lookup.cacheNameAndUniqueId(playerId, playerName);
            this.openSpectatorsCache.cache(spectatorInventory);
            return CompletableFuture.completedFuture(SpectateResponse.succeed(spectatorInventory));
        }
        else {
            if (!options.isOfflinePlayerSupported()) {
                return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.offlineSupportDisabled()));
            }
            final Target target = Target.byGameProfile(playerId, playerName);
            CompletableFuture<Boolean> isExemptedFuture;
            if (options.canBypassExemptedPlayers()) {
                isExemptedFuture = CompletableFuture.completedFuture(false);
            }
            else {
                final Supplier<Boolean> supplier = () -> this.exempt.isExemptedFromHavingEnderchestSpectated(target);
                final Scheduler scheduler = this.scheduler;
                Objects.requireNonNull(scheduler);
                isExemptedFuture = CompletableFuture.supplyAsync(supplier, scheduler::executeAsync);
            }
            final CompletableFuture<Optional<NotCreatedReason>> reasonFuture = isExemptedFuture.thenApply(isExempted -> {
                if (isExempted) {
                    return Optional.of(NotCreatedReason.targetHasExemptPermission(target));
                }
                else {
                    return Optional.empty();
                }
            });
            final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> combinedFuture = reasonFuture.thenCompose(maybeReason -> {
                if (maybeReason.isPresent()) {
                    return CompletableFuture.completedFuture(SpectateResponse.fail(maybeReason.get()));
                }
                else {
                    final EnderSpectatorInventory alreadyOpen = this.openSpectatorsCache.getEnderSpectatorInventory(playerId);
                    if (alreadyOpen != null) {
                        return (CompletableFuture<SpectateResponse<SpectatorInventory>>)CompletableFuture.completedFuture(SpectateResponse.succeed(alreadyOpen));
                    }
                    else {
                        return (CompletableFuture<SpectateResponse<SpectatorInventory>>)this.platform.createOfflineEnderChest(playerId, playerName, options);
                    }
                }
            });
            final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> future = combinedFuture.thenApply(eitherReasonOrInventory -> {
                final OpenSpectatorsCache openSpectatorsCache = this.openSpectatorsCache;
                Objects.requireNonNull(openSpectatorsCache);
                eitherReasonOrInventory.ifSuccess(openSpectatorsCache::cache);
                return eitherReasonOrInventory;
            }).handleAsync((success, error) -> {
                if (error == null) {
                    return success;
                }
                else {
                    return (SpectateResponse)Rethrow.unchecked(error);
                }
            }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
            this.pendingEnderChestsByUuid.put(playerId, future);
            future.whenComplete((result, error) -> this.pendingEnderChestsByUuid.remove(playerId));
            return future;
        }
    }
    
    private final CompletableFuture<OpenResponse<MainSpectatorInventoryView>> spectateInventory(final Player spectator, final CompletableFuture<SpectateResponse<MainSpectatorInventory>> future, final CreationOptions<PlayerInventorySlot> options) {
        final CompletableFuture<OpenResponse<MainSpectatorInventoryView>> result = new CompletableFuture<OpenResponse<MainSpectatorInventoryView>>();
        future.whenComplete((response, throwable) -> {
            if (throwable == null) {
                if (response.isSuccess()) {
                    try {
                        final OpenResponse<MainSpectatorInventoryView> openResponse = this.platform.openMainSpectatorInventory(spectator, response.getInventory(), options);
                        result.complete(openResponse);
                    }
                    catch (final Throwable ex) {
                        result.completeExceptionally(ex);
                    }
                }
                else {
                    result.complete(OpenResponse.closed(NotOpenedReason.notCreated(response.getReason())));
                }
            }
            else {
                result.completeExceptionally(throwable);
            }
            return;
        });
        return result;
    }
    
    private final CompletableFuture<OpenResponse<EnderSpectatorInventoryView>> spectateEnderChest(final Player spectator, final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> future, final CreationOptions<EnderChestSlot> options) {
        final CompletableFuture<OpenResponse<EnderSpectatorInventoryView>> result = new CompletableFuture<OpenResponse<EnderSpectatorInventoryView>>();
        future.whenComplete((response, throwable) -> {
            if (throwable == null) {
                if (response.isSuccess()) {
                    try {
                        final OpenResponse<EnderSpectatorInventoryView> openResponse = this.platform.openEnderSpectatorInventory(spectator, response.getInventory(), options);
                        result.complete(openResponse);
                    }
                    catch (final Throwable ex) {
                        result.completeExceptionally(ex);
                    }
                }
                else {
                    result.complete(OpenResponse.closed(NotOpenedReason.notCreated(response.getReason())));
                }
            }
            else {
                result.completeExceptionally(throwable);
            }
            return;
        });
        return result;
    }
    
    @Deprecated
    public final void setMainInventoryTitleFactory(final Function<Target, String> titleFactory) {
        this.setMainInventoryTitle(Title.of(titleFactory));
    }
    
    @Deprecated
    public final void setEnderInventoryTitleFactory(final Function<Target, String> titleFactory) {
        this.setEnderInventoryTitle(Title.of(titleFactory));
    }
    
    @Deprecated
    public final CompletableFuture<Void> spectateInventory(final Player spectator, final String targetName, final String title, final boolean offlineSupport, final Mirror<PlayerInventorySlot> mirror) {
        return this.spectateInventory(spectator, targetName, this.mainInventoryCreationOptions(spectator).withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror)).whenComplete((either, throwable) -> handleMainInventoryExceptionsAndNotCreatedReasons(this.plugin, spectator, (OpenResponse<SpectatorInventoryView>)either, throwable, targetName)).thenApply(__ -> null);
    }
    
    @Deprecated
    public final CompletableFuture<Void> spectateInventory(final Player spectator, final UUID targetId, final String targetName, final String title, final boolean offlineSupport, final Mirror<PlayerInventorySlot> mirror) {
        return this.spectateInventory(spectator, targetId, targetName, this.mainInventoryCreationOptions(spectator).withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror)).whenComplete((either, throwable) -> handleMainInventoryExceptionsAndNotCreatedReasons(this.plugin, spectator, (OpenResponse<SpectatorInventoryView>)either, throwable, targetId.toString())).thenApply(__ -> null);
    }
    
    private static <SIV extends SpectatorInventoryView<?>> void handleMainInventoryExceptionsAndNotCreatedReasons(final Plugin plugin, final Player spectator, final OpenResponse<SIV> openResponse, final Throwable throwable, final String targetNameOrUuid) {
        if (throwable == null) {
            if (!openResponse.isOpen()) {
                final NotOpenedReason notOpenedReason = openResponse.getReason();
                if (notOpenedReason instanceof InventoryOpenEventCancelled) {
                    spectator.sendMessage(ChatColor.RED + "Another plugin prevented you from spectating " + targetNameOrUuid + "'s inventory");
                }
                else if (notOpenedReason instanceof InventoryNotCreated) {
                    final NotCreatedReason notCreatedReason = ((InventoryNotCreated)notOpenedReason).getNotCreatedReason();
                    if (notCreatedReason instanceof TargetDoesNotExist) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " does not exist.");
                    }
                    else if (notCreatedReason instanceof UnknownTarget) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " has not logged onto the server yet.");
                    }
                    else if (notCreatedReason instanceof TargetHasExemptPermission) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " is exempted from being spectated.");
                    }
                    else if (notCreatedReason instanceof ImplementationFault) {
                        spectator.sendMessage(ChatColor.RED + "An internal fault occurred when trying to load " + targetNameOrUuid + "'s inventory.");
                    }
                    else if (notCreatedReason instanceof OfflineSupportDisabled) {
                        spectator.sendMessage(ChatColor.RED + "Spectating offline players' inventories is disabled.");
                    }
                    else {
                        spectator.sendMessage(ChatColor.RED + "Could not create " + targetNameOrUuid + "'s inventory for an unknown reason.");
                    }
                }
                else {
                    spectator.sendMessage(ChatColor.RED + "Could not open " + targetNameOrUuid + "'s inventory for an unknown reason.");
                }
            }
        }
        else {
            spectator.sendMessage(ChatColor.RED + "An error occurred while trying to open " + targetNameOrUuid + "'s inventory.");
            plugin.getLogger().log(Level.SEVERE, "Error while trying to create main-inventory spectator inventory", throwable);
        }
    }
    
    @Deprecated
    public final CompletableFuture<Void> spectateEnderChest(final Player spectator, final String targetName, final String title, final boolean offlineSupport, final Mirror<EnderChestSlot> mirror) {
        return this.spectateEnderChest(spectator, targetName, this.enderInventoryCreationOptions(spectator).withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror)).whenComplete((either, throwable) -> handleEnderInventoryExceptionsAndNotCreatedReasons(this.plugin, spectator, (OpenResponse<SpectatorInventoryView>)either, throwable, targetName)).thenApply(__ -> null);
    }
    
    @Deprecated
    public final CompletableFuture<Void> spectateEnderChest(final Player spectator, final UUID targetId, final String targetName, final String title, final boolean offlineSupport, final Mirror<EnderChestSlot> mirror) {
        return this.spectateEnderChest(spectator, targetId, targetName, this.enderInventoryCreationOptions(spectator).withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror)).whenComplete((either, throwable) -> handleEnderInventoryExceptionsAndNotCreatedReasons(this.plugin, spectator, (OpenResponse<SpectatorInventoryView>)either, throwable, targetId.toString())).thenApply(__ -> null);
    }
    
    private static <SIV extends SpectatorInventoryView<?>> void handleEnderInventoryExceptionsAndNotCreatedReasons(final Plugin plugin, final Player spectator, final OpenResponse<SIV> openResponse, final Throwable throwable, final String targetNameOrUuid) {
        if (throwable == null) {
            if (!openResponse.isOpen()) {
                final NotOpenedReason notOpenedReason = openResponse.getReason();
                if (notOpenedReason instanceof InventoryOpenEventCancelled) {
                    spectator.sendMessage(ChatColor.RED + "Another plugin prevented you from spectating " + targetNameOrUuid + "'s ender chest.");
                }
                else if (notOpenedReason instanceof InventoryNotCreated) {
                    final NotCreatedReason reason = ((InventoryNotCreated)notOpenedReason).getNotCreatedReason();
                    if (reason instanceof TargetDoesNotExist) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " does not exist.");
                    }
                    else if (reason instanceof UnknownTarget) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " has not logged onto the server yet.");
                    }
                    else if (reason instanceof TargetHasExemptPermission) {
                        spectator.sendMessage(ChatColor.RED + "Player " + targetNameOrUuid + " is exempted from being spectated.");
                    }
                    else if (reason instanceof ImplementationFault) {
                        spectator.sendMessage(ChatColor.RED + "An internal fault occurred when trying to load " + targetNameOrUuid + "'s enderchest.");
                    }
                    else if (reason instanceof OfflineSupportDisabled) {
                        spectator.sendMessage(ChatColor.RED + "Spectating offline players' enderchests is disabled.");
                    }
                    else {
                        spectator.sendMessage(ChatColor.RED + "Could not create " + targetNameOrUuid + "'s enderchest for an unknown reason.");
                    }
                }
                else {
                    spectator.sendMessage(ChatColor.RED + "Could not open " + targetNameOrUuid + "'s enderchest for an unknown reason.");
                }
            }
        }
        else {
            spectator.sendMessage(ChatColor.RED + "An error occurred while trying to open " + targetNameOrUuid + "'s enderchest.");
            plugin.getLogger().log(Level.SEVERE, "Error while trying to create ender-chest spectator inventory", throwable);
        }
    }
    
    @Deprecated
    public final SpectateResponse<MainSpectatorInventory> mainSpectatorInventory(final HumanEntity target, final String title) {
        return this.mainSpectatorInventory(target, this.mainInventoryCreationOptions().withTitle(title));
    }
    
    @Deprecated
    public final SpectateResponse<MainSpectatorInventory> mainSpectatorInventory(final HumanEntity target, final String title, final Mirror<PlayerInventorySlot> mirror) {
        return this.mainSpectatorInventory(target, this.mainInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final String targetName, final String title) {
        return this.mainSpectatorInventory(targetName, title, this.offlinePlayerSupport);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final String targetName, final String title, final boolean offlineSupport) {
        return this.mainSpectatorInventory(targetName, title, offlineSupport, this.inventoryMirror);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final String targetName, final String title, final boolean offlineSupport, final Mirror<PlayerInventorySlot> mirror) {
        return this.mainSpectatorInventory(targetName, this.mainInventoryCreationOptions().withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror));
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final UUID playerId, final String playerName, final String title) {
        return this.mainSpectatorInventory(playerId, playerName, title, this.offlinePlayerSupport);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final UUID playerId, final String playerName, final String title, final boolean offlineSupport) {
        return this.mainSpectatorInventory(playerId, playerName, title, offlineSupport, this.inventoryMirror);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainSpectatorInventory(final UUID playerId, final String playerName, final String title, final boolean offlineSupport, final Mirror<PlayerInventorySlot> mirror) {
        return this.mainSpectatorInventory(playerId, playerName, CreationOptions.of(this.plugin, Title.of(title), offlineSupport, mirror, this.unknownPlayerSupport, false, LogOptions.empty()));
    }
    
    @Deprecated
    public final SpectateResponse<EnderSpectatorInventory> enderSpectatorInventory(final HumanEntity target, final String title) {
        return this.enderSpectatorInventory(target, this.enderInventoryCreationOptions().withTitle(title));
    }
    
    @Deprecated
    public final SpectateResponse<EnderSpectatorInventory> enderSpectatorInventory(final HumanEntity target, final String title, final Mirror<EnderChestSlot> mirror) {
        return this.enderSpectatorInventory(target, this.enderInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final String targetName, final String title) {
        return this.enderSpectatorInventory(targetName, title, this.offlinePlayerSupport);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final String targetName, final String title, final boolean offlineSupport) {
        return this.enderSpectatorInventory(targetName, title, offlineSupport, this.enderchestMirror);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final String targetName, final String title, final boolean offlineSupport, final Mirror<EnderChestSlot> mirror) {
        return this.enderSpectatorInventory(targetName, this.enderInventoryCreationOptions().withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror));
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final UUID playerId, final String playerName, final String title) {
        return this.enderSpectatorInventory(playerId, playerName, title, this.offlinePlayerSupport);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final UUID playerId, final String playerName, final String title, final boolean offlineSupport) {
        return this.enderSpectatorInventory(playerId, playerName, title, offlineSupport, this.enderchestMirror);
    }
    
    @Deprecated
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderSpectatorInventory(final UUID playerId, final String playerName, final String title, final boolean offlineSupport, final Mirror<EnderChestSlot> mirror) {
        return this.enderSpectatorInventory(playerId, playerName, this.enderInventoryCreationOptions().withTitle(title).withOfflinePlayerSupport(offlineSupport).withMirror(mirror));
    }
    
    @Deprecated
    public final void openMainSpectatorInventory(final Player spectator, final MainSpectatorInventory spectatorInventory, final String title, final Mirror<PlayerInventorySlot> mirror) {
        this.platform.openMainSpectatorInventory(spectator, spectatorInventory, this.mainInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final void openEnderSpectatorInventory(final Player spectator, final EnderSpectatorInventory spectatorInventory, final String title, final Mirror<EnderChestSlot> mirror) {
        this.platform.openEnderSpectatorInventory(spectator, spectatorInventory, this.enderInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final CompletableFuture<Optional<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final String title, final Mirror<EnderChestSlot> mirror) {
        return this.platform.createOfflineEnderChest(playerId, playerName, this.enderInventoryCreationOptions().withTitle(title).withMirror(mirror)).thenApply(response -> response.isSuccess() ? Optional.of((Object)response.getInventory()) : Optional.empty());
    }
    
    @Deprecated
    public final CompletableFuture<Optional<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final String title) {
        return this.platform.createOfflineEnderChest(playerId, playerName, this.enderInventoryCreationOptions().withTitle(title)).thenApply(response -> response.isSuccess() ? Optional.of((Object)response.getInventory()) : Optional.empty());
    }
    
    @Deprecated
    public final EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final String title, final Mirror<EnderChestSlot> mirror) {
        return this.platform.spectateEnderChest(player, this.enderInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final String title) {
        return this.platform.spectateEnderChest(player, this.enderInventoryCreationOptions().withTitle(title));
    }
    
    @Deprecated
    public final CompletableFuture<Optional<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final String title, final Mirror<PlayerInventorySlot> mirror) {
        return this.platform.createOfflineInventory(playerId, playerName, this.mainInventoryCreationOptions().withTitle(title).withMirror(mirror)).thenApply(response -> response.isSuccess() ? Optional.of((Object)response.getInventory()) : Optional.empty());
    }
    
    @Deprecated
    public final CompletableFuture<Optional<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final String title) {
        return this.platform.createOfflineInventory(playerId, playerName, this.mainInventoryCreationOptions().withTitle(title)).thenApply(response -> response.isSuccess() ? Optional.of((Object)response.getInventory()) : Optional.empty());
    }
    
    @Deprecated
    public final MainSpectatorInventory spectateInventory(final HumanEntity player, final String title, final Mirror<PlayerInventorySlot> mirror) {
        return this.platform.spectateInventory(player, this.mainInventoryCreationOptions().withTitle(title).withMirror(mirror));
    }
    
    @Deprecated
    public final MainSpectatorInventory spectateInventory(final HumanEntity player, final String title) {
        return this.platform.spectateInventory(player, this.mainInventoryCreationOptions().withTitle(title));
    }
    
    private final class PlayerListener implements Listener
    {
        @EventHandler(priority = EventPriority.LOW)
        public void onJoin(final PlayerJoinEvent event) {
            final Player player = event.getPlayer();
            final UUID uuid = player.getUniqueId();
            final String userName = player.getName();
            MainSpectatorInventory newInventorySpectator = null;
            EnderSpectatorInventory newEnderSpectator = null;
            final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainInvNameFuture = InvseeAPI.this.pendingInventoriesByName.remove(userName);
            if (mainInvNameFuture != null) {
                mainInvNameFuture.complete(SpectateResponse.succeed(newInventorySpectator = InvseeAPI.this.platform.spectateInventory((HumanEntity)player, InvseeAPI.this.mainInventoryCreationOptions())));
            }
            final CompletableFuture<SpectateResponse<MainSpectatorInventory>> mainInvUuidFuture = InvseeAPI.this.pendingInventoriesByUuid.remove(uuid);
            if (mainInvUuidFuture != null) {
                mainInvUuidFuture.complete(SpectateResponse.succeed((newInventorySpectator != null) ? newInventorySpectator : (newInventorySpectator = InvseeAPI.this.platform.spectateInventory((HumanEntity)player, InvseeAPI.this.mainInventoryCreationOptions()))));
            }
            final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderNameFuture = InvseeAPI.this.pendingEnderChestsByName.remove(userName);
            if (enderNameFuture != null) {
                enderNameFuture.complete(SpectateResponse.succeed(newEnderSpectator = InvseeAPI.this.platform.spectateEnderChest((HumanEntity)player, InvseeAPI.this.enderInventoryCreationOptions())));
            }
            final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> enderUuidFuture = InvseeAPI.this.pendingEnderChestsByUuid.remove(uuid);
            if (enderUuidFuture != null) {
                enderUuidFuture.complete(SpectateResponse.succeed((newEnderSpectator != null) ? newEnderSpectator : (newEnderSpectator = InvseeAPI.this.platform.spectateEnderChest((HumanEntity)player, InvseeAPI.this.enderInventoryCreationOptions()))));
            }
            final MainSpectatorInventory oldMainSpectator = InvseeAPI.this.openSpectatorsCache.getMainSpectatorInventory(uuid);
            final EnderSpectatorInventory oldEnderSpectator = InvseeAPI.this.openSpectatorsCache.getEnderSpectatorInventory(uuid);
            if (oldMainSpectator != null && InvseeAPI.this.transferInvToLivePlayer.test(oldMainSpectator, player)) {
                if (newInventorySpectator == null) {
                    newInventorySpectator = InvseeAPI.this.platform.spectateInventory((HumanEntity)player, InvseeAPI.this.mainInventoryCreationOptions());
                    newInventorySpectator.setContents(oldMainSpectator);
                }
                if (oldMainSpectator instanceof ShallowCopy) {
                    ((ShallowCopy)oldMainSpectator).shallowCopyFrom(newInventorySpectator);
                }
                else {
                    for (final HumanEntity viewer : Compat.listCopy((Collection<HumanEntity>)oldMainSpectator.getViewers())) {
                        viewer.closeInventory();
                        viewer.openInventory((Inventory)newInventorySpectator);
                    }
                    InvseeAPI.this.openSpectatorsCache.cache(newInventorySpectator, true);
                }
            }
            if (oldEnderSpectator != null && InvseeAPI.this.transferEnderToLivePlayer.test(oldEnderSpectator, player)) {
                if (newEnderSpectator == null) {
                    newEnderSpectator = InvseeAPI.this.platform.spectateEnderChest((HumanEntity)player, InvseeAPI.this.enderInventoryCreationOptions());
                    newEnderSpectator.setContents(oldEnderSpectator);
                }
                if (oldEnderSpectator instanceof ShallowCopy) {
                    ((ShallowCopy)oldEnderSpectator).shallowCopyFrom(newEnderSpectator);
                }
                else {
                    for (final HumanEntity viewer : Compat.listCopy((Collection<HumanEntity>)oldEnderSpectator.getViewers())) {
                        viewer.closeInventory();
                        viewer.openInventory((Inventory)newEnderSpectator);
                    }
                    InvseeAPI.this.openSpectatorsCache.cache(newEnderSpectator, true);
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onQuit(final PlayerQuitEvent event) {
            final Player player = event.getPlayer();
            final UUID uuid = player.getUniqueId();
            InvseeAPI.this.lookup.cacheNameAndUniqueId(uuid, player.getName());
        }
    }
    
    private final class InventoryListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR)
        public void onSpectatorClose(final InventoryCloseEvent event) {
            final Inventory inventory = event.getInventory();
            if (inventory instanceof MainSpectatorInventory) {
                final MainSpectatorInventory spectatorInventory = (MainSpectatorInventory)inventory;
                if (event.getPlayer().getServer().getPlayer(spectatorInventory.getSpectatedPlayerId()) == null) {
                    InvseeAPI.this.saveInventory(spectatorInventory).whenComplete((voidResult, throwable) -> {
                        if (throwable != null) {
                            InvseeAPI.this.plugin.getLogger().log(Level.SEVERE, "Error while saving offline inventory", throwable);
                            event.getPlayer().sendMessage(ChatColor.RED + "Something went wrong when trying to save the inventory.");
                        }
                    });
                }
            }
            else if (inventory instanceof EnderSpectatorInventory) {
                final EnderSpectatorInventory spectatorInventory2 = (EnderSpectatorInventory)inventory;
                if (event.getPlayer().getServer().getPlayer(spectatorInventory2.getSpectatedPlayerId()) == null) {
                    InvseeAPI.this.saveEnderChest(spectatorInventory2).whenComplete((voidResult, throwable) -> {
                        if (throwable != null) {
                            InvseeAPI.this.plugin.getLogger().log(Level.SEVERE, "Error while saving offline enderchest", throwable);
                            event.getPlayer().sendMessage(ChatColor.RED + "Something went wrong when trying to save the enderchest.");
                        }
                    });
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onTargetOpen(final InventoryOpenEvent event) {
            final HumanEntity target = event.getPlayer();
            final MainSpectatorInventory spectatorInventory = InvseeAPI.this.openSpectatorsCache.getMainSpectatorInventory(target.getUniqueId());
            if (spectatorInventory instanceof Personal) {
                ((Personal)spectatorInventory).watch(event.getView());
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onTargetClose(final InventoryCloseEvent event) {
            final HumanEntity target = event.getPlayer();
            final MainSpectatorInventory spectatorInventory = InvseeAPI.this.openSpectatorsCache.getMainSpectatorInventory(target.getUniqueId());
            if (spectatorInventory instanceof Personal) {
                ((Personal)spectatorInventory).unwatch();
            }
        }
    }
}
