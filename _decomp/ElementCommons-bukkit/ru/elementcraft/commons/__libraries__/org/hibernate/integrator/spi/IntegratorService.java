// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface IntegratorService extends Service
{
    Iterable<Integrator> getIntegrators();
}
