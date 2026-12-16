// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v16;

import io.netty.channel.ChannelPipeline;
import io.netty.channel.Channel;
import net.minecraft.server.v1_16_R3.NetworkManager;
import net.minecraft.server.v1_16_R3.PlayerConnection;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler;
import net.minecraft.server.v1_16_R3.Packet;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import net.minecraft.server.v1_16_R3.IChunkAccess;
import net.minecraft.server.v1_16_R3.PlayerChunk;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.ChunkEmpty;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import java.io.IOException;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.PlayerChunkMap;
import net.minecraft.server.v1_16_R3.ChunkProviderServer;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;

public final class Branch_16_Minecraft implements BranchMinecraft
{
    @Override
    public BranchNBT getChunkNBTFromDisk(final World world, final int chunkX, final int chunkZ) throws IOException {
        final WorldServer worldServer = ((CraftWorld)world).getHandle();
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = providerServer.playerChunkMap;
        final NBTTagCompound nbtTagCompound = playerChunkMap.read(new ChunkCoordIntPair(chunkX, chunkZ));
        return (nbtTagCompound != null) ? new Branch_16_NBT(nbtTagCompound) : null;
    }
    
    @Override
    public BranchChunk getChunkFromMemoryCache(final World world, final int chunkX, final int chunkZ) {
        final WorldServer worldServer = ((CraftWorld)world).getHandle();
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = providerServer.playerChunkMap;
        final PlayerChunk playerChunk = playerChunkMap.getVisibleChunk(ChunkCoordIntPair.pair(chunkX, chunkZ));
        if (playerChunk != null) {
            final IChunkAccess chunk = playerChunk.f();
            if (chunk != null && !(chunk instanceof ChunkEmpty) && chunk instanceof Chunk) {
                return new Branch_16_Chunk(worldServer, chunk);
            }
        }
        return null;
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final int chunkX, final int chunkZ, final BranchNBT nbt, final boolean integralHeightmap) {
        return Branch_16_ChunkRegionLoader.loadChunk(((CraftWorld)world).getHandle(), new ChunkCoordIntPair(chunkX, chunkZ), ((Branch_16_NBT)nbt).getNMSTag(), integralHeightmap);
    }
    
    @Override
    public BranchChunkLight fromLight(final World world, final BranchNBT nbt) {
        return Branch_16_ChunkRegionLoader.loadLight(((CraftWorld)world).getHandle(), ((Branch_16_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunkLight fromLight(final World world) {
        return new Branch_16_ChunkLight(((CraftWorld)world).getHandle());
    }
    
    @Override
    public BranchChunk.Status fromStatus(final BranchNBT nbt) {
        return Branch_16_ChunkRegionLoader.loadStatus(((Branch_16_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final org.bukkit.Chunk chunk) {
        return new Branch_16_Chunk(((CraftChunk)chunk).getCraftWorld().getHandle(), (IChunkAccess)((CraftChunk)chunk).getHandle());
    }
    
    public int getPlayerPing(final Player player) {
        return ((CraftPlayer)player).getHandle().ping;
    }
    
    @Override
    public void injectPlayer(final Player player) {
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        final PlayerConnection connection = entityPlayer.playerConnection;
        final NetworkManager networkManager = connection.networkManager;
        final Channel channel = networkManager.channel;
        final ChannelPipeline pipeline = channel.pipeline();
        pipeline.addAfter("packet_handler", "farther_view_distance_write", (ChannelHandler)new ChannelDuplexHandler() {
            public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
                if (msg instanceof Packet && !Branch_16_ProxyPlayerConnection.write(player, (Packet<?>)msg)) {
                    return;
                }
                super.write(ctx, msg, promise);
            }
        });
        pipeline.addAfter("encoder", "farther_view_distance_read", (ChannelHandler)new ChannelInboundHandlerAdapter() {
            public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
                if (msg instanceof Packet && !Branch_16_ProxyPlayerConnection.read(player, (Packet<?>)msg)) {
                    return;
                }
                super.channelRead(ctx, msg);
            }
        });
    }
}
