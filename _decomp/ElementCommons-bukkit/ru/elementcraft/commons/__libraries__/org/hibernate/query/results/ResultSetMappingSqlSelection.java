// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;

public class ResultSetMappingSqlSelection implements SqlSelection, Expression, SqlExpressionAccess
{
    private final int valuesArrayPosition;
    private final BasicValuedMapping valueMapping;
    private final ValueExtractor valueExtractor;
    
    public ResultSetMappingSqlSelection(final int valuesArrayPosition, final BasicValuedMapping valueMapping) {
        this.valuesArrayPosition = valuesArrayPosition;
        this.valueMapping = valueMapping;
        this.valueExtractor = valueMapping.getJdbcMapping().getJdbcValueExtractor();
    }
    
    public ResultSetMappingSqlSelection(final int valuesArrayPosition, final JdbcMapping jdbcMapping) {
        this.valuesArrayPosition = valuesArrayPosition;
        this.valueMapping = null;
        this.valueExtractor = jdbcMapping.getJdbcValueExtractor();
    }
    
    @Override
    public ValueExtractor getJdbcValueExtractor() {
        return this.valueExtractor;
    }
    
    @Override
    public SqlSelection resolve(final JdbcValuesMetadata jdbcResultsMetadata, final SessionFactoryImplementor sessionFactory) {
        return this;
    }
    
    @Override
    public int getValuesArrayPosition() {
        return this.valuesArrayPosition;
    }
    
    @Override
    public Expression getExpression() {
        return this;
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this.valueMapping;
    }
    
    @Override
    public boolean isVirtual() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlAstWalker) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Expression getSqlExpression() {
        return this;
    }
}
