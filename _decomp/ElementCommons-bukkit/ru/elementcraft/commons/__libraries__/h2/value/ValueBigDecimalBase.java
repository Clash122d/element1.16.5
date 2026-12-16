// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.BigDecimal;

abstract class ValueBigDecimalBase extends Value
{
    final BigDecimal value;
    TypeInfo type;
    
    ValueBigDecimalBase(final BigDecimal value) {
        if (value != null) {
            if (value.getClass() != BigDecimal.class) {
                throw DbException.get(90125, BigDecimal.class.getName(), value.getClass().getName());
            }
            final int precision = value.precision();
            if (precision > 100000) {
                throw DbException.getValueTooLongException(Value.getTypeName(this.getValueType()), value.toString(), precision);
            }
        }
        this.value = value;
    }
}
