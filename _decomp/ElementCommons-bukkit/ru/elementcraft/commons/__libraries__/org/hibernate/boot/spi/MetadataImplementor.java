// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;

public interface MetadataImplementor extends Metadata
{
    MetadataBuildingOptions getMetadataBuildingOptions();
    
    TypeConfiguration getTypeConfiguration();
    
    SqmFunctionRegistry getFunctionRegistry();
    
    NamedObjectRepository buildNamedQueryRepository(final SessionFactoryImplementor p0);
    
    @Incubating
    void orderColumns(final boolean p0);
    
    void validate() throws MappingException;
    
    Set<MappedSuperclass> getMappedSuperclassMappingsCopy();
    
    void initSessionFactory(final SessionFactoryImplementor p0);
    
    void visitRegisteredComponents(final Consumer<Component> p0);
    
    Component getGenericComponent(final Class<?> p0);
    
    DiscriminatorType<?> resolveEmbeddableDiscriminatorType(final Class<?> p0, final Supplier<DiscriminatorType<?>> p1);
}
