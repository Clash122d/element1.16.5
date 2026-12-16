// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmTruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexedCollectionAccessPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmNamedParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmPositionalParameter;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmExpressibleAccessor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.BaseSemanticQueryWalker;

public class ParameterCollector extends BaseSemanticQueryWalker
{
    private Set<SqmParameter<?>> parameterExpressions;
    private final Consumer<SqmParameter<?>> consumer;
    private SqmExpressibleAccessor<?> inferenceBasis;
    
    public static Set<SqmParameter<?>> collectParameters(final SqmStatement<?> statement) {
        return collectParameters(statement, parameter -> {});
    }
    
    public static Set<SqmParameter<?>> collectParameters(final SqmStatement<?> statement, final Consumer<SqmParameter<?>> consumer) {
        final ParameterCollector collector = new ParameterCollector(consumer);
        statement.accept((SemanticQueryWalker<Object>)collector);
        return (collector.parameterExpressions == null) ? Collections.emptySet() : collector.parameterExpressions;
    }
    
    private ParameterCollector(final Consumer<SqmParameter<?>> consumer) {
        this.consumer = consumer;
    }
    
    @Override
    public Object visitPositionalParameterExpression(final SqmPositionalParameter<?> expression) {
        return this.visitParameter(expression);
    }
    
    @Override
    public Object visitNamedParameterExpression(final SqmNamedParameter<?> expression) {
        return this.visitParameter(expression);
    }
    
    @Override
    public SqmJpaCriteriaParameterWrapper<?> visitJpaCriteriaParameter(final JpaCriteriaParameter<?> expression) {
        return this.visitParameter((SqmJpaCriteriaParameterWrapper<?>)new SqmJpaCriteriaParameterWrapper<Object>(this.getInferredParameterType(expression), expression, expression.nodeBuilder()));
    }
    
    @Override
    public Object visitFunction(final SqmFunction<?> sqmFunction) {
        final SqmExpressibleAccessor<?> current = this.inferenceBasis;
        this.inferenceBasis = null;
        super.visitFunction(sqmFunction);
        this.inferenceBasis = current;
        return sqmFunction;
    }
    
    private <T> BindableType<T> getInferredParameterType(final JpaCriteriaParameter<?> expression) {
        BindableType<?> parameterType = null;
        if (this.inferenceBasis != null) {
            final SqmExpressible<?> expressible = this.inferenceBasis.getExpressible();
            if (expressible != null) {
                parameterType = expressible;
            }
        }
        if (parameterType == null) {
            parameterType = expression.getHibernateType();
        }
        return (BindableType<T>)parameterType;
    }
    
    private <T extends SqmParameter<?>> T visitParameter(final T param) {
        if (this.parameterExpressions == null) {
            this.parameterExpressions = new HashSet<SqmParameter<?>>();
        }
        this.parameterExpressions.add(param);
        this.consumer.accept(param);
        return param;
    }
    
    private <T> SqmJpaCriteriaParameterWrapper<T> visitParameter(final SqmJpaCriteriaParameterWrapper<T> param) {
        if (this.parameterExpressions == null) {
            this.parameterExpressions = new HashSet<SqmParameter<?>>();
        }
        this.parameterExpressions.add(param.getJpaCriteriaParameter());
        this.consumer.accept(param);
        return param;
    }
    
    private <T> void withTypeInference(final SqmExpressibleAccessor<T> inferenceBasis, final SqmVisitableNode sqmVisitableNode) {
        final SqmExpressibleAccessor<?> original = this.inferenceBasis;
        this.inferenceBasis = inferenceBasis;
        try {
            sqmVisitableNode.accept((SemanticQueryWalker<Object>)this);
        }
        finally {
            this.inferenceBasis = original;
        }
    }
    
