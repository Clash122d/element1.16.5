// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JdbcValuesMappingProducer
{
    JdbcValuesMapping resolve(final JdbcValuesMetadata p0, final LoadQueryInfluencers p1, final SessionFactoryImplementor p2);
    
    void addAffectedTableNames(final Set<String> p0, final SessionFactoryImplementor p1);
    
    default JdbcValuesMappingProducer cacheKeyInstance() {
        return this;
    }
}
