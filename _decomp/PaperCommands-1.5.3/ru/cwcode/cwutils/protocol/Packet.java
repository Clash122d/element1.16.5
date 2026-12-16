// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.protocol;

import com.comphenix.protocol.wrappers.WrappedBlockData;
import org.bukkit.block.data.BlockData;
import java.util.Collection;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import ru.cwcode.cwutils.player.PlayerUtils;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.WrappedRegistrable;
import com.comphenix.protocol.wrappers.BlockPosition;
import org.bukkit.block.data.Rotatable;
import org.bukkit.block.BlockFace;
import com.destroystokyo.paper.profile.PlayerProfile;
import org.bukkit.util.Vector;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.wrappers.WrappedDataWatcher;
import org.bukkit.entity.Entity;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.Material;
import com.comphenix.protocol.events.PacketContainer;
import ru.cwcode.cwutils.server.PaperServerUtils;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public class Packet
{
    public static void setSlot(final Player player, final int slot, final ItemStack item) {
        setSlot(player, slot, item, 0);
    }
    
    public static void setSlot(final Player player, final int slot, final ItemStack item, final int windowID) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.SET_SLOT);
        packet.getIntegers().write(0, (Object)windowID);
        if (PaperServerUtils.isVersionGreater_1_16_5()) {
            packet.getIntegers().write(1, (Object)0);
            packet.getIntegers().write(2, (Object)slot);
        }
        else {
            packet.getIntegers().write(1, (Object)slot);
        }
        packet.getItemModifier().write(0, (Object)item);
        ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
    }
    
    public static void updateSlot(final Player player, final int slot) {
        updateSlot(player, slot, 0);
    }
    
    public static void updateSlot(final Player player, final int slot, final int windowID) {
        setSlot(player, slot, player.getInventory().getItem(slot), windowID);
    }
    
    public static void clearInventory(final Player player) {
        clearInventory(player, 0);
    }
    
    public static void clearInventory(final Player player, final int windowID) {
        final Inventory inventory = (Inventory)player.getInventory();
        final ItemStack air = new ItemStack(Material.AIR);
        for (int slot = 0; slot < 36; ++slot) {
            final ItemStack item = inventory.getItem(slot);
            if (item != null && item.getType().isItem()) {
                setSlot(player, slot, air, windowID);
            }
        }
    }
    
    public static void spawnLivingEntity(final Player player, final int id, final int entityId, final Location loc) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.SPAWN_ENTITY_LIVING);
        packet.getIntegers().write(0, (Object)id);
        packet.getIntegers().write(1, (Object)entityId);
        packet.getIntegers().write(2, (Object)0);
        packet.getUUIDs().write(0, (Object)UUID.randomUUID());
        packet.getDoubles().write(0, (Object)loc.getX());
        packet.getDoubles().write(1, (Object)loc.getY());
        packet.getDoubles().write(2, (Object)loc.getZ());
        ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
    }
    
    public static void destroyEntity(final Player player, final int id) {
        final PacketContainer packet = new PacketContainer(PacketType.Play.Server.ENTITY_DESTROY);
        packet.getIntegerArrays().write(0, (Object)new int[] { id });
        ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
    }
    
    public static void setEntityStatus(final Player receiver, final Entity entity, final byte status) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.ENTITY_METADATA);
        packet.getIntegers().write(0, (Object)entity.getEntityId());
        final WrappedDataWatcher watcher = new WrappedDataWatcher();
        final WrappedDataWatcher.Serializer serializer = WrappedDataWatcher.Registry.get((Class)Byte.class);
        watcher.setEntity(entity);
        watcher.setObject(0, serializer, (Object)status);
        packet.getWatchableCollectionModifier().write(0, (Object)watcher.getWatchableObjects());
        ProtocolLibrary.getProtocolManager().sendServerPacket(receiver, packet);
    }
    
    public static void setEntityFrozen(final Player receiver, final Entity entity, final int ticksFrozen) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.ENTITY_METADATA);
        packet.getIntegers().write(0, (Object)entity.getEntityId());
        final WrappedDataWatcher watcher = new WrappedDataWatcher();
        final WrappedDataWatcher.Serializer serializer = WrappedDataWatcher.Registry.get((Class)Integer.class);
        watcher.setEntity(entity);
        watcher.setObject(7, serializer, (Object)ticksFrozen);
        packet.getWatchableCollectionModifier().write(0, (Object)watcher.getWatchableObjects());
        ProtocolLibrary.getProtocolManager().sendServerPacket(receiver, packet);
    }
    
    public static void teleportEntity(final Player receiver, final int entityId, final Location location) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer packet = manager.createPacket(PacketType.Play.Server.ENTITY_TELEPORT);
        packet.getIntegers().write(0, (Object)entityId);
        packet.getDoubles().write(0, (Object)location.getX()).write(1, (Object)location.getY()).write(2, (Object)location.getZ());
        manager.sendServerPacket(receiver, packet);
    }
    
    public static void moveEntity(final Player receiver, final int entityId, final Vector vector) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer packet = manager.createPacket(PacketType.Play.Server.REL_ENTITY_MOVE);
        packet.getIntegers().write(0, (Object)entityId);
        packet.getShorts().write(0, (Object)(short)(vector.getX() * 4096.0)).write(1, (Object)(short)(vector.getY() * 4096.0)).write(2, (Object)(short)(vector.getZ() * 4096.0));
        packet.getBooleans().write(0, (Object)false);
        packet.getBooleans().write(1, (Object)false);
        manager.sendServerPacket(receiver, packet);
    }
    
    public static void setHead(final Player receiver, final PlayerProfile playerProfile, final Location location, final BlockFace rotation) {
        receiver.sendBlockChange(location, Material.PLAYER_HEAD.createBlockData(blockData -> ((Rotatable)blockData).setRotation(rotation)));
        updateHead(receiver, playerProfile, location);
    }
    
    public static void updateHead(final Player receiver, final PlayerProfile playerProfile, final Location location) {
        if (playerProfile == null) {
            return;
        }
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer packet = manager.createPacket(PacketType.Play.Server.TILE_ENTITY_DATA);
        packet.getBlockPositionModifier().write(0, (Object)new BlockPosition(location.getBlockX(), location.getBlockY(), location.getBlockZ()));
        if (PaperServerUtils.isVersionGreater("1.17.1")) {
            packet.getBlockEntityTypeModifier().write(0, (Object)WrappedRegistrable.blockEntityType("skull"));
        }
        else {
            packet.getIntegers().write(0, (Object)4);
        }
        final NbtCompound base = NbtFactory.ofCompound("");
        base.put("x", location.getBlockX());
        base.put("y", location.getBlockY());
        base.put("z", location.getBlockZ());
        base.put("id", "minecraft:skull");
        final NbtCompound nbt = NbtFactory.ofCompound("SkullOwner");
        nbt.put("Id", NumbersUtils.convertToInts(playerProfile.getId()));
        nbt.put("Name", "");
        final NbtCompound properties = NbtFactory.ofCompound("Properties");
        final NbtCompound skin = NbtFactory.ofCompound("");
        skin.put("Value", PlayerUtils.getTextureValue(playerProfile));
        properties.put("textures", (NbtBase)NbtFactory.ofList("textures", (Object[])new NbtCompound[] { skin }));
        nbt.put("Properties", (NbtBase)properties);
        base.put("SkullOwner", (NbtBase)nbt);
        packet.getNbtModifier().write(0, (Object)base);
        try {
            manager.sendServerPacket(receiver, packet);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void blockUpdate(final Collection<? extends Player> players, final Location location, final BlockData blockData) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer blockUpdatePacket = getBlockUpdatePacket(location, blockData);
        manager.broadcastServerPacket(blockUpdatePacket, (Collection)players);
    }
    
    public static PacketContainer getBlockUpdatePacket(final Location location, final BlockData blockData) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer packet = manager.createPacket(PacketType.Play.Server.BLOCK_CHANGE);
        packet.getBlockPositionModifier().write(0, (Object)new BlockPosition(location.toVector()));
        packet.getBlockData().write(0, (Object)WrappedBlockData.createData((Object)blockData));
        return packet;
    }
}
