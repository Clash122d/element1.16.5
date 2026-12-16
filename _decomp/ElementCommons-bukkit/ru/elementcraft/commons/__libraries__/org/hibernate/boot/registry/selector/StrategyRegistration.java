// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector;

public interface StrategyRegistration<T>
{
    Class<T> getStrategyRole();
    
    Iterable<String> getSelectorNames();
    
    Class<? extends T> getStrategyImplementation();
}
