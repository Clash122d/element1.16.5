// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

public final class StarLoopEntryState extends DecisionState
{
    public StarLoopbackState loopBackState;
    public boolean isPrecedenceDecision;
    
    @Override
    public int getStateType() {
        return 10;
    }
}
