// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import io.netty.channel.ChannelPipeline;
import io.netty.channel.Channel;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.level.EntityPlayer;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler;
import net.minecraft.network.protocol.Packet;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_17_R1.CraftChunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ChunkEmpty;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import java.io.IOException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.ChunkCoordIntPair;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;

public final class Branch_17_Minecraft implements BranchMinecraft
{
    @Override
    public BranchNBT getChunkNBTFromDisk(final World world, final int chunkX, final int chunkZ) throws IOException {
        final WorldServer worldServer = ((CraftWorld)world).getHandle();
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = providerServer.a;
        final NBTTagCompound nbtTagCompound = playerChunkMap.read(new ChunkCoordIntPair(chunkX, chunkZ));
        return (nbtTagCompound != null) ? new Branch_17_NBT(nbtTagCompound) : null;
    }
    
    @Override
    public BranchChunk getChunkFromMemoryCache(final World world, final int chunkX, final int chunkZ) {
        final WorldServer worldServer = ((CraftWorld)world).getHandle();
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = providerServer.a;
        final PlayerChunk playerChunk = playerChunkMap.getVisibleChunk(ChunkCoordIntPair.pair(chunkX, chunkZ));
        if (playerChunk != null) {
            final IChunkAccess chunk = playerChunk.f();
            if (chunk != null && !(chunk instanceof ChunkEmpty) && chunk instanceof Chunk) {
                return new Branch_17_Chunk(worldServer, chunk);
            }
        }
        return null;
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final int chunkX, final int chunkZ, final BranchNBT nbt, final boolean integralHeightmap) {
        return Branch_17_ChunkRegionLoader.loadChunk(((CraftWorld)world).getHandle(), new ChunkCoordIntPair(chunkX, chunkZ), ((Branch_17_NBT)nbt).getNMSTag(), integralHeightmap);
    }
    
    @Override
    public BranchChunkLight fromLight(final World world, final BranchNBT nbt) {
        return Branch_17_ChunkRegionLoader.loadLight(((CraftWorld)world).getHandle(), ((Branch_17_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunkLight fromLight(final World world) {
        return new Branch_17_ChunkLight(((CraftWorld)world).getHandle());
    }
    
    @Override
    public BranchChunk.Status fromStatus(final BranchNBT nbt) {
        return Branch_17_ChunkRegionLoader.loadStatus(((Branch_17_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final org.bukkit.Chunk chunk) {
        return new Branch_17_Chunk(((CraftChunk)chunk).getCraftWorld().getHandle(), (IChunkAccess)((CraftChunk)chunk).getHandle());
    }
    
    public int getPlayerPing(final Player player) {
        return ((CraftPlayer)player).getHandle().e;
    }
    
    @Override
    public void injectPlayer(final Player player) {
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        final PlayerConnection connection = entityPlayer.b;
        final NetworkManager networkManager = connection.a;
        final Channel channel = networkManager.k;
        final ChannelPipeline pipeline = channel.pipeline();
        pipeline.addAfter("packet_handler", "farther_view_distance_write", (ChannelHandler)new ChannelDuplexHandler() {
            public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
                if (msg instanceof Packet && !Branch_17_ProxyPlayerConnection.write(player, (Packet<?>)msg)) {
                    return;
                }
                super.write(ctx, msg, promise);
            }
        });
        pipeline.addAfter("encoder", "farther_view_distance_read", (ChannelHandler)new ChannelInboundHandlerAdapter() {
            public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
                if (msg instanceof Packet && !Branch_17_ProxyPlayerConnection.read(player, (Packet<?>)msg)) {
                    return;
                }
                super.channelRead(ctx, msg);
            }
        });
    }
}
