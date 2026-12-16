// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class ObjectCodecWrapper extends BaseCodec
{
    private final ObjectCodec innerCodec;
    
    public ObjectCodecWrapper(final ObjectCodec innerCodec) {
        this.innerCodec = innerCodec;
    }
    
    public ObjectCodecWrapper(final ClassLoader classLoader, final ObjectCodecWrapper codec) throws ReflectiveOperationException {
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
        final ObjectCodecWrapper that = (ObjectCodecWrapper)o;
        return Objects.equals(this.innerCodec, that.innerCodec);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.innerCodec);
    }
}
