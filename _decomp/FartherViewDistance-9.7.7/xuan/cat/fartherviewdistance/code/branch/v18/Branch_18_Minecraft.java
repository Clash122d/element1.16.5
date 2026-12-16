// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import io.netty.channel.ChannelPipeline;
import io.netty.channel.Channel;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.level.EntityPlayer;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler;
import net.minecraft.network.protocol.Packet;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.craftbukkit.v1_18_R2.CraftChunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ChunkEmpty;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import java.io.IOException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.ChunkCoordIntPair;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;

public final class Branch_18_Minecraft implements BranchMinecraft
{
    @Override
    public BranchNBT getChunkNBTFromDisk(final World world, final int chunkX, final int chunkZ) throws IOException {
        final NBTTagCompound nbtTagCompound = ((CraftWorld)world).getHandle().k().a.f(new ChunkCoordIntPair(chunkX, chunkZ));
        return (nbtTagCompound != null) ? new Branch_18_NBT(nbtTagCompound) : null;
    }
    
    @Override
    public BranchChunk getChunkFromMemoryCache(final World world, final int chunkX, final int chunkZ) {
        try {
            final WorldServer level = ((CraftWorld)world).getHandle();
            final PlayerChunk playerChunk = level.k().a.b((long)chunkZ << 32 | ((long)chunkX & 0xFFFFFFFFL));
            if (playerChunk != null) {
                final IChunkAccess chunk = playerChunk.getAvailableChunkNow();
                if (chunk != null && !(chunk instanceof ChunkEmpty) && chunk instanceof Chunk) {
                    return new Branch_18_Chunk(level, chunk);
                }
            }
            return null;
        }
        catch (final NoSuchMethodError ignored) {
            return null;
        }
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final int chunkX, final int chunkZ, final BranchNBT nbt, final boolean integralHeightmap) {
        return Branch_18_ChunkRegionLoader.loadChunk(((CraftWorld)world).getHandle(), chunkX, chunkZ, ((Branch_18_NBT)nbt).getNMSTag(), integralHeightmap);
    }
    
    @Override
    public BranchChunkLight fromLight(final World world, final BranchNBT nbt) {
        return Branch_18_ChunkRegionLoader.loadLight(((CraftWorld)world).getHandle(), ((Branch_18_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunkLight fromLight(final World world) {
        return new Branch_18_ChunkLight(((CraftWorld)world).getHandle());
    }
    
    @Override
    public BranchChunk.Status fromStatus(final BranchNBT nbt) {
        return Branch_18_ChunkRegionLoader.loadStatus(((Branch_18_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final org.bukkit.Chunk chunk) {
        return new Branch_18_Chunk(((CraftChunk)chunk).getCraftWorld().getHandle(), (IChunkAccess)((CraftChunk)chunk).getHandle());
    }
    
    @Override
    public void injectPlayer(final Player player) {
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        final PlayerConnection connection = entityPlayer.b;
        final Channel channel = connection.a.m;
        final ChannelPipeline pipeline = channel.pipeline();
        pipeline.addAfter("packet_handler", "farther_view_distance_write", (ChannelHandler)new ChannelDuplexHandler() {
            public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
                if (msg instanceof Packet && !Branch_18_ProxyPlayerConnection.write(player, (Packet<?>)msg)) {
                    return;
                }
                super.write(ctx, msg, promise);
            }
        });
        pipeline.addAfter("encoder", "farther_view_distance_read", (ChannelHandler)new ChannelInboundHandlerAdapter() {
            public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
                if (msg instanceof Packet && !Branch_18_ProxyPlayerConnection.read(player, (Packet<?>)msg)) {
                    return;
                }
                super.channelRead(ctx, msg);
            }
        });
    }
}
