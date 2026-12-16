// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17_1to1_18.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.Protocol1_17_1To1_18;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_17to1_17_1.packet.ClientboundPackets1_17_1;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class ItemPacketRewriter1_18 extends ItemRewriter<ClientboundPackets1_17_1, ServerboundPackets1_17, Protocol1_17_1To1_18>
{
    public ItemPacketRewriter1_18(final Protocol1_17_1To1_18 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerCooldown(ClientboundPackets1_17_1.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_17_1.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerMerchantOffers(ClientboundPackets1_17_1.MERCHANT_OFFERS);
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_17_1.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerAdvancements(ClientboundPackets1_17_1.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_17_1, S, T>)this).registerSetEquipment(ClientboundPackets1_17_1.SET_EQUIPMENT);
        ((AbstractProtocol<ClientboundPackets1_17_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_17_1.LEVEL_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int id = wrapper.get((Type<Integer>)Types.INT, 0);
                    final int data = wrapper.get((Type<Integer>)Types.INT, 1);
                    if (id == 1010) {
                        wrapper.set(Types.INT, 1, ((Protocol1_17_1To1_18)ItemPacketRewriter1_18.this.protocol).getMappingData().getNewItemId(data));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_17_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_17_1.LEVEL_PARTICLES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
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
                    final int id = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (id == 2) {
                        wrapper.set(Types.INT, 0, 3);
                        wrapper.write(Types.VAR_INT, 7754);
                    }
                    else if (id == 3) {
                        wrapper.write(Types.VAR_INT, 7786);
                    }
                    else {
                        final ParticleMappings mappings = ((Protocol1_17_1To1_18)ItemPacketRewriter1_18.this.protocol).getMappingData().getParticleMappings();
                        if (mappings.isBlockParticle(id)) {
                            final int data = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
                            wrapper.set(Types.VAR_INT, 0, ((Protocol1_17_1To1_18)ItemPacketRewriter1_18.this.protocol).getMappingData().getNewBlockStateId(data));
                        }
                        else if (mappings.isItemParticle(id)) {
                            ItemPacketRewriter1_18.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                        }
                        final int newId = ((Protocol1_17_1To1_18)ItemPacketRewriter1_18.this.protocol).getMappingData().getNewParticleId(id);
                        if (newId != id) {
                            wrapper.set(Types.INT, 0, newId);
                        }
                    }
                });
            }
        });
        new RecipeRewriter<ClientboundPackets1_17_1>((Protocol<ClientboundPackets1_17_1, ?, ?, ?>)this.protocol).register(ClientboundPackets1_17_1.UPDATE_RECIPES);
        ((ItemRewriter<C, ServerboundPackets1_17, T>)this).registerContainerClick1_17_1(ServerboundPackets1_17.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_17, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_17.SET_CREATIVE_MODE_SLOT);
    }
}
