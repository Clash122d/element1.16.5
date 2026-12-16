// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import java.util.BitSet;

final class VersionedBitSet extends BitSet
{
    private static final long serialVersionUID = 1L;
    private long version;
    
    public VersionedBitSet() {
    }
    
    public long getVersion() {
        return this.version;
    }
    
    public void setVersion(final long version) {
        this.version = version;
    }
    
    @Override
    public VersionedBitSet clone() {
        return (VersionedBitSet)super.clone();
    }
}
