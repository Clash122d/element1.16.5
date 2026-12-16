// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.IOException;
import io.netty.buffer.Unpooled;
import org.xerial.snappy.Snappy;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class SnappyCodecV2 extends BaseCodec
{
    private final Codec innerCodec;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public SnappyCodecV2() {
        this(new Kryo5Codec());
    }
    
    public SnappyCodecV2(final Codec innerCodec) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                byte[] bytes = new byte[buf.readableBytes()];
                buf.readBytes(bytes);
                bytes = Snappy.uncompress(bytes);
                final ByteBuf bf = Unpooled.wrappedBuffer(bytes);
                try {
                    return SnappyCodecV2.this.innerCodec.getValueDecoder().decode(bf, state);
                }
                finally {
                    bf.release();
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf encoded = SnappyCodecV2.this.innerCodec.getValueEncoder().encode(in);
                final byte[] bytes = new byte[encoded.readableBytes()];
                encoded.readBytes(bytes);
                encoded.release();
                final byte[] res = Snappy.compress(bytes);
                return Unpooled.wrappedBuffer(res);
            }
        };
        this.innerCodec = innerCodec;
    }
    
    public SnappyCodecV2(final ClassLoader classLoader) {
        this(new Kryo5Codec(classLoader));
    }
    
    public SnappyCodecV2(final ClassLoader classLoader, final SnappyCodecV2 codec) throws ReflectiveOperationException {
        this(BaseCodec.copy(classLoader, codec.innerCodec));
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
}
