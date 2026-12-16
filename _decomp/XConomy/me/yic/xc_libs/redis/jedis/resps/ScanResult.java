// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.List;

public class ScanResult<T>
{
    private byte[] cursor;
    private List<T> results;
    
    public ScanResult(final String cursor, final List<T> results) {
        this(SafeEncoder.encode(cursor), results);
    }
    
    public ScanResult(final byte[] cursor, final List<T> results) {
        this.cursor = cursor;
        this.results = results;
    }
    
    public String getCursor() {
        return SafeEncoder.encode(this.cursor);
    }
    
    public boolean isCompleteIteration() {
        return ScanParams.SCAN_POINTER_START.equals(this.getCursor());
    }
    
    public byte[] getCursorAsBytes() {
        return this.cursor;
    }
    
    public List<T> getResult() {
        return this.results;
    }
}
