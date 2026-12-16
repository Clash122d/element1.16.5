// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NullJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducerProvider;

public class JdbcValuesMappingProducerProviderStandard implements JdbcValuesMappingProducerProvider
{
    public static final JdbcValuesMappingProducerProviderStandard INSTANCE;
    
    @Override
    public JdbcValuesMappingProducer buildMappingProducer(final SelectStatement sqlAst, final SessionFactoryImplementor sessionFactory) {
        return new JdbcValuesMappingProducerStandard(getSelections(sqlAst), sqlAst.getDomainResultDescriptors());
    }
    
    private static List<SqlSelection> getSelections(final SelectStatement selectStatement) {
        if (selectStatement.getQueryPart() instanceof QueryGroup) {
            final QueryGroup queryGroup = (QueryGroup)selectStatement.getQueryPart();
            for (final QueryPart queryPart : queryGroup.getQueryParts()) {
                if (!(queryPart.getFirstQuerySpec().getSelectClause().getSqlSelections().get(0).getExpressionType().getSingleJdbcMapping().getJdbcType() instanceof NullJdbcType)) {
                    return queryPart.getFirstQuerySpec().getSelectClause().getSqlSelections();
                }
            }
        }
        return selectStatement.getQuerySpec().getSelectClause().getSqlSelections();
    }
    
    @Override
    public ResultSetMapping buildResultSetMapping(final String name, final boolean isDynamic, final SessionFactoryImplementor sessionFactory) {
        return new ResultSetMappingImpl(name, isDynamic);
    }
    
    static {
        INSTANCE = new JdbcValuesMappingProducerProviderStandard();
    }
}
