// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class SchemaManagementException extends HibernateException
{
    public SchemaManagementException(final String message) {
        super(message);
    }
    
    public SchemaManagementException(final String message, final Throwable root) {
        super(message, root);
    }
}
