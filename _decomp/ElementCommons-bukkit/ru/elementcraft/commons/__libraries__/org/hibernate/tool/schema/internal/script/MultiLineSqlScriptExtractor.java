// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.script;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RecognitionException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Recognizer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.BaseErrorListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.ParseCancellationException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.DefaultErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ConsoleErrorListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.BailErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.PredictionMode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ParserATNSimulator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenSource;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CommonTokenStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql.SqlScriptLexer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStreams;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql.SqlScriptParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;

public class MultiLineSqlScriptExtractor implements SqlScriptCommandExtractor
{
    public static final String SHORT_NAME = "multi-line";
    public static final MultiLineSqlScriptExtractor INSTANCE;
    
    @Override
    public List<String> extractCommands(final Reader reader, final Dialect dialect) {
        try {
            final SqlScriptParser.ScriptContext scriptParseTree = buildScriptParseTree(reader);
            final SqlScriptVisitor visitor = new SqlScriptVisitor(dialect);
            return visitor.visitScript(scriptParseTree);
        }
        catch (final Exception e) {
            if (e instanceof SqlScriptException) {
                throw (SqlScriptException)e;
            }
            throw new SqlScriptException("Error during sql-script parsing.", e);
        }
    }
    
    private static SqlScriptParser.ScriptContext buildScriptParseTree(final Reader reader) throws IOException {
        final SqlScriptLexer lexer = new SqlScriptLexer(CharStreams.fromReader(reader));
        return buildScriptParseTree(lexer);
    }
    
    private static SqlScriptParser.ScriptContext buildScriptParseTree(final SqlScriptLexer lexer) {
        return buildScriptParseTree(lexer, new SqlScriptParser(new CommonTokenStream(lexer)));
    }
    
    private static SqlScriptParser.ScriptContext buildScriptParseTree(final SqlScriptLexer lexer, final SqlScriptParser parser) {
        ((Recognizer<Symbol, ParserATNSimulator>)parser).getInterpreter().setPredictionMode(PredictionMode.SLL);
        parser.removeErrorListeners();
        parser.setErrorHandler(new BailErrorStrategy());
        parser.addErrorListener(new VerboseListener());
        try {
            return parser.script();
        }
        catch (final ParseCancellationException e) {
            lexer.reset();
            parser.reset();
            ((Recognizer<Symbol, ParserATNSimulator>)parser).getInterpreter().setPredictionMode(PredictionMode.LL);
            parser.addErrorListener(ConsoleErrorListener.INSTANCE);
            parser.setErrorHandler(new DefaultErrorStrategy());
            return parser.script();
        }
    }
    
    static {
        INSTANCE = new MultiLineSqlScriptExtractor();
    }
    
    public static class VerboseListener extends BaseErrorListener
    {
        @Override
        public void syntaxError(final Recognizer<?, ?> recognizer, final Object offendingSymbol, final int line, final int charPositionInLine, final String msg, final RecognitionException e) {
            if (msg.contains("missing ';'")) {
                throw new SqlScriptException("Import script Sql statements must terminate with a ';' char");
            }
            super.syntaxError(recognizer, offendingSymbol, line, charPositionInLine, msg, e);
        }
    }
}
