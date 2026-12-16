// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.RawableFactory;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.Protocol;

public class ZRangeParams implements IParams
{
    private final Protocol.Keyword by;
    private final Rawable min;
    private final Rawable max;
    private boolean rev;
    private boolean limit;
    private int offset;
    private int count;
    
    private ZRangeParams() {
        this.rev = false;
        this.limit = false;
        throw new InstantiationError("Empty constructor must not be called.");
    }
    
    public ZRangeParams(final int min, final int max) {
        this.rev = false;
        this.limit = false;
        this.by = null;
        this.min = RawableFactory.from(min);
        this.max = RawableFactory.from(max);
    }
    
    public static ZRangeParams zrangeParams(final int min, final int max) {
        return new ZRangeParams(min, max);
    }
    
    public ZRangeParams(final double min, final double max) {
        this.rev = false;
        this.limit = false;
        this.by = Protocol.Keyword.BYSCORE;
        this.min = RawableFactory.from(min);
        this.max = RawableFactory.from(max);
    }
    
    public static ZRangeParams zrangeByScoreParams(final double min, final double max) {
        return new ZRangeParams(min, max);
    }
    
    private ZRangeParams(final Protocol.Keyword by, final Rawable min, final Rawable max) {
        this.rev = false;
        this.limit = false;
        if (by != null && by != Protocol.Keyword.BYSCORE && by != Protocol.Keyword.BYLEX) {
            throw new IllegalArgumentException(by.name() + " is not a valid ZRANGE type argument.");
        }
        this.by = by;
        this.min = min;
        this.max = max;
    }
    
    public ZRangeParams(final Protocol.Keyword by, final String min, final String max) {
        this(by, RawableFactory.from(min), RawableFactory.from(max));
    }
    
    public ZRangeParams(final Protocol.Keyword by, final byte[] min, final byte[] max) {
        this(by, RawableFactory.from(min), RawableFactory.from(max));
    }
    
    public static ZRangeParams zrangeByLexParams(final String min, final String max) {
        return new ZRangeParams(Protocol.Keyword.BYLEX, min, max);
    }
    
    public static ZRangeParams zrangeByLexParams(final byte[] min, final byte[] max) {
        return new ZRangeParams(Protocol.Keyword.BYLEX, min, max);
    }
    
    public ZRangeParams rev() {
        this.rev = true;
        return this;
    }
    
    public ZRangeParams limit(final int offset, final int count) {
        this.limit = true;
        this.offset = offset;
        this.count = count;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.add(this.min).add(this.max);
        if (this.by != null) {
            args.add(this.by);
        }
        if (this.rev) {
            args.add(Protocol.Keyword.REV);
        }
        if (this.limit) {
            args.add(Protocol.Keyword.LIMIT).add(this.offset).add(this.count);
        }
    }
}
