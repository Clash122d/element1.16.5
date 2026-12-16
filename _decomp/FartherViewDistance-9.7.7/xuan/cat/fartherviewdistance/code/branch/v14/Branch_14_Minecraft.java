// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v14;

import io.netty.channel.ChannelPipeline;
import io.netty.channel.Channel;
import net.minecraft.server.v1_14_R1.NetworkManager;
import net.minecraft.server.v1_14_R1.PlayerConnection;
import net.minecraft.server.v1_14_R1.EntityPlayer;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler;
import net.minecraft.server.v1_14_R1.Packet;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_14_R1.IChunkAccess;
import org.bukkit.craftbukkit.v1_14_R1.CraftChunk;
import org.bukkit.Chunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import java.io.IOException;
import net.minecraft.server.v1_14_R1.NBTTagCompound;
import net.minecraft.server.v1_14_R1.PlayerChunkMap;
import net.minecraft.server.v1_14_R1.ChunkProviderServer;
import net.minecraft.server.v1_14_R1.WorldServer;
import net.minecraft.server.v1_14_R1.ChunkCoordIntPair;
import org.bukkit.craftbukkit.v1_14_R1.CraftWorld;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;

public final class Branch_14_Minecraft implements BranchMinecraft
{
    @Override
    public BranchNBT getChunkNBTFromDisk(final World world, final int chunkX, final int chunkZ) throws IOException {
        final WorldServer worldServer = ((CraftWorld)world).getHandle();
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final PlayerChunkMap playerChunkMap = providerServer.playerChunkMap;
        final NBTTagCompound nbtTagCompound = playerChunkMap.read(new ChunkCoordIntPair(chunkX, chunkZ));
        return (nbtTagCompound != null) ? new Branch_14_NBT(nbtTagCompound) : null;
    }
    
    @Deprecated
    @Override
    public BranchChunk getChunkFromMemoryCache(final World world, final int chunkX, final int chunkZ) {
        return null;
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final int chunkX, final int chunkZ, final BranchNBT nbt, final boolean integralHeightmap) {
        return Branch_14_ChunkRegionLoader.loadChunk(((CraftWorld)world).getHandle(), new ChunkCoordIntPair(chunkX, chunkZ), ((Branch_14_NBT)nbt).getNMSTag(), integralHeightmap);
    }
    
    @Override
    public BranchChunkLight fromLight(final World world, final BranchNBT nbt) {
        return Branch_14_ChunkRegionLoader.loadLight(((CraftWorld)world).getHandle(), ((Branch_14_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunkLight fromLight(final World world) {
        return new Branch_14_ChunkLight(((CraftWorld)world).getHandle());
    }
    
    @Override
    public BranchChunk.Status fromStatus(final BranchNBT nbt) {
        return Branch_14_ChunkRegionLoader.loadStatus(((Branch_14_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final Chunk chunk) {
        return new Branch_14_Chunk(((CraftChunk)chunk).getCraftWorld().getHandle(), (IChunkAccess)((CraftChunk)chunk).getHandle());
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
                if (msg instanceof Packet && !Branch_14_ProxyPlayerConnection.write(player, (Packet<?>)msg)) {
                    return;
                }
                super.write(ctx, msg, promise);
            }
        });
        pipeline.addAfter("encoder", "farther_view_distance_read", (ChannelHandler)new ChannelInboundHandlerAdapter() {
            public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
                if (msg instanceof Packet && !Branch_14_ProxyPlayerConnection.read(player, (Packet<?>)msg)) {
                    return;
                }
                super.channelRead(ctx, msg);
            }
        });
    }
}
