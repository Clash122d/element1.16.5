// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers.UserBlockData;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import java.util.List;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.NumberTag;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers.PacketBlockConnectionProvider;
import java.util.Collection;
import java.util.ArrayList;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.Tag;
import java.util.Map;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_8;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers.BlockConnectionProvider;

public final class ConnectionData
{
    public static BlockConnectionProvider blockConnectionProvider;
    static final Object2IntMap<String> KEY_TO_ID;
    static final IntSet OCCLUDING_STATES;
    static Int2ObjectMap<ConnectionHandler> connectionHandlerMap;
    static Int2ObjectMap<BlockData> blockConnectionData;
    private static final BlockChangeRecord1_8[] EMPTY_RECORDS;
    
    public static void update(final UserConnection user, final BlockPosition position) {
        Boolean inSync = null;
        for (final BlockFace face : BlockFace.values()) {
            final BlockPosition pos = position.getRelative(face);
            final int blockState = ConnectionData.blockConnectionProvider.getBlockData(user, pos.x(), pos.y(), pos.z());
            final ConnectionHandler handler = ConnectionData.connectionHandlerMap.get(blockState);
            Label_0195: {
                if (handler != null) {
                    final int newBlockState = handler.connect(user, pos, blockState);
                    if (newBlockState == blockState) {
                        if (inSync == null) {
                            inSync = ConnectionData.blockConnectionProvider.storesBlocks(user, position);
                        }
                        if (inSync) {
                            break Label_0195;
                        }
                    }
                    updateBlockStorage(user, pos.x(), pos.y(), pos.z(), newBlockState);
                    final PacketWrapper blockUpdatePacket = PacketWrapper.create(ClientboundPackets1_13.BLOCK_UPDATE, null, user);
                    blockUpdatePacket.write(Types.BLOCK_POSITION1_8, pos);
                    blockUpdatePacket.write(Types.VAR_INT, newBlockState);
                    blockUpdatePacket.send(Protocol1_12_2To1_13.class);
                }
            }
        }
    }
    
    public static void updateBlockStorage(final UserConnection userConnection, final int x, final int y, final int z, final int blockState) {
        if (!needStoreBlocks()) {
            return;
        }
        if (isWelcome(blockState)) {
            ConnectionData.blockConnectionProvider.storeBlock(userConnection, x, y, z, blockState);
        }
        else {
            ConnectionData.blockConnectionProvider.removeBlock(userConnection, x, y, z);
        }
    }
    
    public static void clearBlockStorage(final UserConnection connection) {
        if (!needStoreBlocks()) {
            return;
        }
        ConnectionData.blockConnectionProvider.clearStorage(connection);
    }
    
    public static void markModified(final UserConnection connection, final BlockPosition pos) {
        if (!needStoreBlocks()) {
            return;
        }
        ConnectionData.blockConnectionProvider.modifiedBlock(connection, pos);
    }
    
    public static boolean needStoreBlocks() {
        return ConnectionData.blockConnectionProvider.storesBlocks(null, null);
    }
    
