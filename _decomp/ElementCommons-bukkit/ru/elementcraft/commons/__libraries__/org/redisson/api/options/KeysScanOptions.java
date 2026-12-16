// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;

public interface KeysScanOptions
{
    default KeysScanOptions defaults() {
        return new KeysScanParams();
    }
    
    KeysScanOptions limit(final int p0);
    
    KeysScanOptions pattern(final String p0);
    
    KeysScanOptions chunkSize(final int p0);
    
    KeysScanOptions type(final RType p0);
}
