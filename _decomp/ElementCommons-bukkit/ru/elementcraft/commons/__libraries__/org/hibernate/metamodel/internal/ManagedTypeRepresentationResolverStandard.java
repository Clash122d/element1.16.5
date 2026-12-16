// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ManagedTypeRepresentationResolver;

public class ManagedTypeRepresentationResolverStandard implements ManagedTypeRepresentationResolver
{
    public static final ManagedTypeRepresentationResolverStandard INSTANCE;
    
    @Override
    public EntityRepresentationStrategy resolveStrategy(final PersistentClass bootDescriptor, final EntityPersister runtimeDescriptor, final RuntimeModelCreationContext creationContext) {
        RepresentationMode representation = null;
        if (representation == null) {
            if (bootDescriptor.getMappedClass() == null) {
                representation = RepresentationMode.MAP;
            }
            else {
                representation = RepresentationMode.POJO;
            }
        }
        if (representation == RepresentationMode.MAP) {
            return new EntityRepresentationStrategyMap(bootDescriptor, creationContext);
        }
        return new EntityRepresentationStrategyPojoStandard(bootDescriptor, runtimeDescriptor, creationContext);
    }
    
    @Override
    public EmbeddableRepresentationStrategy resolveStrategy(final Component bootDescriptor, final Supplier<EmbeddableMappingType> runtimeDescriptorAccess, final RuntimeModelCreationContext creationContext) {
        RepresentationMode representation;
        if (bootDescriptor.getComponentClassName() == null) {
            representation = RepresentationMode.MAP;
        }
        else {
            representation = RepresentationMode.POJO;
        }
        CompositeUserType<?> compositeUserType;
        if (bootDescriptor.getTypeName() != null) {
            final Class<CompositeUserType<?>> userTypeClass = creationContext.getBootstrapContext().getClassLoaderAccess().classForName(bootDescriptor.getTypeName());
            if (!creationContext.getBootModel().getMetadataBuildingOptions().isAllowExtensionsInCdi()) {
                compositeUserType = FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(userTypeClass);
            }
            else {
                compositeUserType = creationContext.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(userTypeClass).getBeanInstance();
            }
        }
        else {
            compositeUserType = null;
        }
        EmbeddableInstantiator customInstantiator;
        if (bootDescriptor.getCustomInstantiator() != null) {
            final Class<? extends EmbeddableInstantiator> instantiatorClass = bootDescriptor.getCustomInstantiator();
            if (!creationContext.getBootModel().getMetadataBuildingOptions().isAllowExtensionsInCdi()) {
                customInstantiator = FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(instantiatorClass);
            }
            else {
                customInstantiator = (EmbeddableInstantiator)creationContext.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(instantiatorClass).getBeanInstance();
            }
        }
        else if (compositeUserType != null) {
            customInstantiator = new EmbeddableCompositeUserTypeInstantiator((CompositeUserType<Object>)compositeUserType);
        }
        else if (bootDescriptor.getComponentClassName() != null && ReflectHelper.isRecord(bootDescriptor.getComponentClass())) {
            if (bootDescriptor.sortProperties() == null) {
                customInstantiator = new EmbeddableInstantiatorRecordStandard(bootDescriptor.getComponentClass());
            }
            else {
                customInstantiator = EmbeddableInstantiatorRecordIndirecting.of(bootDescriptor.getComponentClass(), bootDescriptor.getPropertyNames());
            }
        }
        else if (bootDescriptor.getInstantiator() != null) {
            bootDescriptor.sortProperties();
            customInstantiator = EmbeddableInstantiatorPojoIndirecting.of(bootDescriptor.getPropertyNames(), bootDescriptor.getInstantiator(), bootDescriptor.getInstantiatorPropertyNames());
        }
        else {
            customInstantiator = null;
        }
        if (representation == RepresentationMode.MAP) {
            return new EmbeddableRepresentationStrategyMap(bootDescriptor, runtimeDescriptorAccess, customInstantiator, creationContext);
        }
        return new EmbeddableRepresentationStrategyPojo(bootDescriptor, runtimeDescriptorAccess, customInstantiator, (CompositeUserType<Object>)compositeUserType, creationContext);
    }
    
    static {
        INSTANCE = new ManagedTypeRepresentationResolverStandard();
    }
}
