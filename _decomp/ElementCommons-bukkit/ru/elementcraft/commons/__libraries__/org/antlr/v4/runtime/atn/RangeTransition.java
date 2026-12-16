// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.IntervalSet;

public final class RangeTransition extends Transition
{
    public final int from;
    public final int to;
    
    public RangeTransition(final ATNState target, final int from, final int to) {
        super(target);
        this.from = from;
        this.to = to;
    }
    
    @Override
    public int getSerializationType() {
        return 2;
    }
    
    @Override
    public IntervalSet label() {
        return IntervalSet.of(this.from, this.to);
    }
    
    @Override
    public boolean matches(final int symbol, final int minVocabSymbol, final int maxVocabSymbol) {
        return symbol >= this.from && symbol <= this.to;
    }
    
    @Override
    public String toString() {
        return new StringBuilder("'").appendCodePoint(this.from).append("'..'").appendCodePoint(this.to).append("'").toString();
    }
}
