// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public final class HNSWVectorIndexParams implements HNSWVectorIndex, VectorDimParam<HNSWVectorOptionalArgs>, VectorDistParam<HNSWVectorOptionalArgs>, HNSWVectorOptionalArgs
{
    private final String fieldName;
    private VectorTypeParam.Type type;
    private int dim;
    private DistanceMetric distanceMetric;
    private Integer initialCap;
    private Integer m;
    private Integer efConstruction;
    private Integer efRuntime;
    private Double epsilon;
    private int count;
    private String as;
    
    HNSWVectorIndexParams(final String name) {
        this.fieldName = name;
    }
    
    @Override
    public HNSWVectorIndexParams as(final String as) {
        this.as = as;
        return this;
    }
    
    @Override
    public VectorDimParam<HNSWVectorOptionalArgs> type(final VectorTypeParam.Type type) {
        ++this.count;
        this.type = type;
        return this;
    }
    
    @Override
    public VectorDistParam<HNSWVectorOptionalArgs> dim(final int value) {
        ++this.count;
        this.dim = value;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs distance(final DistanceMetric metric) {
        ++this.count;
        this.distanceMetric = metric;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs initialCapacity(final int value) {
        ++this.count;
        this.initialCap = value;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs m(final int value) {
        ++this.count;
        this.m = value;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs efConstruction(final int value) {
        ++this.count;
        this.efConstruction = value;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs efRuntime(final int value) {
        ++this.count;
        this.efRuntime = value;
        return this;
    }
    
    @Override
    public HNSWVectorOptionalArgs epsilon(final double value) {
        ++this.count;
        this.epsilon = value;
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
    
    public Integer getInitialCap() {
        return this.initialCap;
    }
    
    public Integer getM() {
        return this.m;
    }
    
    public Integer getEfConstruction() {
        return this.efConstruction;
    }
    
    public Integer getEfRuntime() {
        return this.efRuntime;
    }
    
    public Double getEpsilon() {
        return this.epsilon;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public String getAs() {
        return this.as;
    }
}
