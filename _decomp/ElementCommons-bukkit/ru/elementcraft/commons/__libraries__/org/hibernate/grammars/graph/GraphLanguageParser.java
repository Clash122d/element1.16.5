// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATNDeserializer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.VocabularyImpl;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RuntimeMetaData;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RecognitionException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ParserRuleContext;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ParserATNSimulator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATN;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Vocabulary;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.PredictionContextCache;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.dfa.DFA;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Parser;

public class GraphLanguageParser extends Parser
{
    protected static final DFA[] _decisionToDFA;
    protected static final PredictionContextCache _sharedContextCache;
    public static final int WS = 1;
    public static final int COLON = 2;
    public static final int COMMA = 3;
    public static final int DOT = 4;
    public static final int LPAREN = 5;
    public static final int RPAREN = 6;
    public static final int ATTR_NAME = 7;
    public static final int TYPE_NAME = 8;
    public static final int RULE_graph = 0;
    public static final int RULE_attributeList = 1;
    public static final int RULE_attributeNode = 2;
    public static final int RULE_attributePath = 3;
    public static final int RULE_attributeQualifier = 4;
    public static final int RULE_subGraph = 5;
    public static final int RULE_subType = 6;
    public static final String[] ruleNames;
    private static final String[] _LITERAL_NAMES;
    private static final String[] _SYMBOLIC_NAMES;
    public static final Vocabulary VOCABULARY;
    @Deprecated
    public static final String[] tokenNames;
    public static final String _serializedATN = "\u0004\u0001\b/\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u0014\b\u0001\n\u0001\f\u0001\u0017\t\u0001\u0001\u0002\u0001\u0002\u0003\u0002\u001b\b\u0002\u0001\u0003\u0001\u0003\u0003\u0003\u001f\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005(\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0000\u0000\u0007\u0000\u0002\u0004\u0006\b\n\f\u0000\u0000+\u0000\u000e\u0001\u0000\u0000\u0000\u0002\u0010\u0001\u0000\u0000\u0000\u0004\u0018\u0001\u0000\u0000\u0000\u0006\u001c\u0001\u0000\u0000\u0000\b \u0001\u0000\u0000\u0000\n#\u0001\u0000\u0000\u0000\f,\u0001\u0000\u0000\u0000\u000e\u000f\u0003\u0002\u0001\u0000\u000f\u0001\u0001\u0000\u0000\u0000\u0010\u0015\u0003\u0004\u0002\u0000\u0011\u0012\u0005\u0003\u0000\u0000\u0012\u0014\u0003\u0004\u0002\u0000\u0013\u0011\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0003\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u001a\u0003\u0006\u0003\u0000\u0019\u001b\u0003\n\u0005\u0000\u001a\u0019\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0005\u0001\u0000\u0000\u0000\u001c\u001e\u0005\u0007\u0000\u0000\u001d\u001f\u0003\b\u0004\u0000\u001e\u001d\u0001\u0000\u0000\u0000\u001e\u001f\u0001\u0000\u0000\u0000\u001f\u0007\u0001\u0000\u0000\u0000 !\u0005\u0004\u0000\u0000!\"\u0005\u0007\u0000\u0000\"\t\u0001\u0000\u0000\u0000#'\u0005\u0005\u0000\u0000$%\u0003\f\u0006\u0000%&\u0005\u0002\u0000\u0000&(\u0001\u0000\u0000\u0000'$\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000()\u0001\u0000\u0000\u0000)*\u0003\u0002\u0001\u0000*+\u0005\u0006\u0000\u0000+\u000b\u0001\u0000\u0000\u0000,-\u0005\b\u0000\u0000-\r\u0001\u0000\u0000\u0000\u0004\u0015\u001a\u001e'";
    public static final ATN _ATN;
    
    private static String[] makeRuleNames() {
        return new String[] { "graph", "attributeList", "attributeNode", "attributePath", "attributeQualifier", "subGraph", "subType" };
    }
    
    private static String[] makeLiteralNames() {
        return new String[] { null, null, "':'", "','", "'.'", "'('", "')'" };
    }
    
    private static String[] makeSymbolicNames() {
        return new String[] { null, "WS", "COLON", "COMMA", "DOT", "LPAREN", "RPAREN", "ATTR_NAME", "TYPE_NAME" };
    }
    
    @Deprecated
    @Override
    public String[] getTokenNames() {
        return GraphLanguageParser.tokenNames;
    }
    
