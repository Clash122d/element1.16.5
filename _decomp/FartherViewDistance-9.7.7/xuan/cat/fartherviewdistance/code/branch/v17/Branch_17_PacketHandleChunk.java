// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import net.minecraft.world.level.chunk.ChunkSection;
import com.destroystokyo.paper.antixray.ChunkPacketInfo;
import java.util.List;
import java.util.BitSet;
import java.util.Iterator;
import net.minecraft.world.level.ChunkCoordIntPair;
import java.util.Collection;
import net.minecraft.world.level.block.entity.TileEntity;
import java.util.ArrayList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagLongArray;
import net.minecraft.world.level.levelgen.HeightMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import org.bukkit.craftbukkit.v1_17_R1.CraftChunk;
import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import java.util.function.Consumer;
import org.bukkit.Chunk;

public final class Branch_17_PacketHandleChunk
{
    public PacketPlayOutMapChunk createMapChunkPacket(final Chunk chunk, final boolean needTile, final Consumer<Integer> consumeTraffic) {
        return this.createMapChunkPacket(((CraftChunk)chunk).getHandle(), needTile, consumeTraffic);
    }
    
    public PacketPlayOutMapChunk createMapChunkPacket(final net.minecraft.world.level.chunk.Chunk chunk, final boolean needTile, final Consumer<Integer> consumeTraffic) {
        final PacketDataSerializer serializer = new PacketDataSerializer(Unpooled.buffer().writerIndex(0));
        final ChunkCoordIntPair chunkPos = chunk.getPos();
        final int positionX = chunkPos.b;
        final int positionZ = chunkPos.c;
        final NBTTagCompound heightNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunk.e()) {
            final HeightMap.Type heightType = entry.getKey();
            final HeightMap heightMap = entry.getValue();
            if (heightType.b()) {
                heightNBT.set(heightType.a(), (NBTBase)new NBTTagLongArray(heightMap.a()));
            }
        }
        final int[] biomeBytes = chunk.getBiomeIndex().a();
        final byte[] chunkBytes = new byte[this.getExistDataSection(chunk)];
        final BitSet existDataSection = this.extractChunkData(new PacketDataSerializer(Unpooled.wrappedBuffer(chunkBytes).writerIndex(0)), chunk);
        final List<NBTTagCompound> titleEntityNBT = new ArrayList<NBTTagCompound>();
        if (needTile) {
            for (final TileEntity tileEntity : chunk.getTileEntities().values()) {
                titleEntityNBT.add(tileEntity.Z_());
            }
        }
        serializer.writeInt(positionX);
        serializer.writeInt(positionZ);
        serializer.a(existDataSection);
        serializer.a(heightNBT);
        serializer.a(biomeBytes);
        serializer.d(chunkBytes.length);
        serializer.writeBytes(chunkBytes);
        serializer.a((Collection)titleEntityNBT, PacketDataSerializer::a);
        consumeTraffic.accept(serializer.readableBytes());
        return new PacketPlayOutMapChunk(serializer);
    }
    
    private BitSet extractChunkData(final PacketDataSerializer buf, final net.minecraft.world.level.chunk.Chunk chunk) {
        final BitSet bitSet = new BitSet();
        final ChunkSection[] sections = chunk.getSections();
        for (int index = 0, length = sections.length; index < length; ++index) {
            final ChunkSection levelChunkSection = sections[index];
            if (levelChunkSection != net.minecraft.world.level.chunk.Chunk.a && !levelChunkSection.c()) {
                bitSet.set(index);
                try {
                    levelChunkSection.write(buf, (ChunkPacketInfo)null);
                }
                catch (final NoSuchMethodError noSuchMethodError) {
                    levelChunkSection.b(buf);
                }
            }
        }
        return bitSet;
    }
    
    private int getExistDataSection(final net.minecraft.world.level.chunk.Chunk chunk) {
        int existDataSection = 0;
        for (final ChunkSection levelChunkSection : chunk.getSections()) {
            if (levelChunkSection != net.minecraft.world.level.chunk.Chunk.a && !levelChunkSection.c()) {
                existDataSection += levelChunkSection.j();
            }
        }
        return existDataSection;
    }
}
