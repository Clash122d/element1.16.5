// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Recognizer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATNDeserializer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.VocabularyImpl;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RuntimeMetaData;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.NoViableAltException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RecognitionException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ParserRuleContext;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ParserATNSimulator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATN;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Vocabulary;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.PredictionContextCache;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.dfa.DFA;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Parser;

public class OrderingParser extends Parser
{
    protected static final DFA[] _decisionToDFA;
    protected static final PredictionContextCache _sharedContextCache;
    public static final int WS = 1;
    public static final int INTEGER_LITERAL = 2;
    public static final int LONG_LITERAL = 3;
    public static final int BIG_INTEGER_LITERAL = 4;
    public static final int HEX_LITERAL = 5;
    public static final int OCTAL_LITERAL = 6;
    public static final int FLOAT_LITERAL = 7;
    public static final int DOUBLE_LITERAL = 8;
    public static final int BIG_DECIMAL_LITERAL = 9;
    public static final int CHARACTER_LITERAL = 10;
    public static final int STRING_LITERAL = 11;
    public static final int COLLATE = 12;
    public static final int NULLS = 13;
    public static final int FIRST = 14;
    public static final int LAST = 15;
    public static final int ASC = 16;
    public static final int DESC = 17;
    public static final int IDENTIFIER = 18;
    public static final int QUOTED_IDENTIFIER = 19;
    public static final int OPEN_PAREN = 20;
    public static final int CLOSE_PAREN = 21;
    public static final int COMMA = 22;
    public static final int DOT = 23;
    public static final int PLUS = 24;
    public static final int MINUS = 25;
    public static final int MULTIPLY = 26;
    public static final int DIVIDE = 27;
    public static final int MODULO = 28;
    public static final int RULE_orderByFragment = 0;
    public static final int RULE_sortSpecification = 1;
    public static final int RULE_expression = 2;
    public static final int RULE_function = 3;
    public static final int RULE_simpleFunction = 4;
    public static final int RULE_packagedFunction = 5;
    public static final int RULE_functionArguments = 6;
    public static final int RULE_functionArgument = 7;
    public static final int RULE_literal = 8;
    public static final int RULE_collationSpecification = 9;
    public static final int RULE_direction = 10;
    public static final int RULE_nullsPrecedence = 11;
    public static final int RULE_identifier = 12;
    public static final int RULE_dotIdentifier = 13;
    public static final String[] ruleNames;
    private static final String[] _LITERAL_NAMES;
    private static final String[] _SYMBOLIC_NAMES;
    public static final Vocabulary VOCABULARY;
    @Deprecated
    public static final String[] tokenNames;
    public static final String _serializedATN = "\u0004\u0001\u001cb\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000 \b\u0000\n\u0000\f\u0000#\t\u0000\u0001\u0001\u0001\u0001\u0003\u0001'\b\u0001\u0001\u0001\u0003\u0001*\b\u0001\u0001\u0001\u0003\u0001-\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00022\b\u0002\u0001\u0003\u0001\u0003\u0003\u00036\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006B\b\u0006\n\u0006\f\u0006E\t\u0006\u0003\u0006G\b\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0003\u0007M\b\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0004\r^\b\r\u000b\r\f\r_\u0001\r\u0000\u0000\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0004\u0003\u0000\u0002\u0005\u0007\t\u000b\u000b\u0001\u0000\u0010\u0011\u0001\u0000\u000e\u000f\u0002\u0000\f\f\u000e\u0013^\u0000\u001c\u0001\u0000\u0000\u0000\u0002$\u0001\u0000\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u00065\u0001\u0000\u0000\u0000\b7\u0001\u0000\u0000\u0000\n:\u0001\u0000\u0000\u0000\f=\u0001\u0000\u0000\u0000\u000eL\u0001\u0000\u0000\u0000\u0010N\u0001\u0000\u0000\u0000\u0012P\u0001\u0000\u0000\u0000\u0014S\u0001\u0000\u0000\u0000\u0016U\u0001\u0000\u0000\u0000\u0018X\u0001\u0000\u0000\u0000\u001aZ\u0001\u0000\u0000\u0000\u001c!\u0003\u0002\u0001\u0000\u001d\u001e\u0005\u0016\u0000\u0000\u001e \u0003\u0002\u0001\u0000\u001f\u001d\u0001\u0000\u0000\u0000 #\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000\u0000!\"\u0001\u0000\u0000\u0000\"\u0001\u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000$&\u0003\u0004\u0002\u0000%'\u0003\u0012\t\u0000&%\u0001\u0000\u0000\u0000&'\u0001\u0000\u0000\u0000')\u0001\u0000\u0000\u0000(*\u0003\u0014\n\u0000)(\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*,\u0001\u0000\u0000\u0000+-\u0003\u0016\u000b\u0000,+\u0001\u0000\u0000\u0000,-\u0001\u0000\u0000\u0000-\u0003\u0001\u0000\u0000\u0000.2\u0003\u0006\u0003\u0000/2\u0003\u0018\f\u000002\u0003\u001a\r\u00001.\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000010\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000036\u0003\b\u0004\u000046\u0003\n\u0005\u000053\u0001\u0000\u0000\u000054\u0001\u0000\u0000\u00006\u0007\u0001\u0000\u0000\u000078\u0003\u0018\f\u000089\u0003\f\u0006\u00009\t\u0001\u0000\u0000\u0000:;\u0003\u001a\r\u0000;<\u0003\f\u0006\u0000<\u000b\u0001\u0000\u0000\u0000=F\u0005\u0014\u0000\u0000>C\u0003\u000e\u0007\u0000?@\u0005\u0016\u0000\u0000@B\u0003\u000e\u0007\u0000A?\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000\u0000CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DG\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000F>\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0005\u0015\u0000\u0000I\r\u0001\u0000\u0000\u0000JM\u0003\u0004\u0002\u0000KM\u0003\u0010\b\u0000LJ\u0001\u0000\u0000\u0000LK\u0001\u0000\u0000\u0000M\u000f\u0001\u0000\u0000\u0000NO\u0007\u0000\u0000\u0000O\u0011\u0001\u0000\u0000\u0000PQ\u0005\f\u0000\u0000QR\u0003\u0018\f\u0000R\u0013\u0001\u0000\u0000\u0000ST\u0007\u0001\u0000\u0000T\u0015\u0001\u0000\u0000\u0000UV\u0005\r\u0000\u0000VW\u0007\u0002\u0000\u0000W\u0017\u0001\u0000\u0000\u0000XY\u0007\u0003\u0000\u0000Y\u0019\u0001\u0000\u0000\u0000Z]\u0003\u0018\f\u0000[\\\u0005\u0017\u0000\u0000\\^\u0003\u0018\f\u0000][\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`\u001b\u0001\u0000\u0000\u0000\n!&),15CFL_";
    public static final ATN _ATN;
    
