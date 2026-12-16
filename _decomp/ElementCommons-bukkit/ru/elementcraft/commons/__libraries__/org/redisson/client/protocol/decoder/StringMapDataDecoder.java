// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.io.IOException;
import java.util.HashMap;
import io.netty.util.CharsetUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.Map;

public class StringMapDataDecoder implements MultiDecoder<Map<String, String>>
{
    private final Decoder decoder;
    
    public StringMapDataDecoder() {
        this.decoder = new Decoder() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final String value = buf.toString(CharsetUtil.UTF_8);
                final Map<String, String> result = new HashMap<String, String>();
                for (final String entry : value.split("\r\n|\n")) {
                    final String[] parts = entry.split(":");
                    if (parts.length == 2) {
                        result.put(parts[0], parts[1]);
                    }
                }
                return result;
            }
        };
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return this.decoder;
    }
    
    @Override
    public Map<String, String> decode(final List<Object> parts, final State state) {
        return null;
    }
}
