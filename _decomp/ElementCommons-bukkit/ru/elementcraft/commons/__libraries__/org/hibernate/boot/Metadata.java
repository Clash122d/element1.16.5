// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;

public interface Metadata extends Mapping
{
    SessionFactoryBuilder getSessionFactoryBuilder();
    
    SessionFactory buildSessionFactory();
    
    UUID getUUID();
    
    Database getDatabase();
    
    Collection<PersistentClass> getEntityBindings();
    
    PersistentClass getEntityBinding(final String p0);
    
    Collection<ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection> getCollectionBindings();
    
    ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection getCollectionBinding(final String p0);
    
    Map<String, String> getImports();
    
    NamedHqlQueryDefinition getNamedHqlQueryMapping(final String p0);
    
    void visitNamedHqlQueryDefinitions(final Consumer<NamedHqlQueryDefinition> p0);
    
    NamedNativeQueryDefinition getNamedNativeQueryMapping(final String p0);
    
    void visitNamedNativeQueryDefinitions(final Consumer<NamedNativeQueryDefinition> p0);
    
    NamedProcedureCallDefinition getNamedProcedureCallMapping(final String p0);
    
    void visitNamedProcedureCallDefinition(final Consumer<NamedProcedureCallDefinition> p0);
    
    NamedResultSetMappingDescriptor getResultSetMapping(final String p0);
    
    void visitNamedResultSetMappingDefinition(final Consumer<NamedResultSetMappingDescriptor> p0);
    
    TypeDefinition getTypeDefinition(final String p0);
    
    Map<String, FilterDefinition> getFilterDefinitions();
    
    FilterDefinition getFilterDefinition(final String p0);
    
    FetchProfile getFetchProfile(final String p0);
    
    Collection<FetchProfile> getFetchProfiles();
    
    NamedEntityGraphDefinition getNamedEntityGraph(final String p0);
    
    Map<String, NamedEntityGraphDefinition> getNamedEntityGraphs();
    
    IdentifierGeneratorDefinition getIdentifierGenerator(final String p0);
    
    Collection<Table> collectTableMappings();
    
    Map<String, SqmFunctionDescriptor> getSqlFunctionMap();
    
    Set<String> getContributors();
}