    @Override
    public Object visitSimpleCaseExpression(final SqmCaseSimple<?, ?> expression) {
        final SqmExpressibleAccessor<?> inferenceSupplier = this.inferenceBasis;
        this.withTypeInference(() -> {
            expression.getWhenFragments().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final SqmCaseSimple.WhenFragment<?, ?> whenFragment2 = iterator2.next();
                final SqmExpressible<?> resolved2 = whenFragment2.getCheckValue().getExpressible();
                if (resolved2 != null) {
                    return (SqmExpressible<Object>)resolved2;
                }
            }
            return null;
        }, expression.getFixture());
        SqmExpressibleAccessor<?> resolved = this.toExpressibleAccessor((SqmExpression<?>)expression);
        for (final SqmCaseSimple.WhenFragment<?, ?> whenFragment : expression.getWhenFragments()) {
            this.withTypeInference(expression.getFixture(), whenFragment.getCheckValue());
            this.withTypeInference(getInferenceBasis(inferenceSupplier, resolved), whenFragment.getResult());
            resolved = this.highestPrecedence(resolved, whenFragment.getResult());
        }
        if (expression.getOtherwise() != null) {
            this.withTypeInference(getInferenceBasis(inferenceSupplier, resolved), expression.getOtherwise());
        }
        return expression;
    }
    
    @Override
    public Object visitSearchedCaseExpression(final SqmCaseSearched<?> expression) {
        final SqmExpressibleAccessor<?> inferenceSupplier = this.inferenceBasis;
        SqmExpressibleAccessor<?> resolved = this.toExpressibleAccessor(expression);
        for (final SqmCaseSearched.WhenFragment<?> whenFragment : expression.getWhenFragments()) {
            this.withTypeInference((SqmExpressibleAccessor<Object>)null, whenFragment.getPredicate());
            this.withTypeInference(getInferenceBasis(inferenceSupplier, resolved), whenFragment.getResult());
            resolved = this.highestPrecedence(resolved, whenFragment.getResult());
        }
        if (expression.getOtherwise() != null) {
            this.withTypeInference(getInferenceBasis(inferenceSupplier, resolved), expression.getOtherwise());
        }
        return expression;
    }
    
    private static SqmExpressibleAccessor<?> getInferenceBasis(final SqmExpressibleAccessor<?> inferenceSupplier, final SqmExpressibleAccessor<?> resolved) {
        return (inferenceSupplier == null) ? resolved : inferenceSupplier;
    }
    
    private SqmExpressibleAccessor<?> highestPrecedence(final SqmExpressibleAccessor<?> type1, final SqmExpressibleAccessor<?> type2) {
        if (type1 == null) {
            return type2;
        }
        if (type2 == null) {
            return type1;
        }
        if (type1.getExpressible() != null) {
            return type1;
        }
        if (type2.getExpressible() != null) {
            return type2;
        }
        return type1;
    }
    
    private <T> SqmExpressibleAccessor<T> toExpressibleAccessor(final SqmExpression<T> expression) {
        final SqmExpressible<T> expressible = expression.getExpressible();
        return (expressible == null) ? null : (() -> expressible);
    }
    
    @Override
    public Object visitIndexedPluralAccessPath(final SqmIndexedCollectionAccessPath<?> path) {
        path.getLhs().accept((SemanticQueryWalker<Object>)this);
        this.withTypeInference(path.getPluralAttribute().getIndexPathSource(), path.getSelectorExpression());
        return path;
    }
    
    @Override
    public Object visitIsEmptyPredicate(final SqmEmptinessPredicate predicate) {
        final SqmExpressibleAccessor<?> original = this.inferenceBasis;
        this.inferenceBasis = null;
        super.visitIsEmptyPredicate(predicate);
        this.inferenceBasis = original;
        return predicate;
    }
    
    @Override
    public Object visitIsNullPredicate(final SqmNullnessPredicate predicate) {
        final SqmExpressibleAccessor<?> original = this.inferenceBasis;
        this.inferenceBasis = null;
        super.visitIsNullPredicate(predicate);
        this.inferenceBasis = original;
        return predicate;
    }
    
    @Override
    public Object visitIsTruePredicate(final SqmTruthnessPredicate predicate) {
        final SqmExpressibleAccessor<?> original = this.inferenceBasis;
        this.inferenceBasis = null;
        super.visitIsTruePredicate(predicate);
        this.inferenceBasis = original;
        return predicate;
    }
    
    @Override
    public Object visitComparisonPredicate(final SqmComparisonPredicate predicate) {
        this.withTypeInference(predicate.getRightHandExpression(), predicate.getLeftHandExpression());
        this.withTypeInference(predicate.getLeftHandExpression(), predicate.getRightHandExpression());
        return predicate;
    }
    
    @Override
    public Object visitBetweenPredicate(final SqmBetweenPredicate predicate) {
        this.withTypeInference(predicate.getLowerBound(), predicate.getExpression());
        this.withTypeInference(predicate.getExpression(), predicate.getLowerBound());
        this.withTypeInference(predicate.getExpression(), predicate.getUpperBound());
        return predicate;
    }
    
    @Override
    public Object visitLikePredicate(final SqmLikePredicate predicate) {
        this.withTypeInference(predicate.getPattern(), predicate.getMatchExpression());
        this.withTypeInference(predicate.getMatchExpression(), predicate.getPattern());
        if (predicate.getEscapeCharacter() != null) {
            this.withTypeInference(predicate.getMatchExpression(), predicate.getEscapeCharacter());
        }
        return predicate;
    }
    
    @Override
    public Object visitMemberOfPredicate(final SqmMemberOfPredicate predicate) {
        this.withTypeInference(predicate.getPluralPath(), predicate.getLeftHandExpression());
        predicate.getPluralPath().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitInListPredicate(final SqmInListPredicate<?> predicate) {
        final SqmExpression<?> firstListElement = predicate.getListExpressions().isEmpty() ? null : ((SqmExpression)predicate.getListExpressions().get(0));
        this.withTypeInference(firstListElement, predicate.getTestExpression());
        for (final SqmExpression<?> expression : predicate.getListExpressions()) {
            this.withTypeInference(predicate.getTestExpression(), expression);
        }
        return predicate;
    }
    
    @Override
    public Object visitInSubQueryPredicate(final SqmInSubQueryPredicate<?> predicate) {
        this.withTypeInference(predicate.getSubQueryExpression(), predicate.getTestExpression());
        this.withTypeInference(predicate.getTestExpression(), predicate.getSubQueryExpression());
        return predicate;
    }
}
