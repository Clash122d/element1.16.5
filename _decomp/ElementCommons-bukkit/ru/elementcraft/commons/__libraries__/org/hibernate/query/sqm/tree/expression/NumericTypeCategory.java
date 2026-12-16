// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import java.util.Locale;
import java.math.BigDecimal;
import java.math.BigInteger;

public enum NumericTypeCategory
{
    INTEGER, 
    LONG, 
    BIG_INTEGER, 
    DOUBLE, 
    FLOAT, 
    BIG_DECIMAL;
    
    public <N extends Number> N parseLiteralValue(final String value) {
        switch (this) {
            case INTEGER: {
                return (N)Integer.valueOf(value);
            }
            case LONG: {
                return (N)Long.valueOf(value);
            }
            case BIG_INTEGER: {
                return (N)new BigInteger(value);
            }
            case DOUBLE: {
                return (N)Double.valueOf(value);
            }
            case FLOAT: {
                return (N)Float.valueOf(value);
            }
            case BIG_DECIMAL: {
                return (N)new BigDecimal(value);
            }
            default: {
                throw new IllegalStateException(String.format(Locale.ROOT, "Unable to parse numeric literal value `%s` - %s", value, this.name()));
            }
        }
    }
}
