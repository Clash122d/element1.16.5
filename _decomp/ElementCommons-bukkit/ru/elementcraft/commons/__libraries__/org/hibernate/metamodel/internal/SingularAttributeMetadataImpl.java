// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.ValueClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;

public class SingularAttributeMetadataImpl<X, Y> extends BaseAttributeMetadata<X, Y> implements SingularAttributeMetadata<X, Y>
{
    private final ValueContext valueContext;
    
    SingularAttributeMetadataImpl(final Property propertyMapping, final ManagedDomainType<X> ownerType, final Member member, final AttributeClassification attributeClassification, final MetadataContext metadataContext) {
        super(propertyMapping, ownerType, member, attributeClassification, metadataContext);
        this.valueContext = new ValueContext() {
            @Override
            public Value getHibernateValue() {
                return SingularAttributeMetadataImpl.this.getPropertyMapping().getValue();
            }
            
            @Override
            public Class<Y> getJpaBindableType() {
                return this.getAttributeMetadata().getJavaType();
            }
            
            @Override
            public ValueClassification getValueClassification() {
                switch (attributeClassification) {
                    case EMBEDDED: {
                        return ValueClassification.EMBEDDABLE;
                    }
                    case BASIC: {
                        return ValueClassification.BASIC;
                    }
                    default: {
                        return ValueClassification.ENTITY;
                    }
                }
            }
            
            @Override
            public AttributeMetadata<X, Y> getAttributeMetadata() {
                return SingularAttributeMetadataImpl.this;
            }
        };
    }
    
    @Override
    public ValueContext getValueContext() {
        return this.valueContext;
    }
}
