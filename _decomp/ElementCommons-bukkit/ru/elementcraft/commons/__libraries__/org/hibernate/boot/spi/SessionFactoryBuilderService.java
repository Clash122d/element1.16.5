// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.MetadataImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface SessionFactoryBuilderService extends Service
{
    SessionFactoryBuilderImplementor createSessionFactoryBuilder(final MetadataImpl p0, final BootstrapContext p1);
}
