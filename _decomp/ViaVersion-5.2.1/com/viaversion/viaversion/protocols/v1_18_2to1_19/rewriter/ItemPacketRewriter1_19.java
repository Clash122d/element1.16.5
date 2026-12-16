// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.provider.AckSequenceProvider;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.Protocol1_18_2To1_19;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.packet.ClientboundPackets1_18;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class ItemPacketRewriter1_19 extends ItemRewriter<ClientboundPackets1_18, ServerboundPackets1_19, Protocol1_18_2To1_19>
{
    public ItemPacketRewriter1_19(final Protocol1_18_2To1_19 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerCooldown(ClientboundPackets1_18.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_18.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_18.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerAdvancements(ClientboundPackets1_18.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerSetEquipment(ClientboundPackets1_18.SET_EQUIPMENT);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.LEVEL_PARTICLES, new PacketHandlers() {
            public void register() {
                this.map(Types.INT, Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int id = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final ParticleMappings particleMappings = ((Protocol1_18_2To1_19)ItemPacketRewriter1_19.this.protocol).getMappingData().getParticleMappings();
                    if (id == particleMappings.id("vibration")) {
                        wrapper.read(Types.BLOCK_POSITION1_14);
                        final String resourceLocation = Key.stripMinecraftNamespace(wrapper.passthrough(Types.STRING));
                        if (resourceLocation.equals("entity")) {
                            wrapper.passthrough((Type<Object>)Types.VAR_INT);
                            wrapper.write(Types.FLOAT, 0.0f);
                        }
                    }
                    return;
                });
                this.handler(((Protocol1_18_2To1_19)ItemPacketRewriter1_19.this.protocol).getParticleRewriter().levelParticlesHandler1_13(Types.VAR_INT));
            }
        });
        ((ItemRewriter<C, ServerboundPackets1_19, T>)this).registerContainerClick1_17_1(ServerboundPackets1_19.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_19, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_19.SET_CREATIVE_MODE_SLOT);
        ((ItemRewriter<ClientboundPackets1_18, S, T>)this).registerContainerSetData(ClientboundPackets1_18.CONTAINER_SET_DATA);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.MERCHANT_OFFERS, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int size = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    wrapper.write(Types.VAR_INT, size);
                    for (int i = 0; i < size; ++i) {
                        ItemPacketRewriter1_19.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                        ItemPacketRewriter1_19.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                        if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                            ItemPacketRewriter1_19.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                        }
                        else {
                            wrapper.write(Types.ITEM1_13_2, null);
                        }
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        wrapper.passthrough((Type<Object>)Types.FLOAT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)this.protocol).registerServerbound(ServerboundPackets1_19.PLAYER_ACTION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(ItemPacketRewriter1_19.this.sequenceHandler());
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)this.protocol).registerServerbound(ServerboundPackets1_19.USE_ITEM_ON, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(ItemPacketRewriter1_19.this.sequenceHandler());
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)this.protocol).registerServerbound(ServerboundPackets1_19.USE_ITEM, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(ItemPacketRewriter1_19.this.sequenceHandler());
            }
        });
        new RecipeRewriter<ClientboundPackets1_18>((Protocol<ClientboundPackets1_18, ?, ?, ?>)this.protocol).register(ClientboundPackets1_18.UPDATE_RECIPES);
    }
    
    private PacketHandler sequenceHandler() {
        return wrapper -> {
            final int sequence = wrapper.read((Type<Integer>)Types.VAR_INT);
            final AckSequenceProvider provider = Via.getManager().getProviders().get(AckSequenceProvider.class);
            provider.handleSequence(wrapper.user(), sequence);
        };
    }
}
