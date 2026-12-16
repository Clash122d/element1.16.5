// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.DomainColumnResolver;

public final class DomainValueExpression extends Operation0
{
    private DomainColumnResolver columnResolver;
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.columnResolver.getValue(null);
    }
    
    @Override
    public TypeInfo getType() {
        return this.columnResolver.getValueType();
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (columnResolver instanceof DomainColumnResolver) {
            this.columnResolver = (DomainColumnResolver)columnResolver;
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.columnResolver == null) {
            throw DbException.get(42122, "VALUE");
        }
        return this;
    }
    
    @Override
    public boolean isValueSet() {
        return this.columnResolver.getValue(null) != null;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.columnResolver != null) {
            final String columnName = this.columnResolver.getColumnName();
            if (columnName != null) {
                return ParserUtil.quoteIdentifier(sb, columnName, n);
            }
        }
        return sb.append("VALUE");
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return true;
    }
    
    @Override
    public int getCost() {
        return 1;
    }
}
