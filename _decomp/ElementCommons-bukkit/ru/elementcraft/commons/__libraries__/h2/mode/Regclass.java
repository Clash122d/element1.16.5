// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation1;

public final class Regclass extends Operation1
{
    public Regclass(final Expression expression) {
        super(expression);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final int valueType = value.getValueType();
        if (valueType >= 9 && valueType <= 11) {
            return value.convertToInt(null);
        }
        if (valueType == 12) {
            return ValueInteger.get((int)value.getLong());
        }
        final String string = value.getString();
        for (final Schema schema : sessionLocal.getDatabase().getAllSchemas()) {
            final Table tableOrView = schema.findTableOrView(sessionLocal, string);
            if (tableOrView != null && !tableOrView.isHidden()) {
                return ValueInteger.get(tableOrView.getId());
            }
            final Index index = schema.findIndex(sessionLocal, string);
            if (index != null && index.getCreateSQL() != null) {
                return ValueInteger.get(index.getId());
            }
        }
        throw DbException.get(42102, string);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_INTEGER;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        if (this.arg.isConstant()) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.arg.getSQL(sb, n, 0).append("::REGCLASS");
    }
    
    @Override
    public int getCost() {
        return this.arg.getCost() + 100;
    }
}
