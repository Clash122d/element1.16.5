// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_14_2to1_14_3;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_14_2To1_14_3 extends AbstractProtocol<ClientboundPackets1_14, ClientboundPackets1_14, ServerboundPackets1_14, ServerboundPackets1_14>
{
    public Protocol1_14_2To1_14_3() {
        super(ClientboundPackets1_14.class, ClientboundPackets1_14.class, null, null);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_14, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_14.MERCHANT_OFFERS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.ITEM1_13_2);
                wrapper.passthrough(Types.ITEM1_13_2);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    wrapper.passthrough(Types.ITEM1_13_2);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
            }
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final boolean regularVillager = wrapper.passthrough((Type<Boolean>)Types.BOOLEAN);
            wrapper.write(Types.BOOLEAN, regularVillager);
        });
    }
}
