// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import java.util.Optional;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.HandItemProvider;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_8;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.type.types.chunk.BulkChunkType1_8;
import java.util.List;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.BaseChunk;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_1;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.CommandBlockProvider;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_8;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.ClientWorld1_9;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.SoundEffectMappings1_9;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.PotionIdMappings1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.EffectIdMappings1_9;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;

public class WorldPacketRewriter1_9
{
    public static void register(final Protocol1_8To1_9 protocol) {
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.UPDATE_SIGN, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.handler(wrapper -> {
                    for (int i = 0; i < 4; ++i) {
                        final String line = wrapper.read(Types.STRING);
                        Protocol1_8To1_9.STRING_TO_JSON.write(wrapper, line);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.LEVEL_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final int id = wrapper.get((Type<Integer>)Types.INT, 0);
                    final int id2 = EffectIdMappings1_9.getNewId(id);
                    wrapper.set(Types.INT, 0, id2);
                    return;
                });
                this.handler(wrapper -> {
                    final int id3 = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (id3 == 2002) {
                        final int data = wrapper.get((Type<Integer>)Types.INT, 1);
                        final int newData = PotionIdMappings1_9.getNewPotionID(data);
                        wrapper.set(Types.INT, 1, newData);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.CUSTOM_SOUND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String name = Key.stripMinecraftNamespace(wrapper.get(Types.STRING, 0));
                    final SoundEffectMappings1_9 effect = SoundEffectMappings1_9.getByName(name);
                    int catid = 0;
                    String newname = name;
                    if (effect != null) {
                        catid = effect.getCategory().getId();
                        newname = effect.getNewName();
                    }
                    wrapper.set(Types.STRING, 0, newname);
                    wrapper.write(Types.VAR_INT, catid);
                    if (!(!Via.getConfig().cancelBlockSounds())) {
                        if (effect != null && effect.isBreakSound()) {
                            final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                            final int x = wrapper.passthrough((Type<Integer>)Types.INT);
                            final int y = wrapper.passthrough((Type<Integer>)Types.INT);
                            final int z = wrapper.passthrough((Type<Integer>)Types.INT);
                            if (tracker.interactedBlockRecently((int)Math.floor(x / 8.0), (int)Math.floor(y / 8.0), (int)Math.floor(z / 8.0))) {
                                wrapper.cancel();
                            }
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.LEVEL_CHUNK, wrapper -> {
            final ClientWorld1_9 clientWorld = wrapper.user().getClientWorld(Protocol1_8To1_9.class);
            final Chunk chunk = wrapper.read((Type<Chunk>)ChunkType1_8.forEnvironment(clientWorld.getEnvironment()));
            final long chunkHash = ChunkPosition.chunkKey(chunk.getX(), chunk.getZ());
            if (chunk.isFullChunk() && chunk.getBitmask() == 0) {
                wrapper.setPacketType(ClientboundPackets1_9.FORGET_LEVEL_CHUNK);
                wrapper.write(Types.INT, chunk.getX());
                wrapper.write(Types.INT, chunk.getZ());
                final CommandBlockProvider provider = Via.getManager().getProviders().get(CommandBlockProvider.class);
                provider.unloadChunk(wrapper.user(), chunk.getX(), chunk.getZ());
                clientWorld.getLoadedChunks().remove(chunkHash);
                if (Via.getConfig().isChunkBorderFix()) {
                    final BlockFace[] horizontal = BlockFace.HORIZONTAL;
                    int i = 0;
                    for (int length = horizontal.length; i < length; ++i) {
                        final BlockFace face = horizontal[i];
                        final int chunkX = chunk.getX() + face.modX();
                        final int chunkZ = chunk.getZ() + face.modZ();
                        if (!clientWorld.getLoadedChunks().contains(ChunkPosition.chunkKey(chunkX, chunkZ))) {
                            final PacketWrapper unloadChunk = wrapper.create(ClientboundPackets1_9.FORGET_LEVEL_CHUNK);
                            unloadChunk.write(Types.INT, chunkX);
                            unloadChunk.write(Types.INT, chunkZ);
                            unloadChunk.send(Protocol1_8To1_9.class);
                        }
                    }
                }
            }
            else {
                final ChunkType1_9_1 chunkType = ChunkType1_9_1.forEnvironment(clientWorld.getEnvironment());
                wrapper.write(chunkType, chunk);
                clientWorld.getLoadedChunks().add(chunkHash);
                if (Via.getConfig().isChunkBorderFix()) {
                    final BlockFace[] horizontal2 = BlockFace.HORIZONTAL;
                    int j = 0;
                    for (int length2 = horizontal2.length; j < length2; ++j) {
                        final BlockFace face2 = horizontal2[j];
                        final int chunkX2 = chunk.getX() + face2.modX();
                        final int chunkZ2 = chunk.getZ() + face2.modZ();
                        if (!clientWorld.getLoadedChunks().contains(ChunkPosition.chunkKey(chunkX2, chunkZ2))) {
                            final PacketWrapper emptyChunk = wrapper.create(ClientboundPackets1_9.LEVEL_CHUNK);
                            new BaseChunk(chunkX2, chunkZ2, true, false, 0, new ChunkSection[16], new int[256], new ArrayList<CompoundTag>());
                            final BaseChunk baseChunk;
                            final Chunk c = baseChunk;
                            emptyChunk.write(chunkType, c);
                            emptyChunk.send(Protocol1_8To1_9.class);
                        }
                    }
                }
            }
            return;
        });
        ((Protocol<ClientboundPackets1_8, ClientboundPackets1_9, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.MAP_BULK_CHUNK, null, wrapper -> {
            wrapper.cancel();
            final ClientWorld1_9 clientWorld2 = wrapper.user().getClientWorld(Protocol1_8To1_9.class);
            final Chunk[] chunks = wrapper.read(BulkChunkType1_8.TYPE);
            final ChunkType1_9_1 chunkType2 = ChunkType1_9_1.forEnvironment(clientWorld2.getEnvironment());
            final Chunk[] array;
            int k = 0;
            for (int length3 = array.length; k < length3; ++k) {
                final Chunk chunk2 = array[k];
                final PacketWrapper chunkData = wrapper.create(ClientboundPackets1_9.LEVEL_CHUNK);
                chunkData.write(chunkType2, chunk2);
                chunkData.send(Protocol1_8To1_9.class);
                clientWorld2.getLoadedChunks().add(ChunkPosition.chunkKey(chunk2.getX(), chunk2.getZ()));
                if (Via.getConfig().isChunkBorderFix()) {
                    final BlockFace[] horizontal3 = BlockFace.HORIZONTAL;
                    int l = 0;
                    for (int length4 = horizontal3.length; l < length4; ++l) {
                        final BlockFace face3 = horizontal3[l];
                        final int chunkX3 = chunk2.getX() + face3.modX();
                        final int chunkZ3 = chunk2.getZ() + face3.modZ();
                        if (!clientWorld2.getLoadedChunks().contains(ChunkPosition.chunkKey(chunkX3, chunkZ3))) {
                            final PacketWrapper emptyChunk2 = wrapper.create(ClientboundPackets1_9.LEVEL_CHUNK);
                            new BaseChunk(chunkX3, chunkZ3, true, false, 0, new ChunkSection[16], new int[256], new ArrayList<CompoundTag>());
                            final BaseChunk baseChunk2;
                            final Chunk c2 = baseChunk2;
                            emptyChunk2.write(chunkType2, c2);
                            emptyChunk2.send(Protocol1_8To1_9.class);
                        }
                    }
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.BLOCK_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    if (action == 1) {
                        final CompoundTag tag = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                        if (tag != null) {
                            final StringTag entityId = tag.getStringTag("EntityId");
                            if (entityId != null) {
                                final String entity = entityId.getValue();
                                final CompoundTag spawn = new CompoundTag();
                                spawn.putString("id", entity);
                                tag.put("SpawnData", spawn);
                            }
                            else {
                                final CompoundTag spawn2 = new CompoundTag();
                                spawn2.putString("id", "AreaEffectCloud");
                                tag.put("SpawnData", spawn2);
                            }
                        }
                    }
                    if (action == 2) {
                        final CommandBlockProvider provider = Via.getManager().getProviders().get(CommandBlockProvider.class);
                        provider.addOrUpdateBlock(wrapper.user(), wrapper.get(Types.BLOCK_POSITION1_8, 0), wrapper.get(Types.NAMED_COMPOUND_TAG, 0));
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.SIGN_UPDATE, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.handler(wrapper -> {
                    for (int i = 0; i < 4; ++i) {
                        final String line = wrapper.read(Types.STRING);
                        wrapper.write(Types.COMPONENT, ComponentUtil.plainToJson(line));
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.PLAYER_ACTION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_8);
                this.handler(wrapper -> {
                    final int status = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (status == 6) {
                        wrapper.cancel();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final int status2 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (status2 == 5 || status2 == 4 || status2 == 3) {
                        final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        if (entityTracker.isBlocking()) {
                            entityTracker.setBlocking(false);
                            if (!Via.getConfig().isShowShieldWhenSwordInHand()) {
                                entityTracker.setSecondHand(null);
                            }
                        }
                    }
                });
            }
        });
        ((Protocol<CU, CM, ServerboundPackets1_8, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.USE_ITEM, null, wrapper -> {
            final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.clearInputBuffer();
            wrapper.setPacketType(ServerboundPackets1_8.USE_ITEM_ON);
            wrapper.write(Types.BLOCK_POSITION1_8, new BlockPosition(-1, -1, -1));
            wrapper.write(Types.UNSIGNED_BYTE, (Short)255);
            final Item item = Via.getManager().getProviders().get(HandItemProvider.class).getHandItem(wrapper.user());
            if (Via.getConfig().isShieldBlocking() && wrapper.user().getProtocolInfo().protocolVersion().olderThan(ProtocolVersion.v1_21_4)) {
                final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                final boolean showShieldWhenSwordInHand = Via.getConfig().isShowShieldWhenSwordInHand();
                final boolean isSword = showShieldWhenSwordInHand ? tracker.hasSwordInHand() : (item != null && Protocol1_8To1_9.isSword(item.identifier()));
                if (isSword) {
                    if (hand == 0 && !tracker.isBlocking()) {
                        tracker.setBlocking(true);
                        if (!showShieldWhenSwordInHand && tracker.getItemInSecondHand() == null) {
                            final Item shield = new DataItem(442, (byte)1, (short)0, null);
                            tracker.setSecondHand(shield);
                        }
                    }
                    final boolean blockUsingMainHand = Via.getConfig().isNoDelayShieldBlocking() && !showShieldWhenSwordInHand;
                    if ((blockUsingMainHand && hand == 1) || (!blockUsingMainHand && hand == 0)) {
                        wrapper.cancel();
                    }
                }
                else {
                    if (!showShieldWhenSwordInHand) {
                        tracker.setSecondHand(null);
                    }
                    tracker.setBlocking(false);
                }
            }
            wrapper.write(Types.ITEM1_8, item);
            wrapper.write(Types.UNSIGNED_BYTE, (Short)0);
            wrapper.write(Types.UNSIGNED_BYTE, (Short)0);
            wrapper.write(Types.UNSIGNED_BYTE, (Short)0);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)protocol).registerServerbound(ServerboundPackets1_9.USE_ITEM_ON, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map(Types.VAR_INT, Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
                    if (hand != 0) {
                        wrapper.cancel();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final Item item = Via.getManager().getProviders().get(HandItemProvider.class).getHandItem(wrapper.user());
                    wrapper.write(Types.ITEM1_8, item);
                    return;
                });
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final CommandBlockProvider provider = Via.getManager().getProviders().get(CommandBlockProvider.class);
                    final BlockPosition pos = wrapper.get(Types.BLOCK_POSITION1_8, 0);
                    final Optional<CompoundTag> tag = provider.get(wrapper.user(), pos);
                    if (tag.isPresent()) {
                        final PacketWrapper updateBlockEntity = PacketWrapper.create(ClientboundPackets1_9.BLOCK_ENTITY_DATA, null, wrapper.user());
                        updateBlockEntity.write(Types.BLOCK_POSITION1_8, pos);
                        updateBlockEntity.write(Types.UNSIGNED_BYTE, (Short)2);
                        updateBlockEntity.write(Types.NAMED_COMPOUND_TAG, tag.get());
                        updateBlockEntity.scheduleSend(Protocol1_8To1_9.class);
                    }
                    return;
                });
                if (!Via.getConfig().cancelBlockSounds()) {
                    return;
                }
                this.handler(wrapper -> {
                    final int face = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    if (face != 255) {
                        final BlockPosition p = wrapper.get(Types.BLOCK_POSITION1_8, 0);
                        int x = p.x();
                        int y = p.y();
                        int z = p.z();
                        switch (face) {
                            case 0: {
                                --y;
                                break;
                            }
                            case 1: {
                                ++y;
                                break;
                            }
                            case 2: {
                                --z;
                                break;
                            }
                            case 3: {
                                ++z;
                                break;
                            }
                            case 4: {
                                --x;
                                break;
                            }
                            case 5: {
                                ++x;
                                break;
                            }
                        }
                        final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        tracker.addBlockInteraction(new BlockPosition(x, y, z));
                    }
                });
            }
        });
    }
}
