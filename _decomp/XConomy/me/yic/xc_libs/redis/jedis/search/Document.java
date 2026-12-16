// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.io.Serializable;

public class Document implements Serializable
{
    private static final long serialVersionUID = 4884173545291367373L;
    private final String id;
    private double score;
    private byte[] payload;
    private final Map<String, Object> properties;
    
    public Document(final String id, final double score) {
        this(id, new HashMap<String, Object>(), score);
    }
    
    public Document(final String id) {
        this(id, 1.0);
    }
    
    public Document(final String id, final Map<String, Object> fields) {
        this(id, fields, 1.0);
    }
    
    public Document(final String id, final Map<String, Object> fields, final double score) {
        this(id, fields, score, null);
    }
    
    public Document(final String id, final Map<String, Object> fields, final double score, final byte[] payload) {
        this.id = id;
        this.properties = new HashMap<String, Object>(fields);
        this.score = score;
        this.payload = payload;
    }
    
    public Iterable<Map.Entry<String, Object>> getProperties() {
        return this.properties.entrySet();
    }
    
    public static Document load(final String id, final double score, final byte[] payload, final List<byte[]> fields) {
        return load(id, score, payload, fields, true);
    }
    
    public static Document load(final String id, final double score, final byte[] payload, final List<byte[]> fields, final boolean decode) {
        final Document ret = new Document(id, score);
        ret.payload = payload;
        if (fields != null) {
            for (int i = 0; i < fields.size(); i += 2) {
                final byte[] rawKey = fields.get(i);
                final byte[] rawValue = fields.get(i + 1);
                final String key = SafeEncoder.encode(rawKey);
                final Object value = (rawValue == null) ? null : (decode ? SafeEncoder.encode(rawValue) : rawValue);
                ret.set(key, value);
            }
        }
        return ret;
    }
    
    public Document set(final String key, final Object value) {
        this.properties.put(key, value);
        return this;
    }
    
    public Object get(final String key) {
        return this.properties.get(key);
    }
    
    public String getString(final String key) {
        final Object value = this.properties.get(key);
        if (value instanceof String) {
            return (String)value;
        }
        return (value instanceof byte[]) ? SafeEncoder.encode((byte[])value) : value.toString();
    }
    
    public double getScore() {
        return this.score;
    }
    
    public byte[] getPayload() {
        return this.payload;
    }
    
    public Document setScore(final float score) {
        this.score = score;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public boolean hasProperty(final String key) {
        return this.properties.containsKey(key);
    }
    
    @Override
    public String toString() {
        return "id:" + this.getId() + ", score: " + this.getScore() + ", payload:" + ((this.getPayload() == null) ? "null" : SafeEncoder.encode(this.getPayload())) + ", properties:" + this.getProperties();
    }
}
