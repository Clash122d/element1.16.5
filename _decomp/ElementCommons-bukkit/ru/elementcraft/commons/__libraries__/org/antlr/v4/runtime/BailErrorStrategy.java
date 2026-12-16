// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.ParseCancellationException;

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
