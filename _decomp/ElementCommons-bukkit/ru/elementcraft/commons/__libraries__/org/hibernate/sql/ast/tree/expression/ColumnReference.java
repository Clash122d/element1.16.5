// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Objects;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;

public class ColumnReference implements Expression, Assignable
{
    private final String qualifier;
    private final String columnExpression;
    private final SelectablePath selectablePath;
    private final boolean isFormula;
    private final String readExpression;
    private final JdbcMapping jdbcMapping;
    
    public ColumnReference(final TableReference tableReference, final SelectableMapping selectableMapping) {
        this(tableReference.getIdentificationVariable(), selectableMapping.getSelectionExpression(), selectableMapping.getSelectablePath(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), selectableMapping.getJdbcMapping());
    }
    
    public ColumnReference(final TableReference tableReference, final String mapping, final JdbcMapping jdbcMapping) {
        this(tableReference.getIdentificationVariable(), mapping, null, false, null, jdbcMapping);
    }
    
    public ColumnReference(final String qualifier, final SelectableMapping selectableMapping) {
        this(qualifier, selectableMapping.getSelectionExpression(), selectableMapping.getSelectablePath(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), selectableMapping.getJdbcMapping());
    }
    
    public ColumnReference(final String qualifier, final SelectableMapping selectableMapping, final JdbcMapping jdbcMapping) {
        this(qualifier, selectableMapping.getSelectionExpression(), selectableMapping.getSelectablePath(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), jdbcMapping);
    }
    
    public ColumnReference(final TableReference tableReference, final String columnExpression, final boolean isFormula, final String customReadExpression, final JdbcMapping jdbcMapping) {
        this(tableReference.getIdentificationVariable(), columnExpression, null, isFormula, customReadExpression, jdbcMapping);
    }
    
    public ColumnReference(final String qualifier, final String columnExpression, final boolean isFormula, final String customReadExpression, final JdbcMapping jdbcMapping) {
        this(qualifier, columnExpression, null, isFormula, customReadExpression, jdbcMapping);
    }
    
    public ColumnReference(final String qualifier, final String columnExpression, final SelectablePath selectablePath, final boolean isFormula, final String customReadExpression, final JdbcMapping jdbcMapping) {
        this.qualifier = StringHelper.nullIfEmpty(qualifier);
        if (isFormula) {
            assert qualifier != null;
            this.columnExpression = StringHelper.replace(columnExpression, "$PlaceHolder$", qualifier);
        }
        else {
            this.columnExpression = columnExpression;
        }
        if (selectablePath == null) {
            this.selectablePath = new SelectablePath(this.columnExpression);
        }
        else {
            this.selectablePath = selectablePath;
        }
        this.isFormula = isFormula;
        this.readExpression = customReadExpression;
        this.jdbcMapping = jdbcMapping;
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this;
    }
    
    public String getQualifier() {
        return this.qualifier;
    }
    
    public String getColumnExpression() {
        return this.columnExpression;
    }
    
    protected String getReadExpression() {
        return this.readExpression;
    }
    
    public String getSelectableName() {
        return this.selectablePath.getSelectableName();
    }
    
    public SelectablePath getSelectablePath() {
        return this.selectablePath;
    }
    
    public boolean isColumnExpressionFormula() {
        return this.isFormula;
    }
    
    public String getExpressionText() {
        final StringBuilder sb = new StringBuilder();
        this.appendReadExpression(new StringBuilderSqlAppender(sb));
        return sb.toString();
    }
    
    public void appendReadExpression(final SqlAppender appender) {
        this.appendReadExpression(appender, this.qualifier);
    }
    
    public void appendReadExpression(final String qualifier, final Consumer<String> appender) {
        if (this.isFormula) {
            appender.accept(this.columnExpression);
        }
        else if (this.readExpression != null) {
            if (qualifier == null) {
                appender.accept(StringHelper.replace(this.readExpression, "$PlaceHolder$.", ""));
            }
            else {
                appender.accept(StringHelper.replace(this.readExpression, "$PlaceHolder$", qualifier));
            }
        }
        else {
            if (qualifier != null) {
                appender.accept(qualifier);
                appender.accept(".");
            }
            appender.accept(this.columnExpression);
        }
    }
    
    public void appendReadExpression(final SqlAppender appender, final String qualifier) {
        Objects.requireNonNull(appender);
        this.appendReadExpression(qualifier, appender::appendSql);
    }
    
    public void appendColumnForWrite(final SqlAppender appender) {
        this.appendColumnForWrite(appender, this.qualifier);
    }
    
    public void appendColumnForWrite(final SqlAppender appender, final String qualifier) {
        if (qualifier != null) {
            appender.append(qualifier);
            appender.append('.');
        }
        appender.append(this.columnExpression);
    }
    
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public JdbcMapping getExpressionType() {
        return this.jdbcMapping;
    }
    
    @Override
    public void accept(final SqlAstWalker interpreter) {
        interpreter.visitColumnReference(this);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s(%s)", this.getClass().getSimpleName(), this.getExpressionText());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ColumnReference that = (ColumnReference)o;
        return this.isFormula == that.isFormula && Objects.equals(this.qualifier, that.qualifier) && Objects.equals(this.columnExpression, that.columnExpression) && Objects.equals(this.readExpression, that.readExpression);
    }
    
    @Override
    public int hashCode() {
        int result = (this.qualifier != null) ? this.qualifier.hashCode() : 0;
        result = 31 * result + ((this.columnExpression != null) ? this.columnExpression.hashCode() : 0);
        result = 31 * result + (this.isFormula ? 1 : 0);
        result = 31 * result + ((this.readExpression != null) ? this.readExpression.hashCode() : 0);
        return result;
    }
    
    @Override
    public void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        columnReferenceConsumer.accept(this);
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        return Collections.singletonList(this);
    }
}
