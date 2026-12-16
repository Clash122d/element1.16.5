// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.RawableFactory;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import me.yic.xc_libs.redis.jedis.args.Rawable;

public class XPendingParams implements IParams
{
    private boolean legacy;
    private Long idle;
    private Rawable start;
    private Rawable end;
    private int count;
    private Rawable consumer;
    
    @Deprecated
    public XPendingParams() {
        this.legacy = true;
        this.count = Integer.MIN_VALUE;
    }
    
    @Deprecated
    public static XPendingParams xPendingParams() {
        return new XPendingParams();
    }
    
    public XPendingParams(final StreamEntryID start, final StreamEntryID end, final int count) {
        this(start.toString(), end.toString(), count);
    }
    
    public XPendingParams(final String start, final String end, final int count) {
        this(RawableFactory.from(start), RawableFactory.from(end), count);
    }
    
    public XPendingParams(final byte[] start, final byte[] end, final int count) {
        this(RawableFactory.from(start), RawableFactory.from(end), count);
    }
    
    private XPendingParams(final Rawable start, final Rawable end, final int count) {
        this.legacy = true;
        this.count = Integer.MIN_VALUE;
        this.legacy = false;
        this.start = start;
        this.end = end;
        this.count = count;
    }
    
    public static XPendingParams xPendingParams(final StreamEntryID start, final StreamEntryID end, final int count) {
        return new XPendingParams(start, end, count);
    }
    
    public static XPendingParams xPendingParams(final String start, final String end, final int count) {
        return new XPendingParams(start, end, count);
    }
    
    public static XPendingParams xPendingParams(final byte[] start, final byte[] end, final int count) {
        return new XPendingParams(start, end, count);
    }
    
    public XPendingParams idle(final long idle) {
        this.idle = idle;
        return this;
    }
    
    @Deprecated
    public XPendingParams start(final StreamEntryID start) {
        this.start = RawableFactory.from(start.toString());
        return this;
    }
    
    @Deprecated
    public XPendingParams end(final StreamEntryID end) {
        this.end = RawableFactory.from(end.toString());
        return this;
    }
    
    public XPendingParams count(final int count) {
        this.count = count;
        return this;
    }
    
    public XPendingParams consumer(final String consumer) {
        this.consumer = RawableFactory.from(consumer);
        return this;
    }
    
    public XPendingParams consumer(final byte[] consumer) {
        this.consumer = RawableFactory.from(consumer);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.idle != null) {
            args.add(Protocol.Keyword.IDLE).add(Protocol.toByteArray(this.idle));
        }
        if (this.legacy) {
            if (this.start == null) {
                args.add("-");
            }
            else {
                args.add(this.start);
            }
            if (this.end == null) {
                args.add("+");
            }
            else {
                args.add(this.end);
            }
            if (this.count != Integer.MIN_VALUE) {
                args.add(Protocol.toByteArray(this.count));
            }
        }
        else {
            args.add(this.start).add(this.end).add(Protocol.toByteArray(this.count));
        }
        if (this.consumer != null) {
            args.add(this.consumer);
        }
    }
}
