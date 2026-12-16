// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import java.util.concurrent.Executor;
import me.ebonjaeger.perworldinventory.event.InventoryLoadCompleteEvent;
import java.util.List;
import com.janboerman.invsee.utils.Compat;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.janboerman.invsee.spigot.internal.inventory.Personal;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import java.util.function.Function;
import com.janboerman.invsee.spigot.api.template.Mirror;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import me.ebonjaeger.perworldinventory.data.PlayerProfile;
import org.bukkit.inventory.PlayerInventory;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import java.util.concurrent.atomic.AtomicBoolean;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.Optional;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import me.ebonjaeger.perworldinventory.Group;
import org.bukkit.Location;
import org.bukkit.GameMode;
import org.bukkit.World;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.Listener;
import org.bukkit.entity.HumanEntity;
import java.util.Objects;
import java.util.HashMap;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import me.ebonjaeger.perworldinventory.data.ProfileKey;
import java.util.Map;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import com.janboerman.invsee.spigot.api.InvseeAPI;

public class PerWorldInventorySeeApi extends InvseeAPI implements InvseePlatform
{
    private final InvseePlatform wrapped;
    private final PerWorldInventoryHook pwiHook;
    private final Map<ProfileKey, MainSpectatorInventory> inventories;
    private final Map<MainSpectatorInventory, ProfileKey> inventoryKeys;
    private final Map<ProfileKey, EnderSpectatorInventory> enderchests;
    private final Map<EnderSpectatorInventory, ProfileKey> enderchestKeys;
    private PwiEventListener pwiEventListener;
    private TiedInventoryListener tiedInventoryListener;
    private TiedPlayerListener tiedPlayerListener;
    private final OpenSpectatorsCache cache;
    private final Scheduler scheduler;
    
    public PerWorldInventorySeeApi(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cachedInventories, final InvseePlatform wrapped, final PerWorldInventoryHook pwiHook) {
        super(plugin, null, lookup, scheduler, cachedInventories);
        this.inventories = new HashMap<ProfileKey, MainSpectatorInventory>();
        this.inventoryKeys = new HashMap<MainSpectatorInventory, ProfileKey>();
        this.enderchests = new HashMap<ProfileKey, EnderSpectatorInventory>();
        this.enderchestKeys = new HashMap<EnderSpectatorInventory, ProfileKey>();
        this.wrapped = Objects.requireNonNull(wrapped);
        this.pwiHook = Objects.requireNonNull(pwiHook);
        this.cache = Objects.requireNonNull(cachedInventories);
        this.scheduler = Objects.requireNonNull(scheduler);
        this.setMainInventoryTransferPredicate((spectatorInventory, player) -> {
            if (!pwiHook.pwiManagedInventories()) {
                return true;
            }
            else {
                final ProfileKey profileKey = this.inventoryKeys.get(spectatorInventory);
                return profileKey == null || pwiHook.isMatchedByProfile((HumanEntity)player, profileKey);
            }
        });
        this.setEnderChestTransferPredicate((spectatorInventory, player) -> {
            if (!pwiHook.pwiManagedEnderChests()) {
                return true;
            }
            else {
                final ProfileKey profileKey2 = this.enderchestKeys.get(spectatorInventory);
                return profileKey2 == null || pwiHook.isMatchedByProfile((HumanEntity)player, profileKey2);
            }
        });
    }
    
    @Override
    protected InvseePlatform getPlatform() {
        return this;
    }
    
    @Override
    public void registerListeners() {
        super.registerListeners();
        final PluginManager pluginManager = this.plugin.getServer().getPluginManager();
        pluginManager.registerEvents((Listener)(this.pwiEventListener = new PwiEventListener()), this.plugin);
        pluginManager.registerEvents((Listener)(this.tiedInventoryListener = new TiedInventoryListener()), this.plugin);
        pluginManager.registerEvents((Listener)(this.tiedPlayerListener = new TiedPlayerListener()), this.plugin);
    }
    
    @Override
    public void unregisterListeners() {
        HandlerList.unregisterAll((Listener)this.pwiEventListener);
        HandlerList.unregisterAll((Listener)this.tiedInventoryListener);
        HandlerList.unregisterAll((Listener)this.tiedPlayerListener);
        super.unregisterListeners();
    }
    
    public PerWorldInventoryHook getHook() {
        return this.pwiHook;
    }
    
