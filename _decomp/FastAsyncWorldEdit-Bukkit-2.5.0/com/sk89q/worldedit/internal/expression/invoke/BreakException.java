// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

class BreakException extends RuntimeException
{
    public static final BreakException BREAK;
    public static final BreakException CONTINUE;
    public final boolean doContinue;
    
    private BreakException(final boolean doContinue) {
        super(doContinue ? "'continue' encountered outside a loop" : "'break' encountered outside a loop", null, true, false);
        this.doContinue = doContinue;
    }
    
    static {
        BREAK = new BreakException(false);
        CONTINUE = new BreakException(true);
    }
}
