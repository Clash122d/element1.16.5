// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public interface PrimeAmongSecondarySupertypes
{
    default ManagedEntity asManagedEntity() {
        return null;
    }
    
    default PersistentAttributeInterceptable asPersistentAttributeInterceptable() {
        return null;
    }
    
    default SelfDirtinessTracker asSelfDirtinessTracker() {
        return null;
    }
    
    default Managed asManaged() {
        return null;
    }
    
    default ManagedComposite asManagedComposite() {
        return null;
    }
    
    default ManagedMappedSuperclass asManagedMappedSuperclass() {
        return null;
    }
    
    default CompositeOwner asCompositeOwner() {
        return null;
    }
    
    default CompositeTracker asCompositeTracker() {
        return null;
    }
    
    default HibernateProxy asHibernateProxy() {
        return null;
    }
    
    default ProxyConfiguration asProxyConfiguration() {
        return null;
    }
}
