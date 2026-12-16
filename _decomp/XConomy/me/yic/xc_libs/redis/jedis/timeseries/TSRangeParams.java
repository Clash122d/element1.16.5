// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSRangeParams implements IParams
{
    private Long fromTimestamp;
    private Long toTimestamp;
    private boolean latest;
    private long[] filterByTimestamps;
    private double[] filterByValues;
    private Integer count;
    private byte[] align;
    private AggregationType aggregationType;
    private long bucketDuration;
    private byte[] bucketTimestamp;
    private boolean empty;
    
    public TSRangeParams(final long fromTimestamp, final long toTimestamp) {
        this.fromTimestamp = fromTimestamp;
        this.toTimestamp = toTimestamp;
    }
    
    public static TSRangeParams rangeParams(final long fromTimestamp, final long toTimestamp) {
        return new TSRangeParams(fromTimestamp, toTimestamp);
    }
    
    public TSRangeParams() {
    }
    
    public static TSRangeParams rangeParams() {
        return new TSRangeParams();
    }
    
    public TSRangeParams fromTimestamp(final long fromTimestamp) {
        this.fromTimestamp = fromTimestamp;
        return this;
    }
    
    public TSRangeParams toTimestamp(final long toTimestamp) {
        this.toTimestamp = toTimestamp;
        return this;
    }
    
    public TSRangeParams latest() {
        this.latest = true;
        return this;
    }
    
    public TSRangeParams filterByTS(final long... timestamps) {
        this.filterByTimestamps = timestamps;
        return this;
    }
    
    public TSRangeParams filterByValues(final double min, final double max) {
        this.filterByValues = new double[] { min, max };
        return this;
    }
    
    public TSRangeParams count(final int count) {
        this.count = count;
        return this;
    }
    
    private TSRangeParams align(final byte[] raw) {
        this.align = raw;
        return this;
    }
    
    public TSRangeParams align(final long timestamp) {
        return this.align(Protocol.toByteArray(timestamp));
    }
    
    public TSRangeParams alignStart() {
        return this.align(TimeSeriesProtocol.MINUS);
    }
    
    public TSRangeParams alignEnd() {
        return this.align(TimeSeriesProtocol.PLUS);
    }
    
    public TSRangeParams aggregation(final AggregationType aggregationType, final long bucketDuration) {
        this.aggregationType = aggregationType;
        this.bucketDuration = bucketDuration;
        return this;
    }
    
    public TSRangeParams bucketTimestamp(final String bucketTimestamp) {
        this.bucketTimestamp = SafeEncoder.encode(bucketTimestamp);
        return this;
    }
    
    public TSRangeParams bucketTimestampLow() {
        this.bucketTimestamp = TimeSeriesProtocol.MINUS;
        return this;
    }
    
    public TSRangeParams bucketTimestampHigh() {
        this.bucketTimestamp = TimeSeriesProtocol.PLUS;
        return this;
    }
    
    public TSRangeParams bucketTimestampMid() {
        this.bucketTimestamp = Protocol.BYTES_TILDE;
        return this;
    }
    
    public TSRangeParams empty() {
        this.empty = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.fromTimestamp == null) {
            args.add(TimeSeriesProtocol.MINUS);
        }
        else {
            args.add(Protocol.toByteArray(this.fromTimestamp));
        }
        if (this.toTimestamp == null) {
            args.add(TimeSeriesProtocol.PLUS);
        }
        else {
            args.add(Protocol.toByteArray(this.toTimestamp));
        }
        if (this.latest) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.LATEST);
        }
        if (this.filterByTimestamps != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER_BY_TS);
            for (final long ts : this.filterByTimestamps) {
                args.add(Protocol.toByteArray(ts));
            }
        }
        if (this.filterByValues != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER_BY_VALUE);
            for (final double value : this.filterByValues) {
                args.add(Protocol.toByteArray(value));
            }
        }
        if (this.count != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.COUNT).add(Protocol.toByteArray(this.count));
        }
        if (this.aggregationType != null) {
            if (this.align != null) {
                args.add(TimeSeriesProtocol.TimeSeriesKeyword.ALIGN).add(this.align);
            }
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.AGGREGATION).add(this.aggregationType).add(Protocol.toByteArray(this.bucketDuration));
            if (this.bucketTimestamp != null) {
                args.add(TimeSeriesProtocol.TimeSeriesKeyword.BUCKETTIMESTAMP).add(this.bucketTimestamp);
            }
            if (this.empty) {
                args.add(TimeSeriesProtocol.TimeSeriesKeyword.EMPTY);
            }
        }
    }
}
