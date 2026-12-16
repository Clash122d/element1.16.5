// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.storage;

import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.Protocol1_20To1_20_2;
import java.util.Arrays;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundConfigurationPackets1_20_2;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.TagData;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import java.util.ArrayList;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.List;
import com.viaversion.viaversion.api.connection.StorableObject;

public class LastTags implements StorableObject
{
    private final List<RegistryTags> registryTags;
    private boolean sentDuringConfigPhase;
    
    public LastTags(final PacketWrapper wrapper) {
        this.registryTags = new ArrayList<RegistryTags>();
        for (int length = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < length; ++i) {
            final List<TagData> tags = new ArrayList<TagData>();
            final String registryKey = wrapper.passthrough(Types.STRING);
            for (int tagsSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < tagsSize; ++j) {
                final String key = wrapper.passthrough(Types.STRING);
                final int[] ids = wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
                tags.add(new TagData(key, ids));
            }
            this.registryTags.add(new RegistryTags(registryKey, tags));
        }
    }
    
    public void sendLastTags(final UserConnection connection) {
        if (this.registryTags.isEmpty()) {
            return;
        }
        final PacketWrapper packet = PacketWrapper.create(ClientboundConfigurationPackets1_20_2.UPDATE_TAGS, connection);
        packet.write(Types.VAR_INT, this.registryTags.size());
        for (final RegistryTags registryTag : this.registryTags) {
            packet.write(Types.STRING, registryTag.registryKey);
            packet.write(Types.VAR_INT, registryTag.tags.size());
            for (final TagData tag : registryTag.tags) {
                packet.write(Types.STRING, tag.identifier());
                packet.write(Types.VAR_INT_ARRAY_PRIMITIVE, Arrays.copyOf(tag.entries(), tag.entries().length));
            }
        }
        packet.send(Protocol1_20To1_20_2.class);
    }
    
    public void setSentDuringConfigPhase(final boolean sentDuringConfigPhase) {
        this.sentDuringConfigPhase = sentDuringConfigPhase;
    }
    
    public boolean sentDuringConfigPhase() {
        return this.sentDuringConfigPhase;
    }
    
    record RegistryTags(String registryKey, List<TagData> tags) {}
}
