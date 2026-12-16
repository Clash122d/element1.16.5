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

public class Mapping1_20_4 implements IMapping
{
    private static void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.c.b((Packet)packet);
    }
    
    @Override
    public void accept(final Player player, final Predicate<ViaPacketData> viaFunction) {
        final EntityPlayer entityPlayer = HandleReflection.getHandle(player, EntityPlayer.class);
        final WorldServer world = entityPlayer.z();
        final CommonPlayerSpawnInfo spawnInfo = entityPlayer.d(world);
        final PacketPlayOutRespawn respawn = new PacketPlayOutRespawn(spawnInfo, (byte)3);
        sendPacket(entityPlayer, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(player.getUniqueId())));
        sendPacket(entityPlayer, (Packet<?>)ClientboundPlayerInfoUpdatePacket.a((Collection)Collections.singletonList(entityPlayer)));
        if (viaFunction.test(new ViaPacketData(player, spawnInfo.c(), spawnInfo.d().a(), spawnInfo.g()))) {
            sendPacket(entityPlayer, (Packet<?>)respawn);
        }
        entityPlayer.y();
        entityPlayer.c.teleport(player.getLocation());
        entityPlayer.w();
        final PlayerList playerList = entityPlayer.d.ae();
        playerList.d(entityPlayer);
        playerList.a(entityPlayer, world);
        playerList.e(entityPlayer);
        for (final MobEffect effect : entityPlayer.es()) {
            sendPacket(entityPlayer, (Packet<?>)new PacketPlayOutEntityEffect(entityPlayer.aj(), effect));
        }
    }
    
    @Override
    public Set<String> getSupportedVersions() {
        return Collections.singleton("60a2bb6bf2684dc61c56b90d7c41bddc");
    }
}
