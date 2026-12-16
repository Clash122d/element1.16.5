// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import net.citizensnpcs.api.ai.event.CancelReason;

public abstract class AbstractPathStrategy implements PathStrategy
{
    private CancelReason cancelReason;
    private final TargetType type;
    
    protected AbstractPathStrategy(final TargetType type) {
        this.type = type;
    }
    
    @Override
    public void clearCancelReason() {
        this.cancelReason = null;
    }
    
    @Override
    public CancelReason getCancelReason() {
        return this.cancelReason;
    }
    
    @Override
    public TargetType getTargetType() {
        return this.type;
    }
    
    protected void setCancelReason(final CancelReason reason) {
        this.cancelReason = reason;
    }
}
