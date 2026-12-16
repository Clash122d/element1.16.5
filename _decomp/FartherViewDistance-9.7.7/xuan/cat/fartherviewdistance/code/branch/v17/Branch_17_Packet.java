// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import net.minecraft.network.protocol.game.PacketPlayOutKeepAlive;
import net.minecraft.network.protocol.game.PacketPlayOutLightUpdate;
import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import java.util.function.Consumer;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.network.protocol.game.PacketPlayOutUnloadChunk;
import net.minecraft.network.protocol.game.PacketPlayOutViewDistance;
import net.minecraft.server.network.PlayerConnection;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.network.protocol.Packet;
import org.bukkit.entity.Player;
import xuan.cat.fartherviewdistance.api.branch.BranchPacket;

public final class Branch_17_Packet implements BranchPacket
{
    private final Branch_17_PacketHandleChunk handleChunk;
    private final Branch_17_PacketHandleLightUpdate handleLightUpdate;
    
    public Branch_17_Packet() {
        this.handleChunk = new Branch_17_PacketHandleChunk();
        this.handleLightUpdate = new Branch_17_PacketHandleLightUpdate();
    }
    
    public void sendPacket(final Player player, final Packet<?> packet) {
        try {
            final PlayerConnection container = ((CraftPlayer)player).getHandle().b;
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
        final PacketPlayOutMapChunk packetChunk = this.handleChunk.createMapChunkPacket(chunk.getChunk(), needTile, consumeTraffic);
        final PacketPlayOutLightUpdate packetLight = this.handleLightUpdate.createLightUpdatePacket(chunk.getX(), chunk.getZ(), (Branch_17_ChunkLight)light, true, consumeTraffic);
        try {
            packetChunk.setReady(true);
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
        return player -> {
            this.sendPacket(player, (Packet<?>)packetLight);
            this.sendPacket(player, (Packet<?>)packetChunk);
        };
    }
    
    @Override
    public void sendKeepAlive(final Player player, final long id) {
        this.sendPacket(player, (Packet<?>)new PacketPlayOutKeepAlive(id));
    }
}
