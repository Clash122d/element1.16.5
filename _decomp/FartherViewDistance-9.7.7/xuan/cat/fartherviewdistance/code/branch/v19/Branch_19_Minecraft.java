// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v19;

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
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.bukkit.craftbukkit.v1_19_R3.CraftChunk;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ChunkEmpty;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import net.minecraft.world.level.ChunkCoordIntPair;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchMinecraft;

public final class Branch_19_Minecraft implements BranchMinecraft
{
    @Override
    public BranchNBT getChunkNBTFromDisk(final World world, final int chunkX, final int chunkZ) throws IOException {
        NBTTagCompound nbt = null;
        try {
            final CompletableFuture<Optional<NBTTagCompound>> futureNBT = ((CraftWorld)world).getHandle().k().a.f(new ChunkCoordIntPair(chunkX, chunkZ));
            final Optional<NBTTagCompound> optionalNBT = futureNBT.get();
            nbt = optionalNBT.orElse(null);
        }
        catch (final InterruptedException | ExecutionException ex) {}
        return (nbt != null) ? new Branch_19_NBT(nbt) : null;
    }
    
    @Override
    public BranchChunk getChunkFromMemoryCache(final World world, final int chunkX, final int chunkZ) {
        try {
            final WorldServer level = ((CraftWorld)world).getHandle();
            final PlayerChunk playerChunk = level.k().a.b((long)chunkZ << 32 | ((long)chunkX & 0xFFFFFFFFL));
            if (playerChunk != null) {
                final IChunkAccess chunk = playerChunk.getAvailableChunkNow();
                if (chunk != null && !(chunk instanceof ChunkEmpty) && chunk instanceof Chunk) {
                    return new Branch_19_Chunk(level, (Chunk)chunk);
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
        return Branch_19_ChunkRegionLoader.loadChunk(((CraftWorld)world).getHandle(), chunkX, chunkZ, ((Branch_19_NBT)nbt).getNMSTag(), integralHeightmap);
    }
    
    @Override
    public BranchChunkLight fromLight(final World world, final BranchNBT nbt) {
        return Branch_19_ChunkRegionLoader.loadLight(((CraftWorld)world).getHandle(), ((Branch_19_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunkLight fromLight(final World world) {
        return new Branch_19_ChunkLight(((CraftWorld)world).getHandle());
    }
    
    @Override
    public BranchChunk.Status fromStatus(final BranchNBT nbt) {
        return Branch_19_ChunkRegionLoader.loadStatus(((Branch_19_NBT)nbt).getNMSTag());
    }
    
    @Override
    public BranchChunk fromChunk(final World world, final org.bukkit.Chunk chunk) {
        return new Branch_19_Chunk(((CraftChunk)chunk).getCraftWorld().getHandle(), (Chunk)((CraftChunk)chunk).getHandle(ChunkStatus.o));
    }
    
    @Override
    public void injectPlayer(final Player player) {
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        final PlayerConnection connection = entityPlayer.b;
        final Channel channel = connection.h.m;
        final ChannelPipeline pipeline = channel.pipeline();
        pipeline.addAfter("packet_handler", "farther_view_distance_write", (ChannelHandler)new ChannelDuplexHandler() {
            public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
                if (msg instanceof Packet && !Branch_19_ProxyPlayerConnection.write(player, (Packet<?>)msg)) {
                    return;
                }
                super.write(ctx, msg, promise);
            }
        });
        pipeline.addAfter("encoder", "farther_view_distance_read", (ChannelHandler)new ChannelInboundHandlerAdapter() {
            public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
                if (msg instanceof Packet && !Branch_19_ProxyPlayerConnection.read(player, (Packet<?>)msg)) {
                    return;
                }
                super.channelRead(ctx, msg);
            }
        });
    }
}
