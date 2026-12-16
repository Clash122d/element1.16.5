// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.util.ArraysUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverterManager;

public class ClassArrayConverter extends ArrayConverter<Class>
{
    public ClassArrayConverter(final TypeConverterManager typeConverterManager) {
        super(typeConverterManager, Class.class);
    }
    
    @Override
    protected Class[] createArray(final int length) {
        return new Class[length];
    }
    
    @Override
    protected String[] convertStringToArray(final String value) {
        final String[] strings = StringUtil.splitc(value, ClassArrayConverter.NUMBER_DELIMITERS);
        int count = 0;
        for (int i = 0; i < strings.length; ++i) {
            strings[count] = strings[i].trim();
            if (!strings[count].isEmpty()) {
                if (!strings[count].startsWith("#")) {
                    ++count;
                }
            }
        }
        if (count != strings.length) {
            return ArraysUtil.subarray(strings, 0, count);
        }
        return strings;
    }
}
