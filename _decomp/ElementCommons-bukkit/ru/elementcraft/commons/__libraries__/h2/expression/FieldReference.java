// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;

public final class FieldReference extends Operation1
{
    private final String fieldName;
    private int ordinal;
    
    public FieldReference(final Expression expression, final String fieldName) {
        super(expression);
        this.fieldName = fieldName;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return ParserUtil.quoteIdentifier(this.arg.getEnclosedSQL(sb, n).append('.'), this.fieldName, n);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value != ValueNull.INSTANCE) {
            return ((ValueRow)value).getList()[this.ordinal];
        }
        return ValueNull.INSTANCE;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        final TypeInfo type = this.arg.getType();
        if (type.getValueType() != 41) {
            throw Store.getInvalidExpressionTypeException("ROW", this.arg);
        }
        int ordinal = 0;
        for (final Map.Entry entry : ((ExtTypeInfoRow)type.getExtTypeInfo()).getFields()) {
            if (this.fieldName.equals(entry.getKey())) {
                final TypeInfo type2 = (TypeInfo)entry.getValue();
                this.type = type2;
                this.ordinal = ordinal;
                if (this.arg.isConstant()) {
                    return TypedValueExpression.get(this.getValue(sessionLocal), type2);
                }
                return this;
            }
            else {
                ++ordinal;
            }
        }
        throw DbException.get(42122, this.fieldName);
    }
}
