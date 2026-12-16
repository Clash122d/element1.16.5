// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import net.minecraft.server.players.PlayerList;
import net.minecraft.server.level.PlayerInteractManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEffect;
import net.minecraft.world.effect.MobEffect;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo;
import net.minecraft.network.protocol.game.PacketPlayOutRespawn;
import net.minecraft.world.level.biome.BiomeManager;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.EntityPlayer;

public class Mapping1_18 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.b.a((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final WorldServer world = entityPlayer.x();
        final PlayerInteractManager gamemode = entityPlayer.d;
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(world.q_(), world.aa(), BiomeManager.a(world.E()), gamemode.b(), gamemode.c(), world.ad(), world.D(), true);
        sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.e, (Collection)Collections.singletonList(entityPlayer)));
        sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.a, (Collection)Collections.singletonList(entityPlayer)));
        if (viaFunction.test(new ViaPacketData(player, respawn.d(), respawn.e().a(), respawn.h()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.w();
        entityPlayer.b.teleport(player.getLocation());
        entityPlayer.u();
        final PlayerList playerList = entityPlayer.c.ac();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.dW()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.ae(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        final String s = "9e9fe6961a80f3e586c25601590b51ec";
        final String s2 = "20b026e774dbf715e40a0b2afe114792";
        final HashSet s3 = new HashSet();
        s3.add(s2);
        s3.add(s);
        return (Set<String>)Collections.unmodifiableSet((Set<?>)s3);
    }
}
