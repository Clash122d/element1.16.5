// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface DoubleRange extends Range<Double>
{
    double minDouble();
    
    double maxDouble();
    
    default Double min() {
        return this.minDouble();
    }
    
    default Double max() {
        return this.maxDouble();
    }
}
