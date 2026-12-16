// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import net.jpountz.lz4.LZ4Compressor;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.jpountz.lz4.LZ4SafeDecompressor;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import net.jpountz.lz4.LZ4Factory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class LZ4Codec extends BaseCodec
{
    private static final int DECOMPRESSION_HEADER_SIZE = 4;
    private final LZ4Factory factory;
    private final Codec innerCodec;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public LZ4Codec() {
        this(new Kryo5Codec());
    }
    
    public LZ4Codec(final Codec innerCodec) {
        this.factory = LZ4Factory.fastestInstance();
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final int decompressSize = buf.readInt();
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer(decompressSize);
                try {
                    final LZ4SafeDecompressor decompressor = LZ4Codec.this.factory.safeDecompressor();
                    final ByteBuffer outBuffer = out.internalNioBuffer(out.writerIndex(), out.writableBytes());
                    final int pos = outBuffer.position();
                    decompressor.decompress(buf.internalNioBuffer(buf.readerIndex(), buf.readableBytes()), outBuffer);
                    final int compressedLength = outBuffer.position() - pos;
                    out.writerIndex(compressedLength);
                    return LZ4Codec.this.innerCodec.getValueDecoder().decode(out, state);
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
                    final LZ4Compressor compressor = LZ4Codec.this.factory.fastCompressor();
                    bytes = LZ4Codec.this.innerCodec.getValueEncoder().encode(in);
                    final ByteBuffer srcBuf = bytes.internalNioBuffer(bytes.readerIndex(), bytes.readableBytes());
                    final int outMaxLength = compressor.maxCompressedLength(bytes.readableBytes());
                    final ByteBuf out = ByteBufAllocator.DEFAULT.buffer(outMaxLength + 4);
                    out.writeInt(bytes.readableBytes());
                    final ByteBuffer outBuf = out.internalNioBuffer(out.writerIndex(), out.writableBytes());
                    final int pos = outBuf.position();
                    compressor.compress(srcBuf, outBuf);
                    final int compressedLength = outBuf.position() - pos;
                    out.writerIndex(out.writerIndex() + compressedLength);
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
    
    public LZ4Codec(final ClassLoader classLoader) {
        this(new Kryo5Codec(classLoader));
    }
    
    public LZ4Codec(final ClassLoader classLoader, final LZ4Codec codec) throws ReflectiveOperationException {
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
