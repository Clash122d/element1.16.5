// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.event.EventException;
import org.bukkit.event.Event;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import com.flowpowered.network.Message;
import net.glowstone.net.message.play.inv.SetWindowSlotMessage;
import com.janboerman.invsee.spigot.api.event.SpectatorInventorySaveEvent;
import java.util.function.BiConsumer;
import net.glowstone.io.entity.EntityStore;
import net.glowstone.io.PlayerDataService;
import io.netty.channel.Channel;
import net.glowstone.net.GameServer;
import java.io.IOException;
import com.janboerman.invsee.utils.Rethrow;
import org.bukkit.Server;
import com.janboerman.invsee.spigot.internal.EventHelper;
import net.glowstone.entity.GlowEntity;
import net.glowstone.util.nbt.CompoundTag;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import com.janboerman.invsee.spigot.api.target.Target;
import java.io.File;
import net.glowstone.entity.meta.profile.GlowPlayerProfile;
import com.flowpowered.network.ConnectionManager;
import net.glowstone.net.GlowSession;
import net.glowstone.io.nbt.NbtPlayerDataService;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import net.glowstone.inventory.GlowInventorySlot;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import net.glowstone.util.InventoryUtil;
import net.glowstone.entity.GlowPlayer;
import com.janboerman.invsee.spigot.api.response.NotOpenedReason;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import org.bukkit.entity.Player;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import java.util.function.BiFunction;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import org.bukkit.inventory.InventoryView;
import net.glowstone.entity.GlowHumanEntity;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import org.bukkit.entity.HumanEntity;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import net.glowstone.GlowServer;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.internal.InvseePlatform;

public class InvseeImpl implements InvseePlatform
{
    static final ItemStack EMPTY_STACK;
    private final Plugin plugin;
    private final OpenSpectatorsCache cache;
    private final Scheduler scheduler;
    
