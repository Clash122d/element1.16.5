// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.NativeQueryInterpreterInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CacheInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.StatisticsInitiator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;
import java.util.List;

public final class StandardSessionFactoryServiceInitiators
{
    public static List<SessionFactoryServiceInitiator<?>> buildStandardServiceInitiatorList() {
        final ArrayList<SessionFactoryServiceInitiator<?>> serviceInitiators = new ArrayList<SessionFactoryServiceInitiator<?>>();
        serviceInitiators.add(StatisticsInitiator.INSTANCE);
        serviceInitiators.add(CacheInitiator.INSTANCE);
        serviceInitiators.add(NativeQueryInterpreterInitiator.INSTANCE);
        return serviceInitiators;
    }
    
    private StandardSessionFactoryServiceInitiators() {
    }
}
