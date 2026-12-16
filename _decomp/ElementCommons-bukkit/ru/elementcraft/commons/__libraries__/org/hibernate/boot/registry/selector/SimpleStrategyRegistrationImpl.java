// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector;

import java.util.Arrays;

public class SimpleStrategyRegistrationImpl<T> implements StrategyRegistration<T>
{
    private final Class<T> strategyRole;
    private final Class<? extends T> strategyImplementation;
    private final Iterable<String> selectorNames;
    
    public SimpleStrategyRegistrationImpl(final Class<T> strategyRole, final Class<? extends T> strategyImplementation, final Iterable<String> selectorNames) {
        this.strategyRole = strategyRole;
        this.strategyImplementation = strategyImplementation;
        this.selectorNames = selectorNames;
    }
    
    public SimpleStrategyRegistrationImpl(final Class<T> strategyRole, final Class<? extends T> strategyImplementation, final String... selectorNames) {
        this(strategyRole, strategyImplementation, Arrays.asList(selectorNames));
    }
    
    @Override
    public Class<T> getStrategyRole() {
        return this.strategyRole;
    }
    
    @Override
    public Iterable<String> getSelectorNames() {
        return this.selectorNames;
    }
    
    @Override
    public Class<? extends T> getStrategyImplementation() {
        return this.strategyImplementation;
    }
}
