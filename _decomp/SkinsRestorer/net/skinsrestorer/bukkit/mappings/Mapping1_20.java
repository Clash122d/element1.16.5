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

public class Mapping1_20 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.c.a((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final WorldServer world = entityPlayer.x();
        final PlayerInteractManager gamemode = entityPlayer.e;
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(world.aa(), world.ac(), BiomeManager.a(world.A()), gamemode.b(), gamemode.c(), world.af(), world.z(), (byte)3, entityPlayer.gm(), entityPlayer.ar());
        sendPacket(entityPlayer, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(player.getUniqueId())));
        sendPacket(entityPlayer, (Packet<?>)ClientboundPlayerInfoUpdatePacket.a((Collection)Collections.singletonList(entityPlayer)));
        if (viaFunction.test(new ViaPacketData(player, respawn.d(), respawn.e().a(), respawn.h()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.w();
        entityPlayer.c.teleport(player.getLocation());
        entityPlayer.u();
        final PlayerList playerList = entityPlayer.d.ac();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.eo()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.af(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        final String s = "34f399b4f2033891290b7f0700e9e47b";
        final String s2 = "bcf3dcb22ad42792794079f9443df2c0";
        final HashSet s3 = new HashSet();
        s3.add(s2);
        s3.add(s);
        return (Set<String>)Collections.unmodifiableSet((Set<?>)s3);
    }
}
