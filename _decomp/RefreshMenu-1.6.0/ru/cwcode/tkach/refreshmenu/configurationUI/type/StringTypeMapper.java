// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import java.lang.reflect.Field;

public class StringTypeMapper implements TypeMapper
{
    @Override
    public void setValueRaw(final Object object, final Field field, final String value) throws Exception {
        field.set(object, value);
    }
}
