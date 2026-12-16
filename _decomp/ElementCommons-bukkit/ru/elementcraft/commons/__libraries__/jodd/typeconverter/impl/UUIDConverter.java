// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter.impl;

import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConversionException;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jodd.typeconverter.TypeConverter;

public class UUIDConverter implements TypeConverter<UUID>
{
    @Override
    public UUID convert(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof UUID) {
            return (UUID)value;
        }
        if (value instanceof CharSequence) {
            return UUID.fromString(value.toString());
        }
        final Class valueClass = value.getClass();
        if (valueClass.isArray() && valueClass.getComponentType() == Byte.TYPE) {
            return UUID.nameUUIDFromBytes((byte[])value);
        }
        throw new TypeConversionException(value);
    }
}
