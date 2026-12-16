// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13to1_13_1.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_13;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.Protocol1_13To1_13_1;

public class WorldPacketRewriter1_13_1
{
    public static void register(final Protocol1_13To1_13_1 protocol) {
        final BlockRewriter<ClientboundPackets1_13> blockRewriter = BlockRewriter.legacy((Protocol<ClientboundPackets1_13, ?, ?, ?>)protocol);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_13To1_13_1.class);
            final Chunk chunk = wrapper.passthrough((Type<Chunk>)ChunkType1_13.forEnvironment(clientWorld.getEnvironment()));
            blockRewriter.handleChunk(chunk);
            return;
        });
        blockRewriter.registerBlockEvent(ClientboundPackets1_13.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_13.BLOCK_UPDATE);
        blockRewriter.registerChunkBlocksUpdate(ClientboundPackets1_13.CHUNK_BLOCKS_UPDATE);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.LEVEL_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final int id = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (id == 2000) {
                        final int data = wrapper.get((Type<Integer>)Types.INT, 1);
                        switch (data) {
                            case 1: {
                                wrapper.set(Types.INT, 1, 2);
                                break;
                            }
                            case 0:
                            case 3:
                            case 6: {
                                wrapper.set(Types.INT, 1, 4);
                                break;
                            }
                            case 2:
                            case 5:
                            case 8: {
                                wrapper.set(Types.INT, 1, 5);
                                break;
                            }
                            case 7: {
                                wrapper.set(Types.INT, 1, 3);
                                break;
                            }
                            default: {
                                wrapper.set(Types.INT, 1, 0);
                                break;
                            }
                        }
                    }
                    else if (id == 1010) {
                        wrapper.set(Types.INT, 1, protocol.getMappingData().getNewItemId(wrapper.get((Type<Integer>)Types.INT, 1)));
                    }
                    else if (id == 2001) {
                        wrapper.set(Types.INT, 1, protocol.getMappingData().getNewBlockStateId(wrapper.get((Type<Integer>)Types.INT, 1)));
                    }
                });
            }
        });
    }
}
