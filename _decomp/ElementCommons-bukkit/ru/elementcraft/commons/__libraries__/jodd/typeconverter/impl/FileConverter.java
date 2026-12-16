// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.io.FileUtil;
import java.io.File;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class FileConverter implements TypeConverter<File>
{
    @Override
    public File convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof File) {
            return (File)value;
        }
        final Class type = value.getClass();
        if (type == byte[].class) {
            try {
                final File tempFile = FileUtil.createTempFile();
                FileUtil.writeBytes(tempFile, (byte[])value);
                return tempFile;
            }
            catch (final IOException ioex) {
                throw new TypeConversionException(ioex);
            }
        }
        if (type == String.class) {
            try {
                final File tempFile = FileUtil.createTempFile();
                FileUtil.writeString(tempFile, value.toString());
                return tempFile;
            }
            catch (final IOException ioex) {
                throw new TypeConversionException(ioex);
            }
        }
        throw new TypeConversionException(value);
    }
}
