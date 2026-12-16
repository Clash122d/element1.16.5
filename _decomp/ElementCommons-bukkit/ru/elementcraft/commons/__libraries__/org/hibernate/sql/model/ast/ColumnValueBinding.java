// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;

public class ColumnValueBinding
{
    private final ColumnReference columnReference;
    private final ColumnWriteFragment valueExpression;
    
    public ColumnValueBinding(final ColumnReference columnReference, final ColumnWriteFragment valueExpression) {
        this.columnReference = columnReference;
        this.valueExpression = valueExpression;
    }
    
    public ColumnReference getColumnReference() {
        return this.columnReference;
    }
    
    public ColumnWriteFragment getValueExpression() {
        return this.valueExpression;
    }
    
    @Override
    public String toString() {
        return "ColumnValueBinding(" + this.valueExpression;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ColumnValueBinding that = (ColumnValueBinding)o;
        return Objects.equals(this.columnReference, that.columnReference);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.columnReference);
    }
}
