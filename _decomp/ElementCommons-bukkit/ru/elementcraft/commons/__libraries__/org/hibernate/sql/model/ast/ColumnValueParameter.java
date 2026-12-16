// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.AbstractJdbcParameter;

public class ColumnValueParameter extends AbstractJdbcParameter
{
    private final ColumnReference columnReference;
    private final ParameterUsage usage;
    
    public ColumnValueParameter(final ColumnReference columnReference, final ParameterUsage usage) {
        super(columnReference.getJdbcMapping());
        this.columnReference = columnReference;
        this.usage = usage;
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.columnReference;
    }
    
    public ParameterUsage getUsage() {
        return this.usage;
    }
    
    @Override
    public String toString() {
        return "ColumnValueParameter(" + this.columnReference.getColumnExpression();
    }
}
