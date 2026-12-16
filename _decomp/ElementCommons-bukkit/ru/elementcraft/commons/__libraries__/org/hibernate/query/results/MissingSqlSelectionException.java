// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class MissingSqlSelectionException extends HibernateException
{
    public MissingSqlSelectionException(final String message) {
        super(message);
    }
    
    public MissingSqlSelectionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
