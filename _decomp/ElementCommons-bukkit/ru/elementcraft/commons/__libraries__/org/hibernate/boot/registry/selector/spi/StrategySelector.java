// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi;

import java.util.Collection;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface StrategySelector extends Service
{
     <T> void registerStrategyImplementor(final Class<T> p0, final String p1, final Class<? extends T> p2);
    
     <T> void unRegisterStrategyImplementor(final Class<T> p0, final Class<? extends T> p1);
    
     <T> Class<? extends T> selectStrategyImplementor(final Class<T> p0, final String p1);
    
     <T> T resolveStrategy(final Class<T> p0, final Object p1);
    
     <T> T resolveDefaultableStrategy(final Class<T> p0, final Object p1, final T p2);
    
     <T> T resolveDefaultableStrategy(final Class<T> p0, final Object p1, final Callable<T> p2);
    
     <T> T resolveStrategy(final Class<T> p0, final Object p1, final Callable<T> p2, final StrategyCreator<T> p3);
    
     <T> T resolveStrategy(final Class<T> p0, final Object p1, final T p2, final StrategyCreator<T> p3);
    
     <T> Collection<Class<? extends T>> getRegisteredStrategyImplementors(final Class<T> p0);
}
