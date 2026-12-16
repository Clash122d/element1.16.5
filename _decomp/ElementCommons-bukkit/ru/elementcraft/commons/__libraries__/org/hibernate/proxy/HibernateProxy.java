// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PrimeAmongSecondarySupertypes;
import java.io.Serializable;

public interface HibernateProxy extends Serializable, PrimeAmongSecondarySupertypes
{
    default LazyInitializer extractLazyInitializer(final Object object) {
        if (object instanceof PrimeAmongSecondarySupertypes) {
            final PrimeAmongSecondarySupertypes t = (PrimeAmongSecondarySupertypes)object;
            final HibernateProxy hibernateProxy = t.asHibernateProxy();
            if (hibernateProxy != null) {
                return hibernateProxy.getHibernateLazyInitializer();
            }
        }
        return null;
    }
    
    Object writeReplace();
    
    LazyInitializer getHibernateLazyInitializer();
    
    @Internal
    default HibernateProxy asHibernateProxy() {
        return this;
    }
}
