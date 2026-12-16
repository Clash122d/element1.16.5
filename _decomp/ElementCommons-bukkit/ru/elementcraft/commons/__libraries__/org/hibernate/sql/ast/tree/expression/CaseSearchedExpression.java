// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class CaseSearchedExpression implements Expression, DomainResultProducer
{
    private final BasicValuedMapping type;
    private List<WhenFragment> whenFragments;
    private Expression otherwise;
    
    public CaseSearchedExpression(final MappingModelExpressible type) {
        this.whenFragments = new ArrayList<WhenFragment>();
        this.type = (BasicValuedMapping)type;
    }
    
    public CaseSearchedExpression(final MappingModelExpressible type, final List<WhenFragment> whenFragments, final Expression otherwise) {
        this.whenFragments = new ArrayList<WhenFragment>();
        this.type = (BasicValuedMapping)type;
        this.whenFragments = whenFragments;
        this.otherwise = otherwise;
    }
    
    public List<WhenFragment> getWhenFragments() {
        return this.whenFragments;
    }
    
    public Expression getOtherwise() {
        return this.otherwise;
    }
    
    public void when(final Predicate predicate, final Expression result) {
        this.whenFragments.add(new WhenFragment(predicate, result));
    }
    
    public void otherwise(final Expression otherwiseExpression) {
        this.otherwise = otherwiseExpression;
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, this.type.getJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicResult(sqlSelection.getValuesArrayPosition(), resultVariable, this.type.getJdbcMapping());
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        sqlExpressionResolver.resolveSqlSelection(this, this.type.getJdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitCaseSearchedExpression(this);
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this.type;
    }
    
    public static class WhenFragment implements Serializable
    {
        private final Predicate predicate;
        private final Expression result;
        
        public WhenFragment(final Predicate predicate, final Expression result) {
            this.predicate = predicate;
            this.result = result;
        }
        
        public Predicate getPredicate() {
            return this.predicate;
        }
        
        public Expression getResult() {
            return this.result;
        }
    }
}
