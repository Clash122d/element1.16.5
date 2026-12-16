// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class ArrayElementReference extends Operation2
{
    public ArrayElementReference(final Expression expression, final Expression expression2) {
        super(expression, expression2);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0).append('[');
        return this.right.getUnenclosedSQL(sb, n).append(']');
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        final Value value2 = this.right.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final Value[] list = ((ValueArray)value).getList();
        final int int1 = value2.getInt();
        final int length = list.length;
        if (int1 >= 1 && int1 <= length) {
            return list[int1 - 1];
        }
        throw DbException.get(22034, Integer.toString(int1), "1.." + length);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        final TypeInfo type = this.left.getType();
        switch (type.getValueType()) {
            case 0: {
                return ValueExpression.NULL;
            }
            case 40: {
                this.type = (TypeInfo)type.getExtTypeInfo();
                if (this.left.isConstant() && this.right.isConstant()) {
                    return TypedValueExpression.get(this.getValue(sessionLocal), this.type);
                }
                return this;
            }
            default: {
                throw Store.getInvalidExpressionTypeException("Array", this.left);
            }
        }
    }
}
