// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface LongRange extends Range<Long>
{
    long minLong();
    
    long maxLong();
    
    default Long min() {
        return this.minLong();
    }
    
    default Long max() {
        return this.maxLong();
    }
}
