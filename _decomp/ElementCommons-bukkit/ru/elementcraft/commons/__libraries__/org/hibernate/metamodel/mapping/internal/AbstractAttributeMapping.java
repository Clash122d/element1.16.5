// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;

public abstract class AbstractAttributeMapping implements AttributeMapping
{
    private final String name;
    private final int fetchableIndex;
    private final int stateArrayPosition;
    private final ManagedMappingType declaringType;
    private final AttributeMetadata attributeMetadata;
    private final PropertyAccess propertyAccess;
    
    public AbstractAttributeMapping(final String name, final int fetchableIndex, final ManagedMappingType declaringType, final AttributeMetadata attributeMetadata, final int stateArrayPosition, final PropertyAccess propertyAccess) {
        this.name = name;
        this.fetchableIndex = fetchableIndex;
        this.declaringType = declaringType;
        this.attributeMetadata = attributeMetadata;
        this.stateArrayPosition = stateArrayPosition;
        this.propertyAccess = propertyAccess;
    }
    
    protected AbstractAttributeMapping(final AbstractAttributeMapping original) {
        this(original.name, original.fetchableIndex, original.declaringType, original.attributeMetadata, original.stateArrayPosition, original.propertyAccess);
    }
    
    @Override
    public ManagedMappingType getDeclaringType() {
        return this.declaringType;
    }
    
    @Override
    public String getAttributeName() {
        return this.name;
    }
    
    @Override
    public AttributeMetadata getAttributeMetadata() {
        return this.attributeMetadata;
    }
    
    @Override
    public int getStateArrayPosition() {
        return this.stateArrayPosition;
    }
    
    @Override
    public PropertyAccess getPropertyAccess() {
        return this.propertyAccess;
    }
    
    @Override
    public int getFetchableKey() {
        return this.fetchableIndex;
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.getMappedType();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.getMappedType().getMappedJavaType();
    }
    
    void setForeignKeyDescriptor(final ForeignKeyDescriptor foreignKeyDescriptor) {
    }
}
