// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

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
