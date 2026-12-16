// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import java.lang.reflect.Field;
import java.util.Set;

public class BooleanTypeMapper implements TypeMapper
{
    public static final Set<String> TRUE;
    public static final Set<String> FALSE;
    
    @Override
    public void setValueRaw(final Object object, final Field field, final String value) throws Exception {
        this.checkNotEmpty(value);
        if (BooleanTypeMapper.TRUE.contains(value)) {
            field.set(object, true);
        }
        else if (BooleanTypeMapper.FALSE.contains(value)) {
            field.set(object, false);
            return;
        }
        throw new IllegalArgumentException("`" + value + "` is not a boolean value");
    }
    
    static {
        TRUE = Set.of("true", "TRUE", "1", "+", "\u0434\u0430", "yes", "on");
        FALSE = Set.of("false", "FALSE", "0", "-", "\u043d\u0435\u0442", "no", "off");
    }
}
