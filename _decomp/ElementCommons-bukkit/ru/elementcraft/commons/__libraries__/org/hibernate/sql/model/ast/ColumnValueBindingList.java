// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.ColumnValueBindingBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.ArrayList;

@Internal
public class ColumnValueBindingList extends ArrayList<ColumnValueBinding> implements ModelPart.JdbcValueConsumer
{
    private final MutatingTableReference mutatingTable;
    private final ColumnValueParameterList parameters;
    private final ParameterUsage parameterUsage;
    
    public ColumnValueBindingList(final MutatingTableReference mutatingTable, final ColumnValueParameterList parameters, final ParameterUsage parameterUsage) {
        this.mutatingTable = mutatingTable;
        this.parameters = parameters;
        this.parameterUsage = parameterUsage;
    }
    
    @Override
    public Object clone() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void consume(final int valueIndex, final Object value, final SelectableMapping jdbcValueMapping) {
        final ColumnValueBinding columnValueBinding = this.createValueBinding(jdbcValueMapping.getSelectionExpression(), (value == null) ? null : jdbcValueMapping.getWriteExpression(), jdbcValueMapping.getJdbcMapping());
        this.add(columnValueBinding);
    }
    
    public void addNullRestriction(final SelectableMapping column) {
        this.add(this.createValueBinding(column.getSelectionExpression(), null, column.getJdbcMapping()));
    }
    
    public void addRestriction(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.add(this.createValueBinding(columnName, columnWriteFragment, jdbcMapping));
    }
    
    protected ColumnValueBinding createValueBinding(final String columnName, final String customWriteExpression, final JdbcMapping jdbcMapping) {
        final MutatingTableReference mutatingTable = this.mutatingTable;
        final ParameterUsage parameterUsage = this.parameterUsage;
        final ColumnValueParameterList parameters = this.parameters;
        Objects.requireNonNull(parameters);
        return ColumnValueBindingBuilder.createValueBinding(columnName, customWriteExpression, jdbcMapping, mutatingTable, parameterUsage, parameters::apply);
    }
    
    public boolean containsColumn(final String columnName, final JdbcMapping jdbcMapping) {
        final ColumnReference reference = new ColumnReference(this.mutatingTable, columnName, jdbcMapping);
        for (int i = 0; i < this.size(); ++i) {
            if (this.get(i).getColumnReference().equals(reference)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "ColumnValueBindingList" + super.toString();
    }
}
