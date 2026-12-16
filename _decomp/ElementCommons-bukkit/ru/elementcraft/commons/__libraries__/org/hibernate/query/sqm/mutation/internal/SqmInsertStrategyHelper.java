// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingWindowFunctionSqlAstExpression;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;

public final class SqmInsertStrategyHelper
{
    private SqmInsertStrategyHelper() {
    }
    
    public static Expression createRowNumberingExpression(final QuerySpec querySpec, final SessionFactoryImplementor sessionFactory) {
        final BasicType<Integer> resultType = sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(Integer.class);
        Expression functionExpression;
        List<SortSpecification> orderList;
        if (querySpec.getSelectClause().isDistinct()) {
            assert sessionFactory.getJdbcServices().getDialect().supportsWindowFunctions();
            functionExpression = new SelfRenderingWindowFunctionSqlAstExpression("dense_rank", (appender, args, returnType, walker) -> appender.appendSql("dense_rank()"), Collections.emptyList(), null, null, null, resultType, resultType);
            final List<SortSpecification> sortSpecifications = querySpec.getSortSpecifications();
            final List<SqlSelection> sqlSelections = querySpec.getSelectClause().getSqlSelections();
            if (sortSpecifications == null) {
                orderList = new ArrayList<SortSpecification>(sqlSelections.size());
            }
            else {
                orderList = new ArrayList<SortSpecification>(sortSpecifications.size() + sqlSelections.size());
                orderList.addAll(sortSpecifications);
            }
            for (final SqlSelection sqlSelection : sqlSelections) {
                if (containsSelectionExpression(orderList, sqlSelection)) {
                    continue;
                }
                orderList.add(new SortSpecification(sqlSelection.getExpression(), SortDirection.ASCENDING));
            }
        }
        else {
            functionExpression = new SelfRenderingWindowFunctionSqlAstExpression("row_number", (appender, args, returnType, walker) -> appender.appendSql("row_number()"), Collections.emptyList(), null, null, null, resultType, resultType);
            orderList = Collections.emptyList();
        }
        return new Over<Object>(functionExpression, Collections.emptyList(), orderList);
    }
    
    private static boolean containsSelectionExpression(final List<SortSpecification> orderList, final SqlSelection sqlSelection) {
        final Expression expression = sqlSelection.getExpression();
        for (final SortSpecification sortSpecification : orderList) {
            final Expression sortExpression = sortSpecification.getSortExpression();
            if (sortExpression == expression || (sortExpression instanceof SqlSelectionExpression && ((SqlSelectionExpression)sortExpression).getSelection() == sqlSelection)) {
                return true;
            }
        }
        return false;
    }
}
