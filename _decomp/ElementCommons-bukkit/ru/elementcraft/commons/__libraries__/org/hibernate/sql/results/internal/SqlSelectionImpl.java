// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;

public class SqlSelectionImpl implements SqlSelection, SqlExpressionAccess
{
    private final int jdbcPosition;
    private final int valuesArrayPosition;
    private final Expression sqlExpression;
    private final JavaType<?> jdbcJavaType;
    private final boolean virtual;
    private transient ValueExtractor valueExtractor;
    
    public SqlSelectionImpl(final Expression sqlExpression) {
        this(0, -1, null, sqlExpression, false);
    }
    
    public SqlSelectionImpl(final int valuesArrayPosition, final Expression sqlExpression) {
        this(valuesArrayPosition + 1, valuesArrayPosition, null, sqlExpression, false);
    }
    
    public SqlSelectionImpl(final int jdbcPosition, final int valuesArrayPosition, final Expression sqlExpression, final boolean virtual) {
        this(jdbcPosition, valuesArrayPosition, null, sqlExpression, virtual);
    }
    
    public SqlSelectionImpl(final int jdbcPosition, final int valuesArrayPosition, final JavaType<?> jdbcJavaType, final Expression sqlExpression, final boolean virtual) {
        this(jdbcPosition, valuesArrayPosition, sqlExpression, jdbcJavaType, virtual, null);
    }
    
    protected SqlSelectionImpl(final int jdbcPosition, final int valuesArrayPosition, final Expression sqlExpression, final JavaType<?> jdbcJavaType, final boolean virtual, final ValueExtractor valueExtractor) {
        this.jdbcPosition = jdbcPosition;
        this.valuesArrayPosition = valuesArrayPosition;
        this.sqlExpression = sqlExpression;
        this.jdbcJavaType = jdbcJavaType;
        this.virtual = virtual;
        this.valueExtractor = valueExtractor;
    }
    
    private static ValueExtractor determineValueExtractor(final Expression sqlExpression, final JavaType<?> jdbcJavaType) {
        final JdbcMappingContainer expressionType = sqlExpression.getExpressionType();
        final JdbcMapping jdbcMapping = (expressionType == null) ? JavaObjectType.INSTANCE : expressionType.getSingleJdbcMapping();
        if (jdbcJavaType == null || jdbcMapping.getMappedJavaType() == jdbcJavaType) {
            return jdbcMapping.getJdbcValueExtractor();
        }
        return jdbcMapping.getJdbcType().getExtractor(jdbcJavaType);
    }
    
    @Override
    public Expression getExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public ValueExtractor getJdbcValueExtractor() {
        ValueExtractor extractor = this.valueExtractor;
        if (extractor == null) {
            extractor = (this.valueExtractor = determineValueExtractor(this.sqlExpression, this.jdbcJavaType));
        }
        return extractor;
    }
    
    @Override
    public int getJdbcResultSetIndex() {
        return this.jdbcPosition;
    }
    
    @Override
    public int getValuesArrayPosition() {
        return this.valuesArrayPosition;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.getExpression().getExpressionType();
    }
    
    @Override
    public boolean isVirtual() {
        return this.virtual;
    }
    
    @Override
    public Expression getSqlExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker interpreter) {
        this.sqlExpression.accept(interpreter);
    }
    
    public boolean needsResolve() {
        return this.sqlExpression.getExpressionType() instanceof JavaObjectType;
    }
    
    @Override
    public SqlSelection resolve(final JdbcValuesMetadata jdbcResultsMetadata, final SessionFactoryImplementor sessionFactory) {
        if (this.needsResolve()) {
            final BasicType<Object> resolvedType = jdbcResultsMetadata.resolveType(this.jdbcPosition, (JavaType<Object>)null, sessionFactory);
            return new ResolvedSqlSelection(this.jdbcPosition, this.valuesArrayPosition, this.sqlExpression, resolvedType);
        }
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SqlSelection that = (SqlSelection)o;
        return this.jdbcPosition == that.getJdbcResultSetIndex() && this.valuesArrayPosition == that.getValuesArrayPosition() && Objects.equals(this.sqlExpression, that.getExpression()) && this.virtual == that.isVirtual();
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.jdbcPosition, this.valuesArrayPosition, this.sqlExpression, this.virtual);
    }
}
