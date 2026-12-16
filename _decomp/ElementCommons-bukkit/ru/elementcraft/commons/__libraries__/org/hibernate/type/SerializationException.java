// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class SerializationException extends HibernateException
{
    public SerializationException(final String message, final Exception root) {
        super(message, root);
    }
}
