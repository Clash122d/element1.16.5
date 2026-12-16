// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import xuan.cat.fartherviewdistance.api.branch.packet.PacketMapChunkEvent;
import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketViewDistanceEvent;
import net.minecraft.network.protocol.game.PacketPlayOutViewDistance;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketUnloadChunkEvent;
import net.minecraft.network.protocol.game.PacketPlayOutUnloadChunk;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import xuan.cat.fartherviewdistance.api.branch.packet.PacketKeepAliveEvent;
import net.minecraft.network.protocol.game.PacketPlayInKeepAlive;
import net.minecraft.network.protocol.Packet;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;

public final class Branch_17_ProxyPlayerConnection
{
    private static Field field_PacketPlayOutUnloadChunk_chunkX;
    private static Field field_PacketPlayOutUnloadChunk_chunkZ;
    private static Field field_PacketPlayOutViewDistance_distance;
    private static Field field_PacketPlayOutMapChunk_chunkX;
    private static Field field_PacketPlayOutMapChunk_chunkZ;
    
    public static boolean read(final Player player, final Packet<?> packet) {
        if (packet instanceof PacketPlayInKeepAlive) {
            final PacketKeepAliveEvent event = new PacketKeepAliveEvent(player, ((PacketPlayInKeepAlive)packet).b());
            Bukkit.getPluginManager().callEvent((Event)event);
            return !event.isCancelled();
        }
        return true;
    }
    
    public static boolean write(final Player player, final Packet<?> packet) {
        try {
            if (packet instanceof PacketPlayOutUnloadChunk) {
                final PacketUnloadChunkEvent event = new PacketUnloadChunkEvent(player, Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkX.getInt(packet), Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkZ.getInt(packet));
                Bukkit.getPluginManager().callEvent((Event)event);
                return !event.isCancelled();
            }
            if (packet instanceof PacketPlayOutViewDistance) {
                final PacketViewDistanceEvent event2 = new PacketViewDistanceEvent(player, Branch_17_ProxyPlayerConnection.field_PacketPlayOutViewDistance_distance.getInt(packet));
                Bukkit.getPluginManager().callEvent((Event)event2);
                return !event2.isCancelled();
            }
            if (packet instanceof PacketPlayOutMapChunk) {
                final PacketMapChunkEvent event3 = new PacketMapChunkEvent(player, Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkX.getInt(packet), Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkZ.getInt(packet));
                Bukkit.getPluginManager().callEvent((Event)event3);
                return !event3.isCancelled();
            }
            return true;
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return true;
        }
    }
    
    static {
        try {
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkX = PacketPlayOutUnloadChunk.class.getDeclaredField("a");
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkZ = PacketPlayOutUnloadChunk.class.getDeclaredField("b");
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutViewDistance_distance = PacketPlayOutViewDistance.class.getDeclaredField("a");
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkX = PacketPlayOutMapChunk.class.getDeclaredField("a");
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkZ = PacketPlayOutMapChunk.class.getDeclaredField("b");
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkX.setAccessible(true);
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutUnloadChunk_chunkZ.setAccessible(true);
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutViewDistance_distance.setAccessible(true);
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkX.setAccessible(true);
            Branch_17_ProxyPlayerConnection.field_PacketPlayOutMapChunk_chunkZ.setAccessible(true);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
}
