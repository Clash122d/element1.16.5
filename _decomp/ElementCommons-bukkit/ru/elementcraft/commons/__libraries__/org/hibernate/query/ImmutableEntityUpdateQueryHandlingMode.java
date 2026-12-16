// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public enum ImmutableEntityUpdateQueryHandlingMode
{
    WARNING, 
    EXCEPTION;
    
    public static ImmutableEntityUpdateQueryHandlingMode interpret(final Object mode) {
        if (mode == null) {
            return ImmutableEntityUpdateQueryHandlingMode.WARNING;
        }
        if (mode instanceof ImmutableEntityUpdateQueryHandlingMode) {
            return (ImmutableEntityUpdateQueryHandlingMode)mode;
        }
        if (mode instanceof String) {
            for (final ImmutableEntityUpdateQueryHandlingMode value : values()) {
                if (value.name().equalsIgnoreCase((String)mode)) {
                    return value;
                }
            }
        }
        throw new HibernateException("Unrecognized immutable_entity_update_query_handling_mode value : " + mode + ".  Supported values include 'warning' and 'exception'.");
    }
}
