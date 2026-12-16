// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v19;

import net.minecraft.network.protocol.game.PacketPlayOutKeepAlive;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import java.util.function.Consumer;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.network.protocol.game.PacketPlayOutUnloadChunk;
import net.minecraft.network.protocol.game.PacketPlayOutViewDistance;
import net.minecraft.network.NetworkManager;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import net.minecraft.network.protocol.Packet;
import org.bukkit.entity.Player;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;

public final class Branch_19_Packet implements BranchPacket
{
    private final Branch_19_PacketHandleChunk handleChunk;
    private final Branch_19_PacketHandleLightUpdate handleLightUpdate;
    
    public Branch_19_Packet() {
        this.handleChunk = new Branch_19_PacketHandleChunk();
        this.handleLightUpdate = new Branch_19_PacketHandleLightUpdate();
    }
    
    public void sendPacket(final Player player, final Packet<?> packet) {
        try {
            final NetworkManager container = ((CraftPlayer)player).getHandle().b.h;
            container.a((Packet)packet);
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
        final PacketDataSerializer serializer = new PacketDataSerializer(Unpooled.buffer().writerIndex(0));
        serializer.writeInt(chunk.getX());
        serializer.writeInt(chunk.getZ());
        this.handleChunk.write(serializer, ((Branch_19_Chunk)chunk).getLevelChunk(), needTile);
        this.handleLightUpdate.write(serializer, (Branch_19_ChunkLight)light, true);
        consumeTraffic.accept(serializer.readableBytes());
        final ClientboundLevelChunkWithLightPacket packet = new ClientboundLevelChunkWithLightPacket(serializer);
        try {
            packet.setReady(true);
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
        return player -> this.sendPacket(player, (Packet<?>)packet);
    }
    
    @Override
    public void sendKeepAlive(final Player player, final long id) {
        this.sendPacket(player, (Packet<?>)new PacketPlayOutKeepAlive(id));
    }
}
