// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.SubGraphImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;

public class DomainModelHelper
{
    public static <T, S extends T> ManagedDomainType<S> resolveSubType(final ManagedDomainType<T> baseType, final String subTypeName, final JpaMetamodel jpaMetamodel) {
        if (baseType instanceof EmbeddableDomainType) {
            return (ManagedDomainType<S>)baseType;
        }
        final ManagedDomainType<S> subManagedType = (ManagedDomainType<S>)jpaMetamodel.resolveHqlEntityReference(subTypeName);
        if (subManagedType != null) {
            return subManagedType;
        }
        try {
            final Class<?> javaType = jpaMetamodel.getServiceRegistry().requireService(ClassLoaderService.class).classForName(subTypeName);
            return jpaMetamodel.managedType((Class<S>)javaType);
        }
        catch (final Exception ex) {
            throw new IllegalArgumentException("Unknown subtype name (" + baseType.getTypeName() + ") : " + subTypeName);
        }
    }
    
    static boolean isCompatible(final PersistentAttribute<?, ?> attribute1, final PersistentAttribute<?, ?> attribute2, final JpaMetamodelImplementor jpaMetamodel) {
        if (attribute1 == attribute2) {
            return true;
        }
        final MappingMetamodel runtimeMetamodels = jpaMetamodel.getMappingMetamodel();
        final ModelPart modelPart1 = getEntityAttributeModelPart(attribute1, attribute1.getDeclaringType(), runtimeMetamodels);
        final ModelPart modelPart2 = getEntityAttributeModelPart(attribute2, attribute2.getDeclaringType(), runtimeMetamodels);
        return modelPart1 != null && modelPart2 != null && MappingModelHelper.isCompatibleModelPart(modelPart1, modelPart2);
    }
    
    static ModelPart getEntityAttributeModelPart(final PersistentAttribute<?, ?> attribute, final ManagedDomainType<?> domainType, final MappingMetamodel mappingMetamodel) {
        if (domainType instanceof EntityDomainType) {
            final EntityMappingType entity = mappingMetamodel.getEntityDescriptor(domainType.getTypeName());
            return entity.findSubPart(attribute.getName());
        }
        ModelPart candidate = null;
        for (final ManagedDomainType<?> subType : domainType.getSubTypes()) {
            final ModelPart modelPart = getEntityAttributeModelPart(attribute, subType, mappingMetamodel);
            if (modelPart != null) {
                if (candidate != null && !MappingModelHelper.isCompatibleModelPart(candidate, modelPart)) {
                    return null;
                }
                candidate = modelPart;
            }
        }
        return candidate;
    }
    
    public static <J, S> ManagedDomainType<S> findSubType(final ManagedDomainType<J> type, final Class<S> subtype) {
        if (type.getBindableJavaType() == subtype) {
            final ManagedDomainType<S> result = (ManagedDomainType<S>)type;
            return result;
        }
        for (final ManagedDomainType<? extends J> candidate : type.getSubTypes()) {
            if (candidate.getBindableJavaType() == subtype) {
                final ManagedDomainType<S> result2 = (ManagedDomainType<S>)candidate;
                return result2;
            }
        }
        for (final ManagedDomainType<? extends J> candidate : type.getSubTypes()) {
            final ManagedDomainType<S> candidateSubtype = (ManagedDomainType<S>)findSubType(candidate, (Class<Object>)subtype);
            if (candidateSubtype != null) {
                return candidateSubtype;
            }
        }
        throw new IllegalArgumentException("The class '" + subtype.getName() + "' is not a mapped subtype of '" + type.getTypeName());
    }
    
    public static <J, S> SubGraphImplementor<S> makeSubGraph(final ManagedDomainType<J> type, final Class<S> subtype) {
        if (type.getBindableJavaType().isAssignableFrom(subtype)) {
            return new SubGraphImpl<S>((ManagedDomainType<S>)type, true);
        }
        throw new IllegalArgumentException(String.format("Type '%s' cannot be treated as subtype '%s'", type.getTypeName(), subtype.getName()));
    }
}
