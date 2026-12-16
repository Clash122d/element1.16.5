// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.members.ResolvedMember;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.AutoApplicableConverterDescriptor;

public class AutoApplicableConverterDescriptorStandardImpl implements AutoApplicableConverterDescriptor
{
    private final ConverterDescriptor linkedConverterDescriptor;
    
    public AutoApplicableConverterDescriptorStandardImpl(final ConverterDescriptor linkedConverterDescriptor) {
        this.linkedConverterDescriptor = linkedConverterDescriptor;
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForAttribute(final XProperty xProperty, final MetadataBuildingContext context) {
        final ResolvedType attributeType = ConverterHelper.resolveAttributeType(xProperty, context);
        return ConverterHelper.typesMatch(this.linkedConverterDescriptor.getDomainValueResolvedType(), attributeType) ? this.linkedConverterDescriptor : null;
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForCollectionElement(final XProperty xProperty, final MetadataBuildingContext context) {
        final ResolvedMember<?> collectionMember = ConverterHelper.resolveMember(xProperty, context);
        final Class<?> erasedType = collectionMember.getType().getErasedType();
        ResolvedType elementType;
        if (Map.class.isAssignableFrom(erasedType)) {
            final List<ResolvedType> typeArguments = collectionMember.getType().typeParametersFor(Map.class);
            if (typeArguments.size() < 2) {
                return null;
            }
            elementType = typeArguments.get(1);
        }
        else if (Collection.class.isAssignableFrom(erasedType)) {
            final List<ResolvedType> typeArguments = collectionMember.getType().typeParametersFor(Collection.class);
            if (typeArguments.isEmpty()) {
                return null;
            }
            elementType = typeArguments.get(0);
        }
        else {
            if (!erasedType.isArray()) {
                throw new HibernateException("Attribute was neither a Collection nor a Map : " + erasedType);
            }
            elementType = collectionMember.getType().getArrayElementType();
        }
        return ConverterHelper.typesMatch(this.linkedConverterDescriptor.getDomainValueResolvedType(), elementType) ? this.linkedConverterDescriptor : null;
    }
    
    @Override
    public ConverterDescriptor getAutoAppliedConverterDescriptorForMapKey(final XProperty xProperty, final MetadataBuildingContext context) {
        final ResolvedMember<?> collectionMember = ConverterHelper.resolveMember(xProperty, context);
        if (!Map.class.isAssignableFrom(collectionMember.getType().getErasedType())) {
            throw new HibernateException("Attribute was not a Map : " + collectionMember.getType().getErasedType());
        }
        final List<ResolvedType> typeArguments = collectionMember.getType().typeParametersFor(Map.class);
        if (typeArguments.isEmpty()) {
            return null;
        }
        final ResolvedType keyType = typeArguments.get(0);
        return ConverterHelper.typesMatch(this.linkedConverterDescriptor.getDomainValueResolvedType(), keyType) ? this.linkedConverterDescriptor : null;
    }
}
