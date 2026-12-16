// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public abstract class BaseEventCodec implements Codec
{
    protected final Codec codec;
    protected final OSType osType;
    
    public BaseEventCodec(final Codec codec, final OSType osType) {
        this.codec = codec;
        this.osType = osType;
    }
    
    protected Object decode(final ByteBuf buf, final State state, final Decoder<?> decoder) throws IOException {
        int keyLen;
        if (this.osType == OSType.WINDOWS) {
            keyLen = buf.readIntLE();
        }
        else if (this.osType == OSType.HPNONSTOP) {
            keyLen = (int)buf.readLong();
        }
        else {
            keyLen = (int)buf.readLongLE();
        }
        final ByteBuf keyBuf = buf.readSlice(keyLen);
        final Object key = decoder.decode(keyBuf, state);
        return key;
    }
    
    @Override
    public Decoder<Object> getMapValueDecoder() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Encoder getMapValueEncoder() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Decoder<Object> getMapKeyDecoder() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Encoder getMapKeyEncoder() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Encoder getValueEncoder() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return this.getClass().getClassLoader();
    }
    
    public enum OSType
    {
        WINDOWS, 
        HPNONSTOP;
    }
}
