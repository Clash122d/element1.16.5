// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EmbeddableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;

@Incubating
public interface JpaMetamodel extends Metamodel
{
    TypeConfiguration getTypeConfiguration();
    
    ServiceRegistry getServiceRegistry();
    
     <X> ManagedDomainType<X> managedType(final String p0);
    
     <X> EntityDomainType<X> entity(final String p0);
    
     <X> EmbeddableDomainType<X> embeddable(final String p0);
    
     <X> EntityDomainType<X> getHqlEntityReference(final String p0);
    
     <X> EntityDomainType<X> resolveHqlEntityReference(final String p0);
    
     <X> ManagedDomainType<X> findManagedType(final Class<X> p0);
    
     <X> EntityDomainType<X> findEntityType(final Class<X> p0);
    
    String qualifyImportableName(final String p0);
    
    Set<String> getEnumTypesForValue(final String p0);
    
    EnumJavaType<?> getEnumType(final String p0);
    
     <E extends Enum<E>> E enumValue(final EnumJavaType<E> p0, final String p1);
    
    JavaType<?> getJavaConstantType(final String p0, final String p1);
    
     <T> T getJavaConstant(final String p0, final String p1);
    
     <X> ManagedDomainType<X> managedType(final Class<X> p0);
    
     <X> EntityDomainType<X> entity(final Class<X> p0);
    
     <X> EmbeddableDomainType<X> embeddable(final Class<X> p0);
    
    Set<ManagedType<?>> getManagedTypes();
    
    Set<EntityType<?>> getEntities();
    
    Set<EmbeddableType<?>> getEmbeddables();
    
     <T> void addNamedEntityGraph(final String p0, final RootGraphImplementor<T> p1);
    
     <T> RootGraphImplementor<T> findEntityGraphByName(final String p0);
    
     <T> List<RootGraphImplementor<? super T>> findEntityGraphsByJavaType(final Class<T> p0);
    
    JpaCompliance getJpaCompliance();
}
