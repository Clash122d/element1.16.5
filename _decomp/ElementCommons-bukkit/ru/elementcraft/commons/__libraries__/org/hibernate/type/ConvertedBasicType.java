// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;

public interface ConvertedBasicType<J> extends BasicType<J>
{
    BasicValueConverter<J, ?> getValueConverter();
}
