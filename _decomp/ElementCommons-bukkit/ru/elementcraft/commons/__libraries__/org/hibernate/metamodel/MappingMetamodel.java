// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface MappingMetamodel
{
    TypeConfiguration getTypeConfiguration();
    
    MappingModelExpressible<?> resolveMappingExpressible(final SqmExpressible<?> p0, final Function<NavigablePath, TableGroup> p1);
    
     <T> BindableType<T> resolveQueryParameterType(final Class<T> p0);
    
    void forEachEntityDescriptor(final Consumer<EntityPersister> p0);
    
    Stream<EntityPersister> streamEntityDescriptors();
    
    EntityPersister getEntityDescriptor(final String p0);
    
    EntityPersister getEntityDescriptor(final NavigableRole p0);
    
    EmbeddableValuedModelPart getEmbeddableValuedModelPart(final NavigableRole p0);
    
    EntityPersister getEntityDescriptor(final Class<?> p0);
    
    EntityPersister findEntityDescriptor(final String p0);
    
    EntityPersister findEntityDescriptor(final Class<?> p0);
    
    boolean isEntityClass(final Class<?> p0);
    
    EntityPersister locateEntityDescriptor(final Class<?> p0);
    
    @Deprecated(since = "6.0")
    default EntityPersister locateEntityPersister(final Class<?> byClass) {
        return this.locateEntityDescriptor(byClass);
    }
    
    @Deprecated(since = "6.0")
    EntityPersister locateEntityPersister(final String p0);
    
    String getImportedName(final String p0);
    
    void forEachCollectionDescriptor(final Consumer<CollectionPersister> p0);
    
    Stream<CollectionPersister> streamCollectionDescriptors();
    
    CollectionPersister getCollectionDescriptor(final String p0);
    
    CollectionPersister getCollectionDescriptor(final NavigableRole p0);
    
    CollectionPersister findCollectionDescriptor(final NavigableRole p0);
    
    CollectionPersister findCollectionDescriptor(final String p0);
    
    RootGraph<?> findNamedGraph(final String p0);
    
     <T> void addNamedEntityGraph(final String p0, final RootGraphImplementor<T> p1);
    
    void forEachNamedGraph(final Consumer<RootGraph<?>> p0);
    
    RootGraph<?> defaultGraph(final String p0);
    
    RootGraph<?> defaultGraph(final Class p0);
    
    RootGraph<?> defaultGraph(final EntityPersister p0);
    
    RootGraph<?> defaultGraph(final EntityDomainType<?> p0);
    
    List<RootGraph<?>> findRootGraphsForType(final Class p0);
    
    List<RootGraph<?>> findRootGraphsForType(final String p0);
    
    List<RootGraph<?>> findRootGraphsForType(final EntityPersister p0);
}
