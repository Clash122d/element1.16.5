// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public class SybaseSqmToSqlAstConverter<T extends Statement> extends BaseSqmToSqlAstConverter<T>
{
    private boolean needsDummyTableGroup;
    
    public SybaseSqmToSqlAstConverter(final SqmStatement<?> statement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers fetchInfluencers, final SqlAstCreationContext creationContext, final boolean deduplicateSelectionItems) {
        super(creationContext, statement, queryOptions, fetchInfluencers, domainParameterXref, domainParameterBindings, deduplicateSelectionItems);
    }
    
    @Override
    public QuerySpec visitQuerySpec(final SqmQuerySpec<?> sqmQuerySpec) {
        final boolean needsDummy = this.needsDummyTableGroup;
        this.needsDummyTableGroup = false;
        try {
            final QuerySpec querySpec = super.visitQuerySpec(sqmQuerySpec);
            if (this.needsDummyTableGroup) {
                querySpec.getFromClause().addRoot(new StandardTableGroup(true, null, null, null, new NamedTableReference("(select 1)", "dummy_(x)"), null, this.getCreationContext().getSessionFactory()));
            }
            return querySpec;
        }
        finally {
            this.needsDummyTableGroup = needsDummy;
        }
    }
    
    @Override
    protected Expression resolveGroupOrOrderByExpression(final SqmExpression<?> groupByClauseExpression) {
        final Expression expression = super.resolveGroupOrOrderByExpression(groupByClauseExpression);
        if (expression instanceof Literal) {
            this.needsDummyTableGroup = true;
        }
        return expression;
    }
}
