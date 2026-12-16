// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class UnknownPersisterException extends HibernateException
{
    public UnknownPersisterException(final String s) {
        super(s);
    }
    
    public UnknownPersisterException(final String string, final Throwable root) {
        super(string, root);
    }
}
