// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSAlterParams implements IParams
{
    private Long retentionPeriod;
    private Long chunkSize;
    private DuplicatePolicy duplicatePolicy;
    private Map<String, String> labels;
    
    public static TSAlterParams alterParams() {
        return new TSAlterParams();
    }
    
    @Deprecated
    public TSAlterParams retentionTime(final long retentionTime) {
        return this.retention(retentionTime);
    }
    
    public TSAlterParams retention(final long retentionPeriod) {
        this.retentionPeriod = retentionPeriod;
        return this;
    }
    
    public TSAlterParams chunkSize(final long chunkSize) {
        this.chunkSize = chunkSize;
        return this;
    }
    
    public TSAlterParams duplicatePolicy(final DuplicatePolicy duplicatePolicy) {
        this.duplicatePolicy = duplicatePolicy;
        return this;
    }
    
    public TSAlterParams labels(final Map<String, String> labels) {
        this.labels = labels;
        return this;
    }
    
    public TSAlterParams label(final String label, final String value) {
        if (this.labels == null) {
            this.labels = new LinkedHashMap<String, String>();
        }
        this.labels.put(label, value);
        return this;
    }
    
    public TSAlterParams labelsReset() {
        return this.labels(Collections.emptyMap());
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.retentionPeriod != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.RETENTION).add(Protocol.toByteArray(this.retentionPeriod));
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
