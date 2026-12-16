// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime;

import com.sk89q.worldedit.antlr4.runtime.misc.ParseCancellationException;

public class BailErrorStrategy extends DefaultErrorStrategy
{
    @Override
    public void recover(final Parser recognizer, final RecognitionException e) {
        for (ParserRuleContext context = recognizer.getContext(); context != null; context = context.getParent()) {
            context.exception = e;
        }
        throw new ParseCancellationException(e);
    }
    
    @Override
    public Token recoverInline(final Parser recognizer) throws RecognitionException {
        final InputMismatchException e = new InputMismatchException(recognizer);
        for (ParserRuleContext context = recognizer.getContext(); context != null; context = context.getParent()) {
            context.exception = e;
        }
        throw new ParseCancellationException(e);
    }
    
    @Override
    public void sync(final Parser recognizer) {
    }
}
