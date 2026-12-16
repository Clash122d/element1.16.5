// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_1to1_13_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_13_1to1_13_2.Protocol1_13_1To1_13_2;

public class ItemPacketRewriter1_13_2
{
    public static void register(final Protocol1_13_1To1_13_2 protocol) {
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.CONTAINER_SET_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_13, Types.ITEM1_13_2);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.CONTAINER_SET_CONTENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.ITEM1_13_SHORT_ARRAY, Types.ITEM1_13_2_SHORT_ARRAY);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handlerSoftFail(wrapper -> {
                    final String channel = Key.namespaced(wrapper.get(Types.STRING, 0));
                    if (channel.equals("minecraft:trader_list")) {
                        wrapper.passthrough((Type<Object>)Types.INT);
                        for (int size = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE), i = 0; i < size; ++i) {
                            wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                            wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                            final boolean secondItem = wrapper.passthrough((Type<Boolean>)Types.BOOLEAN);
                            if (secondItem) {
                                wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                            }
                            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                            wrapper.passthrough((Type<Object>)Types.INT);
                            wrapper.passthrough((Type<Object>)Types.INT);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.SET_EQUIPPED_ITEM, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.ITEM1_13, Types.ITEM1_13_2);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.UPDATE_RECIPES, wrapper -> {
            for (int recipesNo = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < recipesNo; ++i) {
                wrapper.passthrough(Types.STRING);
                final String type = wrapper.passthrough(Types.STRING);
                if (type.equals("crafting_shapeless")) {
                    wrapper.passthrough(Types.STRING);
                    for (int ingredientsNo = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i2 = 0; i2 < ingredientsNo; ++i2) {
                        wrapper.write(Types.ITEM1_13_2_ARRAY, (Item[])(Object)wrapper.read((Type<T>)Types.ITEM1_13_ARRAY));
                    }
                    wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                }
                else if (type.equals("crafting_shaped")) {
                    final int ingredientsNo2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT) * wrapper.passthrough((Type<Integer>)Types.VAR_INT);
                    wrapper.passthrough(Types.STRING);
                    for (int i3 = 0; i3 < ingredientsNo2; ++i3) {
                        wrapper.write(Types.ITEM1_13_2_ARRAY, (Item[])(Object)wrapper.read((Type<T>)Types.ITEM1_13_ARRAY));
                    }
                    wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                }
                else if (type.equals("smelting")) {
                    wrapper.passthrough(Types.STRING);
                    wrapper.write(Types.ITEM1_13_2_ARRAY, (Item[])(Object)wrapper.read((Type<T>)Types.ITEM1_13_ARRAY));
                    wrapper.write(Types.ITEM1_13_2, (Item)wrapper.read((Type<T>)Types.ITEM1_13));
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                }
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)protocol).registerServerbound(ServerboundPackets1_13.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.ITEM1_13_2, Types.ITEM1_13);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_13>)protocol).registerServerbound(ServerboundPackets1_13.SET_CREATIVE_MODE_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_13_2, Types.ITEM1_13);
            }
        });
    }
}
