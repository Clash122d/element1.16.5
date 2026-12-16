// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSMRangeParams implements IParams
{
    private Long fromTimestamp;
    private Long toTimestamp;
    private boolean latest;
    private long[] filterByTimestamps;
    private double[] filterByValues;
    private boolean withLabels;
    private String[] selectedLabels;
    private Integer count;
    private byte[] align;
    private AggregationType aggregationType;
    private long bucketDuration;
    private byte[] bucketTimestamp;
    private boolean empty;
    private String[] filters;
    private String groupByLabel;
    private String groupByReduce;
    
    public TSMRangeParams(final long fromTimestamp, final long toTimestamp) {
        this.fromTimestamp = fromTimestamp;
        this.toTimestamp = toTimestamp;
    }
    
    public static TSMRangeParams multiRangeParams(final long fromTimestamp, final long toTimestamp) {
        return new TSMRangeParams(fromTimestamp, toTimestamp);
    }
    
    public TSMRangeParams() {
    }
    
    public static TSMRangeParams multiRangeParams() {
        return new TSMRangeParams();
    }
    
    public TSMRangeParams fromTimestamp(final long fromTimestamp) {
        this.fromTimestamp = fromTimestamp;
        return this;
    }
    
    public TSMRangeParams toTimestamp(final long toTimestamp) {
        this.toTimestamp = toTimestamp;
        return this;
    }
    
    public TSMRangeParams latest() {
        this.latest = true;
        return this;
    }
    
    public TSMRangeParams filterByTS(final long... timestamps) {
        this.filterByTimestamps = timestamps;
        return this;
    }
    
    public TSMRangeParams filterByValues(final double min, final double max) {
        this.filterByValues = new double[] { min, max };
        return this;
    }
    
    public TSMRangeParams withLabels(final boolean withLabels) {
        this.withLabels = withLabels;
        return this;
    }
    
    public TSMRangeParams withLabels() {
        return this.withLabels(true);
    }
    
    public TSMRangeParams selectedLabels(final String... labels) {
        this.selectedLabels = labels;
        return this;
    }
    
    public TSMRangeParams count(final int count) {
        this.count = count;
        return this;
    }
    
    private TSMRangeParams align(final byte[] raw) {
        this.align = raw;
        return this;
    }
    
    public TSMRangeParams align(final long timestamp) {
        return this.align(Protocol.toByteArray(timestamp));
    }
    
    public TSMRangeParams alignStart() {
        return this.align(TimeSeriesProtocol.MINUS);
    }
    
    public TSMRangeParams alignEnd() {
        return this.align(TimeSeriesProtocol.PLUS);
    }
    
    public TSMRangeParams aggregation(final AggregationType aggregationType, final long bucketDuration) {
        this.aggregationType = aggregationType;
        this.bucketDuration = bucketDuration;
        return this;
    }
    
    public TSMRangeParams bucketTimestamp(final String bucketTimestamp) {
        this.bucketTimestamp = SafeEncoder.encode(bucketTimestamp);
        return this;
    }
    
    public TSMRangeParams bucketTimestampLow() {
        this.bucketTimestamp = TimeSeriesProtocol.MINUS;
        return this;
    }
    
    public TSMRangeParams bucketTimestampHigh() {
        this.bucketTimestamp = TimeSeriesProtocol.PLUS;
        return this;
    }
    
    public TSMRangeParams bucketTimestampMid() {
        this.bucketTimestamp = Protocol.BYTES_TILDE;
        return this;
    }
    
    public TSMRangeParams empty() {
        this.empty = true;
        return this;
    }
    
    public TSMRangeParams filter(final String... filters) {
        this.filters = filters;
        return this;
    }
    
    public TSMRangeParams groupBy(final String label, final String reduce) {
        this.groupByLabel = label;
        this.groupByReduce = reduce;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.filters == null) {
            throw new IllegalArgumentException("FILTER arguments must be set.");
        }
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
        if (this.withLabels) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.WITHLABELS);
        }
        else if (this.selectedLabels != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.SELECTED_LABELS);
            for (final String label : this.selectedLabels) {
                args.add(label);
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
        args.add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER);
        for (final String filter : this.filters) {
            args.add(filter);
        }
        if (this.groupByLabel != null && this.groupByReduce != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.GROUPBY).add(this.groupByLabel).add(TimeSeriesProtocol.TimeSeriesKeyword.REDUCE).add(this.groupByReduce);
        }
    }
}
