// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.Arrays;

public class XAddParams implements IParams
{
    private static final byte[] NEW_ENTRY;
    private byte[] id;
    private Long maxLen;
    private boolean approximateTrimming;
    private boolean exactTrimming;
    private boolean nomkstream;
    private String minId;
    private Long limit;
    
    public static XAddParams xAddParams() {
        return new XAddParams();
    }
    
    public XAddParams noMkStream() {
        this.nomkstream = true;
        return this;
    }
    
    public XAddParams id(final byte[] id) {
        this.id = Arrays.copyOf(id, id.length);
        return this;
    }
    
    public XAddParams id(final String id) {
        this.id = SafeEncoder.encode(id);
        return this;
    }
    
    public XAddParams id(final StreamEntryID id) {
        return this.id(id.toString());
    }
    
    public XAddParams id(final long time, final long sequence) {
        return this.id(time + "-" + sequence);
    }
    
    public XAddParams id(final long time) {
        return this.id(time + "-*");
    }
    
    public XAddParams maxLen(final long maxLen) {
        this.maxLen = maxLen;
        return this;
    }
    
    public XAddParams minId(final String minId) {
        this.minId = minId;
        return this;
    }
    
    public XAddParams approximateTrimming() {
        this.approximateTrimming = true;
        return this;
    }
    
    public XAddParams exactTrimming() {
        this.exactTrimming = true;
        return this;
    }
    
    public XAddParams limit(final long limit) {
        this.limit = limit;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.nomkstream) {
            args.add(Protocol.Keyword.NOMKSTREAM.getRaw());
        }
        if (this.maxLen != null) {
            args.add(Protocol.Keyword.MAXLEN.getRaw());
            if (this.approximateTrimming) {
                args.add(Protocol.BYTES_TILDE);
            }
            else if (this.exactTrimming) {
                args.add(Protocol.BYTES_EQUAL);
            }
            args.add(Protocol.toByteArray(this.maxLen));
        }
        else if (this.minId != null) {
            args.add(Protocol.Keyword.MINID.getRaw());
            if (this.approximateTrimming) {
                args.add(Protocol.BYTES_TILDE);
            }
            else if (this.exactTrimming) {
                args.add(Protocol.BYTES_EQUAL);
            }
            args.add(SafeEncoder.encode(this.minId));
        }
        if (this.limit != null) {
            args.add(Protocol.Keyword.LIMIT.getRaw());
            args.add(Protocol.toByteArray(this.limit));
        }
        args.add((this.id != null) ? this.id : XAddParams.NEW_ENTRY);
    }
    
    static {
        NEW_ENTRY = SafeEncoder.encode(StreamEntryID.NEW_ENTRY.toString());
    }
}
