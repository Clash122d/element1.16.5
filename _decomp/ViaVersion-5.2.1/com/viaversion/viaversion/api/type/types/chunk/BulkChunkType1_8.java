// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public class BulkChunkType1_8 extends Type<Chunk[]>
{
    public static final Type<Chunk[]> TYPE;
    private static final int BLOCKS_PER_SECTION = 4096;
    private static final int BLOCKS_BYTES = 8192;
    private static final int LIGHT_BYTES = 2048;
    private static final int BIOME_BYTES = 256;
    
    public BulkChunkType1_8() {
        super(Chunk[].class);
    }
    
    @Override
    public Chunk[] read(final ByteBuf input) {
        final boolean skyLight = input.readBoolean();
        final int count = Types.VAR_INT.readPrimitive(input);
        final Chunk[] chunks = new Chunk[count];
        final ChunkBulkSection[] chunkInfo = new ChunkBulkSection[count];
        for (int i = 0; i < chunkInfo.length; ++i) {
            chunkInfo[i] = new ChunkBulkSection(input, skyLight);
        }
        for (int i = 0; i < chunks.length; ++i) {
            final ChunkBulkSection chunkBulkSection = chunkInfo[i];
            chunkBulkSection.readData(input);
            chunks[i] = ChunkType1_8.deserialize(chunkBulkSection.chunkX, chunkBulkSection.chunkZ, true, skyLight, chunkBulkSection.bitmask, chunkBulkSection.data());
        }
        return chunks;
    }
    
    @Override
    public void write(final ByteBuf output, final Chunk[] chunks) {
        boolean skyLight = false;
    Label_0095:
        for (final Chunk chunk : chunks) {
            for (final ChunkSection section : chunk.getSections()) {
                if (section != null && section.getLight().hasSkyLight()) {
                    skyLight = true;
                    break Label_0095;
                }
            }
        }
        output.writeBoolean(skyLight);
        Types.VAR_INT.writePrimitive(output, chunks.length);
        for (final Chunk chunk : chunks) {
            output.writeInt(chunk.getX());
            output.writeInt(chunk.getZ());
            output.writeShort(chunk.getBitmask());
        }
        for (final Chunk chunk : chunks) {
            output.writeBytes(ChunkType1_8.serialize(chunk));
        }
    }
    
    static {
        TYPE = new BulkChunkType1_8();
    }
    
    public static final class ChunkBulkSection
    {
        private final int chunkX;
        private final int chunkZ;
        private final int bitmask;
        private final byte[] data;
        
        public ChunkBulkSection(final ByteBuf input, final boolean skyLight) {
            this.chunkX = input.readInt();
            this.chunkZ = input.readInt();
            this.bitmask = input.readUnsignedShort();
            final int setSections = Integer.bitCount(this.bitmask);
            this.data = new byte[setSections * (8192 + (skyLight ? 4096 : 2048)) + 256];
        }
        
        public void readData(final ByteBuf input) {
            input.readBytes(this.data);
        }
        
        public int chunkX() {
            return this.chunkX;
        }
        
        public int chunkZ() {
            return this.chunkZ;
        }
        
        public int bitmask() {
            return this.bitmask;
        }
        
        public byte[] data() {
            return this.data;
        }
    }
}
