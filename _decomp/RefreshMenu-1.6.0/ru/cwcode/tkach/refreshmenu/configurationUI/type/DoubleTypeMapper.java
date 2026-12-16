// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import java.lang.reflect.Field;

public class DoubleTypeMapper implements TypeMapper
{
    @Override
    public void setValueRaw(final Object object, final Field field, final String value) throws Exception {
        this.checkNotEmpty(value);
        try {
            field.set(object, Double.parseDouble(value));
        }
        catch (final Exception e) {
            throw new Exception(value + " is not integer value");
        }
    }
}
