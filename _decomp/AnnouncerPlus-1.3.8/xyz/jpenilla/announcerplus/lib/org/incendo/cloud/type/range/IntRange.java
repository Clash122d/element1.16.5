// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface IntRange extends Range<Integer>
{
    int minInt();
    
    int maxInt();
    
    default Integer min() {
        return this.minInt();
    }
    
    default Integer max() {
        return this.maxInt();
    }
}
