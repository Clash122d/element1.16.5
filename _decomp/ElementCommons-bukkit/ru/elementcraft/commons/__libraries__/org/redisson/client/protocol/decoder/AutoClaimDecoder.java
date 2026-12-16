// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.AutoClaimResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class AutoClaimDecoder implements MultiDecoder<Object>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return new StreamIdDecoder();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        final Map<StreamMessageId, Map<Object, Object>> maps = parts.get(1);
        List<StreamMessageId> deletedIds = Collections.emptyList();
        if (parts.size() == 3) {
            deletedIds = parts.get(2);
        }
        return new AutoClaimResult(parts.get(0), maps, deletedIds);
    }
}
