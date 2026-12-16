// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Recognizer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.ParseCancellationException;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.DefaultErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ConsoleErrorListener;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ANTLRErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.BailErrorStrategy;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.PredictionMode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn.ParserATNSimulator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenSource;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.BufferedTokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering.OrderingLexer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStreams;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering.OrderingParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class OrderByFragmentTranslator
{
    private static final Logger LOG;
    
    public static OrderByFragment translate(final String fragment, final PluralAttributeMapping pluralAttributeMapping, final TranslationContext context) {
        if (OrderByFragmentTranslator.LOG.isTraceEnabled()) {
            OrderByFragmentTranslator.LOG.tracef("Beginning parsing of order-by fragment [%s] : %s", pluralAttributeMapping.getCollectionDescriptor().getRole(), fragment);
        }
        final OrderingParser.OrderByFragmentContext parseTree = buildParseTree(context, fragment);
        final ParseTreeVisitor visitor = new ParseTreeVisitor(pluralAttributeMapping, context);
        return new OrderByFragmentImpl(visitor.visitOrderByFragment(parseTree));
    }
    
    private static OrderingParser.OrderByFragmentContext buildParseTree(final TranslationContext context, final String fragment) {
        final OrderingLexer lexer = new OrderingLexer(CharStreams.fromString(fragment));
        final OrderingParser parser = new OrderingParser(new BufferedTokenStream(lexer));
        ((Recognizer<Symbol, ParserATNSimulator>)parser).getInterpreter().setPredictionMode(PredictionMode.SLL);
        parser.removeErrorListeners();
        parser.setErrorHandler(new BailErrorStrategy());
        try {
            return parser.orderByFragment();
        }
        catch (final ParseCancellationException e) {
            lexer.reset();
            parser.reset();
            ((Recognizer<Symbol, ParserATNSimulator>)parser).getInterpreter().setPredictionMode(PredictionMode.LL);
            parser.addErrorListener(ConsoleErrorListener.INSTANCE);
            parser.setErrorHandler(new DefaultErrorStrategy());
            return parser.orderByFragment();
        }
    }
    
    static {
        LOG = Logger.getLogger(OrderByFragmentTranslator.class.getName());
    }
}
