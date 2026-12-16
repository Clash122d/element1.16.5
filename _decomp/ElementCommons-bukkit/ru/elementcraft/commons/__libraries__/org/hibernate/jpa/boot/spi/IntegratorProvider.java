// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi.Integrator;
import java.util.List;

public interface IntegratorProvider
{
    List<Integrator> getIntegrators();
}
