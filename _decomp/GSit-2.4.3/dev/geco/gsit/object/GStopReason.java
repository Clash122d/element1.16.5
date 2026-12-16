// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.object;

public enum GStopReason
{
    BLOCK_BREAK(true), 
    DAMAGE(true), 
    DEATH(false), 
    ENVIRONMENT(true), 
    GAMEMODE_CHANGE(false), 
    GET_UP(true), 
    KICKED(true), 
    PLUGIN(false), 
    REGION(true), 
    TELEPORT(false), 
    DISCONNECT(false);
    
    private final boolean cancellable;
    
    private GStopReason(final boolean cancellable) {
        this.cancellable = cancellable;
    }
    
    public boolean isCancellable() {
        return this.cancellable;
    }
}
