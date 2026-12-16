// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TDigestMergeParams implements IParams
{
    private Integer compression;
    private boolean override;
    
    public TDigestMergeParams() {
        this.override = false;
    }
    
    public static TDigestMergeParams mergeParams() {
        return new TDigestMergeParams();
    }
    
    public TDigestMergeParams compression(final int compression) {
        this.compression = compression;
        return this;
    }
    
    public TDigestMergeParams override() {
        this.override = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.compression != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.COMPRESSION).add(Protocol.toByteArray(this.compression));
        }
        if (this.override) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.OVERRIDE);
        }
    }
}
