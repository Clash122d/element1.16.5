// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonTransientException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class UnsupportedMappingException extends HibernateException implements NonTransientException
{
    public UnsupportedMappingException(final String message) {
        super(message);
    }
}
