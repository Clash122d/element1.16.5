// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public interface StandardConverter<O, R> extends AttributeConverter<O, R>, BasicValueConverter<O, R>
{
}
