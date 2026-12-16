// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.util.Map;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.sql.Driver;

interface ConnectionCreatorFactory
{
    ConnectionCreator create(final Driver p0, final ServiceRegistryImplementor p1, final String p2, final Properties p3, final Boolean p4, final Integer p5, final String p6, final Map<String, Object> p7);
}
