// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public interface Predicate extends Expression, DomainResultProducer<Boolean>
{
    default Predicate combinePredicates(final Predicate p1, final Predicate p2) {
        return SqlAstTreeHelper.combinePredicates(p1, p2);
    }
    
    boolean isEmpty();
    
    default DomainResult<Boolean> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final JdbcMapping jdbcMapping = this.getExpressionType().getSingleJdbcMapping();
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(this, jdbcMapping.getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
        return new BasicResult<Boolean>(sqlSelection.getValuesArrayPosition(), resultVariable, jdbcMapping);
    }
    
    default void applySqlSelections(final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        sqlExpressionResolver.resolveSqlSelection(this, this.getExpressionType().getSingleJdbcMapping().getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
}
