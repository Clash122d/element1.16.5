// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class JsonCodecWrapper extends BaseCodec
{
    private JsonCodec innerCodec;
    
    public JsonCodecWrapper(final JsonCodec innerCodec) {
        this.innerCodec = innerCodec;
    }
    
    public JsonCodecWrapper(final ClassLoader classLoader, final JsonCodecWrapper codec) throws ReflectiveOperationException {
        this(BaseCodec.copy(classLoader, codec.innerCodec));
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.innerCodec.getDecoder();
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.innerCodec.getEncoder();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final JsonCodecWrapper that = (JsonCodecWrapper)o;
        return Objects.equals(this.innerCodec, that.innerCodec);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.innerCodec);
    }
}
