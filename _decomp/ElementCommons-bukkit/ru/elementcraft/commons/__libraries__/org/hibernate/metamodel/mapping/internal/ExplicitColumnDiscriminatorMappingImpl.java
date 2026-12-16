// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableDiscriminatorMapping;

public class ExplicitColumnDiscriminatorMappingImpl extends AbstractDiscriminatorMapping implements EmbeddableDiscriminatorMapping
{
    private final String name;
    private final String tableExpression;
    private final String columnName;
    private final String columnFormula;
    private final boolean isPhysical;
    private final boolean isUpdateable;
    private final String columnDefinition;
    private final String customReadExpression;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    
    public ExplicitColumnDiscriminatorMappingImpl(final ManagedMappingType mappingType, final String name, final String tableExpression, final String columnExpression, final boolean isFormula, final boolean isPhysical, final boolean isUpdateable, final String columnDefinition, final String customReadExpression, final Long length, final Integer precision, final Integer scale, final DiscriminatorType<?> discriminatorType) {
        super(mappingType, (DiscriminatorType<Object>)discriminatorType, (BasicType<Object>)discriminatorType.getUnderlyingJdbcMapping());
        this.name = name;
        this.tableExpression = tableExpression;
        this.isPhysical = isPhysical;
        this.columnDefinition = columnDefinition;
        this.customReadExpression = customReadExpression;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        if (isFormula) {
            this.columnName = null;
            this.columnFormula = columnExpression;
            this.isUpdateable = false;
        }
        else {
            this.columnName = columnExpression;
            this.columnFormula = null;
            this.isUpdateable = isUpdateable;
        }
    }
    
    @Override
    public DiscriminatorType getMappedType() {
        return (DiscriminatorType)super.getMappedType();
    }
    
    @Override
    public DiscriminatorConverter<?, ?> getValueConverter() {
        return this.getMappedType().getValueConverter();
    }
    
    @Override
    public Expression resolveSqlExpression(final NavigablePath navigablePath, final JdbcMapping jdbcMappingToUse, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        final SqlExpressionResolver expressionResolver = creationState.getSqlExpressionResolver();
        final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, this.tableExpression);
        return expressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableGroup.getPrimaryTableReference(), this.getSelectionExpression(), jdbcMappingToUse), processingState -> new ColumnReference(tableReference, this));
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.tableExpression;
    }
    
    @Override
    public String getSelectableName() {
        return this.name;
    }
    
    @Override
    public String getSelectionExpression() {
        return (this.columnName == null) ? this.columnFormula : this.columnName;
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.customReadExpression;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return null;
    }
    
    @Override
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    @Override
    public Long getLength() {
        return this.length;
    }
    
    @Override
    public Integer getPrecision() {
        return this.precision;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public boolean isFormula() {
        return this.columnFormula != null;
    }
    
    @Override
    public boolean isNullable() {
        return false;
    }
    
    @Override
    public boolean isInsertable() {
        return this.isPhysical;
    }
    
    @Override
    public boolean isUpdateable() {
        return this.isUpdateable;
    }
    
    @Override
    public boolean isPartitioned() {
        return false;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public boolean hasPhysicalColumn() {
        return this.isPhysical;
    }
}
