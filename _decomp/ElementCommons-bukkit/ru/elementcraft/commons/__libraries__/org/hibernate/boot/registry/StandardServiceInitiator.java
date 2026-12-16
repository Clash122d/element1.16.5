// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface StandardServiceInitiator<R extends Service> extends ServiceInitiator<R>
{
    R initiateService(final Map<String, Object> p0, final ServiceRegistryImplementor p1);
}
