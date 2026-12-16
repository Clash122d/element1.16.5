// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;

public class SelectableMappingImpl extends SqlTypedMappingImpl implements SelectableMapping
{
    private final String containingTableExpression;
    private final String selectionExpression;
    private final SelectablePath selectablePath;
    private final String customReadExpression;
    private final String customWriteExpression;
    private final boolean isLob;
    private final boolean nullable;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean partitioned;
    private final boolean isFormula;
    
    public SelectableMappingImpl(final String containingTableExpression, final String selectionExpression, final SelectablePath selectablePath, final String customReadExpression, final String customWriteExpression, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final boolean isLob, final boolean nullable, final boolean insertable, final boolean updateable, final boolean partitioned, final boolean isFormula, final JdbcMapping jdbcMapping) {
        super(columnDefinition, length, precision, scale, temporalPrecision, jdbcMapping);
        assert selectionExpression != null;
        this.containingTableExpression = ((containingTableExpression == null) ? null : containingTableExpression.intern());
        this.selectionExpression = selectionExpression.intern();
        this.selectablePath = ((selectablePath == null) ? new SelectablePath(selectionExpression) : selectablePath);
        this.customReadExpression = ((customReadExpression == null) ? null : customReadExpression.intern());
        this.customWriteExpression = ((customWriteExpression == null || isFormula) ? null : customWriteExpression.intern());
        this.isLob = isLob;
        this.nullable = nullable;
        this.insertable = insertable;
        this.updateable = updateable;
        this.partitioned = partitioned;
        this.isFormula = isFormula;
    }
    
    public static SelectableMapping from(final String containingTableExpression, final Selectable selectable, final JdbcMapping jdbcMapping, final TypeConfiguration typeConfiguration, final boolean insertable, final boolean updateable, final boolean partitioned, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        return from(containingTableExpression, selectable, null, jdbcMapping, typeConfiguration, insertable, updateable, partitioned, dialect, sqmFunctionRegistry, creationContext);
    }
    
    public static SelectableMapping from(final String containingTableExpression, final Selectable selectable, final JdbcMapping jdbcMapping, final TypeConfiguration typeConfiguration, final boolean insertable, final boolean updateable, final boolean partitioned, final boolean forceNotNullable, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        return from(containingTableExpression, selectable, null, jdbcMapping, typeConfiguration, insertable, updateable, partitioned, forceNotNullable, dialect, sqmFunctionRegistry, creationContext);
    }
    
    public static SelectableMapping from(final String containingTableExpression, final Selectable selectable, final SelectablePath parentPath, final JdbcMapping jdbcMapping, final TypeConfiguration typeConfiguration, final boolean insertable, final boolean updateable, final boolean partitioned, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        return from(containingTableExpression, selectable, parentPath, jdbcMapping, typeConfiguration, insertable, updateable, partitioned, false, dialect, sqmFunctionRegistry, creationContext);
    }
    
    public static SelectableMapping from(final String containingTableExpression, final Selectable selectable, final SelectablePath parentPath, final JdbcMapping jdbcMapping, final TypeConfiguration typeConfiguration, final boolean insertable, final boolean updateable, final boolean partitioned, final boolean forceNotNullable, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        String columnExpression;
        String columnDefinition;
        Long length;
        Integer precision;
        Integer scale;
        Integer temporalPrecision;
        boolean isNullable;
        boolean isLob;
        if (selectable.isFormula()) {
            columnExpression = selectable.getTemplate(dialect, typeConfiguration, sqmFunctionRegistry);
            columnDefinition = null;
            length = null;
            precision = null;
            scale = null;
            temporalPrecision = null;
            isNullable = true;
            isLob = false;
            final String selectableName = selectable.getText();
        }
        else {
            final Column column = (Column)selectable;
            columnExpression = selectable.getText(dialect);
            columnDefinition = column.getSqlType();
            length = column.getLength();
            precision = column.getPrecision();
            scale = column.getScale();
            temporalPrecision = column.getTemporalPrecision();
            isNullable = (!forceNotNullable && column.isNullable());
            isLob = column.isSqlTypeLob(creationContext.getMetadata());
            final String selectableName = column.getQuotedName(dialect);
        }
        String selectableName;
        return new SelectableMappingImpl(containingTableExpression, columnExpression, (parentPath == null) ? null : parentPath.append(selectableName), selectable.getCustomReadExpression(), selectable.getWriteExpr(jdbcMapping, dialect), columnDefinition, length, precision, scale, temporalPrecision, isLob, isNullable, insertable, updateable, partitioned, selectable.isFormula(), jdbcMapping);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "SelectableMapping(`%s`.`%s`)", this.containingTableExpression, this.selectionExpression);
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.containingTableExpression;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.selectionExpression;
    }
    
    @Override
    public String getSelectableName() {
        return (this.selectablePath == null) ? null : this.selectablePath.getSelectableName();
    }
    
    @Override
    public SelectablePath getSelectablePath() {
        return this.selectablePath;
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.customReadExpression;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return this.customWriteExpression;
    }
    
    @Override
    public String getWriteExpression() {
        return this.customWriteExpression;
    }
    
    @Override
    public boolean isLob() {
        return this.isLob;
    }
    
    @Override
    public boolean isFormula() {
        return this.isFormula;
    }
    
    @Override
    public boolean isNullable() {
        return this.nullable;
    }
    
    @Override
    public boolean isInsertable() {
        return this.insertable;
    }
    
    @Override
    public boolean isUpdateable() {
        return this.updateable;
    }
    
    @Override
    public boolean isPartitioned() {
        return this.partitioned;
    }
}
