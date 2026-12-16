// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface AttributeConverter<X, Y>
{
    Y convertToDatabaseColumn(final X p0);
    
    X convertToEntityAttribute(final Y p0);
}
