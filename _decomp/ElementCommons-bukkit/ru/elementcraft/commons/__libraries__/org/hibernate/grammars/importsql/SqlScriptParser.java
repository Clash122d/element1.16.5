// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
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

public class SqlScriptParser extends Parser
{
    protected static final DFA[] _decisionToDFA;
    protected static final PredictionContextCache _sharedContextCache;
    public static final int LINE_COMMENT = 1;
    public static final int MULTILINE_COMMENT = 2;
    public static final int CHAR = 3;
    public static final int SPACE = 4;
    public static final int TAB = 5;
    public static final int NEWLINE = 6;
    public static final int DELIMITER = 7;
    public static final int QUOTED_TEXT = 8;
    public static final int RULE_script = 0;
    public static final int RULE_commandBlock = 1;
    public static final int RULE_command = 2;
    public static final String[] ruleNames;
    private static final String[] _LITERAL_NAMES;
    private static final String[] _SYMBOLIC_NAMES;
    public static final Vocabulary VOCABULARY;
    @Deprecated
    public static final String[] tokenNames;
    public static final String _serializedATN = "\u0004\u0001\b+\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0005\u0000\b\b\u0000\n\u0000\f\u0000\u000b\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u000f\b\u0000\n\u0000\f\u0000\u0012\t\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000\u0017\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002!\b\u0002\n\u0002\f\u0002$\t\u0002\u0005\u0002&\b\u0002\n\u0002\f\u0002)\t\u0002\u0001\u0002\u0000\u0000\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0004\u0006\u0002\u0000\u0003\u0003\b\b\u0002\u0000\u0003\u0005\b\b,\u0000\t\u0001\u0000\u0000\u0000\u0002\u001a\u0001\u0000\u0000\u0000\u0004\u001d\u0001\u0000\u0000\u0000\u0006\b\u0007\u0000\u0000\u0000\u0007\u0006\u0001\u0000\u0000\u0000\b\u000b\u0001\u0000\u0000\u0000\t\u0007\u0001\u0000\u0000\u0000\t\n\u0001\u0000\u0000\u0000\n\u0015\u0001\u0000\u0000\u0000\u000b\t\u0001\u0000\u0000\u0000\f\u0010\u0003\u0002\u0001\u0000\r\u000f\u0007\u0000\u0000\u0000\u000e\r\u0001\u0000\u0000\u0000\u000f\u0012\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000\u0000\u0000\u0010\u0011\u0001\u0000\u0000\u0000\u0011\u0014\u0001\u0000\u0000\u0000\u0012\u0010\u0001\u0000\u0000\u0000\u0013\f\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0000\u0000\u0001\u0019\u0001\u0001\u0000\u0000\u0000\u001a\u001b\u0003\u0004\u0002\u0000\u001b\u001c\u0005\u0007\u0000\u0000\u001c\u0003\u0001\u0000\u0000\u0000\u001d'\u0007\u0001\u0000\u0000\u001e\"\u0007\u0002\u0000\u0000\u001f!\u0005\u0006\u0000\u0000 \u001f\u0001\u0000\u0000\u0000!$\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#&\u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000\u0000%\u001e\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000\u0000'%\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000(\u0005\u0001\u0000\u0000\u0000)'\u0001\u0000\u0000\u0000\u0005\t\u0010\u0015\"'";
    public static final ATN _ATN;
    
    private static String[] makeRuleNames() {
        return new String[] { "script", "commandBlock", "command" };
    }
    
    private static String[] makeLiteralNames() {
        return new String[] { null, null, null, null, "' '", "'\\t'", null, "';'" };
    }
    
    private static String[] makeSymbolicNames() {
        return new String[] { null, "LINE_COMMENT", "MULTILINE_COMMENT", "CHAR", "SPACE", "TAB", "NEWLINE", "DELIMITER", "QUOTED_TEXT" };
    }
    
    @Deprecated
    @Override
    public String[] getTokenNames() {
        return SqlScriptParser.tokenNames;
    }
    
    @Override
    public Vocabulary getVocabulary() {
        return SqlScriptParser.VOCABULARY;
    }
    
    @Override
    public String getGrammarFileName() {
        return "SqlScriptParser.g4";
    }
    
    @Override
    public String[] getRuleNames() {
        return SqlScriptParser.ruleNames;
    }
    
