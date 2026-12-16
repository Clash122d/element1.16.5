// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface SessionFactoryBuilderFactory
{
    SessionFactoryBuilder getSessionFactoryBuilder(final MetadataImplementor p0, final SessionFactoryBuilderImplementor p1);
}
