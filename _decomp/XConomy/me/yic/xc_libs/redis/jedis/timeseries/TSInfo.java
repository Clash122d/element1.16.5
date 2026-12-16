// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.util.DoublePrecision;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.HashMap;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.List;
import java.util.Map;

public class TSInfo
{
    private static final String DUPLICATE_POLICY_PROPERTY = "duplicatePolicy";
    private static final String LABELS_PROPERTY = "labels";
    private static final String RULES_PROPERTY = "rules";
    private static final String CHUNKS_PROPERTY = "Chunks";
    private static final String CHUNKS_BYTES_PER_SAMPLE_PROPERTY = "bytesPerSample";
    private final Map<String, Object> properties;
    private final Map<String, String> labels;
    private final Map<String, Rule> rules;
    private final List<Map<String, Object>> chunks;
    public static Builder<TSInfo> TIMESERIES_INFO;
    
    private TSInfo(final Map<String, Object> properties, final Map<String, String> labels, final Map<String, Rule> rules, final List<Map<String, Object>> chunks) {
        this.properties = properties;
        this.labels = labels;
        this.rules = rules;
        this.chunks = chunks;
    }
    
    public Map<String, Object> getProperties() {
        return this.properties;
    }
    
    public Object getProperty(final String property) {
        return this.properties.get(property);
    }
    
    public Long getIntegerProperty(final String property) {
        return this.properties.get(property);
    }
    
    public Map<String, String> getLabels() {
        return this.labels;
    }
    
    public String getLabel(final String label) {
        return this.labels.get(label);
    }
    
    public Map<String, Rule> getRules() {
        return this.rules;
    }
    
    public Rule getRule(final String rule) {
        return this.rules.get(rule);
    }
    
    public List<Map<String, Object>> getChunks() {
        return this.chunks;
    }
    
    static {
        TSInfo.TIMESERIES_INFO = new Builder<TSInfo>() {
            @Override
            public TSInfo build(final Object data) {
                final List<Object> list = (List<Object>)data;
                final Map<String, Object> properties = new HashMap<String, Object>();
                Map<String, String> labels = null;
                Map<String, Rule> rules = null;
                List<Map<String, Object>> chunks = null;
                for (int i = 0; i < list.size(); i += 2) {
                    final String prop = SafeEncoder.encode(list.get(i));
                    Object value = list.get(i + 1);
                    if (value instanceof List) {
                        final String s = prop;
                        switch (s) {
                            case "labels": {
                                labels = (Map<String, String>)(value = BuilderFactory.STRING_MAP_FROM_PAIRS.build(value));
                                break;
                            }
                            case "rules": {
                                final List<Object> rulesDataList = (List<Object>)value;
                                final List<List<Object>> rulesValueList = new ArrayList<List<Object>>(rulesDataList.size());
                                rules = new HashMap<String, Rule>(rulesDataList.size());
                                for (final Object ruleData : rulesDataList) {
                                    final List<Object> encodedRule = (List<Object>)SafeEncoder.encodeObject(ruleData);
                                    rulesValueList.add(encodedRule);
                                    rules.put(encodedRule.get(0), new Rule((String)encodedRule.get(0), (long)encodedRule.get(1), AggregationType.safeValueOf(encodedRule.get(2)), (long)encodedRule.get(3)));
                                }
                                value = rulesValueList;
                                break;
                            }
                            case "Chunks": {
                                final List<Object> chunksDataList = (List<Object>)value;
                                final List<Map<String, Object>> chunksValueList = new ArrayList<Map<String, Object>>(chunksDataList.size());
                                chunks = new ArrayList<Map<String, Object>>(chunksDataList.size());
                                for (final Object chunkData : chunksDataList) {
                                    final Map<String, Object> chunk = BuilderFactory.ENCODED_OBJECT_MAP.build(chunkData);
                                    chunksValueList.add(new HashMap<String, Object>(chunk));
                                    if (chunk.containsKey("bytesPerSample")) {
                                        chunk.put("bytesPerSample", DoublePrecision.parseFloatingPointNumber(chunk.get("bytesPerSample")));
                                    }
                                    chunks.add(chunk);
                                }
                                value = chunksValueList;
                                break;
                            }
                            default: {
                                value = SafeEncoder.encodeObject(value);
                                break;
                            }
                        }
                    }
                    else if (value instanceof byte[]) {
                        value = SafeEncoder.encode((byte[])value);
                        if ("duplicatePolicy".equals(prop)) {
                            try {
                                value = DuplicatePolicy.valueOf(((String)value).toUpperCase());
                            }
                            catch (final Exception ex) {}
                        }
                    }
                    properties.put(prop, value);
                }
                return new TSInfo(properties, labels, rules, chunks, null);
            }
        };
    }
    
    public static class Rule
    {
        private final String compactionKey;
        private final long bucketDuration;
        private final AggregationType aggregator;
        private final long alignmentTimestamp;
        
        private Rule(final String compaction, final long bucket, final AggregationType aggregation, final long alignment) {
            this.compactionKey = compaction;
            this.bucketDuration = bucket;
            this.aggregator = aggregation;
            this.alignmentTimestamp = alignment;
        }
        
        public String getCompactionKey() {
            return this.compactionKey;
        }
        
        public long getBucketDuration() {
            return this.bucketDuration;
        }
        
        public AggregationType getAggregator() {
            return this.aggregator;
        }
        
        public long getAlignmentTimestamp() {
            return this.alignmentTimestamp;
        }
    }
}
