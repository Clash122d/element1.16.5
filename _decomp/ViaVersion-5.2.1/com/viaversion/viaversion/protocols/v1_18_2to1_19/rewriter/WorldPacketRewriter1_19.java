// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_18;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.packet.ClientboundPackets1_18;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.Protocol1_18_2To1_19;

public final class WorldPacketRewriter1_19
{
    public static void register(final Protocol1_18_2To1_19 protocol) {
        final BlockRewriter<ClientboundPackets1_18> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_18, ?, ?, ?>)protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_18.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_18.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate(ClientboundPackets1_18.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent(ClientboundPackets1_18.LEVEL_EVENT, 1010, 2001);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_18.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_18::new);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)protocol).cancelClientbound(ClientboundPackets1_18.BLOCK_BREAK_ACK);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)protocol).registerServerbound(ServerboundPackets1_19.SET_BEACON, wrapper -> {
            if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
            }
            else {
                wrapper.write(Types.VAR_INT, -1);
            }
            if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
            }
            else {
                wrapper.write(Types.VAR_INT, -1);
            }
        });
    }
}
