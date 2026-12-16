// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

public interface GoalSelector
{
    void finish();
    
    void finishAndRemove();
    
    void select(final Goal p0);
    
    void selectAdditional(final Goal... p0);
}
