// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.Iterator;
import net.minecraft.server.players.PlayerList;
import org.bukkit.Location;
import net.minecraft.server.level.PlayerInteractManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEffect;
import net.minecraft.world.effect.MobEffect;
import java.util.Set;
import net.minecraft.network.protocol.game.PacketPlayOutPosition;
import java.util.HashSet;
import net.minecraft.network.protocol.game.PacketPlayOutRespawn;
import net.minecraft.world.level.biome.BiomeManager;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.EntityPlayer;

public class Mapping1_19_1 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.b.a((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final PacketPlayOutPlayerInfo removePlayer = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.e, (Collection)Collections.singletonList(entityPlayer));
        final PacketPlayOutPlayerInfo addPlayer = new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.a, (Collection)Collections.singletonList(entityPlayer));
        final WorldServer world = entityPlayer.x();
        final PlayerInteractManager gamemode = entityPlayer.d;
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(world.Z(), world.ab(), BiomeManager.a(world.B()), gamemode.b(), gamemode.c(), world.ae(), world.A(), true, entityPlayer.ga());
        final Location l = player.getLocation();
        sendPacket(entityPlayer, (Packet<?>)removePlayer);
        sendPacket(entityPlayer, (Packet<?>)addPlayer);
        if (viaFunction.test(new ViaPacketData(player, respawn.d(), respawn.e().a(), respawn.h()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.w();
        sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutPosition(l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch(), (Set)new HashSet(), 0, false));
        entityPlayer.u();
        final PlayerList playerList = entityPlayer.c.ac();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.ec()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.ae(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        return Collections.singleton("4cc0cc97cac491651bff3af8b124a214");
    }
}
