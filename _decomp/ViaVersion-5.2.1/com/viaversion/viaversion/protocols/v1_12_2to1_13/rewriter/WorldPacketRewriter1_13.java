// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.util.IdAndData;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.ParticleIdMappings1_13;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_13;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_3;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.NamedSoundMappings1_13;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionHandler;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionData;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.storage.BlockStorage;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.BlockEntityProvider;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.Optional;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.PaintingProvider;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ClientboundPackets1_12_1;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;

public class WorldPacketRewriter1_13
{
    private static final IntSet VALID_BIOMES;
    
    public static void register(final Protocol1_12_2To1_13 protocol) {
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.ADD_PAINTING, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.handler(wrapper -> {
                    final PaintingProvider provider = Via.getManager().getProviders().get(PaintingProvider.class);
                    final String motive = wrapper.read(Types.STRING);
                    final Optional<Integer> id = provider.getIntByIdentifier(motive);
                    if (id.isEmpty() && !Via.getConfig().isSuppressConversionWarnings()) {
                        Protocol1_12_2To1_13.LOGGER.warning("Could not find painting motive: " + motive + " falling back to default (0)");
                    }
                    wrapper.write(Types.VAR_INT, id.orElse(0));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.BLOCK_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.handler(wrapper -> {
                    final BlockPosition position = wrapper.get(Types.BLOCK_POSITION1_8, 0);
                    final short action = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final CompoundTag tag = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                    final BlockEntityProvider provider = Via.getManager().getProviders().get(BlockEntityProvider.class);
                    final int newId = provider.transform(wrapper.user(), position, tag, true);
                    if (newId != -1) {
                        final BlockStorage storage = wrapper.user().get(BlockStorage.class);
                        final BlockStorage.ReplacementData replacementData = storage.get(position);
                        if (replacementData != null) {
                            replacementData.setReplacement(newId);
                        }
                    }
                    if (action == 5) {
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.BLOCK_EVENT, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final BlockPosition pos = wrapper.get(Types.BLOCK_POSITION1_8, 0);
                    final short action = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final short param = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 1);
                    int blockId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (blockId == 25) {
                        blockId = 73;
                    }
                    else if (blockId == 33) {
                        blockId = 99;
                    }
                    else if (blockId == 29) {
                        blockId = 92;
                    }
                    else if (blockId == 54) {
                        blockId = 142;
                    }
                    else if (blockId == 146) {
                        blockId = 305;
                    }
                    else if (blockId == 130) {
                        blockId = 249;
                    }
                    else if (blockId == 138) {
                        blockId = 257;
                    }
                    else if (blockId == 52) {
                        blockId = 140;
                    }
                    else if (blockId == 209) {
                        blockId = 472;
                    }
                    else if (blockId >= 219 && blockId <= 234) {
                        blockId = blockId - 219 + 483;
                    }
                    if (blockId == 73) {
                        final PacketWrapper blockChange = wrapper.create(ClientboundPackets1_13.BLOCK_UPDATE);
                        blockChange.write(Types.BLOCK_POSITION1_8, pos);
                        blockChange.write(Types.VAR_INT, 249 + action * 24 * 2 + param * 2);
                        blockChange.send(Protocol1_12_2To1_13.class);
                    }
                    wrapper.set(Types.VAR_INT, 0, blockId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.BLOCK_UPDATE, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final BlockPosition position = wrapper.get(Types.BLOCK_POSITION1_8, 0);
                    int newId = WorldPacketRewriter1_13.toNewId(wrapper.get((Type<Integer>)Types.VAR_INT, 0));
                    final UserConnection userConnection = wrapper.user();
                    if (Via.getConfig().isServersideBlockConnections()) {
                        newId = ConnectionData.connect(userConnection, position, newId);
                        ConnectionData.updateBlockStorage(userConnection, position.x(), position.y(), position.z(), newId);
                    }
                    wrapper.set(Types.VAR_INT, 0, WorldPacketRewriter1_13.checkStorage(wrapper.user(), position, newId));
                    if (Via.getConfig().isServersideBlockConnections()) {
                        wrapper.send(Protocol1_12_2To1_13.class);
                        wrapper.cancel();
                        ConnectionData.update(userConnection, position);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.CHUNK_BLOCKS_UPDATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_CHANGE_ARRAY);
                this.handler(wrapper -> {
                    final int chunkX = wrapper.get((Type<Integer>)Types.INT, 0);
                    final int chunkZ = wrapper.get((Type<Integer>)Types.INT, 1);
                    final UserConnection userConnection = wrapper.user();
                    final BlockChangeRecord[] array;
                    final BlockChangeRecord[] records = array = wrapper.get(Types.BLOCK_CHANGE_ARRAY, 0);
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final BlockChangeRecord record = array[i];
                        final int newBlock = WorldPacketRewriter1_13.toNewId(record.getBlockId());
                        final BlockPosition position = new BlockPosition(record.getSectionX() + (chunkX << 4), record.getY(), record.getSectionZ() + (chunkZ << 4));
                        record.setBlockId(WorldPacketRewriter1_13.checkStorage(wrapper.user(), position, newBlock));
                        if (Via.getConfig().isServersideBlockConnections()) {
                            ConnectionData.updateBlockStorage(userConnection, position.x(), position.y(), position.z(), newBlock);
                        }
                    }
                    if (Via.getConfig().isServersideBlockConnections()) {
                        final BlockChangeRecord[] array2;
                        int j = 0;
                        for (int length2 = array2.length; j < length2; ++j) {
                            final BlockChangeRecord record2 = array2[j];
                            final int blockState = record2.getBlockId();
                            final BlockPosition position2 = new BlockPosition(record2.getSectionX() + chunkX * 16, record2.getY(), record2.getSectionZ() + chunkZ * 16);
                            final ConnectionHandler handler = ConnectionData.getConnectionHandler(blockState);
                            if (handler != null) {
                                final int blockState2 = handler.connect(userConnection, position2, blockState);
                                record2.setBlockId(blockState2);
                                ConnectionData.updateBlockStorage(userConnection, position2.x(), position2.y(), position2.z(), blockState2);
                            }
                        }
                        wrapper.send(Protocol1_12_2To1_13.class);
                        wrapper.cancel();
                        final BlockChangeRecord[] array3;
                        int k = 0;
                        for (int length3 = array3.length; k < length3; ++k) {
                            final BlockChangeRecord record3 = array3[k];
                            final BlockPosition position3 = new BlockPosition(record3.getSectionX() + chunkX * 16, record3.getY(), record3.getSectionZ() + chunkZ * 16);
                            ConnectionData.update(userConnection, position3);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.EXPLODE, new PacketHandlers() {
            public void register() {
                if (!Via.getConfig().isServersideBlockConnections()) {
                    return;
                }
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final UserConnection userConnection = wrapper.user();
                    final int x = (int)Math.floor(wrapper.get((Type<Float>)Types.FLOAT, 0));
                    final int y = (int)Math.floor(wrapper.get((Type<Float>)Types.FLOAT, 1));
                    final int z = (int)Math.floor(wrapper.get((Type<Float>)Types.FLOAT, 2));
                    final int recordCount = wrapper.get((Type<Integer>)Types.INT, 0);
                    final BlockPosition[] records = new BlockPosition[recordCount];
                    for (int i = 0; i < recordCount; ++i) {
                        final BlockPosition position = new BlockPosition(x + wrapper.passthrough((Type<Byte>)Types.BYTE), (short)(y + wrapper.passthrough((Type<Byte>)Types.BYTE)), z + wrapper.passthrough((Type<Byte>)Types.BYTE));
                        records[i] = position;
                        ConnectionData.updateBlockStorage(userConnection, position.x(), position.y(), position.z(), 0);
                    }
                    wrapper.send(Protocol1_12_2To1_13.class);
                    wrapper.cancel();
                    for (int j = 0; j < recordCount; ++j) {
                        ConnectionData.update(userConnection, records[j]);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.FORGET_LEVEL_CHUNK, new PacketHandlers() {
            public void register() {
                if (Via.getConfig().isServersideBlockConnections()) {
                    this.handler(wrapper -> {
                        final int x = wrapper.passthrough((Type<Integer>)Types.INT);
                        final int z = wrapper.passthrough((Type<Integer>)Types.INT);
                        ConnectionData.blockConnectionProvider.unloadChunk(wrapper.user(), x, z);
                    });
                }
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.CUSTOM_SOUND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String sound = Key.stripMinecraftNamespace(wrapper.get(Types.STRING, 0));
                    final String newSoundId = NamedSoundMappings1_13.getNewId(sound);
                    wrapper.set(Types.STRING, 0, newSoundId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_12_2To1_13.class);
            final BlockStorage storage = wrapper.user().get(BlockStorage.class);
            final ChunkType1_9_3 type = ChunkType1_9_3.forEnvironment(clientWorld.getEnvironment());
            final ChunkType1_13 type1_13 = ChunkType1_13.forEnvironment(clientWorld.getEnvironment());
            final Chunk chunk = wrapper.read((Type<Chunk>)type);
            wrapper.write(type1_13, chunk);
            for (int s = 0; s < chunk.getSections().length; ++s) {
                final ChunkSection section = chunk.getSections()[s];
                if (section != null) {
                    final DataPalette blocks = section.palette(PaletteType.BLOCKS);
                    for (int p = 0; p < blocks.size(); ++p) {
                        final int old = blocks.idByIndex(p);
                        final int newId = toNewId(old);
                        blocks.setIdByIndex(p, newId);
                    }
                    Label_0346_3: {
                        if (chunk.isFullChunk()) {
                            boolean willSave = false;
                            int p2 = 0;
                            while (p2 < blocks.size()) {
                                if (storage.isWelcome(blocks.idByIndex(p2))) {
                                    willSave = true;
                                    break;
                                }
                                else {
                                    ++p2;
                                }
                            }
                            if (!willSave) {
                                break Label_0346_3;
                            }
                        }
                        for (int idx = 0; idx < 4096; ++idx) {
                            final int id = blocks.idAt(idx);
                            final BlockPosition position = new BlockPosition(ChunkSection.xFromIndex(idx) + (chunk.getX() << 4), ChunkSection.yFromIndex(idx) + (s << 4), ChunkSection.zFromIndex(idx) + (chunk.getZ() << 4));
                            if (storage.isWelcome(id)) {
                                storage.store(position, id);
                            }
                            else if (!chunk.isFullChunk()) {
                                storage.remove(position);
                            }
                        }
                    }
                    if (Via.getConfig().isServersideBlockConnections()) {
                        if (!(!ConnectionData.needStoreBlocks())) {
                            if (!chunk.isFullChunk()) {
                                ConnectionData.blockConnectionProvider.unloadChunkSection(wrapper.user(), chunk.getX(), s, chunk.getZ());
                            }
                            boolean willSave2 = false;
                            int p3 = 0;
                            while (p3 < blocks.size()) {
                                if (ConnectionData.isWelcome(blocks.idByIndex(p3))) {
                                    willSave2 = true;
                                    break;
                                }
                                else {
                                    ++p3;
                                }
                            }
                            if (!(!willSave2)) {
                                for (int idx2 = 0; idx2 < 4096; ++idx2) {
                                    final int id2 = blocks.idAt(idx2);
                                    if (ConnectionData.isWelcome(id2)) {
                                        final int globalX = ChunkSection.xFromIndex(idx2) + (chunk.getX() << 4);
                                        final int globalY = ChunkSection.yFromIndex(idx2) + (s << 4);
                                        final int globalZ = ChunkSection.zFromIndex(idx2) + (chunk.getZ() << 4);
                                        ConnectionData.blockConnectionProvider.storeBlock(wrapper.user(), globalX, globalY, globalZ, id2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (chunk.isBiomeData()) {
                int latestBiomeWarn = Integer.MIN_VALUE;
                for (int i = 0; i < 256; ++i) {
                    final int biome = chunk.getBiomeData()[i];
                    if (!WorldPacketRewriter1_13.VALID_BIOMES.contains(biome)) {
                        if (biome != 255 && latestBiomeWarn != biome) {
                            if (!Via.getConfig().isSuppressConversionWarnings()) {
                                Protocol1_12_2To1_13.LOGGER.warning("Received invalid biome id: " + biome);
                            }
                            latestBiomeWarn = biome;
                        }
                        chunk.getBiomeData()[i] = 1;
                    }
                }
            }
            final BlockEntityProvider provider = Via.getManager().getProviders().get(BlockEntityProvider.class);
            final Iterator<CompoundTag> iterator = chunk.getBlockEntities().iterator();
            while (iterator.hasNext()) {
                final CompoundTag tag = iterator.next();
                final int newId2 = provider.transform(wrapper.user(), null, tag, false);
                if (newId2 != -1) {
                    final int x = tag.getNumberTag("x").asInt();
                    final short y = tag.getNumberTag("y").asShort();
                    final int z = tag.getNumberTag("z").asInt();
                    final BlockPosition position2 = new BlockPosition(x, y, z);
                    final BlockStorage.ReplacementData replacementData = storage.get(position2);
                    if (replacementData != null) {
                        replacementData.setReplacement(newId2);
                    }
                    chunk.getSections()[y >> 4].palette(PaletteType.BLOCKS).setIdAt(x & 0xF, y & 0xF, z & 0xF, newId2);
                }
                final StringTag idTag = tag.getStringTag("id");
                if (idTag != null) {
                    final String id3 = Key.namespaced(idTag.getValue());
                    if (id3.equals("minecraft:noteblock") || id3.equals("minecraft:flower_pot")) {
                        iterator.remove();
                    }
                    else {
                        continue;
                    }
                }
            }
            if (Via.getConfig().isServersideBlockConnections()) {
                ConnectionData.connectBlocks(wrapper.user(), chunk);
                wrapper.send(Protocol1_12_2To1_13.class);
                wrapper.cancel();
                final ConnectionData.NeighbourUpdater updater = new ConnectionData.NeighbourUpdater(wrapper.user());
                for (int j = 0; j < chunk.getSections().length; ++j) {
                    final ChunkSection section2 = chunk.getSections()[j];
                    if (section2 != null) {
                        updater.updateChunkSectionNeighbours(chunk.getX(), chunk.getZ(), j);
                    }
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_12_1.LEVEL_PARTICLES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int particleId = wrapper.get((Type<Integer>)Types.INT, 0);
                    int dataCount = 0;
                    if (particleId == 37 || particleId == 38 || particleId == 46) {
                        dataCount = 1;
                    }
                    else if (particleId == 36) {
                        dataCount = 2;
                    }
                    final Integer[] data = new Integer[dataCount];
                    for (int i = 0; i < data.length; ++i) {
                        data[i] = wrapper.read((Type<Integer>)Types.VAR_INT);
                    }
                    final Particle particle = ParticleIdMappings1_13.rewriteParticle(particleId, data);
                    if (particle == null || particle.id() == -1) {
                        wrapper.cancel();
                    }
                    else {
                        if (particle.id() == 11) {
                            final int count = wrapper.get((Type<Integer>)Types.INT, 1);
                            final float speed = wrapper.get((Type<Float>)Types.FLOAT, 6);
                            if (count == 0) {
                                wrapper.set(Types.INT, 1, 1);
                                wrapper.set(Types.FLOAT, 6, 0.0f);
                                for (int j = 0; j < 3; ++j) {
                                    float colorValue = wrapper.get((Type<Float>)Types.FLOAT, j + 3) * speed;
                                    if (colorValue == 0.0f && j == 0) {
                                        colorValue = 1.0f;
                                    }
                                    particle.getArgument(j).setValue(colorValue);
                                    wrapper.set(Types.FLOAT, j + 3, 0.0f);
                                }
                            }
                        }
                        wrapper.set(Types.INT, 0, particle.id());
                        particle.getArguments().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Particle.ParticleData<?> particleData = iterator.next();
                            particleData.write(wrapper);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)protocol).registerServerbound(ServerboundPackets1_13.USE_ITEM_ON, wrapper -> {
            final BlockPosition pos = wrapper.passthrough(Types.BLOCK_POSITION1_8);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            if (Via.getConfig().isServersideBlockConnections() && ConnectionData.needStoreBlocks()) {
                ConnectionData.markModified(wrapper.user(), pos);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)protocol).registerServerbound(ServerboundPackets1_13.PLAYER_ACTION, wrapper -> {
            final int status = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final BlockPosition pos2 = wrapper.passthrough(Types.BLOCK_POSITION1_8);
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            if (status == 0 && Via.getConfig().isServersideBlockConnections() && ConnectionData.needStoreBlocks()) {
                ConnectionData.markModified(wrapper.user(), pos2);
            }
        });
    }
    
    public static int toNewId(int oldId) {
        if (oldId < 0) {
            oldId = 0;
        }
        int newId = Protocol1_12_2To1_13.MAPPINGS.getBlockMappings().getNewId(oldId);
        if (newId != -1) {
            return newId;
        }
        newId = Protocol1_12_2To1_13.MAPPINGS.getBlockMappings().getNewId(IdAndData.removeData(oldId));
        if (newId != -1) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Protocol1_12_2To1_13.LOGGER.warning("Missing block " + oldId);
            }
            return newId;
        }
        if (!Via.getConfig().isSuppressConversionWarnings()) {
            Protocol1_12_2To1_13.LOGGER.warning("Missing block completely " + oldId);
        }
        return 0;
    }
    
    private static int checkStorage(final UserConnection user, final BlockPosition position, final int newId) {
        final BlockStorage storage = user.get(BlockStorage.class);
        if (storage.contains(position)) {
            final BlockStorage.ReplacementData data = storage.get(position);
            if (data.getOriginal() == newId) {
                if (data.getReplacement() != -1) {
                    return data.getReplacement();
                }
            }
            else {
                storage.remove(position);
                if (storage.isWelcome(newId)) {
                    storage.store(position, newId);
                }
            }
        }
        else if (storage.isWelcome(newId)) {
            storage.store(position, newId);
        }
        return newId;
    }
    
    static {
        VALID_BIOMES = new IntOpenHashSet(70);
        for (int i = 0; i < 50; ++i) {
            WorldPacketRewriter1_13.VALID_BIOMES.add(i);
        }
        WorldPacketRewriter1_13.VALID_BIOMES.add(127);
        for (int i = 129; i <= 134; ++i) {
            WorldPacketRewriter1_13.VALID_BIOMES.add(i);
        }
        WorldPacketRewriter1_13.VALID_BIOMES.add(140);
        WorldPacketRewriter1_13.VALID_BIOMES.add(149);
        WorldPacketRewriter1_13.VALID_BIOMES.add(151);
        for (int i = 155; i <= 158; ++i) {
            WorldPacketRewriter1_13.VALID_BIOMES.add(i);
        }
        for (int i = 160; i <= 167; ++i) {
            WorldPacketRewriter1_13.VALID_BIOMES.add(i);
        }
    }
}
