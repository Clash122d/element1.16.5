// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public enum ValueHandlingMode
{
    BIND, 
    INLINE;
    
    public static ValueHandlingMode interpret(final Object valueHandlingMode) {
        if (valueHandlingMode == null) {
            return ValueHandlingMode.BIND;
        }
        if (valueHandlingMode instanceof ValueHandlingMode) {
            return (ValueHandlingMode)valueHandlingMode;
        }
        if (valueHandlingMode instanceof String) {
            for (final ValueHandlingMode value : values()) {
                if (value.name().equalsIgnoreCase((String)valueHandlingMode)) {
                    return value;
                }
            }
        }
        throw new HibernateException("Unrecognized value_handling_mode value : " + valueHandlingMode + ".  Supported values include 'inline' and 'bind'.");
    }
}
