// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.ion.IonObjectMapper;

public class IonJacksonCodec extends JsonJacksonCodec
{
    public IonJacksonCodec() {
        super((ObjectMapper)new IonObjectMapper());
    }
    
    public IonJacksonCodec(final ClassLoader classLoader) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, (ObjectMapper)new IonObjectMapper()));
    }
    
    public IonJacksonCodec(final ClassLoader classLoader, final IonJacksonCodec codec) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
}
