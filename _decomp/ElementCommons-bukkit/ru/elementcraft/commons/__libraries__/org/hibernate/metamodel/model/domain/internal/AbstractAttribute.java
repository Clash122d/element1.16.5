// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import java.io.ObjectStreamException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;

public abstract class AbstractAttribute<D, J, B> implements PersistentAttribute<D, J>, Serializable
{
    private final ManagedDomainType<D> declaringType;
    private final String name;
    private final JavaType<J> attributeJtd;
    private final AttributeClassification attributeClassification;
    private final DomainType<B> valueType;
    private transient Member member;
    
    protected AbstractAttribute(final ManagedDomainType<D> declaringType, final String name, final JavaType<J> attributeJtd, final AttributeClassification attributeClassification, final DomainType<B> valueType, final Member member, final MetadataContext metadataContext) {
        this.declaringType = declaringType;
        this.name = name;
        this.attributeJtd = attributeJtd;
        this.attributeClassification = attributeClassification;
        this.valueType = valueType;
        this.member = member;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Class<J> getJavaType() {
        if (this.valueType instanceof BasicTypeImpl) {
            return ((BasicTypeImpl)this.valueType).getJavaType();
        }
        return this.attributeJtd.getJavaTypeClass();
    }
    
    public DomainType<B> getSqmPathType() {
        return this.valueType;
    }
    
    @Override
    public JavaType<J> getAttributeJavaType() {
        return this.attributeJtd;
    }
    
    @Override
    public ManagedDomainType<D> getDeclaringType() {
        return this.declaringType;
    }
    
    @Override
    public Member getJavaMember() {
        return this.member;
    }
    
    @Override
    public AttributeClassification getAttributeClassification() {
        return this.attributeClassification;
    }
    
    @Override
    public Attribute.PersistentAttributeType getPersistentAttributeType() {
        return this.getAttributeClassification().getJpaClassification();
    }
    
    @Override
    public DomainType<?> getValueGraphType() {
        return this.valueType;
    }
    
    @Override
    public String toString() {
        return this.declaringType.getTypeName() + "#" + this.name + "(" + this.attributeClassification;
    }
    
    protected Object writeReplace() throws ObjectStreamException {
        return new SerialForm(this.declaringType, this.name);
    }
    
    private static class SerialForm implements Serializable
    {
        private final ManagedDomainType<?> declaringType;
        private final String name;
        
        public SerialForm(final ManagedDomainType<?> declaringType, final String name) {
            this.declaringType = declaringType;
            this.name = name;
        }
        
        private Object readResolve() {
            return this.declaringType.findAttribute(this.name);
        }
    }
}
