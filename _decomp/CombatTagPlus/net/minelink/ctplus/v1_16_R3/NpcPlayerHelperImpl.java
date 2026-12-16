// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.v1_16_R3;

import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.mojang.datafixers.util.Pair;
import java.util.Arrays;
import java.util.List;
import net.minelink.ctplus.compat.api.NpcIdentity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import java.util.Iterator;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.World;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import net.minelink.ctplus.compat.api.NpcPlayerHelper;

public final class NpcPlayerHelperImpl implements NpcPlayerHelper
{
    private final EnumItemSlot[] slots;
    
    public NpcPlayerHelperImpl() {
        this.slots = EnumItemSlot.values();
    }
    
    @Override
    public Player spawn(final Player player) {
        final NpcPlayer npcPlayer = NpcPlayer.valueOf(player);
        final WorldServer worldServer = ((CraftWorld)player.getWorld()).getHandle();
        final Location l = player.getLocation();
        npcPlayer.spawnIn((World)worldServer);
        npcPlayer.setPositionRotation(l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch());
        npcPlayer.playerInteractManager.a(worldServer);
        npcPlayer.invulnerableTicks = 0;
        for (final Object o : MinecraftServer.getServer().getPlayerList().players) {
            if (o instanceof EntityPlayer) {
                if (o instanceof NpcPlayer) {
                    continue;
                }
                final PacketPlayOutPlayerInfo packet = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, new EntityPlayer[] { npcPlayer });
                ((EntityPlayer)o).playerConnection.sendPacket((Packet)packet);
            }
        }
        worldServer.addEntity((Entity)npcPlayer);
        return (Player)npcPlayer.getBukkitEntity();
    }
    
    @Override
    public void despawn(final Player player) {
        final EntityPlayer entity = ((CraftPlayer)player).getHandle();
        if (!(entity instanceof NpcPlayer)) {
            throw new IllegalArgumentException();
        }
        for (final Object o : MinecraftServer.getServer().getPlayerList().players) {
            if (o instanceof EntityPlayer) {
                if (o instanceof NpcPlayer) {
                    continue;
                }
                final PacketPlayOutPlayerInfo packet = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, new EntityPlayer[] { entity });
                ((EntityPlayer)o).playerConnection.sendPacket((Packet)packet);
            }
        }
        final WorldServer worldServer = MinecraftServer.getServer().getWorldServer(entity.getSpawnDimension());
        worldServer.removeEntity((Entity)entity);
    }
    
    @Override
    public boolean isNpc(final Player player) {
        return ((CraftPlayer)player).getHandle() instanceof NpcPlayer;
    }
    
    @Override
    public NpcIdentity getIdentity(final Player player) {
        if (!this.isNpc(player)) {
            throw new IllegalArgumentException();
        }
        return ((NpcPlayer)((CraftPlayer)player).getHandle()).getNpcIdentity();
    }
    
    @Override
    public void updateEquipment(final Player player) {
        final EntityPlayer entity = ((CraftPlayer)player).getHandle();
        if (!(entity instanceof NpcPlayer)) {
            throw new IllegalArgumentException();
        }
        final Location l = player.getLocation();
        final int rangeSquared = 262144;
        final PacketPlayOutEntityEquipment equipmentPacket = new PacketPlayOutEntityEquipment(entity.getId(), (List)Arrays.stream(this.slots).map(slot -> new Pair((Object)slot, (Object)entity.getEquipment(slot))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        for (final Object o : entity.world.getPlayers()) {
            if (o instanceof final EntityPlayer p) {
                final Location loc = p.getBukkitEntity().getLocation();
                if (!l.getWorld().equals(loc.getWorld()) || l.distanceSquared(loc) > rangeSquared) {
                    continue;
                }
                p.playerConnection.sendPacket((Packet)equipmentPacket);
            }
        }
    }
    
    @Override
    public void syncOffline(final Player player) {
        final EntityPlayer entity = ((CraftPlayer)player).getHandle();
        if (!(entity instanceof NpcPlayer)) {
            throw new IllegalArgumentException();
        }
        final NpcPlayer npcPlayer = (NpcPlayer)entity;
        final NpcIdentity identity = npcPlayer.getNpcIdentity();
        final Player p = Bukkit.getPlayer(identity.getId());
        if (p != null && p.isOnline()) {
            return;
        }
    }
    
    @Override
    public void createPlayerList(final Player player) {
        final EntityPlayer p = ((CraftPlayer)player).getHandle();
        for (final WorldServer worldServer : MinecraftServer.getServer().getWorlds()) {
            for (final Object o : worldServer.getPlayers()) {
                if (o instanceof final NpcPlayer npcPlayer) {
                    final PacketPlayOutPlayerInfo packet = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, new EntityPlayer[] { npcPlayer });
                    p.playerConnection.sendPacket((Packet)packet);
                }
            }
        }
    }
    
    @Override
    public void removePlayerList(final Player player) {
        final EntityPlayer p = ((CraftPlayer)player).getHandle();
        for (final WorldServer worldServer : MinecraftServer.getServer().getWorlds()) {
            for (final Object o : worldServer.getPlayers()) {
                if (o instanceof final NpcPlayer npcPlayer) {
                    final PacketPlayOutPlayerInfo packet = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, new EntityPlayer[] { npcPlayer });
                    p.playerConnection.sendPacket((Packet)packet);
                }
            }
        }
    }
}
