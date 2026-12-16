// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public class StreamIdConvertor implements Convertor<StreamMessageId>
{
    public static final StreamIdConvertor INSTANCE;
    
    @Override
    public StreamMessageId convert(final Object id) {
        final String[] parts = id.toString().split("-");
        return new StreamMessageId(Long.valueOf(parts[0]), Long.valueOf(parts[1]));
    }
    
    static {
        INSTANCE = new StreamIdConvertor();
    }
}
