// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;

public interface TypeConverter
{
    Object convert(final String value, final TypeLiteral<?> toType);
}
