// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

public class MsgPackJacksonCodec extends JsonJacksonCodec
{
    public MsgPackJacksonCodec() {
        super(new ObjectMapper((JsonFactory)new MessagePackFactory()));
    }
    
    public MsgPackJacksonCodec(final ClassLoader classLoader) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, new ObjectMapper((JsonFactory)new MessagePackFactory())));
    }
    
    public MsgPackJacksonCodec(final ClassLoader classLoader, final MsgPackJacksonCodec codec) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
}
