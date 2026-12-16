// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.template;

import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.ComponentRewriter;

final class ComponentRewriter1_99 extends ComponentRewriter<ClientboundPacket1_21_2>
{
    public ComponentRewriter1_99(final Protocol1_99To_98 protocol) {
        super(protocol, ReadType.NBT);
    }
    
    @Override
    protected void handleShowItem(final UserConnection connection, final CompoundTag itemTag, final CompoundTag componentsTag) {
        super.handleShowItem(connection, itemTag, componentsTag);
        if (componentsTag == null) {
            return;
        }
    }
    
    @Override
    protected SerializerVersion inputSerializerVersion() {
        return SerializerVersion.V1_21_4;
    }
}
