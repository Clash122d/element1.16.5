// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class DoubleCodec extends StringCodec
{
    public static final DoubleCodec INSTANCE;
    private final Decoder<Object> decoder;
    
    public DoubleCodec() {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final String str = StringCodec.this.getValueDecoder().decode(buf, state);
                return Double.valueOf(str);
            }
        };
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    static {
        INSTANCE = new DoubleCodec();
    }
}
