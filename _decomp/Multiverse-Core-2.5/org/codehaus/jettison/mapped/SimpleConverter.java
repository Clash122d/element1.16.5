// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

public class SimpleConverter implements TypeConverter
{
    @Override
    public Object convertToJSONPrimitive(final String text) {
        return text;
    }
}
