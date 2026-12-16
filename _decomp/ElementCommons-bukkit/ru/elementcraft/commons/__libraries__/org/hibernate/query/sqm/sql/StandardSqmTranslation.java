// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public class StandardSqmTranslation<T extends Statement> implements SqmTranslation<T>
{
    private final T sqlAst;
    private final Map<SqmParameter<?>, List<List<JdbcParameter>>> jdbcParamMap;
    private final Map<SqmParameter<?>, MappingModelExpressible<?>> parameterMappingModelTypeMap;
    private final SqlExpressionResolver sqlExpressionResolver;
    private final FromClauseAccess fromClauseAccess;
    
    public StandardSqmTranslation(final T sqlAst, final Map<SqmParameter<?>, List<List<JdbcParameter>>> jdbcParamMap, final Map<SqmParameter<?>, MappingModelExpressible<?>> parameterMappingModelTypeMap, final SqlExpressionResolver sqlExpressionResolver, final FromClauseAccess fromClauseAccess) {
        this.sqlAst = sqlAst;
        this.jdbcParamMap = jdbcParamMap;
        this.parameterMappingModelTypeMap = parameterMappingModelTypeMap;
        this.sqlExpressionResolver = sqlExpressionResolver;
        this.fromClauseAccess = fromClauseAccess;
    }
    
    @Override
    public T getSqlAst() {
        return this.sqlAst;
    }
    
    @Override
    public Map<SqmParameter<?>, List<List<JdbcParameter>>> getJdbcParamsBySqmParam() {
        return this.jdbcParamMap;
    }
    
    @Override
    public Map<SqmParameter<?>, MappingModelExpressible<?>> getSqmParameterMappingModelTypeResolutions() {
        return this.parameterMappingModelTypeMap;
    }
    
    @Override
    public SqlExpressionResolver getSqlExpressionResolver() {
        return this.sqlExpressionResolver;
    }
    
    @Override
    public FromClauseAccess getFromClauseAccess() {
        return this.fromClauseAccess;
    }
}
