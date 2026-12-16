// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ProvidedInstanceManagedBeanImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SpecialOneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MetaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelCreationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.BootLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.DelayedParameterizedTypeBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class MappingHelper
{
    private static final Properties EMPTY_PROPERTIES;
    
    private MappingHelper() {
    }
    
    public static CollectionType customCollection(final String typeName, final Properties typeParameters, final String role, final String propertyRef, final MetadataImplementor metadata) {
        final Class<? extends UserCollectionType> userCollectionTypeClass = metadata.getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class).classForName(typeName);
        final boolean hasParameters = CollectionHelper.isNotEmpty(typeParameters);
        ManagedBean<? extends UserCollectionType> userTypeBean;
        if (!metadata.getMetadataBuildingOptions().isAllowExtensionsInCdi()) {
            userTypeBean = createLocalUserCollectionTypeBean(role, userCollectionTypeClass, hasParameters, (Map<String, String>)typeParameters);
        }
        else {
            final ManagedBean<? extends UserCollectionType> userCollectionTypeBean = metadata.getMetadataBuildingOptions().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(userCollectionTypeClass);
            if (hasParameters) {
                if (ParameterizedType.class.isAssignableFrom(userCollectionTypeBean.getBeanClass())) {
                    final Properties copy = new Properties();
                    copy.putAll(typeParameters);
                    userTypeBean = new DelayedParameterizedTypeBean<UserCollectionType>(userCollectionTypeBean, copy);
                }
                else {
                    BootLogging.BOOT_LOGGER.debugf("`@CollectionType` (%s) specified parameters, but the implementation does not implement `%s` which is used to inject them - `%s`", role, ParameterizedType.class.getName(), userCollectionTypeClass.getName());
                    userTypeBean = userCollectionTypeBean;
                }
            }
            else {
                userTypeBean = userCollectionTypeBean;
            }
        }
        return new CustomCollectionType(userTypeBean, role, propertyRef);
    }
    
    public static void injectParameters(final Object type, final Properties parameters) {
        if (type instanceof ParameterizedType) {
            ((ParameterizedType)type).setParameterValues((parameters == null) ? MappingHelper.EMPTY_PROPERTIES : parameters);
        }
        else if (parameters != null && !parameters.isEmpty()) {
            MappingModelCreationLogging.MAPPING_MODEL_CREATION_MESSAGE_LOGGER.debugf("UserCollectionType impl does not implement ParameterizedType but parameters were present : `%s`", type.getClass().getName());
        }
    }
    
    public static void injectParameters(final Object type, final Supplier<Properties> parameterAccess) {
        injectParameters(type, parameterAccess.get());
    }
    
    public static AnyType anyMapping(Type metaType, final Type identifierType, final Map<Object, String> metaValueToEntityNameMap, final boolean lazy, final MetadataBuildingContext buildingContext) {
        if (metaValueToEntityNameMap != null) {
            metaType = new MetaType(metaValueToEntityNameMap, metaType);
        }
        return new AnyType(buildingContext.getBootstrapContext().getTypeConfiguration(), metaType, identifierType, lazy);
    }
    
    public static ManyToOneType manyToOne(final String referencedEntityName, final boolean referenceToPrimaryKey, final String referencedPropertyName, final String propertyName, final boolean isLogicalOneToOne, final boolean lazy, final boolean unwrapProxy, final boolean ignoreNotFound, final MetadataBuildingContext buildingContext) {
        return new ManyToOneType(buildingContext.getBootstrapContext().getTypeConfiguration(), referencedEntityName, referenceToPrimaryKey, referencedPropertyName, propertyName, lazy, unwrapProxy, ignoreNotFound, isLogicalOneToOne);
    }
    
    public static SpecialOneToOneType specialOneToOne(final String referencedEntityName, final ForeignKeyDirection foreignKeyType, final boolean referenceToPrimaryKey, final String referencedPropertyName, final boolean lazy, final boolean unwrapProxy, final String owningEntityName, final String owningEntityPropertyName, final boolean constrained, final MetadataBuildingContext buildingContext) {
        return new SpecialOneToOneType(buildingContext.getBootstrapContext().getTypeConfiguration(), referencedEntityName, foreignKeyType, referenceToPrimaryKey, referencedPropertyName, lazy, unwrapProxy, owningEntityName, owningEntityPropertyName, constrained);
    }
    
    public static OneToOneType oneToOne(final String referencedEntityName, final ForeignKeyDirection foreignKeyType, final boolean referenceToPrimaryKey, final String referencedPropertyName, final boolean lazy, final boolean unwrapProxy, final String owningEntityName, final String owningEntityPropertyName, final boolean constrained, final MetadataBuildingContext buildingContext) {
        return new OneToOneType(buildingContext.getBootstrapContext().getTypeConfiguration(), referencedEntityName, foreignKeyType, referenceToPrimaryKey, referencedPropertyName, lazy, unwrapProxy, owningEntityName, owningEntityPropertyName, constrained);
    }
    
    public static ManagedBean<UserCollectionType> createLocalUserCollectionTypeBean(final String role, final Class<? extends UserCollectionType> implementation, final boolean hasParameters, final Map<String, String> parameters) {
        final UserCollectionType userCollectionType = FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(implementation);
        if (hasParameters) {
            if (userCollectionType instanceof ParameterizedType) {
                final Properties properties = new Properties();
                properties.putAll(parameters);
                ((ParameterizedType)userCollectionType).setParameterValues(properties);
            }
            else {
                BootLogging.BOOT_LOGGER.debugf("`@CollectionType` (%s) specified parameters, but the implementation does not implement `%s` which is used to inject them - `%s`", role, ParameterizedType.class.getName(), implementation.getName());
            }
        }
        return new ProvidedInstanceManagedBeanImpl<UserCollectionType>(userCollectionType);
    }
    
    public static void checkPropertyColumnDuplication(final Set<String> distinctColumns, final List<Property> properties, final String owner) throws MappingException {
        for (final Property prop : properties) {
            if (prop.isUpdateable() || prop.isInsertable()) {
                prop.getValue().checkColumnDuplication(distinctColumns, owner);
            }
        }
    }
    
    static {
        EMPTY_PROPERTIES = new Properties();
    }
}