    private static String[] makeRuleNames() {
        return new String[] { "orderByFragment", "sortSpecification", "expression", "function", "simpleFunction", "packagedFunction", "functionArguments", "functionArgument", "literal", "collationSpecification", "direction", "nullsPrecedence", "identifier", "dotIdentifier" };
    }
    
    private static String[] makeLiteralNames() {
        return new String[] { null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "'('", "')'", "','", "'.'", "'+'", "'-'", "'*'", "'/'", "'%'" };
    }
    
    private static String[] makeSymbolicNames() {
        return new String[] { null, "WS", "INTEGER_LITERAL", "LONG_LITERAL", "BIG_INTEGER_LITERAL", "HEX_LITERAL", "OCTAL_LITERAL", "FLOAT_LITERAL", "DOUBLE_LITERAL", "BIG_DECIMAL_LITERAL", "CHARACTER_LITERAL", "STRING_LITERAL", "COLLATE", "NULLS", "FIRST", "LAST", "ASC", "DESC", "IDENTIFIER", "QUOTED_IDENTIFIER", "OPEN_PAREN", "CLOSE_PAREN", "COMMA", "DOT", "PLUS", "MINUS", "MULTIPLY", "DIVIDE", "MODULO" };
    }
    
    @Deprecated
    @Override
    public String[] getTokenNames() {
        return OrderingParser.tokenNames;
    }
    
    @Override
    public Vocabulary getVocabulary() {
        return OrderingParser.VOCABULARY;
    }
    
    @Override
    public String getGrammarFileName() {
        return "OrderingParser.g4";
    }
    
    @Override
    public String[] getRuleNames() {
        return OrderingParser.ruleNames;
    }
    
