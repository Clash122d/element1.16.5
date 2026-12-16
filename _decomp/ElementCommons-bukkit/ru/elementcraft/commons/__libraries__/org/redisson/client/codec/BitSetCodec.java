// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

@Deprecated
public class BitSetCodec implements Codec
{
    public static final BitSetCodec INSTANCE;
    private final Decoder<Object> decoder;
    
    public BitSetCodec() {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) {
                final byte[] result = new byte[buf.readableBytes()];
                buf.readBytes(result);
                return fromByteArrayReverse(result);
            }
        };
    }
    
    private static BitSet fromByteArrayReverse(final byte[] bytes) {
        final BitSet bits = new BitSet();
        for (int i = 0; i < bytes.length * 8; ++i) {
            if ((bytes[i / 8] & 1 << 7 - i % 8) != 0x0) {
                bits.set(i);
            }
        }
        return bits;
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        throw new UnsupportedOperationException();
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
    public ClassLoader getClassLoader() {
        return this.getClass().getClassLoader();
    }
    
    static {
        INSTANCE = new BitSetCodec();
    }
}
