// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractStatement;

public class SelectStatement extends AbstractStatement implements SqlAstNode, Expression, DomainResultProducer
{
    private final QueryPart queryPart;
    private final List<DomainResult<?>> domainResults;
    
    public SelectStatement(final QueryPart queryPart) {
        this(queryPart, Collections.emptyList());
    }
    
    public SelectStatement(final QueryPart queryPart, final List<DomainResult<?>> domainResults) {
        this(null, queryPart, domainResults);
    }
    
    public SelectStatement(final CteContainer cteContainer, final QueryPart queryPart, final List<DomainResult<?>> domainResults) {
        super(cteContainer);
        this.queryPart = queryPart;
        this.domainResults = domainResults;
    }
    
    public QuerySpec getQuerySpec() {
        return this.queryPart.getFirstQuerySpec();
    }
    
    public QueryPart getQueryPart() {
        return this.queryPart;
    }
    
    public List<DomainResult<?>> getDomainResultDescriptors() {
        return this.domainResults;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitSelectStatement(this);
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SelectClause selectClause = this.queryPart.getFirstQuerySpec().getSelectClause();
        final TypeConfiguration typeConfiguration = creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration();
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        if (selectClause.getSqlSelections().size() == 1) {
            final SqlSelection first = selectClause.getSqlSelections().get(0);
            final JdbcMapping jdbcMapping = first.getExpressionType().getSingleJdbcMapping();
            final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(this, jdbcMapping.getJdbcJavaType(), null, typeConfiguration);
            return new BasicResult(sqlSelection.getValuesArrayPosition(), resultVariable, jdbcMapping);
        }
        throw new UnsupportedOperationException("Domain result for non-scalar subquery shouldn't be created");
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        final SelectClause selectClause = this.queryPart.getFirstQuerySpec().getSelectClause();
        final TypeConfiguration typeConfiguration = creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration();
        for (final SqlSelection sqlSelection : selectClause.getSqlSelections()) {
            sqlSelection.getExpressionType().forEachJdbcType((index, jdbcMapping) -> creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(this, jdbcMapping.getJdbcJavaType(), null, typeConfiguration));
        }
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        final SelectClause selectClause = this.queryPart.getFirstQuerySpec().getSelectClause();
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        switch (sqlSelections.size()) {
            case 1: {
                return sqlSelections.get(0).getExpressionType();
            }
            default: {
                return null;
            }
        }
    }
}
