// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class XmlInfrastructureException extends HibernateException
{
    public XmlInfrastructureException(final String message) {
        super(message);
    }
    
    public XmlInfrastructureException(final String message, final Throwable root) {
        super(message, root);
    }
}
