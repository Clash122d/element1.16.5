// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.xpath;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.VocabularyImpl;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.Interval;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATNConfigSet;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.LexerNoViableAltException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CommonToken;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Token;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATN;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Vocabulary;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Lexer;

public class XPathLexer extends Lexer
{
    public static final int TOKEN_REF = 1;
    public static final int RULE_REF = 2;
    public static final int ANYWHERE = 3;
    public static final int ROOT = 4;
    public static final int WILDCARD = 5;
    public static final int BANG = 6;
    public static final int ID = 7;
    public static final int STRING = 8;
    public static final String[] modeNames;
    public static final String[] ruleNames;
    private static final String[] _LITERAL_NAMES;
    private static final String[] _SYMBOLIC_NAMES;
    public static final Vocabulary VOCABULARY;
    @Deprecated
    public static final String[] tokenNames;
    protected int line;
    protected int charPositionInLine;
    
    @Override
    public String getGrammarFileName() {
        return "XPathLexer.g4";
    }
    
    @Override
    public String[] getRuleNames() {
        return XPathLexer.ruleNames;
    }
    
    @Override
    public String[] getModeNames() {
        return XPathLexer.modeNames;
    }
    
    @Deprecated
    @Override
    public String[] getTokenNames() {
        return XPathLexer.tokenNames;
    }
    
    @Override
    public Vocabulary getVocabulary() {
        return XPathLexer.VOCABULARY;
    }
    
    @Override
    public ATN getATN() {
        return null;
    }
    
    public XPathLexer(final CharStream input) {
        super(input);
        this.line = 1;
        this.charPositionInLine = 0;
    }
    
    @Override
    public Token nextToken() {
        this._tokenStartCharIndex = this._input.index();
        CommonToken t = null;
        while (t == null) {
            switch (this._input.LA(1)) {
                case 47: {
                    this.consume();
                    if (this._input.LA(1) == 47) {
                        this.consume();
                        t = new CommonToken(3, "//");
                        continue;
                    }
                    t = new CommonToken(4, "/");
                    continue;
                }
                case 42: {
                    this.consume();
                    t = new CommonToken(5, "*");
                    continue;
                }
                case 33: {
                    this.consume();
                    t = new CommonToken(6, "!");
                    continue;
                }
                case 39: {
                    final String s = this.matchString();
                    t = new CommonToken(8, s);
                    continue;
                }
                case -1: {
                    return new CommonToken(-1, "<EOF>");
                }
                default: {
                    if (this.isNameStartChar(this._input.LA(1))) {
                        final String id = this.matchID();
                        if (Character.isUpperCase(id.charAt(0))) {
                            t = new CommonToken(1, id);
                        }
                        else {
                            t = new CommonToken(2, id);
                        }
                        continue;
                    }
                    throw new LexerNoViableAltException(this, this._input, this._tokenStartCharIndex, null);
                }
            }
        }
        t.setStartIndex(this._tokenStartCharIndex);
        t.setCharPositionInLine(this._tokenStartCharIndex);
        t.setLine(this.line);
        return t;
    }
    
    public void consume() {
        final int curChar = this._input.LA(1);
        if (curChar == 10) {
            ++this.line;
            this.charPositionInLine = 0;
        }
        else {
            ++this.charPositionInLine;
        }
        this._input.consume();
    }
    
    @Override
    public int getCharPositionInLine() {
        return this.charPositionInLine;
    }
    
    public String matchID() {
        final int start = this._input.index();
        this.consume();
        while (this.isNameChar(this._input.LA(1))) {
            this.consume();
        }
        return this._input.getText(Interval.of(start, this._input.index() - 1));
    }
    
    public String matchString() {
        final int start = this._input.index();
        this.consume();
        while (this._input.LA(1) != 39) {
            this.consume();
        }
        this.consume();
        return this._input.getText(Interval.of(start, this._input.index() - 1));
    }
    
    public boolean isNameChar(final int c) {
        return Character.isUnicodeIdentifierPart(c);
    }
    
    public boolean isNameStartChar(final int c) {
        return Character.isUnicodeIdentifierStart(c);
    }
    
    static {
        modeNames = new String[] { "DEFAULT_MODE" };
        ruleNames = new String[] { "ANYWHERE", "ROOT", "WILDCARD", "BANG", "ID", "NameChar", "NameStartChar", "STRING" };
        _LITERAL_NAMES = new String[] { null, null, null, "'//'", "'/'", "'*'", "'!'" };
        _SYMBOLIC_NAMES = new String[] { null, "TOKEN_REF", "RULE_REF", "ANYWHERE", "ROOT", "WILDCARD", "BANG", "ID", "STRING" };
        VOCABULARY = new VocabularyImpl(XPathLexer._LITERAL_NAMES, XPathLexer._SYMBOLIC_NAMES);
        tokenNames = new String[XPathLexer._SYMBOLIC_NAMES.length];
        for (int i = 0; i < XPathLexer.tokenNames.length; ++i) {
            XPathLexer.tokenNames[i] = XPathLexer.VOCABULARY.getLiteralName(i);
            if (XPathLexer.tokenNames[i] == null) {
                XPathLexer.tokenNames[i] = XPathLexer.VOCABULARY.getSymbolicName(i);
            }
            if (XPathLexer.tokenNames[i] == null) {
                XPathLexer.tokenNames[i] = "<INVALID>";
            }
        }
    }
}
