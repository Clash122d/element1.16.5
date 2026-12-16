// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.expression.function.CastSpecification;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

abstract class Condition extends Expression
{
    static Expression castToBoolean(final SessionLocal sessionLocal, final Expression expression) {
        if (expression.getType().getValueType() == 8) {
            return expression;
        }
        return new CastSpecification(expression, TypeInfo.TYPE_BOOLEAN);
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_BOOLEAN;
    }
}
