// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;

public interface SqmToSqlAstConverter extends SemanticQueryWalker<Object>, SqlAstCreationState
{
    Stack<Clause> getCurrentClauseStack();
    
    Stack<SqmQueryPart> getSqmQueryPartStack();
    
    default SqmQueryPart<?> getCurrentSqmQueryPart() {
        return this.getSqmQueryPartStack().getCurrent();
    }
    
    void registerQueryTransformer(final QueryTransformer p0);
    
    @Nullable
    SqlAstJoinType getCurrentlyProcessingJoinType();
    
    boolean isInTypeInference();
    
    MappingModelExpressible<?> resolveFunctionImpliedReturnType();
    
    MappingModelExpressible<?> determineValueMapping(final SqmExpression<?> p0);
    
    Object visitWithInferredType(final SqmVisitableNode p0, final Supplier<MappingModelExpressible<?>> p1);
    
    List<Expression> expandSelfRenderingFunctionMultiValueParameter(final SqmParameter<?> p0);
    
    Predicate visitNestedTopLevelPredicate(final SqmPredicate p0);
    
    default <S, M> M resolveMetadata(final S source, final Function<S, M> producer) {
        return producer.apply(source);
    }
}
