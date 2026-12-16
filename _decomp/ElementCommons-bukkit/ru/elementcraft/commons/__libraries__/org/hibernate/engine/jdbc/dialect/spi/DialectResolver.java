// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@JavaServiceLoadable
public interface DialectResolver extends Service
{
    Dialect resolveDialect(final DialectResolutionInfo p0);
}
