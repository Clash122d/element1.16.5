// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ArchiveException extends HibernateException
{
    public ArchiveException(final String message) {
        super(message);
    }
    
    public ArchiveException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
