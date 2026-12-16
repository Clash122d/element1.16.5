// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public class ExpressionTimeoutException extends EvaluationException
{
    public ExpressionTimeoutException(final String message) {
        super(-1, message);
    }
}
