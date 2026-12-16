// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import java.lang.reflect.Field;

public class EnumTypeMapper implements TypeMapper
{
    @Override
    public void setValueRaw(final Object object, final Field field, final String value) throws Exception {
        this.checkNotEmpty(value);
        final?[] enumConstants;
        final Object[] constants = (Object[])(enumConstants = field.getType().getEnumConstants());
        for (final Object constant : enumConstants) {
            if (constant.toString().equalsIgnoreCase(value)) {
                field.set(object, constant);
                return;
            }
        }
        throw new IllegalArgumentException("No enum constant found");
    }
}