    @Override
    public String getSerializedATN() {
        return "\u0004\u0001\u001cb\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000 \b\u0000\n\u0000\f\u0000#\t\u0000\u0001\u0001\u0001\u0001\u0003\u0001'\b\u0001\u0001\u0001\u0003\u0001*\b\u0001\u0001\u0001\u0003\u0001-\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00022\b\u0002\u0001\u0003\u0001\u0003\u0003\u00036\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006B\b\u0006\n\u0006\f\u0006E\t\u0006\u0003\u0006G\b\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0003\u0007M\b\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0004\r^\b\r\u000b\r\f\r_\u0001\r\u0000\u0000\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0004\u0003\u0000\u0002\u0005\u0007\t\u000b\u000b\u0001\u0000\u0010\u0011\u0001\u0000\u000e\u000f\u0002\u0000\f\f\u000e\u0013^\u0000\u001c\u0001\u0000\u0000\u0000\u0002$\u0001\u0000\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u00065\u0001\u0000\u0000\u0000\b7\u0001\u0000\u0000\u0000\n:\u0001\u0000\u0000\u0000\f=\u0001\u0000\u0000\u0000\u000eL\u0001\u0000\u0000\u0000\u0010N\u0001\u0000\u0000\u0000\u0012P\u0001\u0000\u0000\u0000\u0014S\u0001\u0000\u0000\u0000\u0016U\u0001\u0000\u0000\u0000\u0018X\u0001\u0000\u0000\u0000\u001aZ\u0001\u0000\u0000\u0000\u001c!\u0003\u0002\u0001\u0000\u001d\u001e\u0005\u0016\u0000\u0000\u001e \u0003\u0002\u0001\u0000\u001f\u001d\u0001\u0000\u0000\u0000 #\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000\u0000!\"\u0001\u0000\u0000\u0000\"\u0001\u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000$&\u0003\u0004\u0002\u0000%'\u0003\u0012\t\u0000&%\u0001\u0000\u0000\u0000&'\u0001\u0000\u0000\u0000')\u0001\u0000\u0000\u0000(*\u0003\u0014\n\u0000)(\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*,\u0001\u0000\u0000\u0000+-\u0003\u0016\u000b\u0000,+\u0001\u0000\u0000\u0000,-\u0001\u0000\u0000\u0000-\u0003\u0001\u0000\u0000\u0000.2\u0003\u0006\u0003\u0000/2\u0003\u0018\f\u000002\u0003\u001a\r\u00001.\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000010\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000036\u0003\b\u0004\u000046\u0003\n\u0005\u000053\u0001\u0000\u0000\u000054\u0001\u0000\u0000\u00006\u0007\u0001\u0000\u0000\u000078\u0003\u0018\f\u000089\u0003\f\u0006\u00009\t\u0001\u0000\u0000\u0000:;\u0003\u001a\r\u0000;<\u0003\f\u0006\u0000<\u000b\u0001\u0000\u0000\u0000=F\u0005\u0014\u0000\u0000>C\u0003\u000e\u0007\u0000?@\u0005\u0016\u0000\u0000@B\u0003\u000e\u0007\u0000A?\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000\u0000CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DG\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000F>\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0005\u0015\u0000\u0000I\r\u0001\u0000\u0000\u0000JM\u0003\u0004\u0002\u0000KM\u0003\u0010\b\u0000LJ\u0001\u0000\u0000\u0000LK\u0001\u0000\u0000\u0000M\u000f\u0001\u0000\u0000\u0000NO\u0007\u0000\u0000\u0000O\u0011\u0001\u0000\u0000\u0000PQ\u0005\f\u0000\u0000QR\u0003\u0018\f\u0000R\u0013\u0001\u0000\u0000\u0000ST\u0007\u0001\u0000\u0000T\u0015\u0001\u0000\u0000\u0000UV\u0005\r\u0000\u0000VW\u0007\u0002\u0000\u0000W\u0017\u0001\u0000\u0000\u0000XY\u0007\u0003\u0000\u0000Y\u0019\u0001\u0000\u0000\u0000Z]\u0003\u0018\f\u0000[\\\u0005\u0017\u0000\u0000\\^\u0003\u0018\f\u0000][\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`\u001b\u0001\u0000\u0000\u0000\n!&),15CFL_";
    }
    
    @Override
    public ATN getATN() {
        return OrderingParser._ATN;
    }
    
    public OrderingParser(final TokenStream input) {
        super(input);
        this._interp = (ATNInterpreter)new ParserATNSimulator(this, OrderingParser._ATN, OrderingParser._decisionToDFA, OrderingParser._sharedContextCache);
    }
    
