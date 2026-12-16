// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.smile.SmileFactory;

public class SmileJacksonCodec extends JsonJacksonCodec
{
    public SmileJacksonCodec() {
        super(new ObjectMapper((JsonFactory)new SmileFactory()));
    }
    
    public SmileJacksonCodec(final ClassLoader classLoader) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, new ObjectMapper((JsonFactory)new SmileFactory())));
    }
    
    public SmileJacksonCodec(final ClassLoader classLoader, final SmileJacksonCodec codec) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
}
