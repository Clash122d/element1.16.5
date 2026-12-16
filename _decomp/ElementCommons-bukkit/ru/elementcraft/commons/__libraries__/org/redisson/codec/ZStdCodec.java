// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.OutputStream;
import com.github.luben.zstd.ZstdOutputStream;
import io.netty.buffer.ByteBufOutputStream;
import java.io.IOException;
import java.io.InputStream;
import com.github.luben.zstd.ZstdInputStream;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class ZStdCodec extends BaseCodec
{
    private final Codec innerCodec;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public ZStdCodec() {
        this(new Kryo5Codec());
    }
    
    public ZStdCodec(final Codec innerCodec) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final int size = buf.readInt();
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer(size);
                try {
                    final ZstdInputStream in = new ZstdInputStream((InputStream)new ByteBufInputStream(buf));
                    out.writeBytes((InputStream)in, size);
                    in.close();
                    return ZStdCodec.this.innerCodec.getValueDecoder().decode(out, state);
                }
                finally {
                    out.release();
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf encoded = ZStdCodec.this.innerCodec.getValueEncoder().encode(in);
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                final ZstdOutputStream o = new ZstdOutputStream((OutputStream)new ByteBufOutputStream(out));
                final int size = encoded.readableBytes();
                out.writeInt(size);
                encoded.readBytes((OutputStream)o, size);
                encoded.release();
                o.flush();
                o.close();
                return out;
            }
        };
        this.innerCodec = innerCodec;
    }
    
    public ZStdCodec(final ClassLoader classLoader) {
        this(new Kryo5Codec(classLoader));
    }
    
    public ZStdCodec(final ClassLoader classLoader, final ZStdCodec codec) throws ReflectiveOperationException {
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
