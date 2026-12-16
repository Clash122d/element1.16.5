// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

public abstract class CodePointTransitions
{
    public static Transition createWithCodePoint(final ATNState target, final int codePoint) {
        return createWithCodePointRange(target, codePoint, codePoint);
    }
    
    public static Transition createWithCodePointRange(final ATNState target, final int codePointFrom, final int codePointTo) {
        return (codePointFrom == codePointTo) ? new AtomTransition(target, codePointFrom) : new RangeTransition(target, codePointFrom, codePointTo);
    }
}
