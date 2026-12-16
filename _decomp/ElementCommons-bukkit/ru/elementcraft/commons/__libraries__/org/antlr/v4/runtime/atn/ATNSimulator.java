// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.dfa.DFAState;

public abstract class ATNSimulator
{
    public static final DFAState ERROR;
    public final ATN atn;
    protected final PredictionContextCache sharedContextCache;
    
    public ATNSimulator(final ATN atn, final PredictionContextCache sharedContextCache) {
        this.atn = atn;
        this.sharedContextCache = sharedContextCache;
    }
    
    public abstract void reset();
    
    public void clearDFA() {
        throw new UnsupportedOperationException("This ATN simulator does not support clearing the DFA.");
    }
    
    public PredictionContextCache getSharedContextCache() {
        return this.sharedContextCache;
    }
    
    public PredictionContext getCachedContext(final PredictionContext context) {
        if (this.sharedContextCache == null) {
            return context;
        }
        synchronized (this.sharedContextCache) {
            final IdentityHashMap<PredictionContext, PredictionContext> visited = new IdentityHashMap<PredictionContext, PredictionContext>();
            return PredictionContext.getCachedContext(context, this.sharedContextCache, visited);
        }
    }
    
    static {
        ERROR = new DFAState(new ATNConfigSet());
        ATNSimulator.ERROR.stateNumber = Integer.MAX_VALUE;
    }
}
