// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;

@Incubating
public interface ResultSetMapping extends JdbcValuesMappingProducer
{
    String getMappingIdentifier();
    
    boolean isDynamic();
    
    int getNumberOfResultBuilders();
    
    List<ResultBuilder> getResultBuilders();
    
    void visitResultBuilders(final BiConsumer<Integer, ResultBuilder> p0);
    
    void visitLegacyFetchBuilders(final Consumer<DynamicFetchBuilderLegacy> p0);
    
    void addResultBuilder(final ResultBuilder p0);
    
    void addLegacyFetchBuilder(final DynamicFetchBuilderLegacy p0);
    
    NamedResultSetMappingMemento toMemento(final String p0);
    
    default ResultSetMapping resolveResultSetMapping(final String name, final SessionFactoryImplementor sessionFactory) {
        return resolveResultSetMapping(name, false, sessionFactory);
    }
    
    default ResultSetMapping resolveResultSetMapping(final String name, final boolean isDynamic, final SessionFactoryImplementor sessionFactory) {
        return sessionFactory.getFastSessionServices().getJdbcValuesMappingProducerProvider().buildResultSetMapping(name, isDynamic, sessionFactory);
    }
}
