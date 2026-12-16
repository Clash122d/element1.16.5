// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import net.minecraft.server.v1_8_R3.PacketPlayOutSetSlot;
import org.bukkit.event.Event;
import net.minecraft.server.v1_8_R3.PacketPlayInCloseWindow;
import com.janboerman.invsee.spigot.api.event.SpectatorInventorySaveEvent;
import net.minecraft.server.v1_8_R3.PlayerInteractManager;
import java.util.function.BiConsumer;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.minecraft.server.v1_8_R3.IPlayerFileData;
import net.minecraft.server.v1_8_R3.DedicatedPlayerList;
import org.bukkit.Server;
import com.janboerman.invsee.spigot.internal.EventHelper;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import net.minecraft.server.v1_8_R3.World;
import com.mojang.authlib.GameProfile;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.response.SaveResponse;
import java.util.function.BiFunction;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import net.minecraft.server.v1_8_R3.InventoryEnderChest;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import org.bukkit.entity.HumanEntity;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import net.minecraft.server.v1_8_R3.Slot;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import java.util.Optional;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.PlayerInventory;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.ICrafting;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutOpenWindow;
import com.janboerman.invsee.spigot.api.response.NotOpenedReason;
import org.bukkit.event.inventory.InventoryOpenEvent;
import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import net.minecraft.server.v1_8_R3.EntityHuman;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import org.bukkit.entity.Player;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import java.util.Arrays;
import net.minecraft.server.v1_8_R3.ItemStack;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.internal.InvseePlatform;

public class InvseeImpl implements InvseePlatform
{
    private final Plugin plugin;
    private final OpenSpectatorsCache cache;
    private final Scheduler scheduler;
    static final ItemStack EMPTY_STACK;
    
    static boolean isEmptyStack(final ItemStack stack) {
        return stack == null || stack.count == 0;
    }
    
