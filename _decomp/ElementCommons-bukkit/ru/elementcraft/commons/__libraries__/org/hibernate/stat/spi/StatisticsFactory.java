// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface StatisticsFactory
{
    StatisticsImplementor buildStatistics(final SessionFactoryImplementor p0);
}