    @Override
    public OpenResponse<MainSpectatorInventoryView> openMainSpectatorInventory(final Player spectator, final MainSpectatorInventory spectatorInventory, final CreationOptions<PlayerInventorySlot> options) {
        return this.wrapped.openMainSpectatorInventory(spectator, spectatorInventory, options);
    }
    
    @Override
    public MainSpectatorInventory spectateInventory(final HumanEntity player, final CreationOptions<PlayerInventorySlot> options) {
        return this.wrapped.spectateInventory(player, options);
    }
    
    public MainSpectatorInventory spectateInventory(final HumanEntity player, final CreationOptions<PlayerInventorySlot> options, final ProfileKey profileKey) {
        final MainSpectatorInventory spectatorInv = this.spectateInventory(player, options);
        this.inventories.put(profileKey, spectatorInv);
        this.inventoryKeys.put(spectatorInv, profileKey);
        return spectatorInv;
    }
    
    public final CompletableFuture<SpectateResponse<MainSpectatorInventory>> spectateInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options, final ProfileId profileId) {
        final Player player = this.plugin.getServer().getPlayer(playerId);
        final ProfileKey profileKey = profileId.profileKey;
        if (player != null && this.getHook().isMatchedByProfile((HumanEntity)player, profileKey)) {
            return CompletableFuture.completedFuture(SpectateResponse.succeed(this.spectateInventory((HumanEntity)player, options, profileKey)));
        }
        return this.createOfflineInventory(playerId, playerName, options, profileKey);
    }
    
    @Override
    public CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options) {
        final Location logoutLocation = this.pwiHook.getDataSource().getLogout((Player)new FakePlayer(playerId, playerName, this.plugin.getServer()));
        final World world = (logoutLocation != null) ? logoutLocation.getWorld() : this.plugin.getServer().getWorlds().get(0);
        final Group group = this.pwiHook.getGroupForWorld(world.getName());
        final ProfileKey profileKey = new ProfileKey(playerId, group, GameMode.SURVIVAL);
        return this.createOfflineInventory(playerId, playerName, options, profileKey, false);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory inventory) {
        ProfileKey profileKey = this.inventoryKeys.get(inventory);
        boolean saveVanilla = false;
        Location location = null;
        final Player target = this.plugin.getServer().getPlayer(inventory.getSpectatedPlayerId());
        if (target != null) {
            location = target.getLocation();
        }
        if (location == null) {
            location = this.pwiHook.getDataSource().getLogout((Player)new FakePlayer(inventory.getSpectatedPlayerId(), inventory.getSpectatedPlayerName(), this.plugin.getServer()));
        }
        final World logoutWorld = (location != null) ? location.getWorld() : this.plugin.getServer().getWorlds().get(0);
        assert logoutWorld != null;
        if (profileKey == null) {
            saveVanilla = true;
            profileKey = new ProfileKey(inventory.getSpectatedPlayerId(), this.pwiHook.getGroupForWorld(logoutWorld.getName()), GameMode.SURVIVAL);
        }
        else if (!this.pwiHook.pwiLoadDataOnJoin() && profileKey.getGroup().containsWorld(logoutWorld.getName())) {
            saveVanilla = true;
        }
        return this.saveInventory(inventory, profileKey, saveVanilla);
    }
    
    @Override
    public OpenResponse<EnderSpectatorInventoryView> openEnderSpectatorInventory(final Player spectator, final EnderSpectatorInventory spectatorInventory, final CreationOptions<EnderChestSlot> options) {
        return this.wrapped.openEnderSpectatorInventory(spectator, spectatorInventory, options);
    }
    
    @Override
    public EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final CreationOptions<EnderChestSlot> options) {
        return this.wrapped.spectateEnderChest(player, options);
    }
    
    public EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final CreationOptions<EnderChestSlot> options, final ProfileKey profileKey) {
        final EnderSpectatorInventory spectatorInv = this.spectateEnderChest(player, options);
        this.enderchests.put(profileKey, spectatorInv);
        this.enderchestKeys.put(spectatorInv, profileKey);
        return spectatorInv;
    }
    
    public final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> spectateEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options, final ProfileId profileId) {
        final Player player = this.plugin.getServer().getPlayer(playerId);
        final ProfileKey profileKey = profileId.profileKey;
        if (player != null && this.pwiHook.isMatchedByProfile((HumanEntity)player, profileKey)) {
            return CompletableFuture.completedFuture(SpectateResponse.succeed(this.spectateEnderChest((HumanEntity)player, options, profileKey)));
        }
        return this.createOfflineEnderChest(playerId, playerName, options, profileKey);
    }
    
    @Override
    public CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options) {
        final Optional<EnderSpectatorInventory> cached = Optional.ofNullable(this.cache.getEnderSpectatorInventory(playerId));
        if (cached.isPresent()) {
            return CompletableFuture.completedFuture(SpectateResponse.succeed(cached.get()));
        }
        final Location logoutLocation = this.pwiHook.getDataSource().getLogout((Player)new FakePlayer(playerId, playerName, this.plugin.getServer()));
        final World world = (logoutLocation != null) ? logoutLocation.getWorld() : this.plugin.getServer().getWorlds().get(0);
        final Group group = this.pwiHook.getGroupForWorld(world.getName());
        final ProfileKey profileKey = new ProfileKey(playerId, group, GameMode.SURVIVAL);
        return this.createOfflineEnderChest(playerId, playerName, options, profileKey, false);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory enderChest) {
        ProfileKey profileKey = this.inventoryKeys.get(enderChest);
        boolean saveVanilla = false;
        Location location = null;
        final Player player = this.plugin.getServer().getPlayer(enderChest.getSpectatedPlayerId());
        if (player != null) {
            location = player.getLocation();
        }
        if (location == null) {
            location = this.pwiHook.getDataSource().getLogout((Player)new FakePlayer(enderChest.getSpectatedPlayerId(), enderChest.getSpectatedPlayerName(), this.plugin.getServer()));
        }
        final World logoutWorld = (location != null) ? location.getWorld() : this.plugin.getServer().getWorlds().get(0);
        if (profileKey == null) {
            saveVanilla = true;
            profileKey = new ProfileKey(enderChest.getSpectatedPlayerId(), this.pwiHook.getGroupForWorld(logoutWorld.getName()), GameMode.SURVIVAL);
        }
        else if (!this.pwiHook.pwiLoadDataOnJoin() && profileKey.getGroup().containsWorld(logoutWorld.getName())) {
            saveVanilla = true;
        }
        return this.saveEnderChest(enderChest, profileKey, saveVanilla);
    }
    
    public CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options, final ProfileKey profileKey) {
        return this.createOfflineInventory(playerId, playerName, options, profileKey, this.pwiHook.isGroupManagedByPWI(profileKey.getGroup()));
    }
    
    private CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options, final ProfileKey profileKey, final boolean tieToProfile) {
        final Target target = Target.byGameProfile(playerId, playerName);
        if (profileKey.getGroup().getWorlds().stream().anyMatch(world -> this.exempt.isExemptedFromHavingMainInventorySpectated(target, world))) {
            return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
        }
        final CompletableFuture<SpectateResponse<MainSpectatorInventory>> fromVanillaStorageOfflineInv = this.wrapped.createOfflineInventory(playerId, playerName, options);
        if (!this.pwiHook.pwiManagedInventories()) {
            return fromVanillaStorageOfflineInv;
        }
        final FakePlayer player = new FakePlayer(playerId, playerName, this.plugin.getServer());
        final PlayerInventory playerInv = player.getInventory();
        final AtomicBoolean loadFromPWI = new AtomicBoolean(true);
        final Location location = this.pwiHook.getDataSource().getLogout((Player)player);
        final World logoutWorld = (location != null) ? location.getWorld() : this.plugin.getServer().getWorlds().get(0);
        if (!this.pwiHook.pwiLoadDataOnJoin() && profileKey.getGroup().containsWorld(logoutWorld.getName())) {
            loadFromPWI.set(false);
        }
        return fromVanillaStorageOfflineInv.thenApplyAsync(optionalSpectatorInv -> {
            optionalSpectatorInv.ifSuccess(spectatorInv -> {
                playerInv.setStorageContents(spectatorInv.getStorageContents());
                playerInv.setArmorContents(spectatorInv.getArmourContents());
                playerInv.setExtraContents(spectatorInv.getOffHandContents());
                player.setItemOnCursor(spectatorInv.getCursorContents());
                if (loadFromPWI.get()) {
                    final PlayerProfile profile = this.pwiHook.getOrCreateProfile((Player)player, profileKey);
                    spectatorInv.setStorageContents(Arrays.copyOf(profile.getInventory(), 36));
                    spectatorInv.setArmourContents(Arrays.copyOfRange(profile.getInventory(), 36, 40));
                    spectatorInv.setOffHandContents(Arrays.copyOfRange(profile.getInventory(), 40, 41));
                }
                if (tieToProfile) {
                    this.inventoryKeys.put(spectatorInv, profileKey);
                    this.inventories.put(profileKey, spectatorInv);
                }
                return;
            });
            return optionalSpectatorInv;
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    public CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory inventory, final ProfileKey profileKey, final boolean saveVanilla) {
        if (!this.pwiHook.pwiManagedInventories()) {
            return this.wrapped.saveInventory(inventory);
        }
        Player player = this.plugin.getServer().getPlayer(inventory.getSpectatedPlayerId());
        if (player == null) {
            player = (Player)new FakePlayer(inventory.getSpectatedPlayerId(), inventory.getSpectatedPlayerName(), this.plugin.getServer());
        }
        final PlayerInventory playerInv = player.getInventory();
        playerInv.setStorageContents(inventory.getStorageContents());
        playerInv.setArmorContents(inventory.getArmourContents());
        playerInv.setItemInOffHand(inventory.getOffHandContents()[0]);
        player.setItemOnCursor(inventory.getCursorContents());
        final PlayerProfile profile = this.pwiHook.getOrCreateProfile(player, profileKey);
        final ItemStack[] profileArmour = inventory.getArmourContents();
        final ItemStack[] profileInventory = new ItemStack[41];
        System.arraycopy(inventory.getStorageContents(), 0, profileInventory, 0, 36);
        System.arraycopy(inventory.getArmourContents(), 0, profileInventory, 36, 4);
        System.arraycopy(inventory.getOffHandContents(), 0, profileInventory, 40, 1);
        final PlayerProfile updatedProfile = profile.copy(profileArmour, profile.getEnderChest(), profileInventory, profile.getAllowFlight(), profile.getDisplayName(), profile.getExhaustion(), profile.getExperience(), profile.isFlying(), profile.getFoodLevel(), profile.getMaxHealth(), profile.getHealth(), profile.getGameMode(), profile.getLevel(), profile.getSaturation(), profile.getPotionEffects(), profile.getFallDistance(), profile.getFireTicks(), profile.getMaximumAir(), profile.getRemainingAir(), profile.getBalance());
        this.pwiHook.getProfileCache().put((Object)profileKey, (Object)updatedProfile);
        final Runnable runnable = () -> this.pwiHook.getDataSource().savePlayer(profileKey, updatedProfile);
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        CompletableFuture<Void> saveTask = CompletableFuture.runAsync(runnable, scheduler::executeAsync);
        CompletableFuture<SaveResponse> vanillaTask;
        if (saveVanilla) {
            vanillaTask = this.wrapped.saveInventory(inventory);
            saveTask = CompletableFuture.allOf(saveTask, vanillaTask);
        }
        else {
            vanillaTask = null;
        }
        return saveTask.thenApply(_void -> (vanillaTask == null) ? SaveResponse.saved(inventory) : vanillaTask.join());
    }
    
    public CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options, final ProfileKey profileKey) {
        return this.createOfflineEnderChest(playerId, playerName, options, profileKey, this.pwiHook.isGroupManagedByPWI(profileKey.getGroup()));
    }
    
    private CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options, final ProfileKey profileKey, final boolean tieToProfile) {
        final Target target = Target.byGameProfile(playerId, playerName);
        if (profileKey.getGroup().getWorlds().stream().anyMatch(world -> this.exempt.isExemptedFromHavingEnderchestSpectated(target, world))) {
            return CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetHasExemptPermission(target)));
        }
        final CompletableFuture<SpectateResponse<EnderSpectatorInventory>> nonPwiEnderSpectatorFuture = this.wrapped.createOfflineEnderChest(playerId, playerName, options);
        if (!this.pwiHook.pwiManagedEnderChests()) {
            return nonPwiEnderSpectatorFuture;
        }
        final FakePlayer player = new FakePlayer(playerId, playerName, this.plugin.getServer());
        final Inventory enderInv = player.getEnderChest();
        final AtomicBoolean loadFromPWI = new AtomicBoolean(true);
        final Location location = this.pwiHook.getDataSource().getLogout((Player)player);
        final World logoutWorld = (location != null) ? location.getWorld() : this.plugin.getServer().getWorlds().get(0);
        if (!this.pwiHook.pwiLoadDataOnJoin() && profileKey.getGroup().containsWorld(logoutWorld.getName())) {
            loadFromPWI.set(false);
        }
        return nonPwiEnderSpectatorFuture.thenApplyAsync(optionalSpectatorInv -> {
            optionalSpectatorInv.ifSuccess(spectatorInv -> {
                enderInv.setStorageContents(spectatorInv.getStorageContents());
                if (loadFromPWI.get()) {
                    final PlayerProfile profile = this.pwiHook.getOrCreateProfile((Player)player, profileKey);
                    spectatorInv.setStorageContents(profile.getEnderChest());
                }
                if (tieToProfile) {
                    this.enderchestKeys.put(spectatorInv, profileKey);
                    this.enderchests.put(profileKey, spectatorInv);
                }
                return;
            });
            return optionalSpectatorInv;
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory enderChest, final ProfileKey profileKey, final boolean saveVanilla) {
        if (!this.pwiHook.pwiManagedEnderChests()) {
            return this.wrapped.saveEnderChest(enderChest);
        }
        final FakePlayer fakePlayer = new FakePlayer(enderChest.getSpectatedPlayerId(), enderChest.getSpectatedPlayerName(), this.plugin.getServer());
        final Inventory playerEC = fakePlayer.getEnderChest();
        playerEC.setStorageContents(enderChest.getStorageContents());
        final PlayerProfile profile = this.pwiHook.getOrCreateProfile((Player)fakePlayer, profileKey);
        final ItemStack[] profileEnderChest = enderChest.getStorageContents();
        final PlayerProfile updatedProfile = profile.copy(profile.getArmor(), profileEnderChest, profile.getInventory(), profile.getAllowFlight(), profile.getDisplayName(), profile.getExhaustion(), profile.getExperience(), profile.isFlying(), profile.getFoodLevel(), profile.getMaxHealth(), profile.getHealth(), profile.getGameMode(), profile.getLevel(), profile.getSaturation(), profile.getPotionEffects(), profile.getFallDistance(), profile.getFireTicks(), profile.getMaximumAir(), profile.getRemainingAir(), profile.getBalance());
        this.pwiHook.getProfileCache().put((Object)profileKey, (Object)updatedProfile);
        final Runnable runnable = () -> this.pwiHook.getDataSource().savePlayer(profileKey, updatedProfile);
        final Scheduler scheduler = this.scheduler;
        Objects.requireNonNull(scheduler);
        CompletableFuture<Void> saveTask = CompletableFuture.runAsync(runnable, scheduler::executeAsync);
        CompletableFuture<SaveResponse> vanillaTask;
        if (saveVanilla) {
            vanillaTask = this.wrapped.saveEnderChest(enderChest);
            saveTask = CompletableFuture.allOf(saveTask, vanillaTask);
        }
        else {
            vanillaTask = null;
        }
        return saveTask.thenApply(_void -> (vanillaTask == null) ? SaveResponse.saved(enderChest) : vanillaTask.join());
    }
    
    private <Slot, S extends SpectatorInventory<Slot>> Optional<S> asLiveInventory(final S snapshotInventory, final boolean transferToLiveInventory) {
        assert this.plugin.getServer().isPrimaryThread() : "can't call asLiveInventory asynchronously";
        final Player player = this.plugin.getServer().getPlayer(snapshotInventory.getSpectatedPlayerId());
        if (player == null) {
            return Optional.empty();
        }
        final String title = snapshotInventory.getTitle();
        S live = null;
        if (snapshotInventory instanceof MainSpectatorInventory) {
            final Mirror<PlayerInventorySlot> mirror = ((SpectatorInventory<PlayerInventorySlot>)snapshotInventory).getMirror();
            live = (S)this.spectateInventory((HumanEntity)player, title, mirror);
        }
        else {
            if (!(snapshotInventory instanceof EnderSpectatorInventory)) {
                throw new RuntimeException("Unreachable");
            }
            final Mirror<EnderChestSlot> mirror2 = ((SpectatorInventory<EnderChestSlot>)snapshotInventory).getMirror();
            live = (S)this.spectateEnderChest((HumanEntity)player, title, mirror2);
        }
        if (transferToLiveInventory) {
            live.setContents(snapshotInventory.getContents());
        }
        return Optional.of(live);
    }
    
    private <S extends SpectatorInventory> CompletableFuture<Optional<S>> asSnapShotInventory(final S liveSpectatorInventory) {
        assert this.plugin.getServer().isPrimaryThread() : "can't call asSnapShotInventory asynchronously";
        final UUID id = liveSpectatorInventory.getSpectatedPlayerId();
        final String name = liveSpectatorInventory.getSpectatedPlayerName();
        final Player player = this.plugin.getServer().getPlayer(id);
        if (player == null) {
            return CompletableFuture.completedFuture(Optional.of(liveSpectatorInventory));
        }
        ProfileKey profileKey = this.inventoryKeys.get(liveSpectatorInventory);
        if (profileKey != null && !this.pwiHook.isMatchedByProfile((HumanEntity)player, profileKey)) {
            return CompletableFuture.completedFuture(Optional.of(liveSpectatorInventory));
        }
        if (profileKey == null) {
            profileKey = this.pwiHook.getActiveProfileKey((HumanEntity)player);
        }
        final Target target = Target.byPlayer((HumanEntity)player);
        final String title = liveSpectatorInventory.getTitle();
        if (liveSpectatorInventory instanceof MainSpectatorInventory) {
            final MainSpectatorInventory liveSpectator = (MainSpectatorInventory)liveSpectatorInventory;
            final Mirror<PlayerInventorySlot> mirror = liveSpectator.getMirror();
            final CreationOptions<PlayerInventorySlot> options = CreationOptions.defaultMainInventory().withTitle(title).withMirror(mirror);
            return this.createOfflineInventory(id, name, options, profileKey).thenApplyAsync((Function<? super SpectateResponse<MainSpectatorInventory>, ? extends Optional<S>>)Function.identity(), runnable -> this.scheduler.executeSyncPlayer(id, runnable, null));
        }
        if (liveSpectatorInventory instanceof EnderSpectatorInventory) {
            final EnderSpectatorInventory liveSpectator2 = (EnderSpectatorInventory)liveSpectatorInventory;
            final Mirror<EnderChestSlot> mirror2 = liveSpectator2.getMirror();
            final CreationOptions<EnderChestSlot> options2 = CreationOptions.defaultEnderInventory().withTitle(title).withMirror(mirror2);
            return this.createOfflineEnderChest(id, name, options2, profileKey).thenApplyAsync((Function<? super SpectateResponse<EnderSpectatorInventory>, ? extends Optional<S>>)Function.identity(), runnable -> this.scheduler.executeSyncPlayer(id, runnable, null));
        }
        assert false : "Unreachable: liveSpectatorInventory is neither a MainSpectatorInventory nor EnderSpectatorInventory";
        return CompletedEmpty.the();
    }
    
    private final class TiedPlayerListener implements Listener
    {
        @EventHandler
        public void onTargetQuit(final PlayerQuitEvent event) {
            final Player player = event.getPlayer();
            final ProfileKey key = PerWorldInventorySeeApi.this.pwiHook.getActiveProfileKey((HumanEntity)player);
            final MainSpectatorInventory mainSpectator = PerWorldInventorySeeApi.this.inventories.get(key);
            if (mainSpectator != null && mainSpectator.getViewers().isEmpty()) {
                PerWorldInventorySeeApi.this.inventories.remove(key);
                PerWorldInventorySeeApi.this.inventoryKeys.remove(mainSpectator, key);
            }
            final EnderSpectatorInventory enderSpectator = PerWorldInventorySeeApi.this.enderchests.get(key);
            if (enderSpectator != null && enderSpectator.getViewers().isEmpty()) {
                PerWorldInventorySeeApi.this.enderchests.remove(key);
                PerWorldInventorySeeApi.this.enderchestKeys.remove(enderSpectator, key);
            }
        }
    }
    
    private final class TiedInventoryListener implements Listener
    {
        @EventHandler
        public void onSpectatorClose(final InventoryCloseEvent event) {
            final Inventory inventory = event.getInventory();
            if (inventory instanceof MainSpectatorInventory) {
                final MainSpectatorInventory main = (MainSpectatorInventory)inventory;
                final ProfileKey key = PerWorldInventorySeeApi.this.inventoryKeys.get(main);
                if (key != null) {
                    PerWorldInventorySeeApi.this.scheduler.executeLaterGlobal(() -> {
                        if (main.getViewers().isEmpty()) {
                            PerWorldInventorySeeApi.this.inventories.remove(key, main);
                            PerWorldInventorySeeApi.this.inventoryKeys.remove(main, key);
                        }
                    }, 100L);
                }
            }
            else if (inventory instanceof EnderSpectatorInventory) {
                final EnderSpectatorInventory ender = (EnderSpectatorInventory)inventory;
                final ProfileKey key = PerWorldInventorySeeApi.this.enderchestKeys.get(ender);
                if (key != null) {
                    PerWorldInventorySeeApi.this.scheduler.executeLaterGlobal(() -> {
                        if (ender.getViewers().isEmpty()) {
                            PerWorldInventorySeeApi.this.enderchests.remove(key, ender);
                            PerWorldInventorySeeApi.this.enderchestKeys.remove(ender, key);
                        }
                    }, 100L);
                }
            }
        }
        
        @EventHandler
        public void onTargetInventoryOpen(final InventoryOpenEvent event) {
            final HumanEntity player = event.getPlayer();
            final ProfileKey activeProfileKey = PerWorldInventorySeeApi.this.pwiHook.getActiveProfileKey(player);
            final MainSpectatorInventory mainSpectator = PerWorldInventorySeeApi.this.inventories.get(activeProfileKey);
            if (mainSpectator instanceof Personal) {
                ((Personal)mainSpectator).watch(event.getView());
            }
            final MainSpectatorInventory spectator = PerWorldInventorySeeApi.this.cache.getMainSpectatorInventory(player.getUniqueId());
            if (spectator instanceof Personal) {
                ((Personal)spectator).watch(event.getView());
            }
        }
        
        @EventHandler
        public void onTargetInventoryClose(final InventoryCloseEvent event) {
            final HumanEntity player = event.getPlayer();
            final ProfileKey activeProfileKey = PerWorldInventorySeeApi.this.pwiHook.getActiveProfileKey(player);
            final MainSpectatorInventory mainSpectator = PerWorldInventorySeeApi.this.inventories.get(activeProfileKey);
            if (mainSpectator instanceof Personal) {
                ((Personal)mainSpectator).unwatch();
            }
            final MainSpectatorInventory spectator = PerWorldInventorySeeApi.this.cache.getMainSpectatorInventory(player.getUniqueId());
            if (spectator instanceof Personal) {
                ((Personal)spectator).unwatch();
            }
        }
    }
    
    private final class PwiEventListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onTeleport(final PlayerTeleportEvent event) {
            if (PerWorldInventorySeeApi.this.pwiHook.bypassesWorldChange(event.getPlayer())) {
                return;
            }
            final World from = event.getFrom().getWorld();
            assert from != null;
            final World to = event.getTo().getWorld();
            assert to != null;
            if (!from.equals((Object)to) && !PerWorldInventorySeeApi.this.pwiHook.worldsShareInventory(from.toString(), to.toString())) {
                this.giveSnapshotInventoryToSpectators(PerWorldInventorySeeApi.this.pwiHook.getActiveProfileKey((HumanEntity)event.getPlayer()));
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onGameModeChange(final PlayerGameModeChangeEvent event) {
            if (PerWorldInventorySeeApi.this.pwiHook.bypassesGameModeChange(event.getPlayer())) {
                return;
            }
            if (PerWorldInventorySeeApi.this.pwiHook.pwiInventoriesPerGameMode()) {
                this.giveSnapshotInventoryToSpectators(PerWorldInventorySeeApi.this.pwiHook.getActiveProfileKey((HumanEntity)event.getPlayer()));
            }
        }
        
        private void giveSnapshotInventoryToSpectators(final ProfileKey oldProfileKey) {
            final MainSpectatorInventory mainSpectator = PerWorldInventorySeeApi.this.inventories.get(oldProfileKey);
            final EnderSpectatorInventory enderSpectator = PerWorldInventorySeeApi.this.enderchests.get(oldProfileKey);
            if (mainSpectator != null) {
                final List<HumanEntity> viewers = new ArrayList<HumanEntity>(mainSpectator.getViewers());
                final ItemStack[] contents = mainSpectator.getContents();
                viewers.forEach(HumanEntity::closeInventory);
                final CompletableFuture<Optional<MainSpectatorInventory>> snapshotFuture = (CompletableFuture<Optional<MainSpectatorInventory>>)PerWorldInventorySeeApi.this.asSnapShotInventory(mainSpectator);
                snapshotFuture.thenAccept(optional -> Compat.ifPresentOrElse((Optional<Object>)optional, newSpectatorInventory -> {
                    PerWorldInventorySeeApi.this.inventories.put(oldProfileKey, newSpectatorInventory);
                    PerWorldInventorySeeApi.this.inventoryKeys.put(newSpectatorInventory, oldProfileKey);
                    newSpectatorInventory.setContents(contents);
                    viewers.forEach(v -> v.openInventory((Inventory)newSpectatorInventory));
                }, () -> PerWorldInventorySeeApi.this.inventories.remove(oldProfileKey)));
            }
            if (enderSpectator != null) {
                final List<HumanEntity> viewers = new ArrayList<HumanEntity>(enderSpectator.getViewers());
                final ItemStack[] contents = enderSpectator.getContents();
                final CompletableFuture<Optional<EnderSpectatorInventory>> snapshotFuture2 = (CompletableFuture<Optional<EnderSpectatorInventory>>)PerWorldInventorySeeApi.this.asSnapShotInventory(enderSpectator);
                snapshotFuture2.thenAccept(optional -> Compat.ifPresentOrElse((Optional<Object>)optional, newSpectatorInventory -> {
                    PerWorldInventorySeeApi.this.enderchests.put(oldProfileKey, newSpectatorInventory);
                    PerWorldInventorySeeApi.this.enderchestKeys.put(newSpectatorInventory, oldProfileKey);
                    newSpectatorInventory.setContents(contents);
                    viewers.forEach(v -> v.openInventory((Inventory)newSpectatorInventory));
                }, () -> PerWorldInventorySeeApi.this.enderchests.remove(oldProfileKey)));
            }
        }
        
        @EventHandler
        public void onPwiLoadComplete(final InventoryLoadCompleteEvent event) {
            final ProfileKey newProfileKey = new ProfileKey(event.getPlayer().getUniqueId(), event.getGroup(), event.getGameMode());
            this.giveLiveInventoryToSpectators(newProfileKey);
        }
        
        private void giveLiveInventoryToSpectators(final ProfileKey newProfileKey) {
            final MainSpectatorInventory mainSpectator = PerWorldInventorySeeApi.this.inventories.get(newProfileKey);
            final EnderSpectatorInventory enderSpectator = PerWorldInventorySeeApi.this.enderchests.get(newProfileKey);
            if (mainSpectator != null) {
                final List<HumanEntity> viewers = new ArrayList<HumanEntity>(mainSpectator.getViewers());
                final ItemStack[] contents = mainSpectator.getContents();
                viewers.forEach(HumanEntity::closeInventory);
                final Executor executor = runnable -> PerWorldInventorySeeApi.this.scheduler.executeSyncPlayer(newProfileKey.getUuid(), runnable, null);
                executor.execute(() -> {
                    final Optional<MainSpectatorInventory> liveFuture = (Optional<MainSpectatorInventory>)PerWorldInventorySeeApi.this.asLiveInventory(mainSpectator, false);
                    Compat.ifPresentOrElse(liveFuture, liveSpectator -> {
                        PerWorldInventorySeeApi.this.inventories.put(newProfileKey, liveSpectator);
                        PerWorldInventorySeeApi.this.inventoryKeys.put(liveSpectator, newProfileKey);
                        liveSpectator.setContents(contents);
                        viewers.forEach(v -> v.openInventory((Inventory)liveSpectator));
                    }, () -> PerWorldInventorySeeApi.this.inventories.remove(newProfileKey));
                    return;
                });
            }
            if (enderSpectator != null) {
                final List<HumanEntity> viewers = new ArrayList<HumanEntity>(enderSpectator.getViewers());
                final ItemStack[] contents = enderSpectator.getContents();
                viewers.forEach(HumanEntity::closeInventory);
                final Executor executor = runnable -> PerWorldInventorySeeApi.this.scheduler.executeSyncPlayer(newProfileKey.getUuid(), runnable, null);
                executor.execute(() -> {
                    final Optional<EnderSpectatorInventory> liveFuture2 = (Optional<EnderSpectatorInventory>)PerWorldInventorySeeApi.this.asLiveInventory(enderSpectator, false);
                    Compat.ifPresentOrElse(liveFuture2, liveSpectator -> {
                        PerWorldInventorySeeApi.this.enderchests.put(newProfileKey, liveSpectator);
                        PerWorldInventorySeeApi.this.enderchestKeys.put(liveSpectator, newProfileKey);
                        liveSpectator.setContents(contents);
                        viewers.forEach(v -> v.openInventory((Inventory)liveSpectator));
                    }, () -> PerWorldInventorySeeApi.this.inventories.remove(newProfileKey));
                });
            }
        }
    }
}
