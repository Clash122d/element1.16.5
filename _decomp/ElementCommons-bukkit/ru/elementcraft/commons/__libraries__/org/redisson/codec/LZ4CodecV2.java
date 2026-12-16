// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.compressors.lz4.BlockLZ4CompressorOutputStream;
import io.netty.buffer.ByteBufOutputStream;
import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.compressors.lz4.BlockLZ4CompressorInputStream;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class LZ4CodecV2 extends BaseCodec
{
    private final Codec innerCodec;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public LZ4CodecV2() {
        this(new Kryo5Codec());
    }
    
    public LZ4CodecV2(final Codec innerCodec) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final int decompressionSize = buf.readInt();
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer(decompressionSize);
                try {
                    final ByteBufInputStream ios = new ByteBufInputStream(buf);
                    final BlockLZ4CompressorInputStream in = new BlockLZ4CompressorInputStream((InputStream)ios);
                    out.writeBytes((InputStream)in, buf.readableBytes());
                    in.close();
                    return LZ4CodecV2.this.innerCodec.getValueDecoder().decode(out, state);
                }
                finally {
                    out.release();
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                ByteBuf bytes = null;
                try {
                    final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                    bytes = LZ4CodecV2.this.innerCodec.getValueEncoder().encode(in);
                    out.writeInt(bytes.readableBytes());
                    final ByteBufOutputStream baos = new ByteBufOutputStream(out);
                    final BlockLZ4CompressorOutputStream compressor = new BlockLZ4CompressorOutputStream((OutputStream)baos);
                    bytes.getBytes(bytes.readerIndex(), (OutputStream)compressor, bytes.readableBytes());
                    compressor.close();
                    return out;
                }
                finally {
                    if (bytes != null) {
                        bytes.release();
                    }
                }
            }
        };
        this.innerCodec = innerCodec;
    }
    
    public LZ4CodecV2(final ClassLoader classLoader) {
        this(new Kryo5Codec(classLoader));
    }
    
    public LZ4CodecV2(final ClassLoader classLoader, final LZ4CodecV2 codec) throws ReflectiveOperationException {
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
