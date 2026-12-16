// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface NamedObjectRepository
{
    NamedSqmQueryMemento getSqmQueryMemento(final String p0);
    
    void visitSqmQueryMementos(final Consumer<NamedSqmQueryMemento> p0);
    
    void registerSqmQueryMemento(final String p0, final NamedSqmQueryMemento p1);
    
    NamedNativeQueryMemento getNativeQueryMemento(final String p0);
    
    void visitNativeQueryMementos(final Consumer<NamedNativeQueryMemento> p0);
    
    void registerNativeQueryMemento(final String p0, final NamedNativeQueryMemento p1);
    
    NamedCallableQueryMemento getCallableQueryMemento(final String p0);
    
    void visitCallableQueryMementos(final Consumer<NamedCallableQueryMemento> p0);
    
    void registerCallableQueryMemento(final String p0, final NamedCallableQueryMemento p1);
    
    NamedResultSetMappingMemento getResultSetMappingMemento(final String p0);
    
    void visitResultSetMappingMementos(final Consumer<NamedResultSetMappingMemento> p0);
    
    void registerResultSetMappingMemento(final String p0, final NamedResultSetMappingMemento p1);
    
    Map<String, HibernateException> checkNamedQueries(final QueryEngine p0);
    
    void validateNamedQueries(final QueryEngine p0);
    
    NamedQueryMemento resolve(final SessionFactoryImplementor p0, final MetadataImplementor p1, final String p2);
    
    void prepare(final SessionFactoryImplementor p0, final Metadata p1);
    
    void close();
}
