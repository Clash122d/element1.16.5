// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class SqmParameterInterpretation implements Expression, DomainResultProducer, SqlTupleContainer
{
    private final MappingModelExpressible<?> valueMapping;
    private final List<JdbcParameter> jdbcParameters;
    private Expression resolvedExpression;
    
    public SqmParameterInterpretation(final List<JdbcParameter> jdbcParameters, final MappingModelExpressible<?> valueMapping) {
        if (valueMapping instanceof EntityAssociationMapping) {
            final EntityAssociationMapping mapping = (EntityAssociationMapping)valueMapping;
            this.valueMapping = mapping.getForeignKeyDescriptor().getPart(mapping.getSideNature());
        }
        else if (valueMapping instanceof EntityValuedModelPart) {
            this.valueMapping = ((EntityValuedModelPart)valueMapping).getEntityMappingType().getIdentifierMapping();
        }
        else {
            this.valueMapping = valueMapping;
        }
        assert jdbcParameters != null;
        assert jdbcParameters.size() > 0;
        this.jdbcParameters = jdbcParameters;
    }
    
    private Expression determineResolvedExpression(final List<JdbcParameter> jdbcParameters, final MappingModelExpressible<?> valueMapping) {
        if (valueMapping instanceof EmbeddableValuedModelPart || valueMapping instanceof DiscriminatedAssociationModelPart) {
            return new SqlTuple(jdbcParameters, valueMapping);
        }
        assert jdbcParameters.size() == 1;
        return jdbcParameters.get(0);
    }
    
    public Expression getResolvedExpression() {
        if (this.resolvedExpression == null) {
            return this.resolvedExpression = this.determineResolvedExpression(this.jdbcParameters, this.valueMapping);
        }
        return this.resolvedExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.getResolvedExpression().accept(sqlTreeWalker);
    }
    
    @Override
    public MappingModelExpressible<?> getExpressionType() {
        return this.valueMapping;
    }
    
    @Override
    public DomainResult<?> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        final Expression resolvedExpression = this.getResolvedExpression();
        if (resolvedExpression instanceof SqlTuple) {
            throw new SemanticException("Composite query parameter cannot be used in select");
        }
        final JdbcMapping jdbcMapping = resolvedExpression.getExpressionType().getSingleJdbcMapping();
        final JavaType<?> jdbcJavaType = jdbcMapping.getJdbcJavaType();
        final BasicValueConverter<?, ?> converter = jdbcMapping.getValueConverter();
        final SqlSelection sqlSelection = creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(resolvedExpression, jdbcJavaType, null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), resultVariable, jdbcMapping.getMappedJavaType(), converter, null, false, false);
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        final Expression resolvedExpression = this.getResolvedExpression();
        return (resolvedExpression instanceof SqlTuple) ? ((SqlTuple)resolvedExpression) : null;
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.resolveSqlSelection(creationState);
    }
    
    public SqlSelection resolveSqlSelection(final DomainResultCreationState creationState) {
        final Expression resolvedExpression = this.getResolvedExpression();
        if (resolvedExpression instanceof SqlTuple) {
            throw new SemanticException("Composite query parameter cannot be used in select");
        }
        return creationState.getSqlAstCreationState().getSqlExpressionResolver().resolveSqlSelection(resolvedExpression, resolvedExpression.getExpressionType().getSingleJdbcMapping().getMappedJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
}
