// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Update;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation0;

public final class OnDuplicateKeyValues extends Operation0
{
    private final Column column;
    private final Update update;
    
    public OnDuplicateKeyValues(final Column column, final Update update) {
        this.column = column;
        this.update = update;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value onDuplicateKeyValue = this.update.getOnDuplicateKeyInsert().getOnDuplicateKeyValue(this.column.getColumnId());
        if (onDuplicateKeyValue == null) {
            throw DbException.getUnsupportedException(this.getTraceSQL());
        }
        return onDuplicateKeyValue;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.column.getSQL(sb.append("VALUES("), n).append(')');
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public TypeInfo getType() {
        return this.column.getType();
    }
    
    @Override
    public int getCost() {
        return 1;
    }
}
