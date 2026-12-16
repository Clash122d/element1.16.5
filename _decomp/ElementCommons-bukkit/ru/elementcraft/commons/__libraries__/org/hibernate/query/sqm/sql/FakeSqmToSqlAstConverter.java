// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.BaseSemanticQueryWalker;

public class FakeSqmToSqlAstConverter extends BaseSemanticQueryWalker implements SqmToSqlAstConverter
{
    private final SqlAstCreationState creationState;
    
    public FakeSqmToSqlAstConverter(final SqlAstCreationState creationState) {
        this.creationState = creationState;
    }
    
    @Override
    public SqlAstCreationContext getCreationContext() {
        return this.creationState.getCreationContext();
    }
    
    @Override
    public SqlAstProcessingState getCurrentProcessingState() {
        return this.creationState.getCurrentProcessingState();
    }
    
    @Override
    public SqlExpressionResolver getSqlExpressionResolver() {
        return this.creationState.getSqlExpressionResolver();
    }
    
    @Override
    public SqlAliasBaseGenerator getSqlAliasBaseGenerator() {
        return this.creationState.getSqlAliasBaseGenerator();
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return new LoadQueryInfluencers(this.getCreationContext().getSessionFactory());
    }
    
    @Override
    public boolean applyOnlyLoadByKeyFilters() {
        return false;
    }
    
    @Override
    public void registerLockMode(final String identificationVariable, final LockMode explicitLockMode) {
        this.creationState.registerLockMode(identificationVariable, explicitLockMode);
    }
    
    @Override
    public FromClauseAccess getFromClauseAccess() {
        return this.creationState.getFromClauseAccess();
    }
    
    @Override
    public Stack<Clause> getCurrentClauseStack() {
        return null;
    }
    
    @Override
    public Stack<SqmQueryPart> getSqmQueryPartStack() {
        return null;
    }
    
    @Override
    public SqmQueryPart<?> getCurrentSqmQueryPart() {
        return null;
    }
    
    @Override
    public void registerQueryTransformer(final QueryTransformer transformer) {
    }
    
    @Nullable
    @Override
    public SqlAstJoinType getCurrentlyProcessingJoinType() {
        return null;
    }
    
    @Override
    public boolean isInTypeInference() {
        return false;
    }
    
    @Override
    public MappingModelExpressible<?> resolveFunctionImpliedReturnType() {
        return null;
    }
    
    @Override
    public MappingModelExpressible<?> determineValueMapping(final SqmExpression<?> sqmExpression) {
        return null;
    }
    
    @Override
    public Object visitWithInferredType(final SqmVisitableNode node, final Supplier<MappingModelExpressible<?>> inferredTypeAccess) {
        return node.accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public List<Expression> expandSelfRenderingFunctionMultiValueParameter(final SqmParameter<?> sqmParameter) {
        return null;
    }
    
    @Override
    public Predicate visitNestedTopLevelPredicate(final SqmPredicate predicate) {
        return predicate.accept((SemanticQueryWalker<Predicate>)this);
    }
}
