// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_1to1_13_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import java.util.Iterator;
import com.viaversion.viaversion.api.type.types.version.Types1_13;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.types.version.Types1_13_2;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.protocols.v1_13_1to1_13_2.Protocol1_13_1To1_13_2;

public class EntityPacketRewriter1_13_2
{
    public static void register(final Protocol1_13_1To1_13_2 protocol) {
        final PacketHandler dataTypeHandler = wrapper -> {
            wrapper.get(Types1_13_2.ENTITY_DATA_LIST, 0).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final EntityData data = iterator.next();
                final EntityDataType dataType = Types1_13_2.ENTITY_DATA_TYPES.byId(data.dataType().typeId());
                if (dataType == Types1_13_2.ENTITY_DATA_TYPES.particleType) {
                    final Particle particle = data.value();
                    if (particle.id() == 27) {
                        final Item item = particle.getArgument(0).getValue();
                        particle.set(0, Types.ITEM1_13_2, item);
                    }
                }
                data.setDataType(dataType);
            }
            return;
        };
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.ADD_MOB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types1_13.ENTITY_DATA_LIST, Types1_13_2.ENTITY_DATA_LIST);
                this.handler(dataTypeHandler);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types1_13.ENTITY_DATA_LIST, Types1_13_2.ENTITY_DATA_LIST);
                this.handler(dataTypeHandler);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_13.SET_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types1_13.ENTITY_DATA_LIST, Types1_13_2.ENTITY_DATA_LIST);
                this.handler(dataTypeHandler);
            }
        });
    }
}
