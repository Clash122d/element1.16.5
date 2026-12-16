// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public class Empty extends BehaviorGoalAdapter
{
    public static Empty INSTANCE;
    
    private Empty() {
    }
    
    @Override
    public void reset() {
    }
    
    @Override
    public BehaviorStatus run() {
        return null;
    }
    
    @Override
    public boolean shouldExecute() {
        return false;
    }
    
    static {
        Empty.INSTANCE = new Empty();
    }
}
