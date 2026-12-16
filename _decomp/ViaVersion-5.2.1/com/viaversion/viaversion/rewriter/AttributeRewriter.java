// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class AttributeRewriter<C extends ClientboundPacketType>
{
    private final Protocol<C, ?, ?, ?> protocol;
    
    public AttributeRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.protocol = protocol;
    }
    
    public void register1_21(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            int newSize;
            final int size = newSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            for (int i = 0; i < size; ++i) {
                final int attributeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                final int mappedId = this.protocol.getMappingData().getNewAttributeId(attributeId);
                if (mappedId == -1) {
                    --newSize;
                    wrapper.read((Type<Object>)Types.DOUBLE);
                    for (int modifierSize = wrapper.read((Type<Integer>)Types.VAR_INT), j = 0; j < modifierSize; ++j) {
                        wrapper.read(Types.STRING);
                        wrapper.read((Type<Object>)Types.DOUBLE);
                        wrapper.read((Type<Object>)Types.BYTE);
                    }
                }
                else {
                    wrapper.write(Types.VAR_INT, mappedId);
                    wrapper.passthrough((Type<Object>)Types.DOUBLE);
                    for (int modifierSize2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < modifierSize2; ++k) {
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough((Type<Object>)Types.DOUBLE);
                        wrapper.passthrough((Type<Object>)Types.BYTE);
                    }
                }
            }
            if (size != newSize) {
                wrapper.set(Types.VAR_INT, 1, newSize);
            }
        });
    }
}
