// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.io.IOException;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;

public class ByteArrayCodec extends BaseCodec
{
    public static final ByteArrayCodec INSTANCE;
    private final Encoder encoder;
    private final Decoder<Object> decoder;
    
    public ByteArrayCodec() {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                return Unpooled.wrappedBuffer((byte[])in);
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) {
                final byte[] result = new byte[buf.readableBytes()];
                buf.readBytes(result);
                return result;
            }
        };
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
    
    static {
        INSTANCE = new ByteArrayCodec();
    }
}
