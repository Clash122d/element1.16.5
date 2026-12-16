// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.xml;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class XsdException extends HibernateException
{
    private final String xsdName;
    
    public XsdException(final String message, final String xsdName) {
        super(message);
        this.xsdName = xsdName;
    }
    
    public XsdException(final String message, final Throwable root, final String xsdName) {
        super(message, root);
        this.xsdName = xsdName;
    }
    
    public String getXsdName() {
        return this.xsdName;
    }
}
