// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

public abstract class DecisionState extends ATNState
{
    public int decision;
    public boolean nonGreedy;
    
    public DecisionState() {
        this.decision = -1;
    }
}
