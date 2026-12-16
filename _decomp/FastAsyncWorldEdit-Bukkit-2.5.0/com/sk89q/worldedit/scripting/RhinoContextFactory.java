// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.scripting;

import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;

public class RhinoContextFactory extends ContextFactory
{
    protected int timeLimit;
    
    public RhinoContextFactory(final int timeLimit) {
        this.timeLimit = timeLimit;
    }
    
    protected Context makeContext() {
        final RhinoContext cx = new RhinoContext(this);
        try {
            Context.class.getDeclaredField("VERSION_ES6");
            cx.setLanguageVersion(200);
        }
        catch (final NoSuchFieldException e) {
            cx.setLanguageVersion(170);
        }
        cx.setInstructionObserverThreshold(10000);
        return cx;
    }
    
    protected void observeInstructionCount(final Context cx, final int instructionCount) {
        final RhinoContext mcx = (RhinoContext)cx;
        final long currentTime = System.currentTimeMillis();
        if (currentTime - mcx.startTime > this.timeLimit) {
            throw new Error("Script timed out (" + this.timeLimit + "ms)");
        }
    }
    
    protected Object doTopCall(final Callable callable, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        final RhinoContext mcx = (RhinoContext)cx;
        mcx.startTime = System.currentTimeMillis();
        return super.doTopCall(callable, cx, scope, thisObj, args);
    }
    
    private static class RhinoContext extends Context
    {
        long startTime;
        
        private RhinoContext(final ContextFactory factory) {
            super(factory);
        }
    }
}
