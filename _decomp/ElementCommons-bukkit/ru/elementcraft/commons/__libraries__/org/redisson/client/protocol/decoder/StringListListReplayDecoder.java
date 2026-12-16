// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class StringListListReplayDecoder extends StringListReplayDecoder
{
    @Override
    public List<String> decode(final List<Object> parts, final State state) {
        for (final Object part : parts) {
            if (part instanceof List) {
                return (List)parts;
            }
        }
        return super.decode(parts, state);
    }
}
