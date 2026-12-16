// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.reactive;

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
