// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.dfa;

import com.sk89q.worldedit.antlr4.runtime.Vocabulary;
import com.sk89q.worldedit.antlr4.runtime.VocabularyImpl;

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
