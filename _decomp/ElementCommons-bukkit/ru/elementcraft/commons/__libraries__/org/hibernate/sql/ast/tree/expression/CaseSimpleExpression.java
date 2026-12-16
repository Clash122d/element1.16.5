// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class CaseSimpleExpression implements Expression, DomainResultProducer
{
    private final MappingModelExpressible type;
    private final Expression fixture;
    private List<WhenFragment> whenFragments;
    private Expression otherwise;
    
    public CaseSimpleExpression(final MappingModelExpressible type, final Expression fixture) {
        this.whenFragments = new ArrayList<WhenFragment>();
        this.type = type;
        this.fixture = fixture;
    }
    
    public CaseSimpleExpression(final MappingModelExpressible type, final Expression fixture, final List<WhenFragment> whenFragments, final Expression otherwise) {
        this.whenFragments = new ArrayList<WhenFragment>();
        this.type = type;
        this.fixture = fixture;
        this.whenFragments = whenFragments;
        this.otherwise = otherwise;
    }
    
    public Expression getFixture() {
        return this.fixture;
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this.type;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitCaseSimpleExpression(this);
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final JdbcMapping jdbcMapping = this.type.getSingleJdbcMapping();
        return new BasicResult(creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, jdbcMapping.getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration()).getValuesArrayPosition(), resultVariable, jdbcMapping);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        sqlExpressionResolver.resolveSqlSelection(this, this.type.getSingleJdbcMapping().getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    public List<WhenFragment> getWhenFragments() {
        return this.whenFragments;
    }
    
    public Expression getOtherwise() {
        return this.otherwise;
    }
    
    public void otherwise(final Expression otherwiseExpression) {
        this.otherwise = otherwiseExpression;
    }
    
    public void when(final Expression test, final Expression result) {
        this.whenFragments.add(new WhenFragment(test, result));
    }
    
    public static class WhenFragment implements Serializable
    {
        private final Expression checkValue;
        private final Expression result;
        
        public WhenFragment(final Expression checkValue, final Expression result) {
            this.checkValue = checkValue;
            this.result = result;
        }
        
        public Expression getCheckValue() {
            return this.checkValue;
        }
        
        public Expression getResult() {
            return this.result;
        }
    }
}
