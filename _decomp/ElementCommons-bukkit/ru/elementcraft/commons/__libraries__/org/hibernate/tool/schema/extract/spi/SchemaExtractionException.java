// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class SchemaExtractionException extends HibernateException
{
    public SchemaExtractionException(final String message) {
        super(message);
    }
    
    public SchemaExtractionException(final String message, final Throwable root) {
        super(message, root);
    }
}
