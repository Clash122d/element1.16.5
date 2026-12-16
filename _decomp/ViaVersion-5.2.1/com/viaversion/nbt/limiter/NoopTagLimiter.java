// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.limiter;

final class NoopTagLimiter implements TagLimiter
{
    static final TagLimiter INSTANCE;
    
    private NoopTagLimiter() {
    }
    
    @Override
    public void countBytes(final int bytes) {
    }
    
    @Override
    public void checkLevel(final int nestedLevel) {
    }
    
    @Override
    public int maxBytes() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int maxLevels() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int bytes() {
        return 0;
    }
    
    @Override
    public void reset() {
    }
    
    static {
        INSTANCE = new NoopTagLimiter();
    }
}
