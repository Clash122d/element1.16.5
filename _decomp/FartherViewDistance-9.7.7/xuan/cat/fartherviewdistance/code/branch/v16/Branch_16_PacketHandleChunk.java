// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v16;

import net.minecraft.server.v1_16_R3.ChunkSection;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.BiomeStorage;
import java.util.List;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.PacketDataSerializer;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTTagLongArray;
import net.minecraft.server.v1_16_R3.HeightMap;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import org.bukkit.Chunk;
import net.minecraft.server.v1_16_R3.PacketPlayOutMapChunk;
import java.lang.reflect.Field;

public final class Branch_16_PacketHandleChunk
{
    private Field field_positionX;
    private Field field_positionZ;
    private Field field_existDataSection;
    private Field field_heightNBT;
    private Field field_biomeBytes;
    private Field field_chunkBytes;
    private Field field_titleEntityNBT;
    private Field field_isFullChunk;
    
    public Branch_16_PacketHandleChunk() {
        this.field_positionX = null;
        this.field_positionZ = null;
        this.field_existDataSection = null;
        this.field_heightNBT = null;
        this.field_biomeBytes = null;
        this.field_chunkBytes = null;
        this.field_titleEntityNBT = null;
        this.field_isFullChunk = null;
        try {
            final Class<PacketPlayOutMapChunk> chunkClass = PacketPlayOutMapChunk.class;
            this.field_positionX = chunkClass.getDeclaredField("a");
            this.field_positionZ = chunkClass.getDeclaredField("b");
            this.field_existDataSection = chunkClass.getDeclaredField("c");
            this.field_heightNBT = chunkClass.getDeclaredField("d");
            this.field_biomeBytes = chunkClass.getDeclaredField("e");
            this.field_chunkBytes = chunkClass.getDeclaredField("f");
            this.field_titleEntityNBT = chunkClass.getDeclaredField("g");
            this.field_isFullChunk = chunkClass.getDeclaredField("h");
            this.field_positionX.setAccessible(true);
            this.field_positionZ.setAccessible(true);
            this.field_existDataSection.setAccessible(true);
            this.field_heightNBT.setAccessible(true);
            this.field_biomeBytes.setAccessible(true);
            this.field_chunkBytes.setAccessible(true);
            this.field_titleEntityNBT.setAccessible(true);
            this.field_isFullChunk.setAccessible(true);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
    
    public PacketPlayOutMapChunk createMapChunkPacket(final Chunk chunk, final int existChunkSection, final boolean needTile) {
        return this.createMapChunkPacket(((CraftChunk)chunk).getHandle(), existChunkSection, needTile);
    }
    
    public PacketPlayOutMapChunk createMapChunkPacket(final net.minecraft.server.v1_16_R3.Chunk chunk, final int existChunkSection, final boolean needTile) {
        try {
            final ChunkCoordIntPair chunkPos = chunk.getPos();
            final PacketPlayOutMapChunk packet = new PacketPlayOutMapChunk();
            final int positionX = chunkPos.x;
            final int positionZ = chunkPos.z;
            final NBTTagCompound heightNBT = new NBTTagCompound();
            int[] biomeBytes = null;
            final List<NBTTagCompound> titleEntityNBT = new ArrayList<NBTTagCompound>();
            final boolean isFullChunk = existChunkSection == 65535;
            final BiomeStorage biomeStorage = chunk.getBiomeIndex();
            for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunk.f()) {
                final HeightMap.Type heightType = entry.getKey();
                final HeightMap heightMap = entry.getValue();
                if (heightType.c()) {
                    heightNBT.set(heightType.b(), (NBTBase)new NBTTagLongArray(heightMap.a()));
                }
            }
            if (isFullChunk && biomeStorage != null) {
                biomeBytes = biomeStorage.a();
            }
            final byte[] chunkBytes = new byte[this.getTotalByteLength(chunk, existChunkSection, isFullChunk)];
            final int existDataSection = this.getExistDataSection(new PacketDataSerializer(this.createChunkByteBuf(chunkBytes)), chunk, existChunkSection, isFullChunk);
            if (needTile) {
                for (final Map.Entry<BlockPosition, TileEntity> entry2 : chunk.getTileEntities().entrySet()) {
                    final BlockPosition blockPosition = entry2.getKey();
                    final TileEntity tileEntity = entry2.getValue();
                    final int sectionY = blockPosition.getY() >> 4;
                    if (!isFullChunk && (existChunkSection & 1 << sectionY) == 0x0) {
                        continue;
                    }
                    titleEntityNBT.add(tileEntity.b());
                }
            }
            this.field_positionX.set(packet, positionX);
            this.field_positionZ.set(packet, positionZ);
            this.field_existDataSection.set(packet, existDataSection);
            this.field_heightNBT.set(packet, heightNBT);
            this.field_biomeBytes.set(packet, biomeBytes);
            this.field_chunkBytes.set(packet, chunkBytes);
            this.field_titleEntityNBT.set(packet, titleEntityNBT);
            this.field_isFullChunk.set(packet, isFullChunk);
            return packet;
        }
        catch (final Exception exception) {
            exception.printStackTrace();
            return new PacketPlayOutMapChunk(chunk, existChunkSection);
        }
    }
    
    private ByteBuf createChunkByteBuf(final byte[] chunkBytes) {
        final ByteBuf byteBuf = Unpooled.wrappedBuffer(chunkBytes);
        byteBuf.writerIndex(0);
        return byteBuf;
    }
    
    private int getExistDataSection(final PacketDataSerializer dataSerializer, final net.minecraft.server.v1_16_R3.Chunk chunk, final int existChunkSection, final boolean isFullChunk) {
        int existDataSection = 0;
        final ChunkSection[] chunkSections = chunk.getSections();
        for (int length = chunkSections.length, sectionY = 0; sectionY < length; ++sectionY) {
            final ChunkSection chunkSection = chunkSections[sectionY];
            if (chunkSection != net.minecraft.server.v1_16_R3.Chunk.a && (!isFullChunk || !chunkSection.c()) && (existChunkSection & 1 << sectionY) != 0x0) {
                existDataSection |= 1 << sectionY;
                chunkSection.b(dataSerializer);
            }
        }
        return existDataSection;
    }
    
    private int getTotalByteLength(final net.minecraft.server.v1_16_R3.Chunk chunk, final int existChunkSection, final boolean isFullChunk) {
        int byteLength = 0;
        final ChunkSection[] chunkSections = chunk.getSections();
        for (int length = chunkSections.length, sectionY = 0; sectionY < length; ++sectionY) {
            final ChunkSection chunkSection = chunkSections[sectionY];
            if (chunkSection != net.minecraft.server.v1_16_R3.Chunk.a && (!isFullChunk || !chunkSection.c()) && (existChunkSection & 1 << sectionY) != 0x0) {
                byteLength += chunkSection.j();
            }
        }
        return byteLength;
    }
}
