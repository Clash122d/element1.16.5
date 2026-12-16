// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ParsingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.QuotingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering.OrderingParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.TranslationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering.OrderingParserBaseVisitor;

public class ParseTreeVisitor extends OrderingParserBaseVisitor<Object>
{
    private final PathConsumer pathConsumer;
    private final TranslationContext translationContext;
    
    public ParseTreeVisitor(final PluralAttributeMapping pluralAttributeMapping, final TranslationContext translationContext) {
        this.pathConsumer = new PathConsumer(pluralAttributeMapping, translationContext);
        this.translationContext = translationContext;
    }
    
    @Override
    public List<OrderingSpecification> visitOrderByFragment(final OrderingParser.OrderByFragmentContext ctx) {
        final int size = ctx.getChildCount();
        final int specificationCount = size + 1 >> 1;
        if (specificationCount == 1) {
            return Collections.singletonList(this.visitSortSpecification((OrderingParser.SortSpecificationContext)ctx.getChild(0)));
        }
        final List<OrderingSpecification> specifications = new ArrayList<OrderingSpecification>(specificationCount);
        for (int i = 0; i < size; i += 2) {
            specifications.add(this.visitSortSpecification((OrderingParser.SortSpecificationContext)ctx.getChild(i)));
        }
        return specifications;
    }
    
    @Override
    public OrderingSpecification visitSortSpecification(final OrderingParser.SortSpecificationContext parsedSpec) {
        assert parsedSpec != null;
        assert parsedSpec.expression() != null;
        final OrderingExpression orderingExpression = parsedSpec.getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends OrderingExpression>)this);
        if (this.translationContext.getJpaCompliance().isJpaOrderByMappingComplianceEnabled() && !(orderingExpression instanceof DomainPath)) {
            throw new OrderByComplianceViolation(String.format(Locale.ROOT, "@OrderBy expression (%s) is not a domain-model reference, which violates the Jakarta Persistence specification - %s", parsedSpec.expression().getText(), orderingExpression.toDescriptiveText()));
        }
        final OrderingSpecification result = new OrderingSpecification(orderingExpression, parsedSpec.getChild(0).getText());
        int i = 1;
        if (parsedSpec.getChildCount() > i) {
            final ParseTree parseTree = parsedSpec.getChild(i);
            if (parseTree instanceof OrderingParser.CollationSpecificationContext) {
                result.setCollation(parseTree.getChild(1).getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends String>)this));
                ++i;
            }
        }
        if (parsedSpec.getChildCount() > i) {
            final ParseTree parseTree = parsedSpec.getChild(i);
            if (parseTree instanceof OrderingParser.DirectionContext) {
                final OrderingParser.DirectionContext directionCtx = (OrderingParser.DirectionContext)parseTree;
                if (((TerminalNode)directionCtx.getChild(0)).getSymbol().getType() == 16) {
                    result.setSortOrder(SortDirection.ASCENDING);
                }
                else {
                    result.setSortOrder(SortDirection.DESCENDING);
                }
                ++i;
            }
        }
        if (parsedSpec.getChildCount() > i) {
            final ParseTree parseTree = parsedSpec.getChild(i);
            if (parseTree instanceof OrderingParser.NullsPrecedenceContext) {
                final OrderingParser.NullsPrecedenceContext nullsCtx = (OrderingParser.NullsPrecedenceContext)parseTree;
                if (((TerminalNode)nullsCtx.getChild(1)).getSymbol().getType() == 14) {
                    result.setNullPrecedence(NullPrecedence.FIRST);
                }
                else {
                    result.setNullPrecedence(NullPrecedence.LAST);
                }
            }
        }
        return result;
    }
    
    @Override
    public OrderingExpression visitFunctionExpression(final OrderingParser.FunctionExpressionContext ctx) {
        return this.visitFunction((OrderingParser.FunctionContext)ctx.getChild(0));
    }
    
    @Override
    public OrderingExpression visitIdentifierExpression(final OrderingParser.IdentifierExpressionContext ctx) {
        return this.visitIdentifier((OrderingParser.IdentifierContext)ctx.getChild(0));
    }
    
    @Override
    public OrderingExpression visitDotIdentifierExpression(final OrderingParser.DotIdentifierExpressionContext ctx) {
        return this.visitDotIdentifier((OrderingParser.DotIdentifierContext)ctx.getChild(0));
    }
    
    @Override
    public OrderingExpression visitDotIdentifier(final OrderingParser.DotIdentifierContext ctx) {
        final int size = ctx.getChildCount();
        final int end = size - 1;
        String partName = ctx.getChild(0).getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends String>)this);
        this.pathConsumer.consumeIdentifier(partName, partName, true, false);
        for (int i = 2; i < end; i += 2) {
            partName = ctx.getChild(i).getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends String>)this);
            this.pathConsumer.consumeIdentifier(partName, partName, false, false);
        }
        partName = ctx.getChild(end).getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends String>)this);
        this.pathConsumer.consumeIdentifier(partName, partName, false, true);
        return (OrderingExpression)this.pathConsumer.getConsumedPart();
    }
    
    @Override
    public OrderingExpression visitIdentifier(final OrderingParser.IdentifierContext ctx) {
        final String unquotedIdentifier = ctx.getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends String>)this);
        final SqmFunctionDescriptor descriptor = this.translationContext.getFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(unquotedIdentifier);
        final String identifier = ctx.getChild(0).getText();
        if (descriptor == null || descriptor.alwaysIncludesParentheses() || !unquotedIdentifier.equals(identifier)) {
            this.pathConsumer.consumeIdentifier(unquotedIdentifier, identifier, true, true);
            return (OrderingExpression)this.pathConsumer.getConsumedPart();
        }
        return new SelfRenderingOrderingExpression(unquotedIdentifier);
    }
    
    @Override
    public FunctionExpression visitFunction(final OrderingParser.FunctionContext ctx) {
        final ParseTree functionCtx = ctx.getChild(0);
        final OrderingParser.FunctionArgumentsContext argumentsCtx = (OrderingParser.FunctionArgumentsContext)functionCtx.getChild(1);
        final int size = argumentsCtx.getChildCount();
        final int expressionsCount = size - 1 >> 1;
        final FunctionExpression function = new FunctionExpression(functionCtx.getChild(0).getText(), expressionsCount);
        for (int i = 1; i < size; i += 2) {
            function.addArgument(argumentsCtx.getChild(i).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends OrderingExpression>)this));
        }
        return function;
    }
    
    @Override
    public OrderingExpression visitFunctionArgument(final OrderingParser.FunctionArgumentContext ctx) {
        return ctx.getChild(0).accept((ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor<? extends OrderingExpression>)this);
    }
    
    @Override
    public OrderingExpression visitLiteral(final OrderingParser.LiteralContext ctx) {
        return new SelfRenderingOrderingExpression(ctx.getText());
    }
    
    @Override
    public String visitCollationSpecification(final OrderingParser.CollationSpecificationContext ctx) {
        throw new IllegalStateException("Unexpected call to #visitCollationSpecification");
    }
    
    @Override
    public Object visitTerminal(final TerminalNode node) {
        if (node.getSymbol().getType() == -1) {
            return null;
        }
        switch (node.getSymbol().getType()) {
            case 18: {
                return node.getText();
            }
            case 19: {
                return QuotingHelper.unquoteIdentifier(node.getText());
            }
            default: {
                throw new ParsingException("Unexpected terminal node [" + node.getText());
            }
        }
    }
}
