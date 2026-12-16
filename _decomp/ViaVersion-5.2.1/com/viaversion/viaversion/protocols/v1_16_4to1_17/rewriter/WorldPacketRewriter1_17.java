// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_16_2;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import java.util.BitSet;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_17;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_16_2;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.Protocol1_16_4To1_17;

public final class WorldPacketRewriter1_17
{
    public static void register(final Protocol1_16_4To1_17 protocol) {
        final BlockRewriter<ClientboundPackets1_16_2> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_16_2, ?, ?, ?>)protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_16_2.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_16_2.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate(ClientboundPackets1_16_2.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerBlockBreakAck(ClientboundPackets1_16_2.BLOCK_BREAK_ACK);
        ((Protocol<ClientboundPackets1_16_2, ClientboundPackets1_17, SM, SU>)protocol).registerClientbound(ClientboundPackets1_16_2.SET_BORDER, null, wrapper -> {
            final int type = wrapper.read((Type<Integer>)Types.VAR_INT);
            final ClientboundPacketType packetType = switch (type) {
                case 0 -> ClientboundPackets1_17.SET_BORDER_SIZE;
                case 1 -> ClientboundPackets1_17.SET_BORDER_LERP_SIZE;
                case 2 -> ClientboundPackets1_17.SET_BORDER_CENTER;
                case 3 -> ClientboundPackets1_17.INITIALIZE_BORDER;
                case 4 -> ClientboundPackets1_17.SET_BORDER_WARNING_DELAY;
                case 5 -> ClientboundPackets1_17.SET_BORDER_WARNING_DISTANCE;
                default -> throw new IllegalArgumentException("Invalid world border type received: " + type);
            };
            wrapper.setPacketType(packetType);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_16_2.LIGHT_UPDATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final int skyLightMask = wrapper.read((Type<Integer>)Types.VAR_INT);
                    final int blockLightMask = wrapper.read((Type<Integer>)Types.VAR_INT);
                    wrapper.write(Types.LONG_ARRAY_PRIMITIVE, this.toBitSetLongArray(skyLightMask));
                    wrapper.write(Types.LONG_ARRAY_PRIMITIVE, this.toBitSetLongArray(blockLightMask));
                    wrapper.write(Types.LONG_ARRAY_PRIMITIVE, this.toBitSetLongArray(wrapper.read((Type<Integer>)Types.VAR_INT)));
                    wrapper.write(Types.LONG_ARRAY_PRIMITIVE, this.toBitSetLongArray(wrapper.read((Type<Integer>)Types.VAR_INT)));
                    this.writeLightArrays(wrapper, skyLightMask);
                    this.writeLightArrays(wrapper, blockLightMask);
                });
            }
            
            private void writeLightArrays(final PacketWrapper wrapper, final int bitMask) {
                final List<byte[]> light = new ArrayList<byte[]>();
                for (int i = 0; i < 18; ++i) {
                    if (this.isSet(bitMask, i)) {
                        light.add(wrapper.read(Types.BYTE_ARRAY_PRIMITIVE));
                    }
                }
                wrapper.write(Types.VAR_INT, light.size());
                for (final byte[] bytes : light) {
                    wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, bytes);
                }
            }
            
            private long[] toBitSetLongArray(final int bitmask) {
                return new long[] { bitmask };
            }
            
            private boolean isSet(final int mask, final int i) {
                return (mask & 1 << i) != 0x0;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_16_2.LEVEL_CHUNK, wrapper -> {
            final Chunk chunk = wrapper.read(ChunkType1_16_2.TYPE);
            if (!chunk.isFullChunk()) {
                writeMultiBlockChangePacket(wrapper, chunk);
                wrapper.cancel();
                return;
            }
            else {
                wrapper.write(new ChunkType1_17(chunk.getSections().length), chunk);
                chunk.setChunkMask(BitSet.valueOf(new long[] { chunk.getBitmask() }));
                blockRewriter.handleChunk(chunk);
                return;
            }
        });
        blockRewriter.registerLevelEvent(ClientboundPackets1_16_2.LEVEL_EVENT, 1010, 2001);
    }
    
    private static void writeMultiBlockChangePacket(final PacketWrapper wrapper, final Chunk chunk) {
        long chunkPosition = ((long)chunk.getX() & 0x3FFFFFL) << 42;
        chunkPosition |= ((long)chunk.getZ() & 0x3FFFFFL) << 20;
        final ChunkSection[] sections = chunk.getSections();
        for (int chunkY = 0; chunkY < sections.length; ++chunkY) {
            final ChunkSection section = sections[chunkY];
            if (section != null) {
                final PacketWrapper blockChangePacket = wrapper.create(ClientboundPackets1_17.SECTION_BLOCKS_UPDATE);
                blockChangePacket.write(Types.LONG, chunkPosition | ((long)chunkY & 0xFFFFFL));
                blockChangePacket.write(Types.BOOLEAN, true);
                final BlockChangeRecord[] blockChangeRecords = new BlockChangeRecord[4096];
                final DataPalette palette = section.palette(PaletteType.BLOCKS);
                int j = 0;
                for (int x = 0; x < 16; ++x) {
                    for (int y = 0; y < 16; ++y) {
                        for (int z = 0; z < 16; ++z) {
                            final int blockStateId = Protocol1_16_4To1_17.MAPPINGS.getNewBlockStateId(palette.idAt(x, y, z));
                            blockChangeRecords[j++] = new BlockChangeRecord1_16_2(x, y, z, blockStateId);
                        }
                    }
                }
                blockChangePacket.write(Types.VAR_LONG_BLOCK_CHANGE_ARRAY, blockChangeRecords);
                blockChangePacket.send(Protocol1_16_4To1_17.class);
            }
        }
    }
}
