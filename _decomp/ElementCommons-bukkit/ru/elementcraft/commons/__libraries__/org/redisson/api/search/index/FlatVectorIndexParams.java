// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public final class FlatVectorIndexParams implements FlatVectorIndex, VectorDimParam<FlatVectorOptionalArgs>, VectorDistParam<FlatVectorOptionalArgs>, FlatVectorOptionalArgs
{
    private final String fieldName;
    private VectorTypeParam.Type type;
    private int dim;
    private DistanceMetric distanceMetric;
    private Integer initialCapacity;
    private Integer blockSize;
    private int count;
    private String as;
    
    FlatVectorIndexParams(final String name) {
        this.fieldName = name;
    }
    
    @Override
    public FlatVectorIndexParams as(final String as) {
        this.as = as;
        return this;
    }
    
    @Override
    public VectorDimParam<FlatVectorOptionalArgs> type(final VectorTypeParam.Type type) {
        ++this.count;
        this.type = type;
        return this;
    }
    
    @Override
    public VectorDistParam<FlatVectorOptionalArgs> dim(final int value) {
        ++this.count;
        this.dim = value;
        return this;
    }
    
    @Override
    public FlatVectorOptionalArgs distance(final DistanceMetric metric) {
        ++this.count;
        this.distanceMetric = metric;
        return this;
    }
    
    @Override
    public FlatVectorOptionalArgs initialCapacity(final int value) {
        ++this.count;
        this.initialCapacity = value;
        return this;
    }
    
    @Override
    public FlatVectorOptionalArgs blockSize(final int value) {
        ++this.count;
        this.blockSize = value;
        return this;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public VectorTypeParam.Type getType() {
        return this.type;
    }
    
    public int getDim() {
        return this.dim;
    }
    
    public DistanceMetric getDistanceMetric() {
        return this.distanceMetric;
    }
    
    public Integer getInitialCapacity() {
        return this.initialCapacity;
    }
    
    public Integer getBlockSize() {
        return this.blockSize;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public String getAs() {
        return this.as;
    }
}
