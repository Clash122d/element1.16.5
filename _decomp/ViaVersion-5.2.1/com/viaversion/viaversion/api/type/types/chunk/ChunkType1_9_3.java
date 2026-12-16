// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.BaseChunk;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.ChunkUtil;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.type.types.version.Types1_9;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.Environment;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public class ChunkType1_9_3 extends Type<Chunk>
{
    private static final ChunkType1_9_3 WITH_SKYLIGHT;
    private static final ChunkType1_9_3 WITHOUT_SKYLIGHT;
    private final boolean hasSkyLight;
    
    public ChunkType1_9_3(final boolean hasSkyLight) {
        super(Chunk.class);
        this.hasSkyLight = hasSkyLight;
    }
    
    public static ChunkType1_9_3 forEnvironment(final Environment environment) {
        return (environment == Environment.NORMAL) ? ChunkType1_9_3.WITH_SKYLIGHT : ChunkType1_9_3.WITHOUT_SKYLIGHT;
    }
    
    @Override
    public Chunk read(final ByteBuf input) {
        final int chunkX = input.readInt();
        final int chunkZ = input.readInt();
        final boolean fullChunk = input.readBoolean();
        final int primaryBitmask = Types.VAR_INT.readPrimitive(input);
        final ByteBuf data = input.readSlice(Types.VAR_INT.readPrimitive(input));
        final ChunkSection[] sections = new ChunkSection[16];
        final int[] biomeData = (int[])(fullChunk ? new int[256] : null);
        try {
            for (int i = 0; i < 16; ++i) {
                if ((primaryBitmask & 1 << i) != 0x0) {
                    final ChunkSection section = Types1_9.CHUNK_SECTION.read(data);
                    sections[i] = section;
                    section.getLight().readBlockLight(data);
                    if (this.hasSkyLight) {
                        section.getLight().readSkyLight(data);
                    }
                }
            }
            if (fullChunk) {
                for (int i = 0; i < 256; ++i) {
                    biomeData[i] = (data.readByte() & 0xFF);
                }
            }
        }
        catch (final Throwable e) {
            Via.getPlatform().getLogger().log(Level.WARNING, "The server sent an invalid chunk data packet, returning an empty chunk instead", e);
            return ChunkUtil.createEmptyChunk(chunkX, chunkZ);
        }
        final List<CompoundTag> nbtData = new ArrayList<CompoundTag>(Arrays.asList((CompoundTag[])Types.NAMED_COMPOUND_TAG_ARRAY.read(input)));
        return new BaseChunk(chunkX, chunkZ, fullChunk, false, primaryBitmask, sections, biomeData, nbtData);
    }
    
    @Override
    public void write(final ByteBuf output, final Chunk chunk) {
        output.writeInt(chunk.getX());
        output.writeInt(chunk.getZ());
        output.writeBoolean(chunk.isFullChunk());
        Types.VAR_INT.writePrimitive(output, chunk.getBitmask());
        final ByteBuf buf = output.alloc().buffer();
        try {
            for (int i = 0; i < 16; ++i) {
                final ChunkSection section = chunk.getSections()[i];
                if (section != null) {
                    Types1_9.CHUNK_SECTION.write(buf, section);
                    section.getLight().writeBlockLight(buf);
                    if (section.getLight().hasSkyLight()) {
                        section.getLight().writeSkyLight(buf);
                    }
                }
            }
            buf.readerIndex(0);
            Types.VAR_INT.writePrimitive(output, buf.readableBytes() + (chunk.isBiomeData() ? 256 : 0));
            output.writeBytes(buf);
        }
        finally {
            buf.release();
        }
        if (chunk.isBiomeData()) {
            for (final int biome : chunk.getBiomeData()) {
                output.writeByte((int)(byte)biome);
            }
        }
        Types.NAMED_COMPOUND_TAG_ARRAY.write(output, chunk.getBlockEntities().toArray(new CompoundTag[0]));
    }
    
    static {
        WITH_SKYLIGHT = new ChunkType1_9_3(true);
        WITHOUT_SKYLIGHT = new ChunkType1_9_3(false);
    }
}
