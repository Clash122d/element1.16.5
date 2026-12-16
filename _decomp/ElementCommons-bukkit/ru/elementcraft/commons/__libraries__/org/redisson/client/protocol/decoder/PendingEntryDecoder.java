// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.PendingEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StreamIdConvertor;

public class PendingEntryDecoder implements MultiDecoder<Object>
{
    private final StreamIdConvertor convertor;
    
    public PendingEntryDecoder() {
        this.convertor = new StreamIdConvertor();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty() || parts.get(0) instanceof PendingEntry) {
            return parts;
        }
        return new PendingEntry(this.convertor.convert(parts.get(0)), parts.get(1).toString(), Long.valueOf(parts.get(2).toString()), Long.valueOf(parts.get(3).toString()));
    }
}
