// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;

public class SelfRenderingFunctionSqlAstExpression implements SelfRenderingExpression, Selectable, SqlExpressible, DomainResultProducer, FunctionExpression
{
    private final String functionName;
    private final FunctionRenderer renderer;
    private final List<? extends SqlAstNode> sqlAstArguments;
    private final ReturnableType<?> type;
    private final JdbcMappingContainer expressible;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingFunctionSqlAstExpression(final String functionName, final FunctionRenderingSupport renderer, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        this.functionName = functionName;
        Objects.requireNonNull(renderer);
        this.renderer = renderer::render;
        this.sqlAstArguments = sqlAstArguments;
        this.type = type;
        this.expressible = expressible;
    }
    
    public SelfRenderingFunctionSqlAstExpression(final String functionName, final FunctionRenderer renderer, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> type, final JdbcMappingContainer expressible) {
        this.functionName = functionName;
        this.renderer = renderer;
        this.sqlAstArguments = sqlAstArguments;
        this.type = type;
        this.expressible = expressible;
    }
    
    @Override
    public String getFunctionName() {
        return this.functionName;
    }
    
    @Override
    public List<? extends SqlAstNode> getArguments() {
        return this.sqlAstArguments;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return (this.type instanceof SqlExpressible) ? this.type : this.expressible;
    }
    
    @Deprecated(forRemoval = true)
    protected FunctionRenderingSupport getRenderer() {
        return this.renderer;
    }
    
    protected FunctionRenderer getFunctionRenderer() {
        return this.renderer;
    }
    
    protected ReturnableType<?> getType() {
        return this.type;
    }
    
    @Override
    public SqlSelection createSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        return new SqlSelectionImpl(jdbcPosition, valuesArrayPosition, this, virtual);
    }
    
    @Override
    public DomainResult<?> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final JdbcMapping jdbcMapping = this.getJdbcMapping();
        JavaType<?> jdbcJavaType;
        BasicValueConverter<?, ?> converter;
        if (jdbcMapping != null) {
            jdbcJavaType = jdbcMapping.getJdbcJavaType();
            converter = jdbcMapping.getValueConverter();
        }
        else if (this.type != null) {
            jdbcJavaType = this.type.getExpressibleJavaType();
            converter = null;
        }
        else {
            jdbcJavaType = null;
            converter = null;
        }
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        return new BasicResult<Object>(sqlAstCreationState.getSqlExpressionResolver().resolveSqlSelection(this, jdbcJavaType, null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration()).getValuesArrayPosition(), resultVariable, (this.type == null) ? null : this.type.getExpressibleJavaType(), converter, null, false, false);
    }
    
    @Override
    public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
        this.renderer.render(sqlAppender, this.sqlAstArguments, this.type, walker);
    }
    
    @Override
    public String getAlias(final Dialect dialect) {
        return null;
    }
    
    @Override
    public String getAlias(final Dialect dialect, final Table table) {
        return null;
    }
    
    @Override
    public boolean isFormula() {
        return false;
    }
    
    @Override
    public String getTemplate(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry registry) {
        return null;
    }
    
    @Override
    public String getText(final Dialect dialect) {
        return null;
    }
    
    @Override
    public String getText() {
        return null;
    }
    
    @Override
    public String getCustomReadExpression() {
        return null;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return null;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        if (this.type instanceof SqlExpressible) {
            return ((SqlExpressible)this.type).getJdbcMapping();
        }
        if (this.expressible instanceof SqlExpressible) {
            return ((SqlExpressible)this.expressible).getJdbcMapping();
        }
        return null;
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final JdbcMapping jdbcMapping = this.getJdbcMapping();
        sqlAstCreationState.getSqlExpressionResolver().resolveSqlSelection(this, (jdbcMapping != null) ? jdbcMapping.getJdbcJavaType() : this.type.getExpressibleJavaType(), null, sqlAstCreationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        throw new UnsupportedOperationException();
    }
}
