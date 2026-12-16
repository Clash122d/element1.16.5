// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.InputMismatchException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.NoViableAltException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CommonToken;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlLexer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ParsingException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.ParseCancellationException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.DefaultErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.BailErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.PredictionMode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ParserATNSimulator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ATNConfigSet;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.dfa.DFA;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Parser;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SyntaxException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.RecognitionException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Recognizer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.InterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.EntityTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownEntityException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TerminalPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.PathElementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmTreePrinter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlTranslator;

public class StandardHqlTranslator implements HqlTranslator
{
    private final SqmCreationContext sqmCreationContext;
    private final SqmCreationOptions sqmCreationOptions;
    
    public StandardHqlTranslator(final SqmCreationContext sqmCreationContext, final SqmCreationOptions sqmCreationOptions) {
        this.sqmCreationContext = sqmCreationContext;
        this.sqmCreationOptions = sqmCreationOptions;
    }
    
    @Override
    public <R> SqmStatement<R> translate(final String query, final Class<R> expectedResultType) {
        HqlLogging.QUERY_LOGGER.debugf("HQL : %s", query);
        final HqlParser.StatementContext hqlParseTree = this.parseHql(query);
        try {
            final SqmStatement<R> sqmStatement = SemanticQueryBuilder.buildSemanticModel(hqlParseTree, expectedResultType, this.sqmCreationOptions, this.sqmCreationContext, query);
            SqmTreePrinter.logTree(sqmStatement);
            return sqmStatement;
        }
        catch (final QueryException e) {
            throw e;
        }
        catch (final PathElementException | TerminalPathException e2) {
            throw new UnknownPathException(e2.getMessage(), query, e2);
        }
        catch (final EntityTypeException e3) {
            throw new UnknownEntityException(e3.getMessage(), e3.getReference(), e3);
        }
        catch (final Exception e4) {
            throw new InterpretationException(query, e4);
        }
    }
    
    private HqlParser.StatementContext parseHql(final String hql) {
        final HqlLexer hqlLexer = HqlParseTreeBuilder.INSTANCE.buildHqlLexer(hql);
        final HqlParser hqlParser = HqlParseTreeBuilder.INSTANCE.buildHqlParser(hql, hqlLexer);
        final ANTLRErrorListener errorListener = new ANTLRErrorListener() {
            @Override
            public void syntaxError(final Recognizer<?, ?> recognizer, final Object offendingSymbol, final int line, final int charPositionInLine, final String msg, final RecognitionException e) {
                throw new SyntaxException(StandardHqlTranslator.prettifyAntlrError(offendingSymbol, line, charPositionInLine, msg, e, hql, true), hql);
            }
            
            @Override
            public void reportAmbiguity(final Parser recognizer, final DFA dfa, final int startIndex, final int stopIndex, final boolean exact, final BitSet ambigAlts, final ATNConfigSet configs) {
            }
            
            @Override
            public void reportAttemptingFullContext(final Parser recognizer, final DFA dfa, final int startIndex, final int stopIndex, final BitSet conflictingAlts, final ATNConfigSet configs) {
            }
            
            @Override
            public void reportContextSensitivity(final Parser recognizer, final DFA dfa, final int startIndex, final int stopIndex, final int prediction, final ATNConfigSet configs) {
            }
        };
        hqlLexer.addErrorListener(errorListener);
        ((Recognizer<Symbol, ParserATNSimulator>)hqlParser).getInterpreter().setPredictionMode(PredictionMode.SLL);
        hqlParser.removeErrorListeners();
        hqlParser.addErrorListener(errorListener);
        hqlParser.setErrorHandler(new BailErrorStrategy());
        try {
            return hqlParser.statement();
        }
        catch (final ParseCancellationException e) {
            hqlLexer.reset();
            hqlParser.reset();
            ((Recognizer<Symbol, ParserATNSimulator>)hqlParser).getInterpreter().setPredictionMode(PredictionMode.LL);
            hqlParser.setErrorHandler(new DefaultErrorStrategy());
            return hqlParser.statement();
        }
        catch (final ParsingException ex) {
            throw new QueryException("Failed to interpret HQL syntax [" + ex.getMessage(), hql, (Exception)ex);
        }
    }
    
    public static String prettifyAntlrError(final Object offendingSymbol, final int line, final int charPositionInLine, final String message, final RecognitionException e, final String hql, final boolean includeLocation) {
        String errorText = "";
        if (includeLocation) {
            errorText = errorText + "At " + line + ":" + charPositionInLine;
            if (offendingSymbol instanceof CommonToken) {
                final String token = ((CommonToken)offendingSymbol).getText();
                if (token != null && !token.isEmpty()) {
                    errorText = errorText + " and token '" + token;
                }
            }
            errorText += ", ";
        }
        if (e instanceof NoViableAltException) {
            errorText += message.substring(0, message.indexOf(39));
            if (hql.isEmpty()) {
                errorText += "'*' (empty query string)";
            }
            else {
                final String lineText = hql.lines().collect((Collector<? super String, ?, List<? super String>>)Collectors.toList()).get(line - 1);
                final String text = lineText.substring(0, charPositionInLine) + "*" + lineText.substring(charPositionInLine);
                errorText = errorText + "'" + text;
            }
        }
        else if (e instanceof InputMismatchException) {
            errorText += message.substring(0, message.length() - 1).replace(" expecting {", ", expecting one of the following tokens: ");
        }
        else {
            errorText += message;
        }
        return errorText;
    }
}
