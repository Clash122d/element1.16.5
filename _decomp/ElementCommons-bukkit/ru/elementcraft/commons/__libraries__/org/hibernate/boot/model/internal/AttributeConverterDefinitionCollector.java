// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.AttributeConverterInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterRegistry;

@Deprecated(since = "6.2", forRemoval = true)
@Remove
public interface AttributeConverterDefinitionCollector extends ConverterRegistry
{
    void addAttributeConverter(final AttributeConverterInfo p0);
}
