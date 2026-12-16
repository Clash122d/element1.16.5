// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reactive;

class NoOpDisposable implements Disposable
{
    static final NoOpDisposable INSTANCE;
    
    private NoOpDisposable() {
    }
    
    @Override
    public void dispose() {
    }
    
    static {
        INSTANCE = new NoOpDisposable();
    }
}
