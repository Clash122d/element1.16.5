// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v19;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.chunk.ChunkSection;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.core.BlockPosition;
import java.util.HashMap;
import io.netty.buffer.Unpooled;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.world.level.levelgen.HeightMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.network.PacketDataSerializer;

public final class Branch_19_PacketHandleChunk
{
    public void write(final PacketDataSerializer serializer, final Chunk chunk, final boolean needTile) {
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunk.e()) {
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
            section2.c(bufferByteBuf);
        }
        serializer.a(heightmapsNBT);
        serializer.d(bufferBytes.length);
        serializer.writeBytes(bufferBytes);
        final Map<BlockPosition, TileEntity> blockEntityMap = needTile ? chunk.E() : new HashMap<BlockPosition, TileEntity>(0);
        serializer.a((Collection)blockEntityMap.entrySet(), (buf, entry) -> {
            final TileEntity blockEntity = entry.getValue();
            final NBTTagCompound entityNBT = blockEntity.aq_();
            final BlockPosition blockPos = blockEntity.p();
            buf.writeByte(SectionPosition.b(blockPos.u()) << 4 | SectionPosition.b(blockPos.w()));
            buf.writeShort(blockPos.v());
            buf.d(BuiltInRegistries.l.a((Object)blockEntity.u()));
            buf.a(entityNBT.g() ? null : entityNBT);
        });
    }
}
