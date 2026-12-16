// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class IdentifierGenerationException extends HibernateException
{
    public IdentifierGenerationException(final String msg) {
        super(msg);
    }
    
    public IdentifierGenerationException(final String msg, final Throwable t) {
        super(msg, t);
    }
}
