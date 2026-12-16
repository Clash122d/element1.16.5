// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public class EnumHelper
{
    public static String[] getEnumeratedValues(final Type type) {
        return getEnumeratedValues(type.getReturnedClass(), ((BasicType)type).getJdbcType());
    }
    
    public static String[] getEnumeratedValues(final Class<?> javaType, final JdbcType jdbcType) {
        final Class<? extends Enum<?>> enumClass = (Class<? extends Enum<?>>)javaType;
        String[] enumValues = null;
        switch (jdbcType.getDefaultSqlTypeCode()) {
            case 6000:
            case 6001: {
                enumValues = getSortedEnumeratedValues(enumClass);
                break;
            }
            default: {
                enumValues = getEnumeratedValues(enumClass);
                break;
            }
        }
        return enumValues;
    }
    
    public static String[] getEnumeratedValues(final Class<? extends Enum<?>> enumClass) {
        final Enum<?>[] values = (Enum<?>[])enumClass.getEnumConstants();
        final String[] names = new String[values.length];
        for (int i = 0; i < values.length; ++i) {
            names[i] = values[i].name();
        }
        return names;
    }
    
    public static String[] getSortedEnumeratedValues(final Class<? extends Enum<?>> enumClass) {
        final String[] names = getEnumeratedValues(enumClass);
        Arrays.sort(names);
        return names;
    }
}
