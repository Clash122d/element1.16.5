// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntityImpl;
import java.util.function.Consumer;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.util.MathUtil;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.List;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.function.BiConsumer;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class BlockRewriter<C extends ClientboundPacketType>
{
    private final Protocol<C, ?, ?, ?> protocol;
    private final Type<BlockPosition> positionType;
    private final Type<CompoundTag> compoundTagType;
    
    public BlockRewriter(final Protocol<C, ?, ?, ?> protocol, final Type<BlockPosition> positionType, final Type<CompoundTag> compoundTagType) {
        this.protocol = protocol;
        this.positionType = positionType;
        this.compoundTagType = compoundTagType;
    }
    
    public static <C extends ClientboundPacketType> BlockRewriter<C> legacy(final Protocol<C, ?, ?, ?> protocol) {
        return new BlockRewriter<C>(protocol, Types.BLOCK_POSITION1_8, Types.NAMED_COMPOUND_TAG);
    }
    
    public static <C extends ClientboundPacketType> BlockRewriter<C> for1_14(final Protocol<C, ?, ?, ?> protocol) {
        return new BlockRewriter<C>(protocol, Types.BLOCK_POSITION1_14, Types.NAMED_COMPOUND_TAG);
    }
    
    public static <C extends ClientboundPacketType> BlockRewriter<C> for1_20_2(final Protocol<C, ?, ?, ?> protocol) {
        return new BlockRewriter<C>(protocol, Types.BLOCK_POSITION1_14, Types.COMPOUND_TAG);
    }
    
    public void registerBlockEvent(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            if (this.protocol.getMappingData().getBlockMappings() != null) {
                wrapper.passthrough(this.positionType);
                wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
                wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
                final int blockId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
                final int mappedId = this.protocol.getMappingData().getNewBlockId(blockId);
                if (mappedId == -1) {
                    wrapper.cancel();
                }
                else if (blockId != mappedId) {
                    wrapper.set(Types.VAR_INT, 0, mappedId);
                }
            }
        });
    }
    
    public void registerBlockUpdate(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough(this.positionType);
            final int blockId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, this.protocol.getMappingData().getNewBlockStateId(blockId));
        });
    }
    
    public void registerChunkBlocksUpdate(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.INT);
            wrapper.passthrough((Type<Object>)Types.INT);
            final BlockChangeRecord[] array = wrapper.passthrough(Types.BLOCK_CHANGE_ARRAY);
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final BlockChangeRecord record = array[i];
                record.setBlockId(this.protocol.getMappingData().getNewBlockStateId(record.getBlockId()));
            }
        });
    }
    
    public void registerSectionBlocksUpdate(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.LONG);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            final BlockChangeRecord[] array = wrapper.passthrough(Types.VAR_LONG_BLOCK_CHANGE_ARRAY);
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final BlockChangeRecord record = array[i];
                record.setBlockId(this.protocol.getMappingData().getNewBlockStateId(record.getBlockId()));
            }
        });
    }
    
    public void registerSectionBlocksUpdate1_20(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.LONG);
            final BlockChangeRecord[] array = wrapper.passthrough(Types.VAR_LONG_BLOCK_CHANGE_ARRAY);
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final BlockChangeRecord record = array[i];
                record.setBlockId(this.protocol.getMappingData().getNewBlockStateId(record.getBlockId()));
            }
        });
    }
    
    public void registerBlockBreakAck(final C packetType) {
        this.registerBlockUpdate(packetType);
    }
    
    public void registerLevelEvent(final C packetType, final int playRecordId, final int blockBreakId) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final int id = wrapper.passthrough((Type<Integer>)Types.INT);
            wrapper.passthrough(this.positionType);
            final int data = wrapper.read((Type<Integer>)Types.INT);
            final MappingData mappingData = this.protocol.getMappingData();
            if (playRecordId != -1 && id == playRecordId && mappingData.getItemMappings() != null) {
                wrapper.write(Types.INT, mappingData.getNewItemId(data));
            }
            else if (id == blockBreakId && mappingData.getBlockStateMappings() != null) {
                wrapper.write(Types.INT, mappingData.getNewBlockStateId(data));
            }
            else {
                wrapper.write(Types.INT, data);
            }
        });
    }
    
    public void registerLevelEvent1_21(final C packetType, final int blockBreakId) {
        this.registerLevelEvent(packetType, -1, blockBreakId);
    }
    
    public void registerLevelChunk(final C packetType, final Type<Chunk> chunkType, final Type<Chunk> newChunkType) {
        this.registerLevelChunk(packetType, chunkType, newChunkType, null);
    }
    
    public void registerLevelChunk(final C packetType, final Type<Chunk> chunkType, final Type<Chunk> newChunkType, final BiConsumer<UserConnection, Chunk> chunkRewriter) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final Chunk chunk = wrapper.read((Type<Chunk>)chunkType);
            wrapper.write(newChunkType, chunk);
            this.handleChunk(chunk);
            if (chunkRewriter != null) {
                chunkRewriter.accept(wrapper.user(), chunk);
            }
        });
    }
    
    public void handleChunk(final Chunk chunk) {
        for (int s = 0; s < chunk.getSections().length; ++s) {
            final ChunkSection section = chunk.getSections()[s];
            if (section != null) {
                final DataPalette palette = section.palette(PaletteType.BLOCKS);
                for (int i = 0; i < palette.size(); ++i) {
                    final int mappedBlockStateId = this.protocol.getMappingData().getNewBlockStateId(palette.idByIndex(i));
                    palette.setIdByIndex(i, mappedBlockStateId);
                }
            }
        }
    }
    
    public void registerLevelChunk1_19(final C packetType, final ChunkTypeSupplier chunkTypeSupplier) {
        this.registerLevelChunk1_19(packetType, chunkTypeSupplier, null);
    }
    
    public void registerLevelChunk1_19(final C packetType, final ChunkTypeSupplier chunkTypeSupplier, final BiConsumer<UserConnection, BlockEntity> blockEntityHandler) {
        this.protocol.registerClientbound(packetType, this.chunkHandler1_19(chunkTypeSupplier, blockEntityHandler));
    }
    
    public PacketHandler chunkHandler1_19(final ChunkTypeSupplier chunkTypeSupplier, final BiConsumer<UserConnection, BlockEntity> blockEntityHandler) {
        return wrapper -> {
            final Chunk chunk = this.handleChunk1_19(wrapper, chunkTypeSupplier);
            final Mappings blockEntityMappings = this.protocol.getMappingData().getBlockEntityMappings();
            if (blockEntityMappings != null || blockEntityHandler != null) {
                final List<BlockEntity> blockEntities = chunk.blockEntities();
                for (int i = 0; i < blockEntities.size(); ++i) {
                    final BlockEntity blockEntity = blockEntities.get(i);
                    if (blockEntityMappings != null) {
                        final int id = blockEntity.typeId();
                        final int mappedId = blockEntityMappings.getNewIdOrDefault(id, id);
                        if (id != mappedId) {
                            blockEntities.set(i, blockEntity.withTypeId(mappedId));
                        }
                    }
                    if (blockEntityHandler != null && blockEntity.tag() != null) {
                        blockEntityHandler.accept(wrapper.user(), blockEntity);
                    }
                }
            }
        };
    }
    
    public Chunk handleChunk1_19(final PacketWrapper wrapper, final ChunkTypeSupplier chunkTypeSupplier) {
        final EntityTracker tracker = this.protocol.getEntityRewriter().tracker(wrapper.user());
        Preconditions.checkArgument(tracker.biomesSent() != -1, (Object)"Biome count not set");
        Preconditions.checkArgument(tracker.currentWorldSectionHeight() != -1, (Object)"Section height not set");
        final Type<Chunk> chunkType = chunkTypeSupplier.supply(tracker.currentWorldSectionHeight(), MathUtil.ceilLog2(this.protocol.getMappingData().getBlockStateMappings().mappedSize()), MathUtil.ceilLog2(tracker.biomesSent()));
        final Chunk chunk = wrapper.passthrough(chunkType);
        for (final ChunkSection section : chunk.getSections()) {
            final DataPalette blockPalette = section.palette(PaletteType.BLOCKS);
            for (int i = 0; i < blockPalette.size(); ++i) {
                final int id = blockPalette.idByIndex(i);
                blockPalette.setIdByIndex(i, this.protocol.getMappingData().getNewBlockStateId(id));
            }
        }
        return chunk;
    }
    
    public void registerBlockEntityData(final C packetType) {
        this.registerBlockEntityData(packetType, null);
    }
    
    public void registerBlockEntityData(final C packetType, final Consumer<BlockEntity> blockEntityHandler) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final BlockPosition position = wrapper.passthrough(this.positionType);
            final int blockEntityId = wrapper.read((Type<Integer>)Types.VAR_INT);
            final Mappings mappings = this.protocol.getMappingData().getBlockEntityMappings();
            if (mappings != null) {
                wrapper.write(Types.VAR_INT, mappings.getNewIdOrDefault(blockEntityId, blockEntityId));
            }
            else {
                wrapper.write(Types.VAR_INT, blockEntityId);
            }
            final CompoundTag tag;
            if (blockEntityHandler != null && (tag = wrapper.passthrough(this.compoundTagType)) != null) {
                final BlockEntity blockEntity = new BlockEntityImpl(BlockEntity.pack(position.x(), position.z()), (short)position.y(), blockEntityId, tag);
                blockEntityHandler.accept(blockEntity);
            }
        });
    }
    
    @FunctionalInterface
    public interface ChunkTypeSupplier
    {
        Type<Chunk> supply(final int p0, final int p1, final int p2);
    }
}
