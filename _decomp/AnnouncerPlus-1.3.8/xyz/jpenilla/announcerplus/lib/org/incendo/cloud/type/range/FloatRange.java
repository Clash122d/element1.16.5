// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface FloatRange extends Range<Float>
{
    float minFloat();
    
    float maxFloat();
    
    default Float min() {
        return this.minFloat();
    }
    
    default Float max() {
        return this.maxFloat();
    }
}