    public InvseeImpl(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cache) {
        final GlowServer server = (GlowServer)plugin.getServer();
        this.plugin = plugin;
        this.cache = cache;
        this.scheduler = scheduler;
        if (lookup.onlineMode(plugin.getServer())) {
            lookup.uuidResolveStrategies.add(new UUIDSearchSaveFilesStrategy(plugin, scheduler));
        }
        else {
            lookup.uuidResolveStrategies.add(lookup.uuidResolveStrategies.size() - 1, new UUIDSearchSaveFilesStrategy(plugin, scheduler));
        }
        lookup.nameResolveStrategies.add(new NameSearchSaveFilesStrategy(plugin, scheduler));
        server.getPluginManager().registerEvent((Class)InventoryCloseEvent.class, (Listener)new Listener() {}, EventPriority.MONITOR, (listener, ev) -> {
            final InventoryCloseEvent event = (InventoryCloseEvent)ev;
            final InventoryView view = event.getView();
            if (view instanceof MainInventoryView) {
                ((MainInventoryView)view).onClose();
            }
            else if (view instanceof EnderInventoryView) {
                ((EnderInventoryView)view).onClose();
            }
        }, plugin);
        server.getPluginManager().registerEvent((Class)InventoryOpenEvent.class, (Listener)new Listener() {}, EventPriority.MONITOR, (listener, ev) -> {
            final InventoryOpenEvent event = (InventoryOpenEvent)ev;
            final InventoryView view = event.getView();
            if (view instanceof MainInventoryView) {
                ((MainInventoryView)view).openEvent = event;
            }
            else if (view instanceof EnderInventoryView) {
                ((EnderInventoryView)view).openEvent = event;
            }
        }, plugin);
        new BukkitRunnable() {
            public void run() {
                if (server.getNetworkServer() != null) {
                    GlowstoneHacks.injectWindowClickHandler(server);
                    this.cancel();
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }
    
    @Override
    public MainSpectatorInventory spectateInventory(final HumanEntity target, final CreationOptions<PlayerInventorySlot> options) {
        final MainInventory spectatorInv = new MainInventory((GlowHumanEntity)target, options);
        final InventoryView targetView = target.getOpenInventory();
        spectatorInv.watch(targetView);
        this.cache.cache(spectatorInv);
        return spectatorInv;
    }
    
    @Override
    public CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options) {
        return this.createOffline(playerId, playerName, options, this::spectateInventory);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory newInventory) {
        return this.save(newInventory, (BiFunction<? super HumanEntity, ? super CreationOptions<Object>, MainSpectatorInventory>)this::spectateInventory, MainSpectatorInventory::setContents);
    }
    
    @Override
    public OpenResponse<MainSpectatorInventoryView> openMainSpectatorInventory(final Player spectator, final MainSpectatorInventory inv, final CreationOptions<PlayerInventorySlot> options) {
        final MainInventory glowInventory = (MainInventory)inv;
        final MainInventoryView view = new MainInventoryView((HumanEntity)spectator, glowInventory, options);
        spectator.openInventory((InventoryView)view);
        if (view.openEvent != null && view.openEvent.isCancelled()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(view.openEvent));
        }
        final GlowPlayer glowPlayer = (GlowPlayer)spectator;
        final Mirror<PlayerInventorySlot> mirror = options.getMirror();
        final PlaceholderPalette palette = options.getPlaceholderPalette();
        final ItemStack inaccessible = palette.inaccessible();
        for (int inventoryIndex = PlayerInventorySlot.CONTAINER_35.defaultIndex() + 1; inventoryIndex < inv.getSize(); ++inventoryIndex) {
            final Integer idx = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(inventoryIndex));
            if (idx == null) {
                sendItemChange(glowPlayer, inventoryIndex, inaccessible);
            }
            else {
                final int rawIndex = idx;
                final GlowInventorySlot slot = glowInventory.getSlot(inventoryIndex);
                if (InventoryUtil.isEmpty(slot.getItem())) {
                    if (slot instanceof InaccessibleSlot) {
                        sendItemChange(glowPlayer, rawIndex, inaccessible);
                    }
                    else if (slot instanceof BootsSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.armourBoots());
                    }
                    else if (slot instanceof LeggingsSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.armourLeggings());
                    }
                    else if (slot instanceof ChestplateSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.armourChestplate());
                    }
                    else if (slot instanceof HelmetSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.armourHelmet());
                    }
                    else if (slot instanceof OffhandSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.offHand());
                    }
                    else if (slot instanceof CursorSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.cursor());
                    }
                    else if (slot instanceof PersonalSlot) {
                        sendItemChange(glowPlayer, rawIndex, palette.generic());
                    }
                }
            }
        }
        return (OpenResponse<MainSpectatorInventoryView>)OpenResponse.open(view);
    }
    
    @Override
    public EnderSpectatorInventory spectateEnderChest(final HumanEntity target, final CreationOptions<EnderChestSlot> options) {
        final EnderInventory spectatorInv = new EnderInventory((GlowHumanEntity)target, options);
        this.cache.cache(spectatorInv);
        return spectatorInv;
    }
    
    @Override
    public CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options) {
        return this.createOffline(playerId, playerName, options, this::spectateEnderChest);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory newInventory) {
        return this.save(newInventory, (BiFunction<? super HumanEntity, ? super CreationOptions<Object>, EnderSpectatorInventory>)this::spectateEnderChest, EnderSpectatorInventory::setContents);
    }
    
    @Override
    public OpenResponse<EnderSpectatorInventoryView> openEnderSpectatorInventory(final Player spectator, final EnderSpectatorInventory inv, final CreationOptions<EnderChestSlot> options) {
        final EnderInventory glowInventory = (EnderInventory)inv;
        final EnderInventoryView view = new EnderInventoryView((HumanEntity)spectator, glowInventory, options);
        spectator.openInventory((InventoryView)view);
        if (view.openEvent != null && view.openEvent.isCancelled()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(view.openEvent));
        }
        return (OpenResponse<EnderSpectatorInventoryView>)OpenResponse.open(view);
    }
    
    private <Slot, IS extends SpectatorInventory<Slot>> CompletableFuture<SpectateResponse<IS>> createOffline(final UUID playerId, final String playerName, final CreationOptions<Slot> options, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, IS> invCreator) {
        final GlowServer server = (GlowServer)this.plugin.getServer();
        final NbtPlayerDataService playerDataService = (NbtPlayerDataService)server.getPlayerDataService();
        final GameServer gameServer = server.getNetworkServer();
        final Channel channel = FakeChannel.INSTANCE;
        final GlowSession session = new GlowSession(server, gameServer.getProtocolProvider(), channel, (ConnectionManager)gameServer);
        final GlowPlayerProfile profile = new GlowPlayerProfile(playerName, playerId, true);
        final PlayerDataService.PlayerReader reader = playerDataService.beginReadingData(playerId);
        final FakePlayer fakePlayer = new FakePlayer(session, profile, reader);
        GlowstoneHacks.setPlayer(session, fakePlayer);
        return CompletableFuture.supplyAsync(() -> {
            final File playerDataFolder = GlowstoneHacks.getPlayerDir(playerDataService);
            new File(playerDataFolder, playerId.toString() + ".dat");
            final File file;
            final File playerFile = file;
            final boolean playerFileExists = playerFile.exists() && playerFile.isFile();
            if (!playerFileExists && !options.isUnknownPlayerSupported()) {
                return SpectateResponse.fail(NotCreatedReason.unknownTarget(Target.byGameProfile(playerId, playerName)));
            }
            else {
                try {
                    CompoundTag compressed = null;
                    if (playerFileExists) {
                        compressed = GlowstoneHacks.readCompressed(playerFile);
                    }
                    else {
                        new(net.glowstone.util.nbt.CompoundTag.class)();
                        new CompoundTag();
                    }
                    final CompoundTag tag = compressed;
                    final EntityStore glowhumanentityStore = GlowstoneHacks.findEntityStore((Class<? extends GlowEntity>)GlowPlayer.class, "load");
                    glowhumanentityStore.load((GlowEntity)fakePlayer, tag);
                    return SpectateResponse.succeed((SpectatorInventory)EventHelper.callSpectatorInventoryOfflineCreatedEvent((Server)server, invCreator.apply(fakePlayer, options)));
                }
                catch (final IOException e) {
                    return (SpectateResponse<SpectatorInventory>)Rethrow.unchecked(e);
                }
            }
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    private <Slot, SI extends SpectatorInventory<Slot>> CompletableFuture<SaveResponse> save(final SI newInventory, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, SI> currentInvProvider, final BiConsumer<SI, SI> transfer) {
        final GlowServer server = (GlowServer)this.plugin.getServer();
        final SpectatorInventorySaveEvent event = EventHelper.callSpectatorInventorySaveEvent((Server)server, newInventory);
        if (event.isCancelled()) {
            return CompletableFuture.completedFuture(SaveResponse.notSaved(newInventory));
        }
        final NbtPlayerDataService playerDataService = (NbtPlayerDataService)server.getPlayerDataService();
        final UUID playerId = newInventory.getSpectatedPlayerId();
        final String playerName = newInventory.getName();
        final GameServer gameServer = server.getNetworkServer();
        final Channel channel = FakeChannel.INSTANCE;
        final GlowSession session = new GlowSession(server, gameServer.getProtocolProvider(), channel, (ConnectionManager)gameServer);
        final GlowPlayerProfile profile = new GlowPlayerProfile(playerName, playerId, true);
        final PlayerDataService.PlayerReader reader = playerDataService.beginReadingData(playerId);
        final FakePlayer fakePlayer = new FakePlayer(session, profile, reader);
        GlowstoneHacks.setPlayer(session, fakePlayer);
        return CompletableFuture.supplyAsync(() -> {
            final File playerDataFolder = GlowstoneHacks.getPlayerDir(playerDataService);
            new File(playerDataFolder, playerId.toString() + ".dat");
            final File file;
            final File playerFile = file;
            final boolean playerFileExists = playerFile.exists() && playerFile.isFile();
            try {
                CompoundTag compressed = null;
                if (playerFileExists) {
                    compressed = GlowstoneHacks.readCompressed(playerFile);
                }
                else {
                    new(net.glowstone.util.nbt.CompoundTag.class)();
                    new CompoundTag();
                }
                final CompoundTag tag = compressed;
                final EntityStore glowplayerStore = GlowstoneHacks.findEntityStore((Class<? extends GlowEntity>)GlowPlayer.class, "load");
                glowplayerStore.load((GlowEntity)fakePlayer, tag);
                final SpectatorInventory currentInventory = currentInvProvider.apply(fakePlayer, newInventory.getCreationOptions());
                transfer.accept(currentInventory, newInventory);
                final EntityStore glowplayerStore2 = GlowstoneHacks.findEntityStore((Class<? extends GlowEntity>)GlowPlayer.class, "save");
                glowplayerStore2.save((GlowEntity)fakePlayer, tag);
                GlowstoneHacks.writeCompressed(playerFile, tag);
                return SaveResponse.saved(currentInventory);
            }
            catch (final IOException e) {
                return (SaveResponse)Rethrow.unchecked(e);
            }
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    @Override
    public PlaceholderPalette getPlaceholderPalette(final String name) {
        switch (name) {
            case "glass panes": {
                return Placeholders.PALETTE_GLASS;
            }
            case "icons": {
                return Placeholders.PALETTE_ICONS;
            }
            default: {
                return PlaceholderPalette.empty();
            }
        }
    }
    
    static void sendItemChange(final GlowPlayer player, final int rawIndex, final ItemStack toSend) {
        player.getSession().send((Message)new SetWindowSlotMessage(player.getOpenWindowId(), rawIndex, toSend));
    }
    
    static ItemStack getItemOrPlaceholder(final PlaceholderPalette palette, final MainInventoryView view, final int rawIndex, final PlaceholderGroup group) {
        final MainInventory top = view.getTopInventory();
        final GlowInventorySlot slot = top.getSlot(rawIndex);
        if (!InventoryUtil.isEmpty(slot.getItem())) {
            return slot.getItem();
        }
        if (slot instanceof InaccessibleSlot) {
            return palette.inaccessible();
        }
        if (slot instanceof BootsSlot) {
            return palette.armourBoots();
        }
        if (slot instanceof LeggingsSlot) {
            return palette.armourLeggings();
        }
        if (slot instanceof ChestplateSlot) {
            return palette.armourChestplate();
        }
        if (slot instanceof OffhandSlot) {
            return palette.offHand();
        }
        if (slot instanceof OffhandSlot) {
            return palette.offHand();
        }
        if (!(slot instanceof PersonalSlot)) {
            return InvseeImpl.EMPTY_STACK;
        }
        if (group == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        final Mirror<PlayerInventorySlot> mirror = view.getMirror();
        final PlayerInventorySlot pis = mirror.getSlot(rawIndex);
        if (pis == null) {
            return palette.inaccessible();
        }
        return palette.getPersonalSlotPlaceholder(pis, group);
    }
    
    static {
        EMPTY_STACK = (ItemStack)InventoryUtil.EMPTY_STACK;
    }
}
