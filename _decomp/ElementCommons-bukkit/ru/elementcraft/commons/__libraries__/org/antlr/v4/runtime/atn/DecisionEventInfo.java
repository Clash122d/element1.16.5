// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;

public class DecisionEventInfo
{
    public final int decision;
    public final ATNConfigSet configs;
    public final TokenStream input;
    public final int startIndex;
    public final int stopIndex;
    public final boolean fullCtx;
    
    public DecisionEventInfo(final int decision, final ATNConfigSet configs, final TokenStream input, final int startIndex, final int stopIndex, final boolean fullCtx) {
        this.decision = decision;
        this.fullCtx = fullCtx;
        this.stopIndex = stopIndex;
        this.input = input;
        this.startIndex = startIndex;
        this.configs = configs;
    }
}
