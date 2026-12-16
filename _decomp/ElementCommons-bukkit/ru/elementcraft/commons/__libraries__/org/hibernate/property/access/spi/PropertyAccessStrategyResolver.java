// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface PropertyAccessStrategyResolver extends Service
{
    PropertyAccessStrategy resolvePropertyAccessStrategy(final Class<?> p0, final String p1, final RepresentationMode p2);
}
