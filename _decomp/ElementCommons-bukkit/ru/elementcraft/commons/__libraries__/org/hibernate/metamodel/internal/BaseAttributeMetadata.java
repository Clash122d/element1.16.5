// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MapMember;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;

public abstract class BaseAttributeMetadata<X, Y> implements AttributeMetadata<X, Y>
{
    private final Property propertyMapping;
    private final ManagedDomainType<X> ownerType;
    private final Member member;
    private final Class<Y> javaType;
    private final AttributeClassification attributeClassification;
    
    protected BaseAttributeMetadata(final Property propertyMapping, final ManagedDomainType<X> ownerType, final Member member, final AttributeClassification attributeClassification, final MetadataContext metadataContext) {
        this.propertyMapping = propertyMapping;
        this.ownerType = ownerType;
        this.member = member;
        this.attributeClassification = attributeClassification;
        Class declaredType;
        if (member == null) {
            declaredType = propertyMapping.getType().getReturnedClass();
        }
        else if (member instanceof Field) {
            declaredType = ((Field)member).getType();
        }
        else if (member instanceof Method) {
            declaredType = ((Method)member).getReturnType();
        }
        else {
            if (!(member instanceof MapMember)) {
                throw new IllegalArgumentException("Cannot determine java-type from given member [" + member);
            }
            declaredType = ((MapMember)member).getType();
        }
        this.javaType = declaredType;
    }
    
    @Override
    public String getName() {
        return this.propertyMapping.getName();
    }
    
    @Override
    public Member getMember() {
        return this.member;
    }
    
    public String getMemberDescription() {
        return this.determineMemberDescription(this.getMember());
    }
    
    public String determineMemberDescription(final Member member) {
        return member.getDeclaringClass().getName() + "#" + member.getName();
    }
    
    @Override
    public Class<Y> getJavaType() {
        return this.javaType;
    }
    
    @Override
    public AttributeClassification getAttributeClassification() {
        return this.attributeClassification;
    }
    
    @Override
    public ManagedDomainType<X> getOwnerType() {
        return this.ownerType;
    }
    
    @Override
    public boolean isPlural() {
        return this.propertyMapping.getType() instanceof CollectionType;
    }
    
    @Override
    public Property getPropertyMapping() {
        return this.propertyMapping;
    }
}
