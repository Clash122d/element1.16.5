// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_9_3to1_10;

import java.util.Iterator;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.protocols.v1_9_3to1_10.storage.ResourcePackTracker;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_3;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.types.version.Types1_9;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_9_3to1_10.rewriter.ItemPacketRewriter1_10;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ServerboundPackets1_9_3;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_9_3To1_10 extends AbstractProtocol<ClientboundPackets1_9_3, ClientboundPackets1_9_3, ServerboundPackets1_9_3, ServerboundPackets1_9_3>
{
    public static final ValueTransformer<Short, Float> TO_NEW_PITCH;
    public static final ValueTransformer<List<EntityData>, List<EntityData>> TRANSFORM_ENTITY_DATA;
    private final ItemPacketRewriter1_10 itemRewriter;
    
    public Protocol1_9_3To1_10() {
        super(ClientboundPackets1_9_3.class, ClientboundPackets1_9_3.class, ServerboundPackets1_9_3.class, ServerboundPackets1_9_3.class);
        this.itemRewriter = new ItemPacketRewriter1_10(this);
    }
    
    @Override
    protected void registerPackets() {
        this.itemRewriter.register();
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.CUSTOM_SOUND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map(Types.UNSIGNED_BYTE, Protocol1_9_3To1_10.TO_NEW_PITCH);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.SOUND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map(Types.UNSIGNED_BYTE, Protocol1_9_3To1_10.TO_NEW_PITCH);
                this.handler(wrapper -> {
                    final int id = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    wrapper.set(Types.VAR_INT, 0, Protocol1_9_3To1_10.this.getNewSoundId(id));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.SET_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types1_9.ENTITY_DATA_LIST, Protocol1_9_3To1_10.TRANSFORM_ENTITY_DATA);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.ADD_MOB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types1_9.ENTITY_DATA_LIST, Protocol1_9_3To1_10.TRANSFORM_ENTITY_DATA);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types1_9.ENTITY_DATA_LIST, Protocol1_9_3To1_10.TRANSFORM_ENTITY_DATA);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_3To1_10.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 1);
                    clientWorld.setEnvironment(dimensionId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_3To1_10.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    clientWorld.setEnvironment(dimensionId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_3To1_10.class);
            final Chunk chunk = wrapper.passthrough((Type<Chunk>)ChunkType1_9_3.forEnvironment(clientWorld.getEnvironment()));
            if (Via.getConfig().isReplacePistons()) {
                final int replacementId = Via.getConfig().getPistonReplacementId();
                chunk.getSections();
                final ChunkSection[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final ChunkSection section = array[i];
                    if (section != null) {
                        section.palette(PaletteType.BLOCKS).replaceId(36, replacementId);
                    }
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.RESOURCE_PACK, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final ResourcePackTracker tracker = wrapper.user().get(ResourcePackTracker.class);
                    tracker.setLastHash(wrapper.get(Types.STRING, 1));
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9_3>)this).registerServerbound(ServerboundPackets1_9_3.RESOURCE_PACK, new PacketHandlers() {
            public void register() {
                this.handler(wrapper -> {
                    final ResourcePackTracker tracker = wrapper.user().get(ResourcePackTracker.class);
                    wrapper.write(Types.STRING, tracker.getLastHash());
                    wrapper.write((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.VAR_INT));
                });
            }
        });
    }
    
    public int getNewSoundId(final int id) {
        int newId = id;
        if (id >= 24) {
            ++newId;
        }
        if (id >= 248) {
            newId += 4;
        }
        if (id >= 296) {
            newId += 6;
        }
        if (id >= 354) {
            newId += 4;
        }
        if (id >= 372) {
            newId += 4;
        }
        return newId;
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addClientWorld(this.getClass(), new ClientWorld());
        userConnection.put(new ResourcePackTracker());
    }
    
    @Override
    public ItemPacketRewriter1_10 getItemRewriter() {
        return this.itemRewriter;
    }
    
    static {
        TO_NEW_PITCH = new ValueTransformer<Short, Float>() {
            @Override
            public Float transform(final PacketWrapper wrapper, final Short inputValue) {
                return inputValue / 63.0f;
            }
        };
        TRANSFORM_ENTITY_DATA = new ValueTransformer<List<EntityData>, List<EntityData>>() {
            @Override
            public List<EntityData> transform(final PacketWrapper wrapper, final List<EntityData> inputValue) {
                for (final EntityData data : inputValue) {
                    if (data.id() >= 5) {
                        data.setId(data.id() + 1);
                    }
                }
                return inputValue;
            }
        };
    }
}
