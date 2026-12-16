// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.dfa;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Vocabulary;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.VocabularyImpl;

public class LexerDFASerializer extends DFASerializer
{
    public LexerDFASerializer(final DFA dfa) {
        super(dfa, VocabularyImpl.EMPTY_VOCABULARY);
    }
    
    @Override
    protected String getEdgeLabel(final int i) {
        return new StringBuilder("'").appendCodePoint(i).append("'").toString();
    }
}