    @Override
    public Vocabulary getVocabulary() {
        return GraphLanguageParser.VOCABULARY;
    }
    
    @Override
    public String getGrammarFileName() {
        return "GraphLanguageParser.g4";
    }
    
    @Override
    public String[] getRuleNames() {
        return GraphLanguageParser.ruleNames;
    }
    
    @Override
    public String getSerializedATN() {
        return "\u0004\u0001\b/\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u0014\b\u0001\n\u0001\f\u0001\u0017\t\u0001\u0001\u0002\u0001\u0002\u0003\u0002\u001b\b\u0002\u0001\u0003\u0001\u0003\u0003\u0003\u001f\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005(\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0000\u0000\u0007\u0000\u0002\u0004\u0006\b\n\f\u0000\u0000+\u0000\u000e\u0001\u0000\u0000\u0000\u0002\u0010\u0001\u0000\u0000\u0000\u0004\u0018\u0001\u0000\u0000\u0000\u0006\u001c\u0001\u0000\u0000\u0000\b \u0001\u0000\u0000\u0000\n#\u0001\u0000\u0000\u0000\f,\u0001\u0000\u0000\u0000\u000e\u000f\u0003\u0002\u0001\u0000\u000f\u0001\u0001\u0000\u0000\u0000\u0010\u0015\u0003\u0004\u0002\u0000\u0011\u0012\u0005\u0003\u0000\u0000\u0012\u0014\u0003\u0004\u0002\u0000\u0013\u0011\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0003\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u001a\u0003\u0006\u0003\u0000\u0019\u001b\u0003\n\u0005\u0000\u001a\u0019\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0005\u0001\u0000\u0000\u0000\u001c\u001e\u0005\u0007\u0000\u0000\u001d\u001f\u0003\b\u0004\u0000\u001e\u001d\u0001\u0000\u0000\u0000\u001e\u001f\u0001\u0000\u0000\u0000\u001f\u0007\u0001\u0000\u0000\u0000 !\u0005\u0004\u0000\u0000!\"\u0005\u0007\u0000\u0000\"\t\u0001\u0000\u0000\u0000#'\u0005\u0005\u0000\u0000$%\u0003\f\u0006\u0000%&\u0005\u0002\u0000\u0000&(\u0001\u0000\u0000\u0000'$\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000()\u0001\u0000\u0000\u0000)*\u0003\u0002\u0001\u0000*+\u0005\u0006\u0000\u0000+\u000b\u0001\u0000\u0000\u0000,-\u0005\b\u0000\u0000-\r\u0001\u0000\u0000\u0000\u0004\u0015\u001a\u001e'";
    }
    
    @Override
    public ATN getATN() {
        return GraphLanguageParser._ATN;
    }
    
    public GraphLanguageParser(final TokenStream input) {
        super(input);
        this._interp = (ATNInterpreter)new ParserATNSimulator(this, GraphLanguageParser._ATN, GraphLanguageParser._decisionToDFA, GraphLanguageParser._sharedContextCache);
    }
    
