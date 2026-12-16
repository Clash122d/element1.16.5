// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.BaseEventCodec;

public class JCacheEventCodec extends BaseEventCodec
{
    private final boolean sync;
    private final boolean expectOldValueInMsg;
    private final Decoder<Object> decoder;
    
    public JCacheEventCodec(final Codec codec, final OSType osType, final boolean sync) {
        super(codec, osType);
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final List<Object> result = new ArrayList<Object>();
                final Object key = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapKeyDecoder());
                result.add(key);
                final Object value = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapValueDecoder());
                result.add(value);
                if (JCacheEventCodec.this.expectOldValueInMsg) {
                    if (buf.getShortLE(buf.readerIndex()) != -1) {
                        final Object oldValue = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapValueDecoder());
                        result.add(oldValue);
                    }
                    else {
                        buf.readShortLE();
                        result.add(null);
                    }
                }
                if (JCacheEventCodec.this.sync) {
                    final double syncId = buf.readDoubleLE();
                    result.add(syncId);
                }
                return result;
            }
        };
        this.sync = sync;
        this.expectOldValueInMsg = false;
    }
    
    public JCacheEventCodec(final Codec codec, final OSType osType, final boolean sync, final boolean expectOldValueInMsg) {
        super(codec, osType);
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final List<Object> result = new ArrayList<Object>();
                final Object key = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapKeyDecoder());
                result.add(key);
                final Object value = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapValueDecoder());
                result.add(value);
                if (JCacheEventCodec.this.expectOldValueInMsg) {
                    if (buf.getShortLE(buf.readerIndex()) != -1) {
                        final Object oldValue = BaseEventCodec.this.decode(buf, state, JCacheEventCodec.this.codec.getMapValueDecoder());
                        result.add(oldValue);
                    }
                    else {
                        buf.readShortLE();
                        result.add(null);
                    }
                }
                if (JCacheEventCodec.this.sync) {
                    final double syncId = buf.readDoubleLE();
                    result.add(syncId);
                }
                return result;
            }
        };
        this.sync = sync;
        this.expectOldValueInMsg = expectOldValueInMsg;
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
}
