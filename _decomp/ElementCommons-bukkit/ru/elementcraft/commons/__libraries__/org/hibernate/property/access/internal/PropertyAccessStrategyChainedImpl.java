// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyChainedImpl implements PropertyAccessStrategy
{
    private final PropertyAccessStrategy[] chain;
    
    public PropertyAccessStrategyChainedImpl(final PropertyAccessStrategy... chain) {
        this.chain = chain;
    }
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        final PropertyAccessStrategy[] chain = this.chain;
        final int length = chain.length;
        int i = 0;
        while (i < length) {
            final PropertyAccessStrategy candidate = chain[i];
            try {
                return candidate.buildPropertyAccess(containerJavaType, propertyName, true);
            }
            catch (final Exception ex) {
                ++i;
                continue;
            }
            break;
        }
        throw new PropertyNotFoundException("Could not resolve PropertyAccess for " + propertyName + " on " + containerJavaType);
    }
}
