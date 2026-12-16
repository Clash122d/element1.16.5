// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import java.util.concurrent.locks.ReentrantLock;

public class NullRelighter implements Relighter
{
    public static NullRelighter INSTANCE;
    
    private NullRelighter() {
    }
    
    @Override
    public boolean addChunk(final int cx, final int cz, final byte[] fix, final int bitmask) {
        return false;
    }
    
    @Override
    public void addLightUpdate(final int x, final int y, final int z) {
    }
    
    @Override
    public void fixLightingSafe(final boolean sky) {
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public void removeLighting() {
    }
    
    @Override
    public void fixBlockLighting() {
    }
    
    @Override
    public void fixSkyLighting() {
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public ReentrantLock getLock() {
        return null;
    }
    
    @Override
    public boolean isFinished() {
        return true;
    }
    
    @Override
    public void close() throws Exception {
    }
    
    static {
        NullRelighter.INSTANCE = new NullRelighter();
    }
}
