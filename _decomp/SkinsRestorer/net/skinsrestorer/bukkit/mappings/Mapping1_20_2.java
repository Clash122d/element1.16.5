// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.Set;
import java.util.Iterator;
import net.minecraft.server.players.PlayerList;
import net.minecraft.network.protocol.game.CommonPlayerSpawnInfo;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEffect;
import net.minecraft.world.effect.MobEffect;
import java.util.Collection;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import java.util.List;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import java.util.Collections;
import net.minecraft.network.protocol.game.PacketPlayOutRespawn;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.EntityPlayer;

public class Mapping1_20_2 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.c.b((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final WorldServer world = entityPlayer.x();
        final CommonPlayerSpawnInfo spawnInfo = entityPlayer.d(world);
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(spawnInfo, (byte)3);
        sendPacket(entityPlayer, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(player.getUniqueId())));
        sendPacket(entityPlayer, (Packet<?>)ClientboundPlayerInfoUpdatePacket.a((Collection)Collections.singletonList(entityPlayer)));
        if (viaFunction.test(new ViaPacketData(player, spawnInfo.c(), spawnInfo.d().a(), spawnInfo.g()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.w();
        entityPlayer.c.teleport(player.getLocation());
        entityPlayer.u();
        final PlayerList playerList = entityPlayer.d.ac();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.er()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.ah(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        return Collections.singleton("3478a65bfd04b15b431fe107b3617dfc");
    }
}
