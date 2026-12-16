// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;

public class VirtualEmbeddedAttributeMapping extends EmbeddedAttributeMapping implements VirtualModelPart
{
    public VirtualEmbeddedAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final String tableExpression, final AttributeMetadata attributeMetadata, final String parentInjectionAttributeName, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final EmbeddableMappingType embeddableMappingType, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, navigableRole, stateArrayPosition, fetchableIndex, tableExpression, attributeMetadata, parentInjectionAttributeName, mappedFetchTiming, mappedFetchStyle, embeddableMappingType, declaringType, propertyAccess);
    }
    
    public VirtualEmbeddedAttributeMapping(final String name, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final String tableExpression, final AttributeMetadata attributeMetadata, final PropertyAccess parentInjectionAttributePropertyAccess, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final EmbeddableMappingType embeddableMappingType, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, navigableRole, stateArrayPosition, fetchableIndex, tableExpression, attributeMetadata, parentInjectionAttributePropertyAccess, mappedFetchTiming, mappedFetchStyle, embeddableMappingType, declaringType, propertyAccess);
    }
    
    VirtualEmbeddedAttributeMapping(final ManagedMappingType keyDeclaringType, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final EmbeddableValuedModelPart inverseModelPart, final EmbeddableMappingType embeddableTypeDescriptor, final MappingModelCreationProcess creationProcess) {
        super(keyDeclaringType, declaringTableGroupProducer, selectableMappings, inverseModelPart, embeddableTypeDescriptor, creationProcess);
    }
}