    public static void connectBlocks(final UserConnection user, final Chunk chunk) {
        final int xOff = chunk.getX() << 4;
        final int zOff = chunk.getZ() << 4;
        for (int s = 0; s < chunk.getSections().length; ++s) {
            final ChunkSection section = chunk.getSections()[s];
            if (section != null) {
                final DataPalette blocks = section.palette(PaletteType.BLOCKS);
                boolean willConnect = false;
                for (int p = 0; p < blocks.size(); ++p) {
                    final int id = blocks.idByIndex(p);
                    if (connects(id)) {
                        willConnect = true;
                        break;
                    }
                }
                if (willConnect) {
                    final int yOff = s << 4;
                    for (int idx = 0; idx < 4096; ++idx) {
                        final int id2 = blocks.idAt(idx);
                        final ConnectionHandler handler = getConnectionHandler(id2);
                        if (handler != null) {
                            final BlockPosition position = new BlockPosition(xOff + ChunkSection.xFromIndex(idx), yOff + ChunkSection.yFromIndex(idx), zOff + ChunkSection.zFromIndex(idx));
                            final int connectedId = handler.connect(user, position, id2);
                            if (connectedId != id2) {
                                blocks.setIdAt(idx, connectedId);
                                updateBlockStorage(user, position.x(), position.y(), position.z(), connectedId);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void init() {
        if (!Via.getConfig().isServersideBlockConnections()) {
            return;
        }
        Via.getPlatform().getLogger().info("Loading block connection mappings ...");
        final ListTag<StringTag> blockStates = MappingDataLoader.INSTANCE.loadNBT("blockstates-1.13.nbt").getListTag("blockstates", StringTag.class);
        for (int id = 0; id < blockStates.size(); ++id) {
            final String key = blockStates.get(id).getValue();
            ConnectionData.KEY_TO_ID.put(key, id);
        }
        ConnectionData.connectionHandlerMap = new Int2ObjectOpenHashMap<ConnectionHandler>(3650);
        if (!Via.getConfig().isReduceBlockStorageMemory()) {
            ConnectionData.blockConnectionData = new Int2ObjectOpenHashMap<BlockData>(2048);
            final CompoundTag data = MappingDataLoader.INSTANCE.loadNBT("blockConnections.nbt");
            final ListTag<CompoundTag> blockConnectionMappings = data.getListTag("data", CompoundTag.class);
            for (final CompoundTag blockTag : blockConnectionMappings) {
                final BlockData blockData = new BlockData();
                for (final Map.Entry<String, Tag> entry : blockTag.entrySet()) {
                    final String key2 = entry.getKey();
                    if (!key2.equals("id")) {
                        if (key2.equals("ids")) {
                            continue;
                        }
                        final boolean[] attachingFaces = new boolean[4];
                        final ByteArrayTag connections = entry.getValue();
                        for (final byte blockFaceId : connections.getValue()) {
                            attachingFaces[blockFaceId] = true;
                        }
                        final int connectionTypeId = Integer.parseInt(key2);
                        blockData.put(connectionTypeId, attachingFaces);
                    }
                }
                final NumberTag idTag = blockTag.getNumberTag("id");
                if (idTag != null) {
                    ConnectionData.blockConnectionData.put(idTag.asInt(), blockData);
                }
                else {
                    final IntArrayTag idsTag = blockTag.getIntArrayTag("ids");
                    for (final int id2 : idsTag.getValue()) {
                        ConnectionData.blockConnectionData.put(id2, blockData);
                    }
                }
            }
            final IntArrayTag occludingStatesArray = data.getIntArrayTag("occluding-states");
            for (final int blockStateId : occludingStatesArray.getValue()) {
                ConnectionData.OCCLUDING_STATES.add(blockStateId);
            }
        }
        final List<ConnectorInitAction> initActions = new ArrayList<ConnectorInitAction>();
        initActions.add(PumpkinConnectionHandler.init());
        initActions.addAll(BasicFenceConnectionHandler.init());
        initActions.add(NetherFenceConnectionHandler.init());
        initActions.addAll(WallConnectionHandler.init());
        initActions.add(MelonConnectionHandler.init());
        initActions.addAll(GlassConnectionHandler.init());
        initActions.add(ChestConnectionHandler.init());
        initActions.add(DoorConnectionHandler.init());
        initActions.add(RedstoneConnectionHandler.init());
        initActions.add(StairConnectionHandler.init());
        initActions.add(FlowerConnectionHandler.init());
        initActions.addAll(ChorusPlantConnectionHandler.init());
        initActions.add(TripwireConnectionHandler.init());
        initActions.add(SnowyGrassConnectionHandler.init());
        initActions.add(FireConnectionHandler.init());
        if (Via.getConfig().isVineClimbFix()) {
            initActions.add(VineConnectionHandler.init());
        }
        for (final String key3 : ConnectionData.KEY_TO_ID.keySet()) {
            final WrappedBlockData wrappedBlockData = WrappedBlockData.fromString(key3);
            for (final ConnectorInitAction action : initActions) {
                action.check(wrappedBlockData);
            }
        }
        if (Via.getConfig().getBlockConnectionMethod().equalsIgnoreCase("packet")) {
            ConnectionData.blockConnectionProvider = new PacketBlockConnectionProvider();
            Via.getManager().getProviders().register(BlockConnectionProvider.class, ConnectionData.blockConnectionProvider);
        }
    }
    
    public static boolean isWelcome(final int blockState) {
        return ConnectionData.blockConnectionData.containsKey(blockState) || ConnectionData.connectionHandlerMap.containsKey(blockState);
    }
    
    public static boolean connects(final int blockState) {
        return ConnectionData.connectionHandlerMap.containsKey(blockState);
    }
    
    public static int connect(final UserConnection user, final BlockPosition position, final int blockState) {
        final ConnectionHandler handler = ConnectionData.connectionHandlerMap.get(blockState);
        return (handler != null) ? handler.connect(user, position, blockState) : blockState;
    }
    
    public static ConnectionHandler getConnectionHandler(final int blockstate) {
        return ConnectionData.connectionHandlerMap.get(blockstate);
    }
    
    public static int getId(final String key) {
        return ConnectionData.KEY_TO_ID.getOrDefault(Key.stripMinecraftNamespace(key), -1);
    }
    
    public static Object2IntMap<String> getKeyToId() {
        return ConnectionData.KEY_TO_ID;
    }
    
    static {
        KEY_TO_ID = new Object2IntOpenHashMap<String>(8582);
        OCCLUDING_STATES = new IntOpenHashSet(377);
        ConnectionData.connectionHandlerMap = new Int2ObjectOpenHashMap<ConnectionHandler>();
        ConnectionData.blockConnectionData = new Int2ObjectOpenHashMap<BlockData>();
        EMPTY_RECORDS = new BlockChangeRecord1_8[0];
        ConnectionData.KEY_TO_ID.defaultReturnValue(-1);
    }
    
    public static final class NeighbourUpdater
    {
        private final UserConnection user;
        private final UserBlockData userBlockData;
        
        public NeighbourUpdater(final UserConnection user) {
            this.user = user;
            this.userBlockData = ConnectionData.blockConnectionProvider.forUser(user);
        }
        
        public void updateChunkSectionNeighbours(final int chunkX, final int chunkZ, final int chunkSectionY) {
            final int chunkMinY = chunkSectionY << 4;
            final List<BlockChangeRecord1_8> updates = new ArrayList<BlockChangeRecord1_8>();
            for (int chunkDeltaX = -1; chunkDeltaX <= 1; ++chunkDeltaX) {
                for (int chunkDeltaZ = -1; chunkDeltaZ <= 1; ++chunkDeltaZ) {
                    final int distance = Math.abs(chunkDeltaX) + Math.abs(chunkDeltaZ);
                    if (distance != 0) {
                        final int chunkMinX = chunkX + chunkDeltaX << 4;
                        final int chunkMinZ = chunkZ + chunkDeltaZ << 4;
                        if (distance == 2) {
                            for (int blockY = chunkMinY; blockY < chunkMinY + 16; ++blockY) {
                                final int blockPosX = (chunkDeltaX == 1) ? 0 : 15;
                                final int blockPosZ = (chunkDeltaZ == 1) ? 0 : 15;
                                this.updateBlock(chunkMinX + blockPosX, blockY, chunkMinZ + blockPosZ, updates);
                            }
                        }
                        else {
                            for (int blockY = chunkMinY; blockY < chunkMinY + 16; ++blockY) {
                                int xStart;
                                int xEnd;
                                int zStart;
                                int zEnd;
                                if (chunkDeltaX == 1) {
                                    xStart = 0;
                                    xEnd = 2;
                                    zStart = 0;
                                    zEnd = 16;
                                }
                                else if (chunkDeltaX == -1) {
                                    xStart = 14;
                                    xEnd = 16;
                                    zStart = 0;
                                    zEnd = 16;
                                }
                                else if (chunkDeltaZ == 1) {
                                    xStart = 0;
                                    xEnd = 16;
                                    zStart = 0;
                                    zEnd = 2;
                                }
                                else {
                                    xStart = 0;
                                    xEnd = 16;
                                    zStart = 14;
                                    zEnd = 16;
                                }
                                for (int blockX = xStart; blockX < xEnd; ++blockX) {
                                    for (int blockZ = zStart; blockZ < zEnd; ++blockZ) {
                                        this.updateBlock(chunkMinX + blockX, blockY, chunkMinZ + blockZ, updates);
                                    }
                                }
                            }
                        }
                        if (!updates.isEmpty()) {
                            final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_13.CHUNK_BLOCKS_UPDATE, null, this.user);
                            wrapper.write(Types.INT, chunkX + chunkDeltaX);
                            wrapper.write(Types.INT, chunkZ + chunkDeltaZ);
                            wrapper.write(Types.BLOCK_CHANGE_ARRAY, updates.toArray(ConnectionData.EMPTY_RECORDS));
                            wrapper.send(Protocol1_12_2To1_13.class);
                            updates.clear();
                        }
                    }
                }
            }
        }
        
        private void updateBlock(final int x, final int y, final int z, final List<BlockChangeRecord1_8> records) {
            final int blockState = this.userBlockData.getBlockData(x, y, z);
            final ConnectionHandler handler = ConnectionData.getConnectionHandler(blockState);
            if (handler == null) {
                return;
            }
            final BlockPosition pos = new BlockPosition(x, y, z);
            final int newBlockState = handler.connect(this.user, pos, blockState);
            if (blockState != newBlockState || !ConnectionData.blockConnectionProvider.storesBlocks(this.user, null)) {
                records.add(new BlockChangeRecord1_8(x & 0xF, y, z & 0xF, newBlockState));
                ConnectionData.updateBlockStorage(this.user, x, y, z, newBlockState);
            }
        }
    }
    
    @FunctionalInterface
    interface ConnectorInitAction
    {
        void check(final WrappedBlockData p0);
    }
}