    @Override
    public String getSerializedATN() {
        return "\u0004\u0001\b+\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0005\u0000\b\b\u0000\n\u0000\f\u0000\u000b\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u000f\b\u0000\n\u0000\f\u0000\u0012\t\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000\u0017\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002!\b\u0002\n\u0002\f\u0002$\t\u0002\u0005\u0002&\b\u0002\n\u0002\f\u0002)\t\u0002\u0001\u0002\u0000\u0000\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0004\u0006\u0002\u0000\u0003\u0003\b\b\u0002\u0000\u0003\u0005\b\b,\u0000\t\u0001\u0000\u0000\u0000\u0002\u001a\u0001\u0000\u0000\u0000\u0004\u001d\u0001\u0000\u0000\u0000\u0006\b\u0007\u0000\u0000\u0000\u0007\u0006\u0001\u0000\u0000\u0000\b\u000b\u0001\u0000\u0000\u0000\t\u0007\u0001\u0000\u0000\u0000\t\n\u0001\u0000\u0000\u0000\n\u0015\u0001\u0000\u0000\u0000\u000b\t\u0001\u0000\u0000\u0000\f\u0010\u0003\u0002\u0001\u0000\r\u000f\u0007\u0000\u0000\u0000\u000e\r\u0001\u0000\u0000\u0000\u000f\u0012\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000\u0000\u0000\u0010\u0011\u0001\u0000\u0000\u0000\u0011\u0014\u0001\u0000\u0000\u0000\u0012\u0010\u0001\u0000\u0000\u0000\u0013\f\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0000\u0000\u0001\u0019\u0001\u0001\u0000\u0000\u0000\u001a\u001b\u0003\u0004\u0002\u0000\u001b\u001c\u0005\u0007\u0000\u0000\u001c\u0003\u0001\u0000\u0000\u0000\u001d'\u0007\u0001\u0000\u0000\u001e\"\u0007\u0002\u0000\u0000\u001f!\u0005\u0006\u0000\u0000 \u001f\u0001\u0000\u0000\u0000!$\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#&\u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000\u0000%\u001e\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000\u0000'%\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000(\u0005\u0001\u0000\u0000\u0000)'\u0001\u0000\u0000\u0000\u0005\t\u0010\u0015\"'";
    }
    
    @Override
    public ATN getATN() {
        return SqlScriptParser._ATN;
    }
    
    public SqlScriptParser(final TokenStream input) {
        super(input);
        this._interp = (ATNInterpreter)new ParserATNSimulator(this, SqlScriptParser._ATN, SqlScriptParser._decisionToDFA, SqlScriptParser._sharedContextCache);
    }
    