    public final OrderByFragmentContext orderByFragment() throws RecognitionException {
        final OrderByFragmentContext _localctx = new OrderByFragmentContext(this._ctx, this.getState());
        this.enterRule(_localctx, 0, 0);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(28);
            this.sortSpecification();
            this.setState(33);
            this._errHandler.sync(this);
            for (int _la = this._input.LA(1); _la == 22; _la = this._input.LA(1)) {
                this.setState(29);
                this.match(22);
                this.setState(30);
                this.sortSpecification();
                this.setState(35);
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
    
    public final SortSpecificationContext sortSpecification() throws RecognitionException {
        final SortSpecificationContext _localctx = new SortSpecificationContext(this._ctx, this.getState());
        this.enterRule(_localctx, 2, 1);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(36);
            this.expression();
            this.setState(38);
            this._errHandler.sync(this);
            int _la = this._input.LA(1);
            if (_la == 12) {
                this.setState(37);
                this.collationSpecification();
            }
            this.setState(41);
            this._errHandler.sync(this);
            _la = this._input.LA(1);
            if (_la == 16 || _la == 17) {
                this.setState(40);
                this.direction();
            }
            this.setState(44);
            this._errHandler.sync(this);
            _la = this._input.LA(1);
            if (_la == 13) {
                this.setState(43);
                this.nullsPrecedence();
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
    
    public final ExpressionContext expression() throws RecognitionException {
        ExpressionContext _localctx = new ExpressionContext(this._ctx, this.getState());
        this.enterRule(_localctx, 4, 2);
        try {
            this.setState(49);
            this._errHandler.sync(this);
            switch (((Recognizer<Symbol, ParserATNSimulator>)this).getInterpreter().adaptivePredict(this._input, 4, this._ctx)) {
                case 1: {
                    _localctx = new FunctionExpressionContext(_localctx);
                    this.enterOuterAlt(_localctx, 1);
                    this.setState(46);
                    this.function();
                    break;
                }
                case 2: {
                    _localctx = new IdentifierExpressionContext(_localctx);
                    this.enterOuterAlt(_localctx, 2);
                    this.setState(47);
                    this.identifier();
                    break;
                }
                case 3: {
                    _localctx = new DotIdentifierExpressionContext(_localctx);
                    this.enterOuterAlt(_localctx, 3);
                    this.setState(48);
                    this.dotIdentifier();
                    break;
                }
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
    
    public final FunctionContext function() throws RecognitionException {
        final FunctionContext _localctx = new FunctionContext(this._ctx, this.getState());
        this.enterRule(_localctx, 6, 3);
        try {
            this.setState(53);
            this._errHandler.sync(this);
            switch (((Recognizer<Symbol, ParserATNSimulator>)this).getInterpreter().adaptivePredict(this._input, 5, this._ctx)) {
                case 1: {
                    this.enterOuterAlt(_localctx, 1);
                    this.setState(51);
                    this.simpleFunction();
                    break;
                }
                case 2: {
                    this.enterOuterAlt(_localctx, 2);
                    this.setState(52);
                    this.packagedFunction();
                    break;
                }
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
    
    public final SimpleFunctionContext simpleFunction() throws RecognitionException {
        final SimpleFunctionContext _localctx = new SimpleFunctionContext(this._ctx, this.getState());
        this.enterRule(_localctx, 8, 4);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(55);
            this.identifier();
            this.setState(56);
            this.functionArguments();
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
    
    public final PackagedFunctionContext packagedFunction() throws RecognitionException {
        final PackagedFunctionContext _localctx = new PackagedFunctionContext(this._ctx, this.getState());
        this.enterRule(_localctx, 10, 5);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(58);
            this.dotIdentifier();
            this.setState(59);
            this.functionArguments();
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
    
    public final FunctionArgumentsContext functionArguments() throws RecognitionException {
        final FunctionArgumentsContext _localctx = new FunctionArgumentsContext(this._ctx, this.getState());
        this.enterRule(_localctx, 12, 6);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(61);
            this.match(20);
            this.setState(70);
            this._errHandler.sync(this);
            int _la = this._input.LA(1);
            if ((_la & 0xFFFFFFC0) == 0x0 && (1L << _la & 0xFDBBCL) != 0x0L) {
                this.setState(62);
                this.functionArgument();
                this.setState(67);
                this._errHandler.sync(this);
                for (_la = this._input.LA(1); _la == 22; _la = this._input.LA(1)) {
                    this.setState(63);
                    this.match(22);
                    this.setState(64);
                    this.functionArgument();
                    this.setState(69);
                    this._errHandler.sync(this);
                }
            }
            this.setState(72);
            this.match(21);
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
    
    public final FunctionArgumentContext functionArgument() throws RecognitionException {
        final FunctionArgumentContext _localctx = new FunctionArgumentContext(this._ctx, this.getState());
        this.enterRule(_localctx, 14, 7);
        try {
            this.setState(76);
            this._errHandler.sync(this);
            switch (this._input.LA(1)) {
                case 12:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19: {
                    this.enterOuterAlt(_localctx, 1);
                    this.setState(74);
                    this.expression();
                    break;
                }
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 11: {
                    this.enterOuterAlt(_localctx, 2);
                    this.setState(75);
                    this.literal();
                    break;
                }
                default: {
                    throw new NoViableAltException(this);
                }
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
    
    public final LiteralContext literal() throws RecognitionException {
        final LiteralContext _localctx = new LiteralContext(this._ctx, this.getState());
        this.enterRule(_localctx, 16, 8);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(78);
            final int _la = this._input.LA(1);
            if ((_la & 0xFFFFFFC0) != 0x0 || (1L << _la & 0xBBCL) == 0x0L) {
                this._errHandler.recoverInline(this);
            }
            else {
                if (this._input.LA(1) == -1) {
                    this.matchedEOF = true;
                }
                this._errHandler.reportMatch(this);
                this.consume();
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
    
    public final CollationSpecificationContext collationSpecification() throws RecognitionException {
        final CollationSpecificationContext _localctx = new CollationSpecificationContext(this._ctx, this.getState());
        this.enterRule(_localctx, 18, 9);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(80);
            this.match(12);
            this.setState(81);
            this.identifier();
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
    
    public final DirectionContext direction() throws RecognitionException {
        final DirectionContext _localctx = new DirectionContext(this._ctx, this.getState());
        this.enterRule(_localctx, 20, 10);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(83);
            final int _la = this._input.LA(1);
            if (_la != 16 && _la != 17) {
                this._errHandler.recoverInline(this);
            }
            else {
                if (this._input.LA(1) == -1) {
                    this.matchedEOF = true;
                }
                this._errHandler.reportMatch(this);
                this.consume();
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
    
    public final NullsPrecedenceContext nullsPrecedence() throws RecognitionException {
        final NullsPrecedenceContext _localctx = new NullsPrecedenceContext(this._ctx, this.getState());
        this.enterRule(_localctx, 22, 11);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(85);
            this.match(13);
            this.setState(86);
            final int _la = this._input.LA(1);
            if (_la != 14 && _la != 15) {
                this._errHandler.recoverInline(this);
            }
            else {
                if (this._input.LA(1) == -1) {
                    this.matchedEOF = true;
                }
                this._errHandler.reportMatch(this);
                this.consume();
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
    
    public final IdentifierContext identifier() throws RecognitionException {
        final IdentifierContext _localctx = new IdentifierContext(this._ctx, this.getState());
        this.enterRule(_localctx, 24, 12);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(88);
            final int _la = this._input.LA(1);
            if ((_la & 0xFFFFFFC0) != 0x0 || (1L << _la & 0xFD000L) == 0x0L) {
                this._errHandler.recoverInline(this);
            }
            else {
                if (this._input.LA(1) == -1) {
                    this.matchedEOF = true;
                }
                this._errHandler.reportMatch(this);
                this.consume();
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
    
    public final DotIdentifierContext dotIdentifier() throws RecognitionException {
        final DotIdentifierContext _localctx = new DotIdentifierContext(this._ctx, this.getState());
        this.enterRule(_localctx, 26, 13);
        try {
            this.enterOuterAlt(_localctx, 1);
            this.setState(90);
            this.identifier();
            this.setState(93);
            this._errHandler.sync(this);
            int _la = this._input.LA(1);
            do {
                this.setState(91);
                this.match(23);
                this.setState(92);
                this.identifier();
                this.setState(95);
                this._errHandler.sync(this);
                _la = this._input.LA(1);
            } while (_la == 23);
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
        VOCABULARY = new VocabularyImpl(OrderingParser._LITERAL_NAMES, OrderingParser._SYMBOLIC_NAMES);
        tokenNames = new String[OrderingParser._SYMBOLIC_NAMES.length];
        for (int i = 0; i < OrderingParser.tokenNames.length; ++i) {
            OrderingParser.tokenNames[i] = OrderingParser.VOCABULARY.getLiteralName(i);
            if (OrderingParser.tokenNames[i] == null) {
                OrderingParser.tokenNames[i] = OrderingParser.VOCABULARY.getSymbolicName(i);
            }
            if (OrderingParser.tokenNames[i] == null) {
                OrderingParser.tokenNames[i] = "<INVALID>";
            }
        }
        _ATN = new ATNDeserializer().deserialize("\u0004\u0001\u001cb\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000 \b\u0000\n\u0000\f\u0000#\t\u0000\u0001\u0001\u0001\u0001\u0003\u0001'\b\u0001\u0001\u0001\u0003\u0001*\b\u0001\u0001\u0001\u0003\u0001-\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00022\b\u0002\u0001\u0003\u0001\u0003\u0003\u00036\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006B\b\u0006\n\u0006\f\u0006E\t\u0006\u0003\u0006G\b\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0003\u0007M\b\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0004\r^\b\r\u000b\r\f\r_\u0001\r\u0000\u0000\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0004\u0003\u0000\u0002\u0005\u0007\t\u000b\u000b\u0001\u0000\u0010\u0011\u0001\u0000\u000e\u000f\u0002\u0000\f\f\u000e\u0013^\u0000\u001c\u0001\u0000\u0000\u0000\u0002$\u0001\u0000\u0000\u0000\u00041\u0001\u0000\u0000\u0000\u00065\u0001\u0000\u0000\u0000\b7\u0001\u0000\u0000\u0000\n:\u0001\u0000\u0000\u0000\f=\u0001\u0000\u0000\u0000\u000eL\u0001\u0000\u0000\u0000\u0010N\u0001\u0000\u0000\u0000\u0012P\u0001\u0000\u0000\u0000\u0014S\u0001\u0000\u0000\u0000\u0016U\u0001\u0000\u0000\u0000\u0018X\u0001\u0000\u0000\u0000\u001aZ\u0001\u0000\u0000\u0000\u001c!\u0003\u0002\u0001\u0000\u001d\u001e\u0005\u0016\u0000\u0000\u001e \u0003\u0002\u0001\u0000\u001f\u001d\u0001\u0000\u0000\u0000 #\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000\u0000!\"\u0001\u0000\u0000\u0000\"\u0001\u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000$&\u0003\u0004\u0002\u0000%'\u0003\u0012\t\u0000&%\u0001\u0000\u0000\u0000&'\u0001\u0000\u0000\u0000')\u0001\u0000\u0000\u0000(*\u0003\u0014\n\u0000)(\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000*,\u0001\u0000\u0000\u0000+-\u0003\u0016\u000b\u0000,+\u0001\u0000\u0000\u0000,-\u0001\u0000\u0000\u0000-\u0003\u0001\u0000\u0000\u0000.2\u0003\u0006\u0003\u0000/2\u0003\u0018\f\u000002\u0003\u001a\r\u00001.\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000010\u0001\u0000\u0000\u00002\u0005\u0001\u0000\u0000\u000036\u0003\b\u0004\u000046\u0003\n\u0005\u000053\u0001\u0000\u0000\u000054\u0001\u0000\u0000\u00006\u0007\u0001\u0000\u0000\u000078\u0003\u0018\f\u000089\u0003\f\u0006\u00009\t\u0001\u0000\u0000\u0000:;\u0003\u001a\r\u0000;<\u0003\f\u0006\u0000<\u000b\u0001\u0000\u0000\u0000=F\u0005\u0014\u0000\u0000>C\u0003\u000e\u0007\u0000?@\u0005\u0016\u0000\u0000@B\u0003\u000e\u0007\u0000A?\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000\u0000CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DG\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000F>\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0005\u0015\u0000\u0000I\r\u0001\u0000\u0000\u0000JM\u0003\u0004\u0002\u0000KM\u0003\u0010\b\u0000LJ\u0001\u0000\u0000\u0000LK\u0001\u0000\u0000\u0000M\u000f\u0001\u0000\u0000\u0000NO\u0007\u0000\u0000\u0000O\u0011\u0001\u0000\u0000\u0000PQ\u0005\f\u0000\u0000QR\u0003\u0018\f\u0000R\u0013\u0001\u0000\u0000\u0000ST\u0007\u0001\u0000\u0000T\u0015\u0001\u0000\u0000\u0000UV\u0005\r\u0000\u0000VW\u0007\u0002\u0000\u0000W\u0017\u0001\u0000\u0000\u0000XY\u0007\u0003\u0000\u0000Y\u0019\u0001\u0000\u0000\u0000Z]\u0003\u0018\f\u0000[\\\u0005\u0017\u0000\u0000\\^\u0003\u0018\f\u0000][\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`\u001b\u0001\u0000\u0000\u0000\n!&),15CFL_".toCharArray());
        _decisionToDFA = new DFA[OrderingParser._ATN.getNumberOfDecisions()];
        for (int i = 0; i < OrderingParser._ATN.getNumberOfDecisions(); ++i) {
            OrderingParser._decisionToDFA[i] = new DFA(OrderingParser._ATN.getDecisionState(i), i);
        }
    }
    
    public static class OrderByFragmentContext extends ParserRuleContext
    {
        public List<SortSpecificationContext> sortSpecification() {
            return this.getRuleContexts((Class<? extends SortSpecificationContext>)SortSpecificationContext.class);
        }
        
        public SortSpecificationContext sortSpecification(final int i) {
            return this.getRuleContext((Class<? extends SortSpecificationContext>)SortSpecificationContext.class, i);
        }
        
        public List<TerminalNode> COMMA() {
            return this.getTokens(22);
        }
        
        public TerminalNode COMMA(final int i) {
            return this.getToken(22, i);
        }
        
        public OrderByFragmentContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 0;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterOrderByFragment(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitOrderByFragment(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitOrderByFragment(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class SortSpecificationContext extends ParserRuleContext
    {
        public ExpressionContext expression() {
            return this.getRuleContext((Class<? extends ExpressionContext>)ExpressionContext.class, 0);
        }
        
        public CollationSpecificationContext collationSpecification() {
            return this.getRuleContext((Class<? extends CollationSpecificationContext>)CollationSpecificationContext.class, 0);
        }
        
        public DirectionContext direction() {
            return this.getRuleContext((Class<? extends DirectionContext>)DirectionContext.class, 0);
        }
        
        public NullsPrecedenceContext nullsPrecedence() {
            return this.getRuleContext((Class<? extends NullsPrecedenceContext>)NullsPrecedenceContext.class, 0);
        }
        
        public SortSpecificationContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 1;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterSortSpecification(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitSortSpecification(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitSortSpecification(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class ExpressionContext extends ParserRuleContext
    {
        public ExpressionContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 2;
        }
        
        public ExpressionContext() {
        }
        
        public void copyFrom(final ExpressionContext ctx) {
            super.copyFrom(ctx);
        }
    }
    
    public static class FunctionExpressionContext extends ExpressionContext
    {
        public FunctionContext function() {
            return this.getRuleContext((Class<? extends FunctionContext>)FunctionContext.class, 0);
        }
        
        public FunctionExpressionContext(final ExpressionContext ctx) {
            this.copyFrom(ctx);
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterFunctionExpression(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitFunctionExpression(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitFunctionExpression(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class DotIdentifierExpressionContext extends ExpressionContext
    {
        public DotIdentifierContext dotIdentifier() {
            return this.getRuleContext((Class<? extends DotIdentifierContext>)DotIdentifierContext.class, 0);
        }
        
        public DotIdentifierExpressionContext(final ExpressionContext ctx) {
            this.copyFrom(ctx);
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterDotIdentifierExpression(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitDotIdentifierExpression(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitDotIdentifierExpression(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class IdentifierExpressionContext extends ExpressionContext
    {
        public IdentifierContext identifier() {
            return this.getRuleContext((Class<? extends IdentifierContext>)IdentifierContext.class, 0);
        }
        
        public IdentifierExpressionContext(final ExpressionContext ctx) {
            this.copyFrom(ctx);
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterIdentifierExpression(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitIdentifierExpression(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitIdentifierExpression(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class FunctionContext extends ParserRuleContext
    {
        public SimpleFunctionContext simpleFunction() {
            return this.getRuleContext((Class<? extends SimpleFunctionContext>)SimpleFunctionContext.class, 0);
        }
        
        public PackagedFunctionContext packagedFunction() {
            return this.getRuleContext((Class<? extends PackagedFunctionContext>)PackagedFunctionContext.class, 0);
        }
        
        public FunctionContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 3;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterFunction(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitFunction(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitFunction(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class SimpleFunctionContext extends ParserRuleContext
    {
        public IdentifierContext identifier() {
            return this.getRuleContext((Class<? extends IdentifierContext>)IdentifierContext.class, 0);
        }
        
        public FunctionArgumentsContext functionArguments() {
            return this.getRuleContext((Class<? extends FunctionArgumentsContext>)FunctionArgumentsContext.class, 0);
        }
        
        public SimpleFunctionContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 4;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterSimpleFunction(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitSimpleFunction(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitSimpleFunction(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class PackagedFunctionContext extends ParserRuleContext
    {
        public DotIdentifierContext dotIdentifier() {
            return this.getRuleContext((Class<? extends DotIdentifierContext>)DotIdentifierContext.class, 0);
        }
        
        public FunctionArgumentsContext functionArguments() {
            return this.getRuleContext((Class<? extends FunctionArgumentsContext>)FunctionArgumentsContext.class, 0);
        }
        
        public PackagedFunctionContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 5;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterPackagedFunction(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitPackagedFunction(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitPackagedFunction(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class FunctionArgumentsContext extends ParserRuleContext
    {
        public TerminalNode OPEN_PAREN() {
            return this.getToken(20, 0);
        }
        
        public TerminalNode CLOSE_PAREN() {
            return this.getToken(21, 0);
        }
        
        public List<FunctionArgumentContext> functionArgument() {
            return this.getRuleContexts((Class<? extends FunctionArgumentContext>)FunctionArgumentContext.class);
        }
        
        public FunctionArgumentContext functionArgument(final int i) {
            return this.getRuleContext((Class<? extends FunctionArgumentContext>)FunctionArgumentContext.class, i);
        }
        
        public List<TerminalNode> COMMA() {
            return this.getTokens(22);
        }
        
        public TerminalNode COMMA(final int i) {
            return this.getToken(22, i);
        }
        
        public FunctionArgumentsContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 6;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterFunctionArguments(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitFunctionArguments(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitFunctionArguments(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class FunctionArgumentContext extends ParserRuleContext
    {
        public ExpressionContext expression() {
            return this.getRuleContext((Class<? extends ExpressionContext>)ExpressionContext.class, 0);
        }
        
        public LiteralContext literal() {
            return this.getRuleContext((Class<? extends LiteralContext>)LiteralContext.class, 0);
        }
        
        public FunctionArgumentContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 7;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterFunctionArgument(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitFunctionArgument(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitFunctionArgument(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class LiteralContext extends ParserRuleContext
    {
        public TerminalNode STRING_LITERAL() {
            return this.getToken(11, 0);
        }
        
        public TerminalNode INTEGER_LITERAL() {
            return this.getToken(2, 0);
        }
        
        public TerminalNode LONG_LITERAL() {
            return this.getToken(3, 0);
        }
        
        public TerminalNode BIG_INTEGER_LITERAL() {
            return this.getToken(4, 0);
        }
        
        public TerminalNode FLOAT_LITERAL() {
            return this.getToken(7, 0);
        }
        
        public TerminalNode DOUBLE_LITERAL() {
            return this.getToken(8, 0);
        }
        
        public TerminalNode BIG_DECIMAL_LITERAL() {
            return this.getToken(9, 0);
        }
        
        public TerminalNode HEX_LITERAL() {
            return this.getToken(5, 0);
        }
        
        public LiteralContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 8;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterLiteral(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitLiteral(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitLiteral(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class CollationSpecificationContext extends ParserRuleContext
    {
        public TerminalNode COLLATE() {
            return this.getToken(12, 0);
        }
        
        public IdentifierContext identifier() {
            return this.getRuleContext((Class<? extends IdentifierContext>)IdentifierContext.class, 0);
        }
        
        public CollationSpecificationContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 9;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterCollationSpecification(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitCollationSpecification(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitCollationSpecification(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class DirectionContext extends ParserRuleContext
    {
        public TerminalNode ASC() {
            return this.getToken(16, 0);
        }
        
        public TerminalNode DESC() {
            return this.getToken(17, 0);
        }
        
        public DirectionContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 10;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterDirection(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitDirection(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitDirection(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class NullsPrecedenceContext extends ParserRuleContext
    {
        public TerminalNode NULLS() {
            return this.getToken(13, 0);
        }
        
        public TerminalNode FIRST() {
            return this.getToken(14, 0);
        }
        
        public TerminalNode LAST() {
            return this.getToken(15, 0);
        }
        
        public NullsPrecedenceContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 11;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterNullsPrecedence(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitNullsPrecedence(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitNullsPrecedence(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class IdentifierContext extends ParserRuleContext
    {
        public TerminalNode IDENTIFIER() {
            return this.getToken(18, 0);
        }
        
        public TerminalNode QUOTED_IDENTIFIER() {
            return this.getToken(19, 0);
        }
        
        public TerminalNode FIRST() {
            return this.getToken(14, 0);
        }
        
        public TerminalNode LAST() {
            return this.getToken(15, 0);
        }
        
        public TerminalNode ASC() {
            return this.getToken(16, 0);
        }
        
        public TerminalNode DESC() {
            return this.getToken(17, 0);
        }
        
        public TerminalNode COLLATE() {
            return this.getToken(12, 0);
        }
        
        public IdentifierContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 12;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterIdentifier(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitIdentifier(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitIdentifier(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
    
    public static class DotIdentifierContext extends ParserRuleContext
    {
        public List<IdentifierContext> identifier() {
            return this.getRuleContexts((Class<? extends IdentifierContext>)IdentifierContext.class);
        }
        
        public IdentifierContext identifier(final int i) {
            return this.getRuleContext((Class<? extends IdentifierContext>)IdentifierContext.class, i);
        }
        
        public List<TerminalNode> DOT() {
            return this.getTokens(23);
        }
        
        public TerminalNode DOT(final int i) {
            return this.getToken(23, i);
        }
        
        public DotIdentifierContext(final ParserRuleContext parent, final int invokingState) {
            super(parent, invokingState);
        }
        
        @Override
        public int getRuleIndex() {
            return 13;
        }
        
        @Override
        public void enterRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).enterDotIdentifier(this);
            }
        }
        
        @Override
        public void exitRule(final ParseTreeListener listener) {
            if (listener instanceof OrderingParserListener) {
                ((OrderingParserListener)listener).exitDotIdentifier(this);
            }
        }
        
        @Override
        public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
            if (visitor instanceof OrderingParserVisitor) {
                return ((OrderingParserVisitor)visitor).visitDotIdentifier(this);
            }
            return (T)visitor.visitChildren(this);
        }
    }
}
