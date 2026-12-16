// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.atn;

public abstract class DecisionState extends ATNState
{
    public int decision;
    public boolean nonGreedy;
    
    public DecisionState() {
        this.decision = -1;
    }
}
