// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;
import org.bukkit.Registry;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import java.util.stream.Stream;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import net.minecraft.network.protocol.game.PacketPlayOutSetSlot;
import org.bukkit.event.Event;
import net.minecraft.network.protocol.game.PacketPlayInCloseWindow;
import com.mojang.serialization.DataResult;
import net.minecraft.server.level.WorldServer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.dimension.DimensionManager;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Dynamic;
import net.minecraft.nbt.DynamicOpsNBT;
import com.janboerman.invsee.spigot.api.event.SpectatorInventorySaveEvent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import java.util.function.BiConsumer;
import org.bukkit.Location;
import net.minecraft.world.level.storage.WorldNBTStorage;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import org.bukkit.Server;
import com.janboerman.invsee.spigot.internal.EventHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import net.minecraft.world.level.World;
import net.minecraft.core.BlockPosition;
import com.mojang.authlib.GameProfile;
import org.bukkit.craftbukkit.v1_21_R4.CraftWorld;
import org.bukkit.craftbukkit.v1_21_R4.CraftServer;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import java.util.function.BiFunction;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import org.bukkit.inventory.InventoryView;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftHumanEntity;
import org.bukkit.entity.HumanEntity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import java.util.Optional;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import com.janboerman.invsee.spigot.api.response.NotOpenedReason;
import org.bukkit.event.inventory.InventoryOpenEvent;
import net.minecraft.world.inventory.Container;
import org.bukkit.craftbukkit.v1_21_R4.util.CraftChatMessage;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftPlayer;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import org.bukkit.entity.Player;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.internal.InvseePlatform;

public class InvseeImpl implements InvseePlatform
{
    private final Plugin plugin;
    private final OpenSpectatorsCache cache;
    private final Scheduler scheduler;
    
    public InvseeImpl(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cache) {
        this.plugin = plugin;
        this.cache = cache;
        this.scheduler = scheduler;
        if (lookup.onlineMode(plugin.getServer())) {
            lookup.uuidResolveStrategies.add(new UUIDSearchSaveFilesStrategy(plugin, scheduler));
        }
        else {
            lookup.uuidResolveStrategies.add(lookup.uuidResolveStrategies.size() - 1, new UUIDSearchSaveFilesStrategy(plugin, scheduler));
        }
        lookup.nameResolveStrategies.add(2, new NameSearchSaveFilesStrategy(plugin, scheduler));
    }
    
