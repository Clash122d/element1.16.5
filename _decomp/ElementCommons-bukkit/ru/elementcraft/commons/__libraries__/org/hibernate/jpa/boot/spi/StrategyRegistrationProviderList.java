// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistrationProvider;
import java.util.List;

public interface StrategyRegistrationProviderList
{
    List<StrategyRegistrationProvider> getStrategyRegistrationProviders();
}