    static void clear(final ItemStack[] contents) {
        Arrays.fill(contents, InvseeImpl.EMPTY_STACK);
    }
    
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
        final PlayerInventory bottom = nmsPlayer.inventory;
        final MainNmsContainer nmsWindow = new MainNmsContainer(windowId, nmsInventory, bottom, (EntityHuman)nmsPlayer, options);
        final IChatBaseComponent titleComponent = (title != null) ? CraftChatMessage.fromString(title)[0] : nmsInventory.getScoreboardDisplayName();
        final Optional<InventoryOpenEvent> eventCancelled = callInventoryOpenEvent(nmsPlayer, nmsWindow);
        if (eventCancelled.isPresent()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(eventCancelled.get()));
        }
        nmsPlayer.activeContainer = nmsWindow;
        nmsPlayer.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(windowId, nmsInventory.getContainerName(), titleComponent, nmsInventory.getSize()));
        nmsWindow.addSlotListener((ICrafting)nmsPlayer);
        final Mirror<PlayerInventorySlot> mirror = options.getMirror();
        final PlaceholderPalette palette = options.getPlaceholderPalette();
        final ItemStack inaccessible = CraftItemStack.asNMSCopy(palette.inaccessible());
        for (int i = PlayerInventorySlot.CONTAINER_35.defaultIndex() + 1; i < nmsInventory.getSize(); ++i) {
            final Integer idx = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
            if (idx == null) {
                sendItemChange(nmsPlayer, i, inaccessible);
            }
            else {
                final int rawIndex = idx;
                final Slot slot = nmsWindow.getSlot(rawIndex);
                if (!slot.hasItem()) {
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
                    else if (slot instanceof CursorSlot) {
                        sendItemChange(nmsPlayer, rawIndex, CraftItemStack.asNMSCopy(palette.cursor()));
                    }
                    else if (slot instanceof PersonalSlot) {
                        sendItemChange(nmsPlayer, rawIndex, ((PersonalSlot)slot).works() ? CraftItemStack.asNMSCopy(palette.generic()) : inaccessible);
                    }
                }
            }
        }
        return (OpenResponse<MainSpectatorInventoryView>)OpenResponse.open(nmsWindow.getBukkitView());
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
        final PlayerInventory bottom = nmsPlayer.inventory;
        final EnderNmsContainer nmsWindow = new EnderNmsContainer(windowId, nmsInventory, bottom, (EntityHuman)nmsPlayer, options);
        final IChatBaseComponent titleComponent = (title != null) ? CraftChatMessage.fromString(title)[0] : nmsInventory.getScoreboardDisplayName();
        final Optional<InventoryOpenEvent> eventCancelled = callInventoryOpenEvent(nmsPlayer, nmsWindow);
        if (eventCancelled.isPresent()) {
            return OpenResponse.closed(NotOpenedReason.inventoryOpenEventCancelled(eventCancelled.get()));
        }
        nmsPlayer.activeContainer = nmsWindow;
        nmsPlayer.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(windowId, nmsInventory.getContainerName(), titleComponent, nmsInventory.getSize()));
        nmsWindow.addSlotListener((ICrafting)nmsPlayer);
        return (OpenResponse<EnderSpectatorInventoryView>)OpenResponse.open(nmsWindow.getBukkitView());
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
    public EnderSpectatorInventory spectateEnderChest(final HumanEntity player, final CreationOptions<EnderChestSlot> options) {
        final UUID uuid = player.getUniqueId();
        final String name = player.getName();
        final CraftInventory craftInventory = (CraftInventory)player.getEnderChest();
        final InventoryEnderChest nmsInventory = (InventoryEnderChest)craftInventory.getInventory();
        final EnderNmsInventory spectatorInv = new EnderNmsInventory(uuid, name, HybridServerSupport.enderChestItems(nmsInventory), options);
        final EnderBukkitInventory bukkitInventory = ((AbstractNmsInventory<Slot, EnderBukkitInventory, NMS>)spectatorInv).bukkit();
        this.cache.cache(bukkitInventory);
        return bukkitInventory;
    }
    
    @Override
    public CompletableFuture<SpectateResponse<MainSpectatorInventory>> createOfflineInventory(final UUID playerId, final String playerName, final CreationOptions<PlayerInventorySlot> options) {
        return this.createOffline(playerId, playerName, options, this::spectateInventory);
    }
    
    @Override
    public CompletableFuture<SpectateResponse<EnderSpectatorInventory>> createOfflineEnderChest(final UUID playerId, final String playerName, final CreationOptions<EnderChestSlot> options) {
        return this.createOffline(playerId, playerName, options, this::spectateEnderChest);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveInventory(final MainSpectatorInventory newInventory) {
        return this.save(newInventory, (BiFunction<? super HumanEntity, ? super CreationOptions<Object>, MainSpectatorInventory>)this::spectateInventory, MainSpectatorInventory::setContents);
    }
    
    @Override
    public CompletableFuture<SaveResponse> saveEnderChest(final EnderSpectatorInventory newInventory) {
        return this.save(newInventory, (BiFunction<? super HumanEntity, ? super CreationOptions<Object>, EnderSpectatorInventory>)this::spectateEnderChest, EnderSpectatorInventory::setContents);
    }
    
    private <Slot, IS extends SpectatorInventory<Slot>> CompletableFuture<SpectateResponse<IS>> createOffline(final UUID player, final String name, final CreationOptions<Slot> options, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, IS> invCreator) {
        final CraftServer server = (CraftServer)this.plugin.getServer();
        final DedicatedPlayerList playerList = server.getHandle();
        final IPlayerFileData worldNBTStorage = playerList.playerFileData;
        final CraftWorld world = server.getWorlds().get(0);
        final GameProfile gameProfile = new GameProfile(player, name);
        final FakeEntityHuman fakeEntityHuman = new FakeEntityHuman((World)world.getHandle(), gameProfile);
        return CompletableFuture.supplyAsync(() -> {
            final NBTTagCompound playerCompound = worldNBTStorage.load((EntityHuman)fakeEntityHuman);
            if (playerCompound == null) {
                if (!options.isUnknownPlayerSupported()) {
                    return SpectateResponse.fail(NotCreatedReason.unknownTarget(Target.byGameProfile(player, name)));
                }
            }
            else {
                fakeEntityHuman.a(playerCompound);
            }
            final CraftHumanEntity craftHumanEntity = new CraftHumanEntity(server, (EntityHuman)fakeEntityHuman);
            return SpectateResponse.succeed((SpectatorInventory)EventHelper.callSpectatorInventoryOfflineCreatedEvent((Server)server, invCreator.apply(craftHumanEntity, options)));
        }, runnable -> this.scheduler.executeSyncPlayer(player, runnable, null));
    }
    
    private <Slot, SI extends SpectatorInventory<Slot>> CompletableFuture<SaveResponse> save(final SI newInventory, final BiFunction<? super HumanEntity, ? super CreationOptions<Slot>, SI> currentInvProvider, final BiConsumer<SI, SI> transfer) {
        final CraftServer server = (CraftServer)this.plugin.getServer();
        final SpectatorInventorySaveEvent event = EventHelper.callSpectatorInventorySaveEvent((Server)server, newInventory);
        if (event.isCancelled()) {
            return CompletableFuture.completedFuture(SaveResponse.notSaved(newInventory));
        }
        final DedicatedPlayerList playerList = server.getHandle();
        final IPlayerFileData worldNBTStorage = playerList.playerFileData;
        final CraftWorld world = server.getWorlds().get(0);
        final UUID playerId = newInventory.getSpectatedPlayerId();
        final GameProfile gameProfile = new GameProfile(playerId, newInventory.getSpectatedPlayerName());
        final FakeEntityPlayer fakeEntityPlayer = new FakeEntityPlayer(server.getServer(), world.getHandle(), gameProfile, new PlayerInteractManager((World)world.getHandle()));
        return CompletableFuture.supplyAsync(() -> {
            final NBTTagCompound playerCompound = worldNBTStorage.load((EntityHuman)fakeEntityPlayer);
            if (playerCompound != null) {
                fakeEntityPlayer.f(playerCompound);
            }
            final FakeCraftPlayer craftHumanEntity = fakeEntityPlayer.getBukkitEntity();
            final CreationOptions<Object> creationOptions = newInventory.getCreationOptions();
            final SpectatorInventory currentInv = currentInvProvider.apply(craftHumanEntity, creationOptions);
            transfer.accept(currentInv, newInventory);
            worldNBTStorage.save((EntityHuman)fakeEntityPlayer);
            return SaveResponse.saved(currentInv);
        }, runnable -> this.scheduler.executeSyncPlayer(playerId, runnable, null));
    }
    
    private static Optional<InventoryOpenEvent> callInventoryOpenEvent(final EntityPlayer player, final Container container) {
        if (player.activeContainer != player.defaultContainer) {
            player.playerConnection.a(new PacketPlayInCloseWindow(player.activeContainer.windowId));
        }
        final CraftServer server = player.world.getServer();
        final CraftPlayer craftPlayer = player.getBukkitEntity();
        player.activeContainer.transferTo(container, (CraftHumanEntity)craftPlayer);
        final InventoryOpenEvent event = new InventoryOpenEvent(container.getBukkitView());
        server.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            container.transferTo(player.activeContainer, (CraftHumanEntity)craftPlayer);
            return Optional.of(event);
        }
        return Optional.empty();
    }
    
    @Override
    public CreationOptions<PlayerInventorySlot> defaultInventoryCreationOptions(final Plugin plugin) {
        return super.defaultInventoryCreationOptions(plugin).withMirror(PlayerInventoryMirror.INSTANCE);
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
    
    static void sendItemChange(final EntityPlayer entityPlayer, final int rawIndex, final ItemStack toSend) {
        final Container container = entityPlayer.activeContainer;
        entityPlayer.playerConnection.sendPacket((Packet)new PacketPlayOutSetSlot(container.windowId, rawIndex, toSend));
    }
    
    static ItemStack getItemOrPlaceholder(final PlaceholderPalette palette, final MainBukkitInventoryView view, final int rawIndex, final PlaceholderGroup group) {
        final Slot slot = view.nms.getSlot(rawIndex);
        if (slot.hasItem()) {
            return slot.getItem();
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
        if (slot instanceof CursorSlot) {
            return CraftItemStack.asNMSCopy(palette.cursor());
        }
        if (!(slot instanceof PersonalSlot)) {
            return InvseeImpl.EMPTY_STACK;
        }
        final PersonalSlot personalSlot = (PersonalSlot)slot;
        if (!personalSlot.works()) {
            return CraftItemStack.asNMSCopy(palette.inaccessible());
        }
        if (group == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        final Mirror<PlayerInventorySlot> mirror = view.nms.creationOptions.getMirror();
        final PlayerInventorySlot pis = mirror.getSlot(rawIndex);
        if (pis == null) {
            return CraftItemStack.asNMSCopy(palette.inaccessible());
        }
        return CraftItemStack.asNMSCopy(palette.getPersonalSlotPlaceholder(pis, group));
    }
    
    static {
        EMPTY_STACK = null;
    }
}
