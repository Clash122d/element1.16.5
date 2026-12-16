// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_16_2;
import java.util.ArrayList;
import java.util.List;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_16_2;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_16;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.Protocol1_16_1To1_16_2;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;

public class WorldPacketRewriter1_16_2
{
    private static final BlockChangeRecord[] EMPTY_RECORDS;
    
    public static void register(final Protocol1_16_1To1_16_2 protocol) {
        final BlockRewriter<ClientboundPackets1_16> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_16, ?, ?, ?>)protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_16.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_16.BLOCK_UPDATE);
        blockRewriter.registerBlockBreakAck(ClientboundPackets1_16.BLOCK_BREAK_ACK);
        blockRewriter.registerLevelChunk(ClientboundPackets1_16.LEVEL_CHUNK, ChunkType1_16.TYPE, ChunkType1_16_2.TYPE);
        ((Protocol<ClientboundPackets1_16, ClientboundPackets1_16_2, SM, SU>)protocol).registerClientbound(ClientboundPackets1_16.CHUNK_BLOCKS_UPDATE, ClientboundPackets1_16_2.SECTION_BLOCKS_UPDATE, wrapper -> {
            wrapper.cancel();
            final int chunkX = wrapper.read((Type<Integer>)Types.INT);
            final int chunkZ = wrapper.read((Type<Integer>)Types.INT);
            final long chunkPosition = 0L;
            final long chunkPosition2 = chunkPosition | ((long)chunkX & 0x3FFFFFL) << 42;
            final long chunkPosition3 = chunkPosition2 | ((long)chunkZ & 0x3FFFFFL) << 20;
            final List<BlockChangeRecord>[] sectionRecords = new List[16];
            final BlockChangeRecord[] array;
            final BlockChangeRecord[] blockChangeRecord = array = wrapper.read(Types.BLOCK_CHANGE_ARRAY);
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final BlockChangeRecord record = array[i];
                final int chunkY = record.getY() >> 4;
                List<BlockChangeRecord> list = sectionRecords[chunkY];
                if (list == null) {
                    final Object o;
                    final int n;
                    list = (o[n] = new ArrayList());
                }
                final int blockId = protocol.getMappingData().getNewBlockStateId(record.getBlockId());
                list.add(new BlockChangeRecord1_16_2(record.getSectionX(), record.getSectionY(), record.getSectionZ(), blockId));
            }
            for (int chunkY2 = 0; chunkY2 < sectionRecords.length; ++chunkY2) {
                final List<BlockChangeRecord> sectionRecord = sectionRecords[chunkY2];
                if (sectionRecord != null) {
                    final PacketWrapper newPacket = wrapper.create(ClientboundPackets1_16_2.SECTION_BLOCKS_UPDATE);
                    newPacket.write(Types.LONG, chunkPosition3 | ((long)chunkY2 & 0xFFFFFL));
                    newPacket.write(Types.BOOLEAN, false);
                    newPacket.write(Types.VAR_LONG_BLOCK_CHANGE_ARRAY, sectionRecord.toArray(WorldPacketRewriter1_16_2.EMPTY_RECORDS));
                    newPacket.send(Protocol1_16_1To1_16_2.class);
                }
            }
            return;
        });
        blockRewriter.registerLevelEvent(ClientboundPackets1_16.LEVEL_EVENT, 1010, 2001);
    }
    
    static {
        EMPTY_RECORDS = new BlockChangeRecord[0];
    }
}
