// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.atn;

public final class StarLoopbackState extends ATNState
{
    public final StarLoopEntryState getLoopEntryState() {
        return (StarLoopEntryState)this.transition(0).target;
    }
    
    @Override
    public int getStateType() {
        return 9;
    }
}
