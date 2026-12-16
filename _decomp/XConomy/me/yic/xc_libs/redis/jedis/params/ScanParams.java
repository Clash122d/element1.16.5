// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.EnumMap;
import java.nio.ByteBuffer;
import me.yic.xc_libs.redis.jedis.Protocol;
import java.util.Map;

public class ScanParams implements IParams
{
    private final Map<Protocol.Keyword, ByteBuffer> params;
    public static final String SCAN_POINTER_START;
    public static final byte[] SCAN_POINTER_START_BINARY;
    
    public ScanParams() {
        this.params = new EnumMap<Protocol.Keyword, ByteBuffer>(Protocol.Keyword.class);
    }
    
    public ScanParams match(final byte[] pattern) {
        this.params.put(Protocol.Keyword.MATCH, ByteBuffer.wrap(pattern));
        return this;
    }
    
    public ScanParams match(final String pattern) {
        this.params.put(Protocol.Keyword.MATCH, ByteBuffer.wrap(SafeEncoder.encode(pattern)));
        return this;
    }
    
    public ScanParams count(final Integer count) {
        this.params.put(Protocol.Keyword.COUNT, ByteBuffer.wrap(Protocol.toByteArray(count)));
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        for (final Map.Entry<Protocol.Keyword, ByteBuffer> param : this.params.entrySet()) {
            args.add(param.getKey());
            args.add(param.getValue().array());
        }
    }
    
    public byte[] binaryMatch() {
        if (this.params.containsKey(Protocol.Keyword.MATCH)) {
            return this.params.get(Protocol.Keyword.MATCH).array();
        }
        return null;
    }
    
    public String match() {
        if (this.params.containsKey(Protocol.Keyword.MATCH)) {
            return new String(this.params.get(Protocol.Keyword.MATCH).array());
        }
        return null;
    }
    
    static {
        SCAN_POINTER_START = String.valueOf(0);
        SCAN_POINTER_START_BINARY = SafeEncoder.encode(ScanParams.SCAN_POINTER_START);
    }
}
