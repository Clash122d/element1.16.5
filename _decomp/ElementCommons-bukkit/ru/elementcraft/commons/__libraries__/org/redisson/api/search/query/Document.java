// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import java.util.Arrays;
import java.util.Objects;
import java.util.Map;

public class Document
{
    private final String id;
    private Map<String, Object> attributes;
    private byte[] payload;
    private Double score;
    
    public Document(final String id) {
        this.id = id;
    }
    
    public Document(final String id, final Map<String, Object> attributes) {
        this.id = id;
        this.attributes = attributes;
    }
    
    public String getId() {
        return this.id;
    }
    
    public Map<String, Object> getAttributes() {
        return this.attributes;
    }
    
    public byte[] getPayload() {
        return this.payload;
    }
    
    public Double getScore() {
        return this.score;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Document document = (Document)o;
        return Objects.equals(this.id, document.id) && Objects.equals(this.attributes, document.attributes) && Arrays.equals(this.payload, document.payload) && Objects.equals(this.score, document.score);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.id, this.attributes, this.score);
        result = 31 * result + Arrays.hashCode(this.payload);
        return result;
    }
}
