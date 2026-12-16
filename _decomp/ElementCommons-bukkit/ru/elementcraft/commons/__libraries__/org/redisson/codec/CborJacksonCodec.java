// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.cbor.CBORFactory;

public class CborJacksonCodec extends JsonJacksonCodec
{
    public CborJacksonCodec() {
        super(new ObjectMapper((JsonFactory)new CBORFactory()));
    }
    
    public CborJacksonCodec(final ClassLoader classLoader) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, new ObjectMapper((JsonFactory)new CBORFactory())));
    }
    
    public CborJacksonCodec(final ClassLoader classLoader, final CborJacksonCodec codec) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
}
