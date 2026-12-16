// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.atn;

import com.sk89q.worldedit.antlr4.runtime.TokenStream;

public class ContextSensitivityInfo extends DecisionEventInfo
{
    public ContextSensitivityInfo(final int decision, final ATNConfigSet configs, final TokenStream input, final int startIndex, final int stopIndex) {
        super(decision, configs, input, startIndex, stopIndex, true);
    }
}
