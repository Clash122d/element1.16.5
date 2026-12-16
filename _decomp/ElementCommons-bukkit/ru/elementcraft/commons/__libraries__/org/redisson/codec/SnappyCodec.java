// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.IOException;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import io.netty.handler.codec.compression.Snappy;
import io.netty.util.concurrent.FastThreadLocal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

@Deprecated
public class SnappyCodec extends BaseCodec
{
    private static final FastThreadLocal<Snappy> SNAPPY_DECODER;
    private static final FastThreadLocal<Snappy> SNAPPY_ENCODER;
    private final Codec innerCodec;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public SnappyCodec() {
        this(new Kryo5Codec());
    }
    
    public SnappyCodec(final Codec innerCodec) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    while (buf.isReadable()) {
                        final int chunkSize = buf.readInt();
                        final ByteBuf chunk = buf.readSlice(chunkSize);
                        ((Snappy)SnappyCodec.SNAPPY_DECODER.get()).decode(chunk, out);
                        ((Snappy)SnappyCodec.SNAPPY_DECODER.get()).reset();
                    }
                    return SnappyCodec.this.innerCodec.getValueDecoder().decode(out, state);
                }
                finally {
                    ((Snappy)SnappyCodec.SNAPPY_DECODER.get()).reset();
                    out.release();
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf buf = SnappyCodec.this.innerCodec.getValueEncoder().encode(in);
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    for (int chunksAmount = (int)Math.ceil(buf.readableBytes() / 32767.0), i = 1; i <= chunksAmount; ++i) {
                        final int chunkSize = Math.min(32767, buf.readableBytes());
                        final ByteBuf chunk = buf.readSlice(chunkSize);
                        final int lenIndex = out.writerIndex();
                        out.writeInt(0);
                        ((Snappy)SnappyCodec.SNAPPY_ENCODER.get()).encode(chunk, out, chunk.readableBytes());
                        final int compressedDataLength = out.writerIndex() - 4 - lenIndex;
                        out.setInt(lenIndex, compressedDataLength);
                    }
                    return out;
                }
                finally {
                    buf.release();
                    ((Snappy)SnappyCodec.SNAPPY_ENCODER.get()).reset();
                }
            }
        };
        this.innerCodec = innerCodec;
    }
    
    public SnappyCodec(final ClassLoader classLoader) {
        this(new Kryo5Codec(classLoader));
    }
    
    public SnappyCodec(final ClassLoader classLoader, final SnappyCodec codec) throws ReflectiveOperationException {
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
    
    @Override
    public ClassLoader getClassLoader() {
        return this.innerCodec.getClassLoader();
    }
    
    static {
        SNAPPY_DECODER = new FastThreadLocal<Snappy>() {
            protected Snappy initialValue() {
                return new Snappy();
            }
        };
        SNAPPY_ENCODER = new FastThreadLocal<Snappy>() {
            protected Snappy initialValue() {
                return new Snappy();
            }
        };
    }
}