    @Override
    public OpenResponse<MainSpectatorInventoryView> openMainSpectatorInventory(final Player spectator, final MainSpectatorInventory inv, final CreationOptions<PlayerInventorySlot> options) {
        final Target target = Target.byGameProfile(inv.getSpectatedPlayerId(), inv.getSpectatedPlayerName());
        final String title = options.getTitle().titleFor(target);
        final CraftPlayer bukkitPlayer = (CraftPlayer)spectator;
        final EntityPlayer nmsPlayer = bukkitPlayer.getHandle();
        final MainBukkitInventory bukkitInventory = (MainBukkitInventory)inv;
        final MainNmsInventory nmsInventory = bukkitInventory.getInventory();
        final int windowId = HybridServerSupport.nextContainerCounter(nmsPlayer);
        final PlayerInventory bottom = nmsPlayer.gj();
        final MainNmsContainer nmsWindow = new MainNmsContainer(windowId, nmsInventory, bottom, (EntityHuman)nmsPlayer, options);
        nmsWindow.setTitle(CraftChatMessage.fromString((title != null) ? title : inv.getTitle())[0]);
        final Optional<InventoryOpenEvent> eventCancelled = callInventoryOpenEvent(nmsPlayer, nmsWindow);
        if (eventCancelled.isPresent()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(eventCancelled.get()));
        }
        nmsPlayer.bR = nmsWindow;
        nmsPlayer.f.b((Packet)new PacketPlayOutOpenWindow(windowId, nmsWindow.a(), nmsWindow.getTitle()));
        nmsPlayer.a((Container)nmsWindow);
        final MainBukkitInventoryView bukkitWindow = nmsWindow.getBukkitView();
        final Mirror<PlayerInventorySlot> mirror = options.getMirror();
        final PlaceholderPalette palette = options.getPlaceholderPalette();
        final ItemStack inaccessible = CraftItemStack.asNMSCopy(palette.inaccessible());
        for (int i = PlayerInventorySlot.CONTAINER_35.defaultIndex() + 1; i < nmsInventory.b(); ++i) {
            final Integer idx = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
            if (idx == null) {
                sendItemChange(nmsPlayer, i, inaccessible);
            }
            else {
                final int rawIndex = idx;
                final Slot slot = nmsWindow.b(rawIndex);
                if (!slot.h()) {
                    if (slot instanceof InaccessibleSlot) {
                        sendItemChange(nmsPlayer, rawIndex, inaccessible);
                    }
                    else if (slot instanceof BootsSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.armourBoots()));
                    }
                    else if (slot instanceof LeggingsSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.armourLeggings()));
                    }
                    else if (slot instanceof ChestplateSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.armourChestplate()));
                    }
                    else if (slot instanceof HelmetSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.armourHelmet()));
                    }
                    else if (slot instanceof OffhandSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.offHand()));
                    }
                    else if (slot instanceof CursorSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.cursor()));
                    }
                    else if (slot instanceof final PersonalSlot personal) {
                        sendItemChange(nmsPlayer, rawIndex, personal.works() ? CraftItemStack.asNMSCopy(palette.generic()) : inaccessible);
                    }
                }
            }
        }
        return (OpenResponse<MainSpectatorInventoryView>)OpenResponse.open(bukkitWindow);
    }
    
    @Override
    public MainSpectatorInventory spectateInventory(final HumanEntity player, final CreationOptions<PlayerInventorySlot> options) {
        final MainNmsInventory spectatorInv = new MainNmsInventory(((CraftHumanEntity)player).getHandle(), options);
        final MainBukkitInventory bukkitInventory = ((AbstractNmsInventory<Slot, MainBukkitInventory, NMS>)spectatorInv).bukkit();
        final InventoryView targetView = player.getOpenInventory();
        bukkitInventory.watch(targetView);
        this.cache.cache(bukkitInventory);
        return bukkitInventory;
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
    public OpenResponse<EnderSpectatorInventoryView> openEnderSpectatorInventory(final Player spectator, final EnderSpectatorInventory inv, final CreationOptions<EnderChestSlot> options) {
        final Target target = Target.byGameProfile(inv.getSpectatedPlayerId(), inv.getSpectatedPlayerName());
        final String title = options.getTitle().titleFor(target);
        final CraftPlayer bukkitPlayer = (CraftPlayer)spectator;
        final EntityPlayer nmsPlayer = bukkitPlayer.getHandle();
        final EnderBukkitInventory bukkitInventory = (EnderBukkitInventory)inv;
        final EnderNmsInventory nmsInventory = bukkitInventory.getInventory();
        final int windowId = HybridServerSupport.nextContainerCounter(nmsPlayer);
        final PlayerInventory bottom = nmsPlayer.gj();
        final EnderNmsContainer nmsWindow = new EnderNmsContainer(windowId, nmsInventory, bottom, (EntityHuman)nmsPlayer, options);
        nmsWindow.setTitle(CraftChatMessage.fromString((title != null) ? title : inv.getTitle())[0]);
        final Optional<InventoryOpenEvent> eventCancelled = callInventoryOpenEvent(nmsPlayer, nmsWindow);
        if (eventCancelled.isPresent()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(eventCancelled.get()));
        }
        nmsPlayer.bR = nmsWindow;
        nmsPlayer.f.b((Packet)new PacketPlayOutOpenWindow(windowId, nmsWindow.a(), nmsWindow.getTitle()));
        nmsPlayer.a((Container)nmsWindow);
        return (OpenResponse<EnderSpectatorInventoryView>)OpenResponse.open(nmsWindow.getBukkitView());
    }
    
    @Override
    public EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final CreationOptions<EnderChestSlot> options) {
        final EnderNmsInventory spectatorInv = new EnderNmsInventory(((CraftHumanEntity)player).getHandle(), options);
        final EnderBukkitInventory bukkitInventory = ((AbstractNmsInventory<Slot, EnderBukkitInventory, NMS>)spectatorInv).bukkit();
        this.cache.cache(bukkitInventory);
        return bukkitInventory;
    }
    
    @Override
    public CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options) {
        return this.createOffline(playerId, playerName, options, this::spectateEnderChest);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory newInventory) {
        return this.save(newInventory, (BiFunction<? super HumanEntity, ? super CreationOptions<Object>, EnderSpectatorInventory>)this::spectateEnderChest, EnderSpectatorInventory::setContents);
    }
    
    private <Slot, IS extends SpectatorInventory<Slot>> CompletableFuture<SpectateResponse<IS>> createOffline(final UUID player, final String name, final CreationOptions<Slot> options, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, IS> invCreator) {
        final CraftServer server = (CraftServer)this.plugin.getServer();
        final DedicatedPlayerList playerList = server.getHandle();
        final WorldNBTStorage worldNBTStorage = playerList.t;
        final CraftWorld world = server.getWorlds().get(0);
        final Location spawn = world.getSpawnLocation();
        final float yaw = spawn.getYaw();
        final GameProfile gameProfile = new GameProfile(player, name);
        final FakeEntityHuman fakeEntityHuman = new FakeEntityHuman((World)world.getHandle(), new BlockPosition(spawn.getBlockX(), spawn.getBlockY(), spawn.getBlockZ()), yaw, gameProfile);
        return CompletableFuture.supplyAsync(() -> {
            final Optional<NBTTagCompound> playerCompound = worldNBTStorage.b((EntityHuman)fakeEntityHuman);
            if (playerCompound.isEmpty()) {
                if (!options.isUnknownPlayerSupported()) {
                    return SpectateResponse.fail(NotCreatedReason.unknownTarget(Target.byGameProfile(player, name)));
                }
            }
            else {
                fakeEntityHuman.a((NBTTagCompound)playerCompound.get());
            }
            final CraftHumanEntity craftHumanEntity = new FakeCraftHumanEntity(server, fakeEntityHuman);
            return SpectateResponse.succeed((SpectatorInventory)EventHelper.callSpectatorInventoryOfflineCreatedEvent((Server)server, invCreator.apply(craftHumanEntity, options)));
        }, runnable -> this.scheduler.executeSyncPlayer(player, runnable, null));
    }
    
    private <Slot, SI extends SpectatorInventory<Slot>> CompletableFuture<SaveResponse> save(final SI newInventory, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, SI> currentInvProvider, final BiConsumer<SI, SI> transfer) {
        final CraftServer server = (CraftServer)this.plugin.getServer();
        final SpectatorInventorySaveEvent event = EventHelper.callSpectatorInventorySaveEvent((Server)server, newInventory);
        if (event.isCancelled()) {
            return CompletableFuture.completedFuture(SaveResponse.notSaved(newInventory));
        }
        final CraftWorld world = server.getWorlds().get(0);
        final UUID playerId = newInventory.getSpectatedPlayerId();
        final GameProfile gameProfile = new GameProfile(playerId, newInventory.getSpectatedPlayerName());
        final ClientInformation clientInformation = ClientInformation.a();
        final FakeEntityPlayer fakeEntityPlayer = new FakeEntityPlayer((MinecraftServer)server.getServer(), world.getHandle(), gameProfile, clientInformation);
        return CompletableFuture.supplyAsync(() -> {
            final FakeCraftPlayer fakeCraftPlayer = fakeEntityPlayer.getBukkitEntity();
            fakeCraftPlayer.loadData();
            this.loadWorldDataAndGameMode(server, fakeEntityPlayer);
            final CreationOptions<Object> creationOptions = newInventory.getCreationOptions();
            final SpectatorInventory currentInv = currentInvProvider.apply(fakeCraftPlayer, creationOptions);
            transfer.accept(currentInv, newInventory);
            fakeCraftPlayer.saveData();
            return SaveResponse.saved(currentInv);
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    private void loadWorldDataAndGameMode(final CraftServer server, final FakeEntityPlayer fakeEntityPlayer) {
        final WorldNBTStorage playerDataStorage = server.getHandle().t;
        final Optional<NBTTagCompound> optional = playerDataStorage.b((EntityHuman)fakeEntityPlayer);
        if (optional.isPresent()) {
            final NBTTagCompound nbttagcompound = optional.get();
            org.bukkit.World bWorld = null;
            if (nbttagcompound.b("WorldUUIDMost") && nbttagcompound.b("WorldUUIDLeast")) {
                bWorld = server.getWorld(new UUID(nbttagcompound.f("WorldUUIDMost").get(), nbttagcompound.f("WorldUUIDLeast").get()));
            }
            else if (nbttagcompound.b("world")) {
                bWorld = server.getWorld((String)nbttagcompound.i("world").get());
            }
            if (bWorld != null) {
                final WorldServer level = ((CraftWorld)bWorld).getHandle();
                fakeEntityPlayer.a(level);
            }
            else {
                final DataResult<ResourceKey<World>> dataresult = (DataResult<ResourceKey<World>>)DimensionManager.a(new Dynamic((DynamicOps)DynamicOpsNBT.a, (Object)nbttagcompound.a("Dimension")));
                final Optional<ResourceKey<World>> optionalLevelKey = dataresult.resultOrPartial(message -> this.plugin.getLogger().severe(message));
                final ResourceKey<World> levelResourceKey = optionalLevelKey.orElse((ResourceKey<World>)World.i);
                final WorldServer level = server.getHandle().b().a((ResourceKey)levelResourceKey);
                if (level != null) {
                    fakeEntityPlayer.spawnIn((World)level, true);
                }
            }
            fakeEntityPlayer.e(nbttagcompound);
        }
    }
    
    private static Optional<InventoryOpenEvent> callInventoryOpenEvent(final EntityPlayer nmsPlayer, final Container nmsView) {
        if (nmsPlayer.bR != nmsPlayer.bQ) {
            nmsPlayer.f.a(new PacketPlayInCloseWindow(nmsPlayer.bR.l));
        }
        final CraftServer server = nmsPlayer.cV().server;
        final CraftPlayer bukkitPlayer = nmsPlayer.getBukkitEntity();
        nmsPlayer.bR.transferTo(nmsView, (CraftHumanEntity)bukkitPlayer);
        final InventoryOpenEvent event = new InventoryOpenEvent(nmsView.getBukkitView());
        server.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            nmsView.transferTo(nmsPlayer.bR, (CraftHumanEntity)bukkitPlayer);
            return Optional.of(event);
        }
        return Optional.empty();
    }
    
    @Override
    public PlaceholderPalette getPlaceholderPalette(final String name) {
        return switch (name) {
            case "glass panes" -> Placeholders.PALETTE_GLASS;
            case "icons" -> Placeholders.PALETTE_ICONS;
            default -> PlaceholderPalette.empty();
        };
    }
    
    static void sendItemChange(final EntityPlayer entityPlayer, final int rawIndex, final ItemStack toSend) {
        final Container container = entityPlayer.bR;
        entityPlayer.f.b((Packet)new PacketPlayOutSetSlot(container.l, container.k(), rawIndex, toSend));
    }
    
    static ItemStack getItemOrPlaceholder(final PlaceholderPalette palette, final MainBukkitInventoryView view, final int rawIndex, final PlaceholderGroup group) {
        final Slot slot = view.nms.b(rawIndex);
        if (slot.h()) {
            return slot.g();
        }
        if (slot instanceof InaccessibleSlot) {
            return CraftItemStack.asNMSCopy(palette.inaccessible());
        }
        if (slot instanceof BootsSlot) {
            return CraftItemStack.asNMSCopy(palette.armourBoots());
        }
        if (slot instanceof LeggingsSlot) {
            return CraftItemStack.asNMSCopy(palette.armourLeggings());
        }
        if (slot instanceof ChestplateSlot) {
            return CraftItemStack.asNMSCopy(palette.armourChestplate());
        }
        if (slot instanceof HelmetSlot) {
            return CraftItemStack.asNMSCopy(palette.armourLeggings());
        }
        if (slot instanceof OffhandSlot) {
            return CraftItemStack.asNMSCopy(palette.offHand());
        }
        if (slot instanceof CursorSlot) {
            return CraftItemStack.asNMSCopy(palette.cursor());
        }
        if (!(slot instanceof PersonalSlot)) {
            return ItemStack.l;
        }
        final PersonalSlot personalSlot = (PersonalSlot)slot;
        if (!personalSlot.works()) {
            return CraftItemStack.asNMSCopy(palette.inaccessible());
        }
        if (group == null) {
            return ItemStack.l;
        }
        final Mirror<PlayerInventorySlot> mirror = view.nms.creationOptions.getMirror();
        final PlayerInventorySlot pis = mirror.getSlot(rawIndex);
        if (pis == null) {
            return CraftItemStack.asNMSCopy(palette.inaccessible());
        }
        return CraftItemStack.asNMSCopy(palette.getPersonalSlotPlaceholder(pis, group));
    }
    
    @Override
    public Stream<Material> materials() {
        final Registry<Material> registry = (Registry<Material>)Bukkit.getRegistry((Class)Material.class);
        Stream<Material> res;
        if (registry != null) {
            res = registry.stream();
        }
        else {
            res = Registry.MATERIAL.stream();
        }
        return res.filter(Material::isItem);
    }
}
