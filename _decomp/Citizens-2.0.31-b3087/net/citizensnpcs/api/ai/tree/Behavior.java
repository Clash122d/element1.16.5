// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public interface Behavior
{
    void reset();
    
    BehaviorStatus run();
    
    boolean shouldExecute();
}
