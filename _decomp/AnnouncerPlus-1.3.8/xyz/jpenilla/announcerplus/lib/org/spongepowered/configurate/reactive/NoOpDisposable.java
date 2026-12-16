// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive;

final class NoOpDisposable implements Disposable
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
