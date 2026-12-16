// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.LinkedHashMap;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSCreateParams implements IParams
{
    private Long retentionPeriod;
    private boolean uncompressed;
    private boolean compressed;
    private Long chunkSize;
    private DuplicatePolicy duplicatePolicy;
    private Map<String, String> labels;
    
    public static TSCreateParams createParams() {
        return new TSCreateParams();
    }
    
    public TSCreateParams retention(final long retentionPeriod) {
        this.retentionPeriod = retentionPeriod;
        return this;
    }
    
    public TSCreateParams uncompressed() {
        this.uncompressed = true;
        return this;
    }
    
    public TSCreateParams compressed() {
        this.compressed = true;
        return this;
    }
    
    public TSCreateParams chunkSize(final long chunkSize) {
        this.chunkSize = chunkSize;
        return this;
    }
    
    public TSCreateParams duplicatePolicy(final DuplicatePolicy duplicatePolicy) {
        this.duplicatePolicy = duplicatePolicy;
        return this;
    }
    
    public TSCreateParams labels(final Map<String, String> labels) {
        this.labels = labels;
        return this;
    }
    
    public TSCreateParams label(final String label, final String value) {
        if (this.labels == null) {
            this.labels = new LinkedHashMap<String, String>();
        }
        this.labels.put(label, value);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.retentionPeriod != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.RETENTION).add(Protocol.toByteArray(this.retentionPeriod));
        }
        if (this.uncompressed) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.ENCODING).add(TimeSeriesProtocol.TimeSeriesKeyword.UNCOMPRESSED);
        }
        else if (this.compressed) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.ENCODING).add(TimeSeriesProtocol.TimeSeriesKeyword.COMPRESSED);
        }
        if (this.chunkSize != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.CHUNK_SIZE).add(Protocol.toByteArray(this.chunkSize));
        }
        if (this.duplicatePolicy != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.DUPLICATE_POLICY).add(this.duplicatePolicy);
        }
        if (this.labels != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.LABELS);
            this.labels.entrySet().forEach(entry -> args.add(entry.getKey()).add(entry.getValue()));
        }
    }
}