    public final ScriptContext script() throws RecognitionException {
        final ScriptContext _localctx = new ScriptContext(this._ctx, this.getState());
        this.enterRule(_localctx, 0, 0);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(9);
            this._errHandler.sync(this);
            for (int _la = this._input.LA(1); (_la & 0xFFFFFFC0) == 0x0 && (1L << _la & 0x70L) != 0x0L; _la = this._input.LA(1)) {
                this.setState(6);
                _la = this._input.LA(1);
                if ((_la & 0xFFFFFFC0) != 0x0 || (1L << _la & 0x70L) == 0x0L) {
                    this._errHandler.recoverInline(this);
                }
                else {
                    if (this._input.LA(1) == -1) {
                        this.matchedEOF = true;
                    }
                    this._errHandler.reportMatch(this);
                    this.consume();
                }
                this.setState(11);
                this._errHandler.sync(this);
            }
            this.setState(21);
            this._errHandler.sync(this);
            for (int _la = this._input.LA(1); _la == 3 || _la == 8; _la = this._input.LA(1)) {
                this.setState(12);
                this.commandBlock();
                this.setState(16);
                this._errHandler.sync(this);
                for (int _la = this._input.LA(1); (_la & 0xFFFFFFC0) == 0x0 && (1L << _la & 0x70L) != 0x0L; _la = this._input.LA(1)) {
                    this.setState(13);
                    _la = this._input.LA(1);
                    if ((_la & 0xFFFFFFC0) != 0x0 || (1L << _la & 0x70L) == 0x0L) {
                        this._errHandler.recoverInline(this);
                    }
                    else {
                        if (this._input.LA(1) == -1) {
                            this.matchedEOF = true;
                        }
                        this._errHandler.reportMatch(this);
                        this.consume();
                    }
                    this.setState(18);
                    this._errHandler.sync(this);
                }
                this.setState(23);
                this._errHandler.sync(this);
            }
            this.setState(24);
            this.match(-1);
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
    
    public final CommandBlockContext commandBlock() throws RecognitionException {
        final CommandBlockContext _localctx = new CommandBlockContext(this._ctx, this.getState());
        this.enterRule(_localctx, 2, 1);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(26);
            this.command();
            this.setState(27);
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
    
    public final CommandContext command() throws RecognitionException {
        final CommandContext _localctx = new CommandContext(this._ctx, this.getState());
        this.enterRule(_localctx, 4, 2);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(29);
            int _la = this._input.LA(1);
            if (_la != 3 && _la != 8) {
                this._errHandler.recoverInline(this);
            }
            else {
                if (this._input.LA(1) == -1) {
                    this.matchedEOF = true;
                }
                this._errHandler.reportMatch(this);
                this.consume();
            }
            this.setState(39);
            this._errHandler.sync(this);
            for (_la = this._input.LA(1); (_la & 0xFFFFFFC0) == 0x0 && (1L << _la & 0x138L) != 0x0L; _la = this._input.LA(1)) {
                this.setState(30);
                _la = this._input.LA(1);
                if ((_la & 0xFFFFFFC0) != 0x0 || (1L << _la & 0x138L) == 0x0L) {
                    this._errHandler.recoverInline(this);
                }
                else {
                    if (this._input.LA(1) == -1) {
                        this.matchedEOF = true;
                    }
                    this._errHandler.reportMatch(this);
                    this.consume();
                }
                this.setState(34);
                this._errHandler.sync(this);
                for (_la = this._input.LA(1); _la == 6; _la = this._input.LA(1)) {
                    this.setState(31);
                    this.match(6);
                    this.setState(36);
                    this._errHandler.sync(this);
                }
                this.setState(41);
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
    
    static {
        RuntimeMetaData.checkVersion("4.13.0", "4.13.0");
        _sharedContextCache = new PredictionContextCache();
        ruleNames = makeRuleNames();
        _LITERAL_NAMES = makeLiteralNames();
        _SYMBOLIC_NAMES = makeSymbolicNames();
        VOCABULARY = new VocabularyImpl(SqlScriptParser._LITERAL_NAMES, SqlScriptParser._SYMBOLIC_NAMES);
        tokenNames = new String[SqlScriptParser._SYMBOLIC_NAMES.length];
        for (int i = 0; i < SqlScriptParser.tokenNames.length; ++i) {
            SqlScriptParser.tokenNames[i] = SqlScriptParser.VOCABULARY.getLiteralName(i);
            if (SqlScriptParser.tokenNames[i] == null) {
                SqlScriptParser.tokenNames[i] = SqlScriptParser.VOCABULARY.getSymbolicName(i);
            }
            if (SqlScriptParser.tokenNames[i] == null) {
                SqlScriptParser.tokenNames[i] = "<INVALID>";
            }
        }
        _ATN = new ATNDeserializer().deserialize("\u0004\u0001\b+\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0001\u0000\u0005\u0000\b\b\u0000\n\u0000\f\u0000\u000b\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u000f\b\u0000\n\u0000\f\u0000\u0012\t\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000\u0017\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002!\b\u0002\n\u0002\f\u0002$\t\u0002\u0005\u0002&\b\u0002\n\u0002\f\u0002)\t\u0002\u0001\u0002\u0000\u0000\u0003\u0000\u0002\u0004\u0000\u0003\u0001\u0000\u0004\u0006\u0002\u0000\u0003\u0003\b\b\u0002\u0000\u0003\u0005\b\b,\u0000\t\u0001\u0000\u0000\u0000\u0002\u001a\u0001\u0000\u0000\u0000\u0004\u001d\u0001\u0000\u0000\u0000\u0006\b\u0007\u0000\u0000\u0000\u0007\u0006\u0001\u0000\u0000\u0000\b\u000b\u0001\u0000\u0000\u0000\t\u0007\u0001\u0000\u0000\u0000\t\n\u0001\u0000\u0000\u0000\n\u0015\u0001\u0000\u0000\u0000\u000b\t\u0001\u0000\u0000\u0000\f\u0010\u0003\u0002\u0001\u0000\r\u000f\u0007\u0000\u0000\u0000\u000e\r\u0001\u0000\u0000\u0000\u000f\u0012\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000\u0000\u0000\u0010\u0011\u0001\u0000\u0000\u0000\u0011\u0014\u0001\u0000\u0000\u0000\u0012\u0010\u0001\u0000\u0000\u0000\u0013\f\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0000\u0000\u0001\u0019\u0001\u0001\u0000\u0000\u0000\u001a\u001b\u0003\u0004\u0002\u0000\u001b\u001c\u0005\u0007\u0000\u0000\u001c\u0003\u0001\u0000\u0000\u0000\u001d'\u0007\u0001\u0000\u0000\u001e\"\u0007\u0002\u0000\u0000\u001f!\u0005\u0006\u0000\u0000 \u001f\u0001\u0000\u0000\u0000!$\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#&\u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000\u0000%\u001e\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000\u0000'%\u0001\u0000\u0000\u0000'(\u0001\u0000\u0000\u0000(\u0005\u0001\u0000\u0000\u0000)'\u0001\u0000\u0000\u0000\u0005\t\u0010\u0015\"'".toCharArray());
        _decisionToDFA = new DFA[SqlScriptParser._ATN.getNumberOfDecisions()];
        for (int i = 0; i < SqlScriptParser._ATN.getNumberOfDecisions(); ++i) {
            SqlScriptParser._decisionToDFA[i] = new DFA(SqlScriptParser._ATN.getDecisionState(i), i);
        }
    }
    
    public static class ScriptContext extends ParserRuleContext
    {
        public TerminalNode EOF() {
            return this.getToken(-1, 0);
        }
        
        public List<CommandBlockContext> commandBlock() {
            return this.getRuleContexts((Class<? extends CommandBlockContext>)CommandBlockContext.class);
        }
        
        public CommandBlockContext commandBlock(final int i) {
            return this.getRuleContext((Class<? extends CommandBlockContext>)CommandBlockContext.class, i);
        }
        
        public List<TerminalNode> NEWLINE() {
            return this.getTokens(6);
        }
        
        public TerminalNode NEWLINE(final int i) {
            return this.getToken(6, i);
        }
        
        public List<TerminalNode> SPACE() {
            return this.getTokens(4);
        }
        
        public TerminalNode SPACE(final int i) {
            return this.getToken(4, i);
        }
        
        public List<TerminalNode> TAB() {
            return this.getTokens(5);
        }
        
        public TerminalNode TAB(final int i) {
            return this.getToken(5, i);
        }
        
        public ScriptContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 0;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).enterScript(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).exitScript(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof SqlScriptParserVisitor) {
                return ((SqlScriptParserVisitor)visitor).visitScript(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class CommandBlockContext extends ParserRuleContext
    {
        public CommandContext command() {
            return this.getRuleContext((Class<? extends CommandContext>)CommandContext.class, 0);
        }
        
        public TerminalNode DELIMITER() {
            return this.getToken(7, 0);
        }
        
        public CommandBlockContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 1;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).enterCommandBlock(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).exitCommandBlock(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof SqlScriptParserVisitor) {
                return ((SqlScriptParserVisitor)visitor).visitCommandBlock(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class CommandContext extends ParserRuleContext
    {
        public List<TerminalNode> CHAR() {
            return this.getTokens(3);
        }
        
        public TerminalNode CHAR(final int i) {
            return this.getToken(3, i);
        }
        
        public List<TerminalNode> QUOTED_TEXT() {
            return this.getTokens(8);
        }
        
        public TerminalNode QUOTED_TEXT(final int i) {
            return this.getToken(8, i);
        }
        
        public List<TerminalNode> SPACE() {
            return this.getTokens(4);
        }
        
        public TerminalNode SPACE(final int i) {
            return this.getToken(4, i);
        }
        
        public List<TerminalNode> TAB() {
            return this.getTokens(5);
        }
        
        public TerminalNode TAB(final int i) {
            return this.getToken(5, i);
        }
        
        public List<TerminalNode> NEWLINE() {
            return this.getTokens(6);
        }
        
        public TerminalNode NEWLINE(final int i) {
            return this.getToken(6, i);
        }
        
        public CommandContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 2;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).enterCommand(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof SqlScriptParserListener) {
                ((SqlScriptParserListener)listener).exitCommand(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof SqlScriptParserVisitor) {
                return ((SqlScriptParserVisitor)visitor).visitCommand(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
}
