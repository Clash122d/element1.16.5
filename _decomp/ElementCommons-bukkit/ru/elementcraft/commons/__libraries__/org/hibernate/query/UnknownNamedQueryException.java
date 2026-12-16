// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class UnknownNamedQueryException extends QueryException
{
    public UnknownNamedQueryException(final String queryName) {
        super("No query named '" + queryName);
    }
}