    public final GraphContext graph() throws RecognitionException {
        final GraphContext _localctx = new GraphContext(this._ctx, this.getState());
        this.enterRule(_localctx, 0, 0);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(14);
            this.attributeList();
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final AttributeListContext attributeList() throws RecognitionException {
        final AttributeListContext _localctx = new AttributeListContext(this._ctx, this.getState());
        this.enterRule(_localctx, 2, 1);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(16);
            this.attributeNode();
            this.setState(21);
            this._errHandler.sync(this);
            for (int _la = this._input.LA(1); _la == 3; _la = this._input.LA(1)) {
                this.setState(17);
                this.match(3);
                this.setState(18);
                this.attributeNode();
                this.setState(23);
                this._errHandler.sync(this);
            }
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final AttributeNodeContext attributeNode() throws RecognitionException {
        final AttributeNodeContext _localctx = new AttributeNodeContext(this._ctx, this.getState());
        this.enterRule(_localctx, 4, 2);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(24);
            this.attributePath();
            this.setState(26);
            this._errHandler.sync(this);
            final int _la = this._input.LA(1);
            if (_la == 5) {
                this.setState(25);
                this.subGraph();
            }
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final AttributePathContext attributePath() throws RecognitionException {
        final AttributePathContext _localctx = new AttributePathContext(this._ctx, this.getState());
        this.enterRule(_localctx, 6, 3);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(28);
            this.match(7);
            this.setState(30);
            this._errHandler.sync(this);
            final int _la = this._input.LA(1);
            if (_la == 4) {
                this.setState(29);
                this.attributeQualifier();
            }
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final AttributeQualifierContext attributeQualifier() throws RecognitionException {
        final AttributeQualifierContext _localctx = new AttributeQualifierContext(this._ctx, this.getState());
        this.enterRule(_localctx, 8, 4);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(32);
            this.match(4);
            this.setState(33);
            this.match(7);
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final SubGraphContext subGraph() throws RecognitionException {
        final SubGraphContext _localctx = new SubGraphContext(this._ctx, this.getState());
        this.enterRule(_localctx, 10, 5);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(35);
            this.match(5);
            this.setState(39);
            this._errHandler.sync(this);
            final int _la = this._input.LA(1);
            if (_la == 8) {
                this.setState(36);
                this.subType();
                this.setState(37);
                this.match(2);
            }
            this.setState(41);
            this.attributeList();
            this.setState(42);
            this.match(6);
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    public final SubTypeContext subType() throws RecognitionException {
        final SubTypeContext _localctx = new SubTypeContext(this._ctx, this.getState());
        this.enterRule(_localctx, 12, 6);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(44);
            this.match(8);
        }
        catch (final RecognitionException re) {
            _localctx.exception = re;
            this._errHandler.reportError(this, re);
            this._errHandler.recover(this, re);
        }
        finally {
            this.exitRule();
        }
        return _localctx;
    }
    
    static {
        RuntimeMetaData.checkVersion("4.13.0", "4.13.0");
        _sharedContextCache = new PredictionContextCache();
        ruleNames = makeRuleNames();
        _LITERAL_NAMES = makeLiteralNames();
        _SYMBOLIC_NAMES = makeSymbolicNames();
        VOCABULARY = new VocabularyImpl(GraphLanguageParser._LITERAL_NAMES, GraphLanguageParser._SYMBOLIC_NAMES);
        tokenNames = new String[GraphLanguageParser._SYMBOLIC_NAMES.length];
        for (int i = 0; i < GraphLanguageParser.tokenNames.length; ++i) {
            GraphLanguageParser.tokenNames[i] = GraphLanguageParser.VOCABULARY.getLiteralName(i);
            if (GraphLanguageParser.tokenNames[i] == null) {
                GraphLanguageParser.tokenNames[i] = GraphLanguageParser.VOCABULARY.getSymbolicName(i);
            }
            if (GraphLanguageParser.tokenNames[i] == null) {
                GraphLanguageParser.tokenNames[i] = "<INVALID>";
            }
        }
        _ATN = new ATNDeserializer().deserialize("\u0004\u0001\b/\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u0014\b\u0001\n\u0001\f\u0001\u0017\t\u0001\u0001\u0002\u0001\u0002\u0003\u0002\u001b\b\u0002\u0001\u0003\u0001\u0003\u0003\u0003\u001f\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005(\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0000\u0000\u0007\u0000\u0002\u0004\u0006\b\n\f\u0000\u0000+\u0000\u000e\u0001\u0000\u0000\u0000\u0002\u0010\u0001\u0000\u0000\u0000\u0004\u0018\u0001\u0000\u0000\u0000\u0006\u001c\u0001\u0000\u0000\u0000\b \u0001\u0000\u0000\u0000\n#\u0001\u0000\u0000\u0000\f,\u0001\u0000\u0000\u0000\u000e\u000f\u0003\u0002\u0001\u0000\u000f\u0001\u0001\u0000\u0000\u0000\u0010\u0015\u0003\u0004\u0002\u0000\u0011\u0012\u0005\u0003\u0000\u0000\u0012\u0014\u0003\u0004\u0002\u0000\u0013\u0011\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0003\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u001a\u0003\u0006\u0003\u0000\u0019\u001b\u0003\n\u0005\u0000\u001a\u0019\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0005\u0001\u0000\u0000\u0000\u001c\u001e\u0005\u0007\u0000\u0000\u001d\u001f\u0003\b\u0004\u0000\u001e\u001d\u0001\u0000\u0000\u0000\u001e\u001f\u0001\u0000\u0000\u0000\u001f\u0007\u0001\u0000\u0000\u0000 !\u0005\u0004\u0000\u0000!\"\u0005\u0007\u0000\u0000\"\t\u0001\u0000\u0000\u0000#'\u0005\u0005\u0000\u0000$%\u0003\f\u0006\u0000%&\u0005\u0002\u0000\u0000&(\u0001\u0000\u0000\u0000'$\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000()\u0001\u0000\u0000\u0000)*\u0003\u0002\u0001\u0000*+\u0005\u0006\u0000\u0000+\u000b\u0001\u0000\u0000\u0000,-\u0005\b\u0000\u0000-\r\u0001\u0000\u0000\u0000\u0004\u0015\u001a\u001e'".toCharArray());
        _decisionToDFA = new DFA[GraphLanguageParser._ATN.getNumberOfDecisions()];
        for (int i = 0; i < GraphLanguageParser._ATN.getNumberOfDecisions(); ++i) {
            GraphLanguageParser._decisionToDFA[i] = new DFA(GraphLanguageParser._ATN.getDecisionState(i), i);
        }
    }
    
    public static class GraphContext extends ParserRuleContext
    {
        public AttributeListContext attributeList() {
            return this.getRuleContext((Class<? extends AttributeListContext>)AttributeListContext.class, 0);
        }
        
        public GraphContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 0;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterGraph(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitGraph(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitGraph(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class AttributeListContext extends ParserRuleContext
    {
        public List<AttributeNodeContext> attributeNode() {
            return this.getRuleContexts((Class<? extends AttributeNodeContext>)AttributeNodeContext.class);
        }
        
        public AttributeNodeContext attributeNode(final int i) {
            return this.getRuleContext((Class<? extends AttributeNodeContext>)AttributeNodeContext.class, i);
        }
        
        public List<TerminalNode> COMMA() {
            return this.getTokens(3);
        }
        
        public TerminalNode COMMA(final int i) {
            return this.getToken(3, i);
        }
        
        public AttributeListContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 1;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterAttributeList(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitAttributeList(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitAttributeList(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class AttributeNodeContext extends ParserRuleContext
    {
        public AttributePathContext attributePath() {
            return this.getRuleContext((Class<? extends AttributePathContext>)AttributePathContext.class, 0);
        }
        
        public SubGraphContext subGraph() {
            return this.getRuleContext((Class<? extends SubGraphContext>)SubGraphContext.class, 0);
        }
        
        public AttributeNodeContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 2;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterAttributeNode(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitAttributeNode(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitAttributeNode(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class AttributePathContext extends ParserRuleContext
    {
        public TerminalNode ATTR_NAME() {
            return this.getToken(7, 0);
        }
        
        public AttributeQualifierContext attributeQualifier() {
            return this.getRuleContext((Class<? extends AttributeQualifierContext>)AttributeQualifierContext.class, 0);
        }
        
        public AttributePathContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 3;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterAttributePath(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitAttributePath(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitAttributePath(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class AttributeQualifierContext extends ParserRuleContext
    {
        public TerminalNode DOT() {
            return this.getToken(4, 0);
        }
        
        public TerminalNode ATTR_NAME() {
            return this.getToken(7, 0);
        }
        
        public AttributeQualifierContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 4;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterAttributeQualifier(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitAttributeQualifier(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitAttributeQualifier(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class SubGraphContext extends ParserRuleContext
    {
        public TerminalNode LPAREN() {
            return this.getToken(5, 0);
        }
        
        public AttributeListContext attributeList() {
            return this.getRuleContext((Class<? extends AttributeListContext>)AttributeListContext.class, 0);
        }
        
        public TerminalNode RPAREN() {
            return this.getToken(6, 0);
        }
        
        public SubTypeContext subType() {
            return this.getRuleContext((Class<? extends SubTypeContext>)SubTypeContext.class, 0);
        }
        
        public TerminalNode COLON() {
            return this.getToken(2, 0);
        }
        
        public SubGraphContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 5;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterSubGraph(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitSubGraph(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitSubGraph(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class SubTypeContext extends ParserRuleContext
    {
        public TerminalNode TYPE_NAME() {
            return this.getToken(8, 0);
        }
        
        public SubTypeContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 6;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).enterSubType(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof GraphLanguageParserListener) {
                ((GraphLanguageParserListener)listener).exitSubType(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof GraphLanguageParserVisitor) {
                return ((GraphLanguageParserVisitor)visitor).visitSubType(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
}
