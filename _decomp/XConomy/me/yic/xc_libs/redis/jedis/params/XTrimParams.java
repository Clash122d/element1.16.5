// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class XTrimParams implements IParams
{
    private Long maxLen;
    private boolean approximateTrimming;
    private boolean exactTrimming;
    private String minId;
    private Long limit;
    
    public static XTrimParams xTrimParams() {
        return new XTrimParams();
    }
    
    public XTrimParams maxLen(final long maxLen) {
        this.maxLen = maxLen;
        return this;
    }
    
    public XTrimParams minId(final String minId) {
        this.minId = minId;
        return this;
    }
    
    public XTrimParams approximateTrimming() {
        this.approximateTrimming = true;
        return this;
    }
    
    public XTrimParams exactTrimming() {
        this.exactTrimming = true;
        return this;
    }
    
    public XTrimParams limit(final long limit) {
        this.limit = limit;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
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
    }
}
