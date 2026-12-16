// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21_2to1_21_4.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPackets1_21_4;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import java.util.Objects;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundConfigurationPackets1_21;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.Protocol1_21_2To1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_21_4 extends EntityRewriter<ClientboundPacket1_21_2, Protocol1_21_2To1_21_4>
{
    public EntityPacketRewriter1_21_4(final Protocol1_21_2To1_21_4 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerTrackerWithData1_19(ClientboundPackets1_21_2.ADD_ENTITY, EntityTypes1_21_4.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerSetEntityData(ClientboundPackets1_21_2.SET_ENTITY_DATA, Types1_21_2.ENTITY_DATA_LIST, Types1_21_4.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerRemoveEntities(ClientboundPackets1_21_2.REMOVE_ENTITIES);
        final RegistryDataRewriter registryDataRewriter = new RegistryDataRewriter(this.protocol) {
            @Override
            public RegistryEntry[] handle(final UserConnection connection, final String key, final RegistryEntry[] entries) {
                if (Key.stripMinecraftNamespace(key).equals("worldgen/biome")) {
                    for (final RegistryEntry entry : entries) {
                        if (entry.tag() != null) {
                            final CompoundTag effectsTag = ((CompoundTag)entry.tag()).getCompoundTag("effects");
                            final CompoundTag musicTag = effectsTag.getCompoundTag("music");
                            if (musicTag != null) {
                                final ListTag<CompoundTag> weightedMusicTags = new ListTag<CompoundTag>(CompoundTag.class);
                                final CompoundTag weightedMusicTag = new CompoundTag();
                                weightedMusicTag.put("data", musicTag);
                                weightedMusicTag.putInt("weight", 1);
                                weightedMusicTags.add(weightedMusicTag);
                                effectsTag.put("music", weightedMusicTags);
                            }
                        }
                    }
                }
                return super.handle(connection, key, entries);
            }
        };
        final Protocol1_21_2To1_21_4 protocol1_21_2To1_21_4 = (Protocol1_21_2To1_21_4)this.protocol;
        final ClientboundConfigurationPackets1_21 registry_DATA = ClientboundConfigurationPackets1_21.REGISTRY_DATA;
        final RegistryDataRewriter obj = registryDataRewriter;
        Objects.requireNonNull(obj);
        ((AbstractProtocol<ClientboundConfigurationPackets1_21, CM, SM, SU>)protocol1_21_2To1_21_4).registerClientbound(registry_DATA, obj::handle);
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.LOGIN, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough(Types.STRING_ARRAY);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            final int dimensionId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
            this.trackPlayer(wrapper.user(), entityId);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.RESPAWN, wrapper -> {
            final int dimensionId2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world2 = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId2, world2);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_4>)this.protocol).registerServerbound(ServerboundPackets1_21_4.MOVE_VEHICLE, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.read((Type<Object>)Types.BOOLEAN);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_4>)this.protocol).cancelServerbound(ServerboundPackets1_21_4.PLAYER_LOADED);
    }
    
    @Override
    protected void registerRewrites() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   com/viaversion/viaversion/protocols/v1_21_2to1_21_4/rewriter/EntityPacketRewriter1_21_4.filter:()Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //     4: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //     7: dup            
        //     8: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;)Ljava/lang/Object;
        //    11: pop            
        //    12: invokedynamic   BootstrapMethod #4, get:(Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;)Lcom/viaversion/viaversion/libs/fastutil/ints/Int2ObjectFunction;
        //    17: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.mapDataType:(Lcom/viaversion/viaversion/libs/fastutil/ints/Int2ObjectFunction;)V
        //    20: aload_0         /* this */
        //    21: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    24: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.itemType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    27: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    30: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.blockStateType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    33: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    36: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.optionalBlockStateType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    39: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    42: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.particleType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    45: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    48: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.particlesType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    51: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    54: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.componentType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    57: getstatic       com/viaversion/viaversion/api/type/types/version/Types1_21_4.ENTITY_DATA_TYPES:Lcom/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2;
        //    60: getfield        com/viaversion/viaversion/api/minecraft/entitydata/types/EntityDataTypes1_21_2.optionalComponentType:Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;
        //    63: invokevirtual   com/viaversion/viaversion/protocols/v1_21_2to1_21_4/rewriter/EntityPacketRewriter1_21_4.registerEntityDataTypeHandler:(Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;Lcom/viaversion/viaversion/api/minecraft/entitydata/EntityDataType;)V
        //    66: aload_0         /* this */
        //    67: getstatic       com/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4.ABSTRACT_MINECART:Lcom/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4;
        //    70: bipush          11
        //    72: invokevirtual   com/viaversion/viaversion/protocols/v1_21_2to1_21_4/rewriter/EntityPacketRewriter1_21_4.registerBlockStateHandler:(Lcom/viaversion/viaversion/api/minecraft/entities/EntityType;I)V
        //    75: aload_0         /* this */
        //    76: invokevirtual   com/viaversion/viaversion/protocols/v1_21_2to1_21_4/rewriter/EntityPacketRewriter1_21_4.filter:()Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //    79: getstatic       com/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4.CREAKING:Lcom/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4;
        //    82: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.type:(Lcom/viaversion/viaversion/api/minecraft/entities/EntityType;)Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //    85: bipush          18
        //    87: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.addIndex:(I)V
        //    90: aload_0         /* this */
        //    91: invokevirtual   com/viaversion/viaversion/protocols/v1_21_2to1_21_4/rewriter/EntityPacketRewriter1_21_4.filter:()Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //    94: getstatic       com/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4.SALMON:Lcom/viaversion/viaversion/api/minecraft/entities/EntityTypes1_21_4;
        //    97: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.type:(Lcom/viaversion/viaversion/api/minecraft/entities/EntityType;)Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //   100: bipush          17
        //   102: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.index:(I)Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder;
        //   105: invokedynamic   BootstrapMethod #5, handle:()Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataHandler;
        //   110: invokevirtual   com/viaversion/viaversion/rewriter/entitydata/EntityDataFilter$Builder.handler:(Lcom/viaversion/viaversion/rewriter/entitydata/EntityDataHandler;)V
        //   113: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_21_4.getTypeFromId(type);
    }
}
