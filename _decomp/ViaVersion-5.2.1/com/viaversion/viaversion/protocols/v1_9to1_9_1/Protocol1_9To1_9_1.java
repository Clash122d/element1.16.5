// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_9to1_9_1;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_9To1_9_1 extends AbstractProtocol<ClientboundPackets1_9, ClientboundPackets1_9, ServerboundPackets1_9, ServerboundPackets1_9>
{
    public Protocol1_9To1_9_1() {
        super(ClientboundPackets1_9.class, ClientboundPackets1_9.class, ServerboundPackets1_9.class, ServerboundPackets1_9.class);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.BYTE, Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.SOUND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int sound = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (sound >= 415) {
                        wrapper.set(Types.VAR_INT, 0, sound + 1);
                    }
                });
            }
        });
    }
}
