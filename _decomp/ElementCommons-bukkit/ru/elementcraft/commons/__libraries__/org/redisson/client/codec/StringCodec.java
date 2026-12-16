// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.io.IOException;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public class StringCodec extends BaseCodec implements JsonCodec
{
    public static final StringCodec INSTANCE;
    private final Charset charset;
    private final Encoder encoder;
    private final Decoder<Object> decoder;
    
    public StringCodec() {
        this(CharsetUtil.UTF_8);
    }
    
    public StringCodec(final ClassLoader classLoader) {
        this();
    }
    
    public StringCodec(final String charsetName) {
        this(Charset.forName(charsetName));
    }
    
    public StringCodec(final Charset charset) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                out.writeCharSequence((CharSequence)in.toString(), StringCodec.this.charset);
                return out;
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) {
                final String str = buf.toString(StringCodec.this.charset);
                buf.readerIndex(buf.readableBytes());
                return str;
            }
        };
        this.charset = charset;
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
    public Encoder getEncoder() {
        return this.encoder;
    }
    
    @Override
    public Decoder<Object> getDecoder() {
        return this.decoder;
    }
    
    static {
        INSTANCE = new StringCodec();
    }
}
