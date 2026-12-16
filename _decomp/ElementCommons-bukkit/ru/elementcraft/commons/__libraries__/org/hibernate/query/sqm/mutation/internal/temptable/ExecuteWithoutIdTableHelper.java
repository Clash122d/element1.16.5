// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public final class ExecuteWithoutIdTableHelper
{
    private ExecuteWithoutIdTableHelper() {
    }
    
    public static QuerySpec createIdMatchingSubQuerySpec(final NavigablePath navigablePath, final TableReference rootTableReference, final Predicate predicate, final EntityPersister rootEntityPersister, final SqlExpressionResolver sqlExpressionResolver, final SessionFactoryImplementor sessionFactory) {
        final QuerySpec matchingIdSelect = new QuerySpec(false, 1);
        final StandardTableGroup matchingIdSelectTableGroup = new StandardTableGroup(true, navigablePath, rootEntityPersister, rootTableReference.getIdentificationVariable(), rootTableReference, null, sessionFactory);
        matchingIdSelect.getFromClause().addRoot(matchingIdSelectTableGroup);
        rootEntityPersister.getIdentifierMapping().forEachSelectable((columnIndex, selection) -> {
            final ColumnReference columnReference = (ColumnReference)sqlExpressionResolver.resolveSqlExpression(rootTableReference, selection);
            final SqlSelection sqlSelection = new SqlSelectionImpl(columnReference);
            matchingIdSelect.getSelectClause().addSqlSelection(sqlSelection);
            return;
        });
        matchingIdSelect.applyPredicate(predicate);
        return matchingIdSelect;
    }
}
