// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import com.viaversion.viaversion.api.type.types.version.Types1_8;
import io.netty.buffer.Unpooled;
import com.viaversion.viaversion.util.ChunkUtil;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.BaseChunk;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.Environment;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public class ChunkType1_8 extends Type<Chunk>
{
    private static final ChunkType1_8 WITH_SKYLIGHT;
    private static final ChunkType1_8 WITHOUT_SKYLIGHT;
    private final boolean hasSkyLight;
    
    public ChunkType1_8(final boolean hasSkyLight) {
        super(Chunk.class);
        this.hasSkyLight = hasSkyLight;
    }
    
    public static ChunkType1_8 forEnvironment(final Environment environment) {
        return (environment == Environment.NORMAL) ? ChunkType1_8.WITH_SKYLIGHT : ChunkType1_8.WITHOUT_SKYLIGHT;
    }
    
    @Override
    public Chunk read(final ByteBuf input) {
        final int chunkX = input.readInt();
        final int chunkZ = input.readInt();
        final boolean fullChunk = input.readBoolean();
        final int bitmask = input.readUnsignedShort();
        final int dataLength = Types.VAR_INT.readPrimitive(input);
        final byte[] data = new byte[dataLength];
        input.readBytes(data);
        if (fullChunk && bitmask == 0) {
            return new BaseChunk(chunkX, chunkZ, true, false, 0, new ChunkSection[16], null, new ArrayList<CompoundTag>());
        }
        try {
            return deserialize(chunkX, chunkZ, fullChunk, this.hasSkyLight, bitmask, data);
        }
        catch (final Throwable e) {
            Via.getPlatform().getLogger().log(Level.WARNING, "The server sent an invalid chunk data packet, returning an empty chunk instead", e);
            return ChunkUtil.createEmptyChunk(chunkX, chunkZ);
        }
    }
    
    @Override
    public void write(final ByteBuf output, final Chunk chunk) {
        output.writeInt(chunk.getX());
        output.writeInt(chunk.getZ());
        output.writeBoolean(chunk.isFullChunk());
        output.writeShort(chunk.getBitmask());
        final byte[] data = serialize(chunk);
        Types.VAR_INT.writePrimitive(output, data.length);
        output.writeBytes(data);
    }
    
    public static Chunk deserialize(final int chunkX, final int chunkZ, final boolean fullChunk, final boolean skyLight, final int bitmask, final byte[] data) {
        final ByteBuf input = Unpooled.wrappedBuffer(data);
        final ChunkSection[] sections = new ChunkSection[16];
        int[] biomeData = null;
        for (int i = 0; i < sections.length; ++i) {
            if ((bitmask & 1 << i) != 0x0) {
                sections[i] = Types1_8.CHUNK_SECTION.read(input);
            }
        }
        for (int i = 0; i < sections.length; ++i) {
            if ((bitmask & 1 << i) != 0x0) {
                sections[i].getLight().readBlockLight(input);
            }
        }
        if (skyLight) {
            for (int i = 0; i < sections.length; ++i) {
                if ((bitmask & 1 << i) != 0x0) {
                    sections[i].getLight().readSkyLight(input);
                }
            }
        }
        if (fullChunk) {
            biomeData = new int[256];
            for (int i = 0; i < 256; ++i) {
                biomeData[i] = input.readUnsignedByte();
            }
        }
        input.release();
        return new BaseChunk(chunkX, chunkZ, fullChunk, false, bitmask, sections, biomeData, new ArrayList<CompoundTag>());
    }
    
    public static byte[] serialize(final Chunk chunk) {
        final ByteBuf output = Unpooled.buffer();
        for (int i = 0; i < chunk.getSections().length; ++i) {
            if ((chunk.getBitmask() & 1 << i) != 0x0) {
                Types1_8.CHUNK_SECTION.write(output, chunk.getSections()[i]);
            }
        }
        for (int i = 0; i < chunk.getSections().length; ++i) {
            if ((chunk.getBitmask() & 1 << i) != 0x0) {
                chunk.getSections()[i].getLight().writeBlockLight(output);
            }
        }
        for (int i = 0; i < chunk.getSections().length; ++i) {
            if ((chunk.getBitmask() & 1 << i) != 0x0) {
                if (chunk.getSections()[i].getLight().hasSkyLight()) {
                    chunk.getSections()[i].getLight().writeSkyLight(output);
                }
            }
        }
        if (chunk.isFullChunk() && chunk.getBiomeData() != null) {
            for (final int biome : chunk.getBiomeData()) {
                output.writeByte((int)(byte)biome);
            }
        }
        final byte[] data = new byte[output.readableBytes()];
        output.readBytes(data);
        output.release();
        return data;
    }
    
    static {
        WITH_SKYLIGHT = new ChunkType1_8(true);
        WITHOUT_SKYLIGHT = new ChunkType1_8(false);
    }
}
