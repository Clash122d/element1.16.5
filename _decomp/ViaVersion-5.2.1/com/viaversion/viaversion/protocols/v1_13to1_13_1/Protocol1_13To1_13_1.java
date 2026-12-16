// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13to1_13_1;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_13;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.rewriter.WorldPacketRewriter1_13_1;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.rewriter.ItemPacketRewriter1_13_1;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.rewriter.EntityPacketRewriter1_13_1;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_13To1_13_1 extends AbstractProtocol<ClientboundPackets1_13, ClientboundPackets1_13, ServerboundPackets1_13, ServerboundPackets1_13>
{
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_13_1 entityRewriter;
    private final ItemPacketRewriter1_13_1 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_13> particleRewriter;
    private final TagRewriter<ClientboundPackets1_13> tagRewriter;
    
    public Protocol1_13To1_13_1() {
        super(ClientboundPackets1_13.class, ClientboundPackets1_13.class, ServerboundPackets1_13.class, ServerboundPackets1_13.class);
        this.entityRewriter = new EntityPacketRewriter1_13_1(this);
        this.itemRewriter = new ItemPacketRewriter1_13_1(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_13>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_13>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        WorldPacketRewriter1_13_1.register(this);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)this).registerServerbound(ServerboundPackets1_13.COMMAND_SUGGESTION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.STRING, (ValueTransformer<String, Object>)new ValueTransformer<String, String>(Types.STRING) {
                    @Override
                    public String transform(final PacketWrapper wrapper, final String inputValue) {
                        return inputValue.startsWith("/") ? inputValue.substring(1) : inputValue;
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)this).registerServerbound(ServerboundPackets1_13.EDIT_BOOK, new PacketHandlers() {
            public void register() {
                this.map(Types.ITEM1_13);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final Item item = wrapper.get(Types.ITEM1_13, 0);
                    Protocol1_13To1_13_1.this.itemRewriter.handleItemToServer(wrapper.user(), item);
                    return;
                });
                this.handler(wrapper -> {
                    final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
                    if (hand == 1) {
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_13.COMMAND_SUGGESTIONS, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int start = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    wrapper.set(Types.VAR_INT, 1, start + 1);
                    for (int count = wrapper.get((Type<Integer>)Types.VAR_INT, 3), i = 0; i < count; ++i) {
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough(Types.OPTIONAL_COMPONENT);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_13.BOSS_EVENT, new PacketHandlers() {
            public void register() {
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (action == 0) {
                        wrapper.passthrough(Types.COMPONENT);
                        wrapper.passthrough((Type<Object>)Types.FLOAT);
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                        short flags = wrapper.read((Type<Byte>)Types.BYTE);
                        if ((flags & 0x2) != 0x0) {
                            flags |= 0x4;
                        }
                        wrapper.write(Types.UNSIGNED_BYTE, flags);
                    }
                });
            }
        });
        this.tagRewriter.register(ClientboundPackets1_13.UPDATE_TAGS, RegistryType.ITEM);
        this.particleRewriter.registerLevelParticles1_13(ClientboundPackets1_13.LEVEL_PARTICLES, Types.FLOAT);
        new StatisticsRewriter<ClientboundPackets1_13>(this).register(ClientboundPackets1_13.AWARD_STATS);
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTrackerBase(userConnection, EntityTypes1_13.EntityType.PLAYER));
        userConnection.addClientWorld(this.getClass(), new ClientWorld());
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_13To1_13_1.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_13_1 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_13_1 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_13> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_13> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.13", "1.13.2");
    }
}
