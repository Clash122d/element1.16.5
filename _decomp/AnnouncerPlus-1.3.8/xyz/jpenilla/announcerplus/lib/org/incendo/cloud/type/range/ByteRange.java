// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.immutables.value.Value;

@Value.Immutable
public interface ByteRange extends Range<Byte>
{
    byte minByte();
    
    byte maxByte();
    
    default Byte min() {
        return this.minByte();
    }
    
    default Byte max() {
        return this.maxByte();
    }
}
