// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface DialectFactory extends Service
{
    Dialect buildDialect(final Map<String, Object> p0, final DialectResolutionInfoSource p1) throws HibernateException;
}
