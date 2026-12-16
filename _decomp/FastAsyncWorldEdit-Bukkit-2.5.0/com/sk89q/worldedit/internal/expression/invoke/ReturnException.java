// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

public class ReturnException extends RuntimeException
{
    private final Double result;
    
    public ReturnException(final Double result) {
        super("return " + result, (Throwable)null, true, false);
        this.result = result;
    }
    
    public Double getResult() {
        return this.result;
    }
}
