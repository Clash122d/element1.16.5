// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.util.Map;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.util.UUIDUtil;
import java.util.UUID;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.CompactArrayUtil;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_16;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_15;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.Protocol1_15_2To1_16;

public class WorldPacketRewriter1_16
{
    public static void register(final Protocol1_15_2To1_16 protocol) {
        final BlockRewriter<ClientboundPackets1_15> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_15, ?, ?, ?>)protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_15.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_15.BLOCK_UPDATE);
        blockRewriter.registerChunkBlocksUpdate(ClientboundPackets1_15.CHUNK_BLOCKS_UPDATE);
        blockRewriter.registerBlockBreakAck(ClientboundPackets1_15.BLOCK_BREAK_ACK);
        blockRewriter.registerLevelChunk(ClientboundPackets1_15.LEVEL_CHUNK, ChunkType1_15.TYPE, ChunkType1_16.TYPE, (connection, chunk) -> {
            chunk.setIgnoreOldLightData(chunk.isFullChunk());
            final CompoundTag heightMaps = chunk.getHeightMap();
            heightMaps.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Tag heightMapTag = iterator.next();
                final LongArrayTag heightMap = (LongArrayTag)heightMapTag;
                final int[] heightMapData = new int[256];
                CompactArrayUtil.iterateCompactArray(9, heightMapData.length, heightMap.getValue(), (i, v) -> heightMapData[i] = v);
                heightMap.setValue(CompactArrayUtil.createCompactArrayWithPadding(9, heightMapData.length, i -> heightMapData[i]));
            }
            if (chunk.getBlockEntities() == null) {
                return;
            }
            else {
                chunk.getBlockEntities().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final CompoundTag blockEntity = iterator2.next();
                    handleBlockEntity(protocol, connection, blockEntity);
                }
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_15.LIGHT_UPDATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> wrapper.write(Types.BOOLEAN, true));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_15.BLOCK_ENTITY_DATA, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            final CompoundTag tag = wrapper.passthrough(Types.NAMED_COMPOUND_TAG);
            handleBlockEntity(protocol, wrapper.user(), tag);
            return;
        });
        blockRewriter.registerLevelEvent(ClientboundPackets1_15.LEVEL_EVENT, 1010, 2001);
    }
    
    private static void handleBlockEntity(final Protocol1_15_2To1_16 protocol, final UserConnection connection, final CompoundTag compoundTag) {
        final StringTag idTag = compoundTag.getStringTag("id");
        if (idTag == null) {
            return;
        }
        final String id = Key.namespaced(idTag.getValue());
        if (id.equals("minecraft:conduit")) {
            final Tag targetUuidTag = compoundTag.remove("target_uuid");
            if (!(targetUuidTag instanceof StringTag)) {
                return;
            }
            final UUID targetUuid = UUID.fromString((String)targetUuidTag.getValue());
            compoundTag.put("Target", new IntArrayTag(UUIDUtil.toIntArray(targetUuid)));
        }
        else if (id.equals("minecraft:skull") && compoundTag.getCompoundTag("Owner") != null) {
            final CompoundTag ownerTag = compoundTag.removeUnchecked("Owner");
            final Tag ownerUuidTag = ownerTag.remove("Id");
            if (ownerUuidTag instanceof final StringTag stringTag) {
                final UUID ownerUuid = UUID.fromString(stringTag.getValue());
                ownerTag.put("Id", new IntArrayTag(UUIDUtil.toIntArray(ownerUuid)));
            }
            final CompoundTag skullOwnerTag = new CompoundTag();
            for (final Map.Entry<String, Tag> entry : ownerTag.entrySet()) {
                skullOwnerTag.put(entry.getKey(), entry.getValue());
            }
            compoundTag.put("SkullOwner", skullOwnerTag);
        }
        else if (id.equals("minecraft:sign")) {
            for (int i = 1; i <= 4; ++i) {
                final StringTag line = compoundTag.getStringTag("Text" + i);
                if (line != null) {
                    final JsonElement text = protocol.getComponentRewriter().processText(connection, line.getValue());
                    compoundTag.putString("Text" + i, text.toString());
                }
            }
        }
        else if (id.equals("minecraft:mob_spawner")) {
            final CompoundTag spawnDataTag = compoundTag.getCompoundTag("SpawnData");
            if (spawnDataTag != null) {
                final StringTag spawnDataIdTag = spawnDataTag.getStringTag("id");
                if (spawnDataIdTag != null && spawnDataIdTag.getValue().equals("minecraft:zombie_pigman")) {
                    spawnDataIdTag.setValue("minecraft:zombified_piglin");
                }
            }
        }
    }
}
