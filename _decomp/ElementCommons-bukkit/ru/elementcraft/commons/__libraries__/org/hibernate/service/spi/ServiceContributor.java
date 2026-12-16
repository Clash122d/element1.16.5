// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface ServiceContributor
{
    void contribute(final StandardServiceRegistryBuilder p0);
}
