// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.util.BitSet;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.injector.StructureCache;
import java.util.Iterator;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.List;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public final class WrappedLevelChunkData
{
    private WrappedLevelChunkData() {
    }
    
    public static final class ChunkData extends AbstractWrapper
    {
        private static final Class<?> HANDLE_TYPE;
        private static final ConstructorAccessor LEVEL_CHUNK_PACKET_DATA_CONSTRUCTOR;
        private static final FieldAccessor BLOCK_ENTITIES_DATA_ACCESSOR;
        private static final FieldAccessor HEIGHTMAPS_ACCESSOR;
        private static final FieldAccessor BUFFER_ACCESSOR;
        
        public ChunkData(final Object handle) {
            super(ChunkData.HANDLE_TYPE);
            this.setHandle(handle);
        }
        
        public NbtCompound getHeightmapsTag() {
            return NbtFactory.fromNMSCompound(ChunkData.HEIGHTMAPS_ACCESSOR.get(this.handle));
        }
        
        public void setHeightmapsTag(final NbtCompound heightmapsTag) {
            ChunkData.HEIGHTMAPS_ACCESSOR.set(this.handle, NbtFactory.fromBase((NbtBase<Object>)heightmapsTag).getHandle());
        }
        
        public byte[] getBuffer() {
            return (byte[])ChunkData.BUFFER_ACCESSOR.get(this.handle);
        }
        
        public void setBuffer(final byte[] buffer) {
            ChunkData.BUFFER_ACCESSOR.set(this.handle, buffer);
        }
        
        public List<BlockEntityInfo> getBlockEntityInfo() {
            return Lists.transform((List)ChunkData.BLOCK_ENTITIES_DATA_ACCESSOR.get(this.handle), BlockEntityInfo::new);
        }
        
        public void setBlockEntityInfo(final List<BlockEntityInfo> blockEntityInfo) {
            final List handleList = new ArrayList(blockEntityInfo.size());
            for (final BlockEntityInfo info : blockEntityInfo) {
                handleList.add(info.getHandle());
            }
            ChunkData.BLOCK_ENTITIES_DATA_ACCESSOR.set(this.handle, handleList);
        }
        
        public static ChunkData fromValues(final NbtCompound heightmapsTag, final byte[] buffer, final List<BlockEntityInfo> blockEntityInfo) {
            final ChunkData data = new ChunkData(ChunkData.LEVEL_CHUNK_PACKET_DATA_CONSTRUCTOR.invoke(StructureCache.newNullDataSerializer(), 0, 0));
            data.setHeightmapsTag(heightmapsTag);
            data.setBuffer(buffer);
            data.setBlockEntityInfo(blockEntityInfo);
            return new ChunkData(data);
        }
        
        static {
            HANDLE_TYPE = MinecraftReflection.getLevelChunkPacketDataClass();
            final FuzzyReflection reflection = FuzzyReflection.fromClass(ChunkData.HANDLE_TYPE, true);
            LEVEL_CHUNK_PACKET_DATA_CONSTRUCTOR = Accessors.getConstructorAccessor(reflection.getConstructor(FuzzyMethodContract.newBuilder().parameterDerivedOf(MinecraftReflection.getPacketDataSerializerClass()).parameterExactType(Integer.TYPE).parameterExactType(Integer.TYPE).build()));
            BLOCK_ENTITIES_DATA_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(List.class).build()));
            HEIGHTMAPS_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getNBTCompoundClass()).build()));
            BUFFER_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(byte[].class).build()));
        }
    }
    
    public static class LightData extends AbstractWrapper
    {
        private static final Class<?> HANDLE_TYPE;
        private static final ConstructorAccessor LIGHT_UPDATE_PACKET_DATA_CONSTRUCTOR;
        private static final FieldAccessor[] BIT_SET_ACCESSORS;
        private static final FieldAccessor[] BYTE_ARRAY_LIST_ACCESSORS;
        private static final FieldAccessor TRUST_EDGES_ACCESSOR;
        private boolean dummyTrustEdges;
        
        public LightData(final Object handle) {
            super(LightData.HANDLE_TYPE);
            this.dummyTrustEdges = false;
            this.setHandle(handle);
        }
        
        public BitSet getSkyYMask() {
            return (BitSet)LightData.BIT_SET_ACCESSORS[0].get(this.handle);
        }
        
        public void setSkyYMask(final BitSet skyYMask) {
            LightData.BIT_SET_ACCESSORS[0].set(this.handle, skyYMask);
        }
        
        public BitSet getBlockYMask() {
            return (BitSet)LightData.BIT_SET_ACCESSORS[1].get(this.handle);
        }
        
        public void setBlockYMask(final BitSet blockYMask) {
            LightData.BIT_SET_ACCESSORS[1].set(this.handle, blockYMask);
        }
        
        public BitSet getEmptySkyYMask() {
            return (BitSet)LightData.BIT_SET_ACCESSORS[2].get(this.handle);
        }
        
        public void setEmptySkyYMask(final BitSet emptySkyYMask) {
            LightData.BIT_SET_ACCESSORS[2].set(this.handle, emptySkyYMask);
        }
        
        public BitSet getEmptyBlockYMask() {
            return (BitSet)LightData.BIT_SET_ACCESSORS[3].get(this.handle);
        }
        
        public void setEmptyBlockYMask(final BitSet emptyBlockYMask) {
            LightData.BIT_SET_ACCESSORS[3].set(this.handle, emptyBlockYMask);
        }
        
        public List<byte[]> getSkyUpdates() {
            return (List)LightData.BYTE_ARRAY_LIST_ACCESSORS[0].get(this.handle);
        }
        
        public List<byte[]> getBlockUpdates() {
            return (List)LightData.BYTE_ARRAY_LIST_ACCESSORS[1].get(this.handle);
        }
        
        @Deprecated
        public boolean isTrustEdges() {
            if (MinecraftVersion.TRAILS_AND_TAILS.atOrAbove()) {
                return this.dummyTrustEdges;
            }
            return (boolean)LightData.TRUST_EDGES_ACCESSOR.get(this.handle);
        }
        
        @Deprecated
        public void setTrustEdges(final boolean trustEdges) {
            if (MinecraftVersion.TRAILS_AND_TAILS.atOrAbove()) {
                this.dummyTrustEdges = trustEdges;
                return;
            }
            LightData.TRUST_EDGES_ACCESSOR.set(this.handle, trustEdges);
        }
        
        @Deprecated
        public static LightData fromValues(final BitSet skyYMask, final BitSet blockYMask, final BitSet emptySkyYMask, final BitSet emptyBlockYMask, final List<byte[]> skyUpdates, final List<byte[]> blockUpdates, final boolean trustEdges) {
            final LightData lightData = fromValues(skyYMask, blockYMask, emptySkyYMask, emptyBlockYMask, skyUpdates, blockUpdates);
            lightData.setTrustEdges(trustEdges);
            return lightData;
        }
        
        public static LightData fromValues(final BitSet skyYMask, final BitSet blockYMask, final BitSet emptySkyYMask, final BitSet emptyBlockYMask, final List<byte[]> skyUpdates, final List<byte[]> blockUpdates) {
            final LightData data = new LightData(LightData.LIGHT_UPDATE_PACKET_DATA_CONSTRUCTOR.invoke(StructureCache.newNullDataSerializer(), 0, 0));
            data.setSkyYMask(skyYMask);
            data.setBlockYMask(blockYMask);
            data.setEmptySkyYMask(emptySkyYMask);
            data.setEmptyBlockYMask(emptyBlockYMask);
            data.getSkyUpdates().addAll(skyUpdates);
            data.getBlockUpdates().addAll(blockUpdates);
            return data;
        }
        
        static {
            HANDLE_TYPE = MinecraftReflection.getLightUpdatePacketDataClass();
            final FuzzyReflection reflection = FuzzyReflection.fromClass(LightData.HANDLE_TYPE, true);
            LIGHT_UPDATE_PACKET_DATA_CONSTRUCTOR = Accessors.getConstructorAccessor(reflection.getConstructor(FuzzyMethodContract.newBuilder().parameterDerivedOf(MinecraftReflection.getPacketDataSerializerClass()).parameterExactType(Integer.TYPE).parameterExactType(Integer.TYPE).build()));
            BIT_SET_ACCESSORS = Accessors.getFieldAccessorArray(LightData.HANDLE_TYPE, BitSet.class, true);
            BYTE_ARRAY_LIST_ACCESSORS = Accessors.getFieldAccessorArray(LightData.HANDLE_TYPE, List.class, true);
            if (MinecraftVersion.TRAILS_AND_TAILS.atOrAbove()) {
                TRUST_EDGES_ACCESSOR = null;
            }
            else {
                TRUST_EDGES_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(Boolean.TYPE).build()));
            }
        }
    }
    
    public static class BlockEntityInfo extends AbstractWrapper
    {
        private static final Class<?> HANDLE_TYPE;
        private static final WrappedRegistry REGISTRY;
        private static final ConstructorAccessor BLOCK_ENTITY_INFO_CONSTRUCTOR;
        private static final FieldAccessor PACKED_XZ_ACCESSOR;
        private static final FieldAccessor Y_ACCESSOR;
        private static final FieldAccessor TYPE_ACCESSOR;
        private static final FieldAccessor TAG_ACCESSOR;
        
        public BlockEntityInfo(final Object handle) {
            super(BlockEntityInfo.HANDLE_TYPE);
            this.setHandle(handle);
        }
        
        public int getSectionX() {
            return (int)BlockEntityInfo.PACKED_XZ_ACCESSOR.get(this.handle) >> 4;
        }
        
        public void setSectionX(final int sectionX) {
            BlockEntityInfo.PACKED_XZ_ACCESSOR.set(this.handle, sectionX << 4 | this.getSectionZ());
        }
        
        public int getSectionZ() {
            return (int)BlockEntityInfo.PACKED_XZ_ACCESSOR.get(this.handle) & 0xF;
        }
        
        public void setSectionZ(final int sectionZ) {
            BlockEntityInfo.PACKED_XZ_ACCESSOR.set(this.handle, this.getSectionX() << 4 | sectionZ);
        }
        
        public int getY() {
            return (int)BlockEntityInfo.Y_ACCESSOR.get(this.handle);
        }
        
        public void setY(final int y) {
            BlockEntityInfo.Y_ACCESSOR.set(this.handle, y);
        }
        
        public MinecraftKey getTypeKey() {
            return BlockEntityInfo.REGISTRY.getKey(BlockEntityInfo.TYPE_ACCESSOR.get(this.handle));
        }
        
        public void setTypeKey(final MinecraftKey typeKey) {
            BlockEntityInfo.TYPE_ACCESSOR.set(this.handle, BlockEntityInfo.REGISTRY.get(typeKey));
        }
        
        @Nullable
        public NbtCompound getAdditionalData() {
            final Object tagHandle = BlockEntityInfo.TAG_ACCESSOR.get(this.handle);
            return (tagHandle == null) ? null : NbtFactory.fromNMSCompound(tagHandle);
        }
        
        public void setAdditionalData(@Nullable final NbtCompound additionalData) {
            BlockEntityInfo.TAG_ACCESSOR.set(this.handle, (additionalData == null) ? null : NbtFactory.fromBase((NbtBase<Object>)additionalData).getHandle());
        }
        
        public static BlockEntityInfo fromValues(final int sectionX, final int sectionZ, final int y, final MinecraftKey typeKey) {
            return fromValues(sectionX, sectionZ, y, typeKey, null);
        }
        
        public static BlockEntityInfo fromValues(final int sectionX, final int sectionZ, final int y, final MinecraftKey typeKey, @Nullable final NbtCompound additionalData) {
            return new BlockEntityInfo(BlockEntityInfo.BLOCK_ENTITY_INFO_CONSTRUCTOR.invoke(sectionX << 4 | sectionZ, y, BlockEntityInfo.REGISTRY.get(typeKey), (additionalData == null) ? null : NbtFactory.fromBase((NbtBase<Object>)additionalData).getHandle()));
        }
        
        static {
            HANDLE_TYPE = MinecraftReflection.getBlockEntityInfoClass();
            REGISTRY = WrappedRegistry.getRegistry(MinecraftReflection.getBlockEntityTypeClass());
            final FuzzyReflection reflection = FuzzyReflection.fromClass(BlockEntityInfo.HANDLE_TYPE, true);
            final List<Field> posFields = reflection.getFieldList(FuzzyFieldContract.newBuilder().typeExact(Integer.TYPE).build());
            BLOCK_ENTITY_INFO_CONSTRUCTOR = Accessors.getConstructorAccessor(BlockEntityInfo.HANDLE_TYPE, Integer.TYPE, Integer.TYPE, MinecraftReflection.getBlockEntityTypeClass(), MinecraftReflection.getNBTCompoundClass());
            PACKED_XZ_ACCESSOR = Accessors.getFieldAccessor(posFields.get(0));
            Y_ACCESSOR = Accessors.getFieldAccessor(posFields.get(1));
            TYPE_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getBlockEntityTypeClass()).build()));
            TAG_ACCESSOR = Accessors.getFieldAccessor(reflection.getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getNBTCompoundClass()).build()));
        }
    }
}
