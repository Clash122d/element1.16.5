// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.Set;
import java.util.Iterator;
import net.minecraft.server.players.PlayerList;
import net.minecraft.server.level.PlayerInteractManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEffect;
import net.minecraft.world.effect.MobEffect;
import java.util.Collection;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import java.util.Collections;
import net.minecraft.network.protocol.game.PacketPlayOutRespawn;
import net.minecraft.world.level.biome.BiomeManager;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.EntityPlayer;

public class Mapping1_19_3 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.b.a((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final WorldServer world = entityPlayer.y();
        final PlayerInteractManager gamemode = entityPlayer.d;
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(world.aa(), world.ac(), BiomeManager.a(world.B()), gamemode.b(), gamemode.c(), world.af(), world.A(), (byte)3, entityPlayer.gd());
        sendPacket(entityPlayer, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(player.getUniqueId())));
        sendPacket(entityPlayer, (Packet<?>)ClientboundPlayerInfoUpdatePacket.a((Collection)Collections.singletonList(entityPlayer)));
        if (viaFunction.test(new ViaPacketData(player, respawn.d(), respawn.e().a(), respawn.h()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.x();
        entityPlayer.b.teleport(player.getLocation());
        entityPlayer.v();
        final PlayerList playerList = entityPlayer.c.ab();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.eh()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.ah(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        return Collections.singleton("1afe2ffe8a9d7fc510442a168b3d4338");
    }
}
