// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface FieldIndex
{
    default NumericIndex numeric(final String fieldName) {
        return new NumericIndexParams(fieldName);
    }
    
    default TagIndex tag(final String fieldName) {
        return new TagIndexParams(fieldName);
    }
    
    default TextIndex text(final String fieldName) {
        return new TextIndexParams(fieldName);
    }
    
    default FlatVectorIndex flatVector(final String fieldName) {
        return new FlatVectorIndexParams(fieldName);
    }
    
    default HNSWVectorIndex hnswVector(final String fieldName) {
        return new HNSWVectorIndexParams(fieldName);
    }
    
    default GeoIndex geo(final String fieldName) {
        return new GeoIndexParams(fieldName);
    }
}
