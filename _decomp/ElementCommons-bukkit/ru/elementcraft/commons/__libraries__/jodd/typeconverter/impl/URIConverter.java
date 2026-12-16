// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import java.net.URISyntaxException;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.net.URL;
import java.io.File;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class URIConverter implements TypeConverter<URI>
{
    @Override
    public URI convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof URI) {
            return (URI)value;
        }
        if (value instanceof File) {
            final File file = (File)value;
            return file.toURI();
        }
        if (value instanceof URL) {
            final URL url = (URL)value;
            try {
                return url.toURI();
            }
            catch (final URISyntaxException usex) {
                throw new TypeConversionException(value, usex);
            }
        }
        try {
            return new URI(value.toString());
        }
        catch (final URISyntaxException usex2) {
            throw new TypeConversionException(value, usex2);
        }
    }
}
