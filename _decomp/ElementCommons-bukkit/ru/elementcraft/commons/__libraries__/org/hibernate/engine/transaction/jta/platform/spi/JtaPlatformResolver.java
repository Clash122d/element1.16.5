// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface JtaPlatformResolver extends Service
{
    JtaPlatform resolveJtaPlatform(final Map p0, final ServiceRegistryImplementor p1);
}
