// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.parse;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.InvalidGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.GraphParserLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph.GraphLanguageParser;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.TokenSource;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CommonTokenStream;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph.GraphLanguageLexer;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.CharStreams;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph.GraphLanguageParserBaseVisitor;

public class GraphParser extends GraphLanguageParserBaseVisitor
{
    private final SessionFactoryImplementor sessionFactory;
    private final Stack<GraphImplementor> graphStack;
    private final Stack<AttributeNodeImplementor> attributeNodeStack;
    private final Stack<SubGraphGenerator> graphSourceStack;
    
    public static void parseInto(final GraphImplementor<?> targetGraph, final String graphString, final SessionFactoryImplementor sessionFactory) {
        final GraphLanguageLexer lexer = new GraphLanguageLexer(CharStreams.fromString(graphString));
        final GraphLanguageParser parser = new GraphLanguageParser(new CommonTokenStream(lexer));
        final GraphParser visitor = new GraphParser(sessionFactory);
        visitor.graphStack.push(targetGraph);
        try {
            visitor.visitGraph(parser.graph());
        }
        finally {
            visitor.graphStack.pop();
            assert visitor.graphStack.isEmpty();
        }
    }
    
    public static void parseInto(final GraphImplementor<?> targetGraph, final CharSequence graphString, final SessionFactoryImplementor sessionFactory) {
        parseInto(targetGraph, graphString.toString(), sessionFactory);
    }
    
    public GraphParser(final SessionFactoryImplementor sessionFactory) {
        this.graphStack = new StandardStack<GraphImplementor>(GraphImplementor.class);
        this.attributeNodeStack = new StandardStack<AttributeNodeImplementor>(AttributeNodeImplementor.class);
        this.graphSourceStack = new StandardStack<SubGraphGenerator>(SubGraphGenerator.class);
        this.sessionFactory = sessionFactory;
    }
    
    @Override
    public AttributeNodeImplementor visitAttributeNode(final GraphLanguageParser.AttributeNodeContext ctx) {
        final String attributeName = ctx.attributePath().ATTR_NAME().getText();
        SubGraphGenerator subGraphCreator;
        if (ctx.attributePath().attributeQualifier() == null) {
            if (GraphParserLogging.PARSING_LOGGER.isDebugEnabled()) {
                GraphParserLogging.PARSING_LOGGER.debugf("%s Start attribute : %s", StringHelper.repeat(">>", this.attributeNodeStack.depth() + 1), attributeName);
            }
            subGraphCreator = PathQualifierType.VALUE.getSubGraphCreator();
        }
        else {
            final String qualifierName = ctx.attributePath().attributeQualifier().ATTR_NAME().getText();
            if (GraphParserLogging.PARSING_LOGGER.isDebugEnabled()) {
                GraphParserLogging.PARSING_LOGGER.debugf("%s Start qualified attribute : %s.%s", StringHelper.repeat(">>", this.attributeNodeStack.depth() + 1), attributeName, qualifierName);
            }
            final PathQualifierType pathQualifierType = this.resolvePathQualifier(qualifierName);
            subGraphCreator = pathQualifierType.getSubGraphCreator();
        }
        final AttributeNodeImplementor attributeNode = this.resolveAttributeNode(attributeName);
        if (ctx.subGraph() != null) {
            this.attributeNodeStack.push(attributeNode);
            this.graphSourceStack.push(subGraphCreator);
            try {
                this.visitSubGraph(ctx.subGraph());
            }
            finally {
                this.graphSourceStack.pop();
                this.attributeNodeStack.pop();
            }
        }
        if (GraphParserLogging.PARSING_LOGGER.isDebugEnabled()) {
            GraphParserLogging.PARSING_LOGGER.debugf("%s Finished attribute : %s", StringHelper.repeat("<<", this.attributeNodeStack.depth() + 1), attributeName);
        }
        return attributeNode;
    }
    
    private AttributeNodeImplementor resolveAttributeNode(final String attributeName) {
        final GraphImplementor<?> currentGraph = this.graphStack.getCurrent();
        assert currentGraph != null;
        final AttributeNodeImplementor attributeNode = currentGraph.addAttributeNode(attributeName);
        assert attributeNode != null;
        return attributeNode;
    }
    
    private PathQualifierType resolvePathQualifier(final String qualifier) {
        if ("key".equalsIgnoreCase(qualifier)) {
            return PathQualifierType.KEY;
        }
        if ("value".equalsIgnoreCase(qualifier)) {
            return PathQualifierType.VALUE;
        }
        throw new InvalidGraphException("Invalid path qualifier [" + qualifier + "] - expecting `key` or `value`");
    }
    
    @Override
    public SubGraphImplementor visitSubGraph(final GraphLanguageParser.SubGraphContext ctx) {
        final String subTypeName = (ctx.subType() == null) ? null : ctx.subType().getText();
        if (GraphParserLogging.PARSING_LOGGER.isDebugEnabled()) {
            GraphParserLogging.PARSING_LOGGER.debugf("%s Starting graph : %s", StringHelper.repeat(">>", this.attributeNodeStack.depth() + 2), subTypeName);
        }
        final AttributeNodeImplementor<?> attributeNode = this.attributeNodeStack.getCurrent();
        final SubGraphGenerator subGraphCreator = this.graphSourceStack.getCurrent();
        final SubGraphImplementor<?> subGraph = subGraphCreator.createSubGraph(attributeNode, subTypeName, this.sessionFactory);
        this.graphStack.push(subGraph);
        try {
            ctx.attributeList().accept((ParseTreeVisitor<?>)this);
        }
        finally {
            this.graphStack.pop();
        }
        if (GraphParserLogging.PARSING_LOGGER.isDebugEnabled()) {
            GraphParserLogging.PARSING_LOGGER.debugf("%s Finished graph : %s", StringHelper.repeat("<<", this.attributeNodeStack.depth() + 2), subGraph.getGraphedType().getTypeName());
        }
        return subGraph;
    }
}
