// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import java.util.Arrays;
import com.viaversion.viaversion.api.minecraft.chunks.NibbleArray;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import com.viaversion.viaversion.util.CompactArrayUtil;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.storage.EntityTracker1_14;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_14;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_13;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;

public class WorldPacketRewriter1_14
{
    public static final int SERVERSIDE_VIEW_DISTANCE = 64;
    private static final byte[] FULL_LIGHT;
    public static int air;
    public static int voidAir;
    public static int caveAir;
    
    public static void register(final Protocol1_13_2To1_14 protocol) {
        final BlockRewriter<ClientboundPackets1_13> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_13, ?, ?, ?>)protocol);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.BLOCK_DESTRUCTION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.BYTE);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.BLOCK_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.BLOCK_EVENT, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    wrapper.set(Types.VAR_INT, 0, protocol.getMappingData().getNewBlockId(wrapper.get((Type<Integer>)Types.VAR_INT, 0)));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.BLOCK_UPDATE, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final int id = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    wrapper.set(Types.VAR_INT, 0, protocol.getMappingData().getNewBlockStateId(id));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.CHANGE_DIFFICULTY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> wrapper.write(Types.BOOLEAN, false));
            }
        });
        blockRewriter.registerChunkBlocksUpdate(ClientboundPackets1_13.CHUNK_BLOCKS_UPDATE);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.EXPLODE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> {
                    for (int i = 0; i < 3; ++i) {
                        final float coord = wrapper.get((Type<Float>)Types.FLOAT, i);
                        if (coord < 0.0f) {
                            final float coord2 = (float)(int)coord;
                            wrapper.set(Types.FLOAT, i, coord2);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_13_2To1_14.class);
            final Chunk chunk = wrapper.read((Type<Chunk>)ChunkType1_13.forEnvironment(clientWorld.getEnvironment()));
            wrapper.write(ChunkType1_14.TYPE, chunk);
            final int[] motionBlocking = new int[256];
            final int[] worldSurface = new int[256];
            for (int s = 0; s < chunk.getSections().length; ++s) {
                final ChunkSection section = chunk.getSections()[s];
                if (section != null) {
                    final DataPalette blocks = section.palette(PaletteType.BLOCKS);
                    boolean hasBlock = false;
                    for (int i = 0; i < blocks.size(); ++i) {
                        final int old = blocks.idByIndex(i);
                        final int newId = protocol.getMappingData().getNewBlockStateId(old);
                        if (!hasBlock && newId != WorldPacketRewriter1_14.air && newId != WorldPacketRewriter1_14.voidAir && newId != WorldPacketRewriter1_14.caveAir) {
                            hasBlock = true;
                        }
                        blocks.setIdByIndex(i, newId);
                    }
                    if (!hasBlock) {
                        section.setNonAirBlocksCount(0);
                    }
                    else {
                        int nonAirBlockCount = 0;
                        final int sy = s << 4;
                        for (int idx = 0; idx < 4096; ++idx) {
                            final int id = blocks.idAt(idx);
                            if (id != WorldPacketRewriter1_14.air && id != WorldPacketRewriter1_14.voidAir) {
                                if (id != WorldPacketRewriter1_14.caveAir) {
                                    ++nonAirBlockCount;
                                    final int xz = idx & 0xFF;
                                    final int y = ChunkSection.yFromIndex(idx);
                                    worldSurface[xz] = sy + y + 1;
                                    if (protocol.getMappingData().getMotionBlocking().contains(id)) {
                                        motionBlocking[xz] = sy + y + 1;
                                    }
                                    if (Via.getConfig().isNonFullBlockLightFix() && protocol.getMappingData().getNonFullBlocks().contains(id)) {
                                        final int x = ChunkSection.xFromIndex(idx);
                                        final int z = ChunkSection.zFromIndex(idx);
                                        setNonFullLight(chunk, section, s, x, y, z);
                                    }
                                }
                            }
                        }
                        section.setNonAirBlocksCount(nonAirBlockCount);
                    }
                }
            }
            final CompoundTag heightMap = new CompoundTag();
            heightMap.put("MOTION_BLOCKING", new LongArrayTag(encodeHeightMap(motionBlocking)));
            heightMap.put("WORLD_SURFACE", new LongArrayTag(encodeHeightMap(worldSurface)));
            chunk.setHeightMap(heightMap);
            final PacketWrapper lightPacket = wrapper.create(ClientboundPackets1_14.LIGHT_UPDATE);
            lightPacket.write(Types.VAR_INT, chunk.getX());
            lightPacket.write(Types.VAR_INT, chunk.getZ());
            int skyLightMask = chunk.isFullChunk() ? 262143 : 0;
            int blockLightMask = 0;
            for (int j = 0; j < chunk.getSections().length; ++j) {
                final ChunkSection sec = chunk.getSections()[j];
                if (sec != null) {
                    if (!chunk.isFullChunk() && sec.getLight().hasSkyLight()) {
                        skyLightMask |= 1 << j + 1;
                    }
                    blockLightMask |= 1 << j + 1;
                }
            }
            lightPacket.write(Types.VAR_INT, skyLightMask);
            lightPacket.write(Types.VAR_INT, blockLightMask);
            lightPacket.write(Types.VAR_INT, 0);
            lightPacket.write(Types.VAR_INT, 0);
            if (chunk.isFullChunk()) {
                lightPacket.write(Types.BYTE_ARRAY_PRIMITIVE, WorldPacketRewriter1_14.FULL_LIGHT);
            }
            chunk.getSections();
            final ChunkSection[] array;
            int k = 0;
            for (int length = array.length; k < length; ++k) {
                final ChunkSection section2 = array[k];
                if (section2 == null || !section2.getLight().hasSkyLight()) {
                    if (chunk.isFullChunk()) {
                        lightPacket.write(Types.BYTE_ARRAY_PRIMITIVE, WorldPacketRewriter1_14.FULL_LIGHT);
                    }
                }
                else {
                    lightPacket.write(Types.BYTE_ARRAY_PRIMITIVE, section2.getLight().getSkyLight());
                }
            }
            if (chunk.isFullChunk()) {
                lightPacket.write(Types.BYTE_ARRAY_PRIMITIVE, WorldPacketRewriter1_14.FULL_LIGHT);
            }
            chunk.getSections();
            final ChunkSection[] array2;
            int l = 0;
            for (int length2 = array2.length; l < length2; ++l) {
                final ChunkSection section3 = array2[l];
                if (section3 != null) {
                    lightPacket.write(Types.BYTE_ARRAY_PRIMITIVE, section3.getLight().getBlockLight());
                }
            }
            final EntityTracker1_14 entityTracker = wrapper.user().getEntityTracker(Protocol1_13_2To1_14.class);
            final int diffX = Math.abs(entityTracker.getChunkCenterX() - chunk.getX());
            final int diffZ = Math.abs(entityTracker.getChunkCenterZ() - chunk.getZ());
            if (entityTracker.isForceSendCenterChunk() || diffX >= 64 || diffZ >= 64) {
                final PacketWrapper fakePosLook = wrapper.create(ClientboundPackets1_14.SET_CHUNK_CACHE_CENTER);
                fakePosLook.write(Types.VAR_INT, chunk.getX());
                fakePosLook.write(Types.VAR_INT, chunk.getZ());
                fakePosLook.send(Protocol1_13_2To1_14.class);
                entityTracker.setChunkCenterX(chunk.getX());
                entityTracker.setChunkCenterZ(chunk.getZ());
            }
            lightPacket.send(Protocol1_13_2To1_14.class);
            chunk.getSections();
            final ChunkSection[] array3;
            int n = 0;
            for (int length3 = array3.length; n < length3; ++n) {
                final ChunkSection section4 = array3[n];
                if (section4 != null) {
                    section4.setLight(null);
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.LEVEL_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final int id = wrapper.get((Type<Integer>)Types.INT, 0);
                    final int data = wrapper.get((Type<Integer>)Types.INT, 1);
                    if (id == 1010) {
                        wrapper.set(Types.INT, 1, protocol.getMappingData().getNewItemId(data));
                    }
                    else if (id == 2001) {
                        wrapper.set(Types.INT, 1, protocol.getMappingData().getNewBlockStateId(data));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.MAP_ITEM_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> wrapper.write(Types.BOOLEAN, false));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final short difficulty = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_13_2To1_14.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (!(!clientWorld.setEnvironment(dimensionId))) {
                        final EntityTracker1_14 entityTracker = wrapper.user().getEntityTracker(Protocol1_13_2To1_14.class);
                        entityTracker.clearEntities();
                        entityTracker.setForceSendCenterChunk(true);
                        final PacketWrapper difficultyPacket = wrapper.create(ClientboundPackets1_14.CHANGE_DIFFICULTY);
                        difficultyPacket.write(Types.UNSIGNED_BYTE, difficulty);
                        difficultyPacket.write(Types.BOOLEAN, false);
                        difficultyPacket.scheduleSend(protocol.getClass());
                        wrapper.send(Protocol1_13_2To1_14.class);
                        wrapper.cancel();
                        WorldPacketRewriter1_14.sendViewDistancePacket(wrapper.user());
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.SET_DEFAULT_SPAWN_POSITION, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
            }
        });
    }
    
    static void sendViewDistancePacket(final UserConnection connection) {
        final PacketWrapper setViewDistance = PacketWrapper.create(ClientboundPackets1_14.SET_CHUNK_CACHE_RADIUS, connection);
        setViewDistance.write(Types.VAR_INT, 64);
        setViewDistance.send(Protocol1_13_2To1_14.class);
    }
    
    private static long[] encodeHeightMap(final int[] heightMap) {
        return CompactArrayUtil.createCompactArray(9, heightMap.length, i -> heightMap[i]);
    }
    
    private static void setNonFullLight(final Chunk chunk, final ChunkSection section, int ySection, final int x, final int y, final int z) {
        int skyLight = 0;
        int blockLight = 0;
        for (final BlockFace blockFace : BlockFace.values()) {
            NibbleArray skyLightArray = section.getLight().getSkyLightNibbleArray();
            NibbleArray blockLightArray = section.getLight().getBlockLightNibbleArray();
            final int neighbourX = x + blockFace.modX();
            int neighbourY = y + blockFace.modY();
            final int neighbourZ = z + blockFace.modZ();
            Label_0368: {
                if (blockFace.modX() != 0) {
                    if (neighbourX == 16) {
                        break Label_0368;
                    }
                    if (neighbourX == -1) {
                        break Label_0368;
                    }
                }
                else if (blockFace.modY() != 0) {
                    if (neighbourY == 16 || neighbourY == -1) {
                        if (neighbourY == 16) {
                            ++ySection;
                            neighbourY = 0;
                        }
                        else {
                            --ySection;
                            neighbourY = 15;
                        }
                        if (ySection == chunk.getSections().length) {
                            break Label_0368;
                        }
                        if (ySection == -1) {
                            break Label_0368;
                        }
                        final ChunkSection newSection = chunk.getSections()[ySection];
                        if (newSection == null) {
                            break Label_0368;
                        }
                        skyLightArray = newSection.getLight().getSkyLightNibbleArray();
                        blockLightArray = newSection.getLight().getBlockLightNibbleArray();
                    }
                }
                else if (blockFace.modZ() != 0) {
                    if (neighbourZ == 16) {
                        break Label_0368;
                    }
                    if (neighbourZ == -1) {
                        break Label_0368;
                    }
                }
                if (blockLightArray != null && blockLight != 15) {
                    final int neighbourBlockLight = blockLightArray.get(neighbourX, neighbourY, neighbourZ);
                    if (neighbourBlockLight == 15) {
                        blockLight = 14;
                    }
                    else if (neighbourBlockLight > blockLight) {
                        blockLight = neighbourBlockLight - 1;
                    }
                }
                if (skyLightArray != null && skyLight != 15) {
                    final int neighbourSkyLight = skyLightArray.get(neighbourX, neighbourY, neighbourZ);
                    if (neighbourSkyLight == 15) {
                        if (blockFace.modY() == 1) {
                            skyLight = 15;
                        }
                        else {
                            skyLight = 14;
                        }
                    }
                    else if (neighbourSkyLight > skyLight) {
                        skyLight = neighbourSkyLight - 1;
                    }
                }
            }
        }
        if (skyLight != 0) {
            if (!section.getLight().hasSkyLight()) {
                final byte[] newSkyLight = new byte[2028];
                section.getLight().setSkyLight(newSkyLight);
            }
            section.getLight().getSkyLightNibbleArray().set(x, y, z, skyLight);
        }
        if (blockLight != 0) {
            section.getLight().getBlockLightNibbleArray().set(x, y, z, blockLight);
        }
    }
    
    static {
        Arrays.fill(FULL_LIGHT = new byte[2048], (byte)(-1));
    }
}
