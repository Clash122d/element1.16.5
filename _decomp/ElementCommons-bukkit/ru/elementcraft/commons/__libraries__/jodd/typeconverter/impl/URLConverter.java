// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.net.URI;
import java.net.MalformedURLException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import ru.elementcraft.commons.__libraries__.jodd.io.FileUtil;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class URLConverter implements TypeConverter<URL>
{
    @Override
    public URL convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof URL) {
            return (URL)value;
        }
        if (value instanceof File) {
            final File file = (File)value;
            try {
                return FileUtil.toURL(file);
            }
            catch (final MalformedURLException muex) {
                throw new TypeConversionException(value, muex);
            }
        }
        if (value instanceof URI) {
            final URI uri = (URI)value;
            try {
                return uri.toURL();
            }
            catch (final MalformedURLException muex) {
                throw new TypeConversionException(value, muex);
            }
        }
        try {
            return new URL(value.toString());
        }
        catch (final MalformedURLException muex2) {
            throw new TypeConversionException(value, muex2);
        }
    }
}
