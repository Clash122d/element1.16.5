// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.util;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.ValidationEventLocatorEx;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.ValidationEventLocatorImpl;

public class ValidationEventLocatorExImpl extends ValidationEventLocatorImpl implements ValidationEventLocatorEx
{
    private final String fieldName;
    
    public ValidationEventLocatorExImpl(final Object target, final String fieldName) {
        super(target);
        this.fieldName = fieldName;
    }
    
    @Override
    public String getFieldName() {
        return this.fieldName;
    }
    
    @Override
    public String toString() {
        final StringBuilder buf = new StringBuilder();
        buf.append("[url=");
        buf.append(this.getURL());
        buf.append(",line=");
        buf.append(this.getLineNumber());
        buf.append(",column=");
        buf.append(this.getColumnNumber());
        buf.append(",node=");
        buf.append(this.getNode());
        buf.append(",object=");
        buf.append(this.getObject());
        buf.append(",field=");
        buf.append(this.getFieldName());
        buf.append("]");
        return buf.toString();
    }
}
