// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassLoaderUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class ClassConverter implements TypeConverter<Class>
{
    @Override
    public Class convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value.getClass() == Class.class) {
            return (Class)value;
        }
        try {
            String className = value.toString().trim();
            if (className.endsWith(".class")) {
                className = StringUtil.substring(className, 0, -6);
            }
            return ClassLoaderUtil.loadClass(className);
        }
        catch (final ClassNotFoundException cnfex) {
            throw new TypeConversionException(value, cnfex);
        }
    }
}
