// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import net.minecraft.world.level.chunk.ChunkSection;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.core.IRegistry;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.core.BlockPosition;
import java.util.HashMap;
import io.netty.buffer.Unpooled;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.world.level.levelgen.HeightMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_18_R2.CraftChunk;
import org.bukkit.Chunk;
import net.minecraft.network.PacketDataSerializer;

public final class Branch_18_PacketHandleChunk
{
    public void write(final PacketDataSerializer serializer, final Chunk chunk, final boolean needTile) {
        this.write(serializer, ((CraftChunk)chunk).getHandle(), needTile);
    }
    
    public void write(final PacketDataSerializer serializer, final net.minecraft.world.level.chunk.Chunk chunk, final boolean needTile) {
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        final Iterator iterator = chunk.e().iterator();
        Map.Entry<HeightMap.Type, HeightMap> entry = null;
        while (iterator.hasNext()) {
            entry = (Map.Entry<HeightMap.Type, HeightMap>)iterator.next();
            final HeightMap.Type heightType = entry.getKey();
            final HeightMap heightMap = entry.getValue();
            if (heightType.b()) {
                heightmapsNBT.a(heightType.a(), (NBTBase)new NBTTagLongArray(heightMap.a()));
            }
        }
        int chunkSize = 0;
        for (final ChunkSection section : chunk.d()) {
            chunkSize += section.k();
        }
        final byte[] bufferBytes = new byte[chunkSize];
        final PacketDataSerializer bufferByteBuf = new PacketDataSerializer(Unpooled.wrappedBuffer(bufferBytes));
        bufferByteBuf.writerIndex(0);
        for (final ChunkSection section2 : chunk.d()) {
            section2.b(bufferByteBuf);
        }
        serializer.a(heightmapsNBT);
        serializer.d(bufferBytes.length);
        serializer.writeBytes(bufferBytes);
        final Map<BlockPosition, TileEntity> blockEntityMap = needTile ? chunk.E() : new HashMap<BlockPosition, TileEntity>(0);
        serializer.a((Collection)blockEntityMap.entrySet(), (buf, entry) -> {
            final TileEntity blockEntity = entry.getValue();
            final NBTTagCompound entityNBT = blockEntity.aa_();
            final BlockPosition blockPos = blockEntity.p();
            buf.writeByte(SectionPosition.b(blockPos.u()) << 4 | SectionPosition.b(blockPos.w()));
            buf.writeShort(blockPos.v());
            buf.d(IRegistry.aa.a((Object)blockEntity.u()));
            buf.a(entityNBT.f() ? null : entityNBT);
        });
    }
}
