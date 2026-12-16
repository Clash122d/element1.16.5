// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

@Deprecated(since = "6.2")
@Remove
public class NoAttributeConverter<O, R> implements AttributeConverter<O, R>
{
    @Override
    public R convertToDatabaseColumn(final Object attribute) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public O convertToEntityAttribute(final Object dbData) {
        throw new UnsupportedOperationException();
    }
}
