// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import java.util.LinkedHashMap;
import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.search.FieldName;
import java.util.Map;

public class VectorField extends SchemaField
{
    private final VectorAlgorithm algorithm;
    private final Map<String, Object> attributes;
    
    public VectorField(final String fieldName, final VectorAlgorithm algorithm, final Map<String, Object> attributes) {
        super(fieldName);
        this.algorithm = algorithm;
        this.attributes = attributes;
    }
    
    public VectorField(final FieldName fieldName, final VectorAlgorithm algorithm, final Map<String, Object> attributes) {
        super(fieldName);
        this.algorithm = algorithm;
        this.attributes = attributes;
    }
    
    @Override
    public VectorField as(final String attribute) {
        super.as(attribute);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.addParams(this.fieldName);
        args.add(SearchProtocol.SearchKeyword.VECTOR);
        args.add(this.algorithm);
        args.add(this.attributes.size() * 2);
        this.attributes.forEach((name, value) -> args.add(name).add(value));
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public enum VectorAlgorithm
    {
        FLAT, 
        HNSW;
    }
    
    public static class Builder
    {
        private FieldName fieldName;
        private VectorAlgorithm algorithm;
        private Map<String, Object> attributes;
        
        private Builder() {
        }
        
        public VectorField build() {
            if (this.fieldName == null || this.algorithm == null || this.attributes == null || this.attributes.isEmpty()) {
                throw new IllegalArgumentException("All required VectorField parameters are not set.");
            }
            return new VectorField(this.fieldName, this.algorithm, this.attributes);
        }
        
        public Builder fieldName(final String fieldName) {
            this.fieldName = FieldName.of(fieldName);
            return this;
        }
        
        public Builder fieldName(final FieldName fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        
        public Builder as(final String attribute) {
            this.fieldName.as(attribute);
            return this;
        }
        
        public Builder algorithm(final VectorAlgorithm algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        
        public Builder attributes(final Map<String, Object> attributes) {
            this.attributes = attributes;
            return this;
        }
        
        public Builder addAttribute(final String name, final Object value) {
            if (this.attributes == null) {
                this.attributes = new LinkedHashMap<String, Object>();
            }
            this.attributes.put(name, value);
            return this;
        }
    }
}
