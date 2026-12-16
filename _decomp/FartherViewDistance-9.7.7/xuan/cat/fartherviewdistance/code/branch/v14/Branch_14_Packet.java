// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v14;

import net.minecraft.server.v1_14_R1.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_14_R1.PacketPlayOutKeepAlive;
import net.minecraft.server.v1_14_R1.PacketPlayOutLightUpdate;
import net.minecraft.server.v1_14_R1.PacketPlayOutMapChunk;
import net.minecraft.server.v1_14_R1.PacketListener;
import java.util.function.Consumer;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.server.v1_14_R1.PacketPlayOutUnloadChunk;
import net.minecraft.server.v1_14_R1.PacketPlayOutViewDistance;
import net.minecraft.server.v1_14_R1.PlayerConnection;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftPlayer;
import net.minecraft.server.v1_14_R1.Packet;
import org.bukkit.entity.Player;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;

public final class Branch_14_Packet implements BranchPacket
{
    private final Branch_14_PacketHandleChunk handleChunk;
    private final Branch_14_PacketHandleLightUpdate handleLightUpdate;
    
    public Branch_14_Packet() {
        this.handleChunk = new Branch_14_PacketHandleChunk();
        this.handleLightUpdate = new Branch_14_PacketHandleLightUpdate();
    }
    
    public void sendPacket(final Player player, final Packet<?> packet) {
        try {
            final PlayerConnection container = ((CraftPlayer)player).getHandle().playerConnection;
            container.sendPacket((Packet)packet);
        }
        catch (final IllegalArgumentException ex) {}
    }
    
    @Override
    public void sendViewDistance(final Player player, final int viewDistance) {
        this.sendPacket(player, (Packet<?>)new PacketPlayOutViewDistance(viewDistance));
    }
    
    @Override
    public void sendUnloadChunk(final Player player, final int chunkX, final int chunkZ) {
        this.sendPacket(player, (Packet<?>)new PacketPlayOutUnloadChunk(chunkX, chunkZ));
    }
    
    @Override
    public Consumer<Player> sendChunkAndLight(final BranchChunk chunk, final BranchChunkLight light, final boolean needTile, final Consumer<Integer> consumeTraffic) {
        final PacketPlayOutMapChunk packetChunk = this.handleChunk.createMapChunkPacket(chunk.getChunk(), 65535, needTile);
        final PacketPlayOutLightUpdate packetLight = this.handleLightUpdate.createLightUpdatePacket(chunk.getX(), chunk.getZ(), (Branch_14_ChunkLight)light);
        try {
            packetChunk.setReady(true);
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
        this.calculateConsume((net.minecraft.server.v1_14_R1.Packet<PacketListener>)packetChunk, consumeTraffic);
        this.calculateConsume((net.minecraft.server.v1_14_R1.Packet<PacketListener>)packetLight, consumeTraffic);
        return player -> {
            this.sendPacket(player, (Packet<?>)packetLight);
            this.sendPacket(player, (Packet<?>)packetChunk);
        };
    }
    
    @Override
    public void sendKeepAlive(final Player player, final long id) {
        this.sendPacket(player, (Packet<?>)new PacketPlayOutKeepAlive(id));
    }
    
    private <T extends PacketListener> void calculateConsume(final Packet<T> packet, final Consumer<Integer> consumeTraffic) {
        final PacketDataSerializer serializer = new PacketDataSerializer(Unpooled.buffer().writerIndex(0));
        try {
            packet.b(serializer);
        }
        catch (final Exception ex) {}
        consumeTraffic.accept(serializer.readableBytes());
    }
}
