// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics;

import lombok.Generated;

public class NameableMetric implements Metric
{
    private final String name;
    private final String value;
    
    public NameableMetric(final String name) {
        this.name = name;
        this.value = name;
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        return this.value;
    }
    
    @Generated
    public NameableMetric(final String name, final String value) {
        this.name = name;
        this.value = value;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getValue() {
        return this.value;
    }
}
