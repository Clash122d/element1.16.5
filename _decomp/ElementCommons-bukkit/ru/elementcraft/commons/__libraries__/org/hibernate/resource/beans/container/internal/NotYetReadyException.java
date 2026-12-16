// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class NotYetReadyException extends HibernateException
{
    public NotYetReadyException(final Throwable cause) {
        super("CDI BeanManager not (yet) ready to use", cause);
    }
}
