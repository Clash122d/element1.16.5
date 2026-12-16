// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities;

import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.gson.JsonParser;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.BlockEntityProvider;

public class CommandBlockHandler implements BlockEntityProvider.BlockEntityHandler
{
    private final Protocol1_12_2To1_13 protocol;
    
    public CommandBlockHandler() {
        this.protocol = Via.getManager().getProtocolManager().getProtocol(Protocol1_12_2To1_13.class);
    }
    
    @Override
    public int transform(final UserConnection user, final CompoundTag tag) {
        final StringTag name = tag.getStringTag("CustomName");
        if (name != null) {
            name.setValue(ComponentUtil.legacyToJsonString(name.getValue()));
        }
        final StringTag out = tag.getStringTag("LastOutput");
        if (out != null) {
            final JsonElement value = JsonParser.parseString(out.getValue());
            this.protocol.getComponentRewriter().processText(user, value);
            out.setValue(value.toString());
        }
        return -1;
    }
}
