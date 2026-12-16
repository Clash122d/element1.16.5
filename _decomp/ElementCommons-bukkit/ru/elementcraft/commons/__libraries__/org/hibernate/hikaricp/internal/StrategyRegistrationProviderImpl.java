// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.hikaricp.internal;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.SimpleStrategyRegistrationImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistrationProvider;

public final class StrategyRegistrationProviderImpl implements StrategyRegistrationProvider
{
    @Override
    public Iterable<StrategyRegistration> getStrategyRegistrations() {
        final SimpleStrategyRegistrationImpl<ConnectionProvider> strategyRegistration = new SimpleStrategyRegistrationImpl<ConnectionProvider>(ConnectionProvider.class, HikariCPConnectionProvider.class, new String[] { "hikari", "hikaricp", HikariCPConnectionProvider.class.getSimpleName(), "ru.elementcraft.commons.__libraries__.org.hibernate.connection.HikariCPConnectionProvider" });
        return (Iterable<StrategyRegistration>)Collections.singleton(strategyRegistration);
    }
}
