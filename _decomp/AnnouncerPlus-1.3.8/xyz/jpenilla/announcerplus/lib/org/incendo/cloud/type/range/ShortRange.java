// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface ShortRange extends Range<Short>
{
    short minShort();
    
    short maxShort();
    
    default Short min() {
        return this.minShort();
    }
    
    default Short max() {
        return this.maxShort();
    }
}
