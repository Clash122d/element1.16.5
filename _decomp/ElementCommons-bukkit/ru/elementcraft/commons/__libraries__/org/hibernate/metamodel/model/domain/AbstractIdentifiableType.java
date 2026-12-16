// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.IdentifiableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AttributeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.NonAggregatedCompositeSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicSqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.Set;
import java.io.Serializable;

public abstract class AbstractIdentifiableType<J> extends AbstractManagedType<J> implements IdentifiableDomainType<J>, Serializable
{
    private final boolean hasIdentifierProperty;
    private final boolean hasIdClass;
    private SingularPersistentAttribute<J, ?> id;
    private Set<SingularPersistentAttribute<? super J, ?>> nonAggregatedIdAttributes;
    private EmbeddableDomainType<?> idClassType;
    private SqmPathSource<?> identifierDescriptor;
    private final boolean isVersioned;
    private SingularPersistentAttribute<J, ?> versionAttribute;
    private List<PersistentAttribute<J, ?>> naturalIdAttributes;
    private static final Logger log;
    
    public AbstractIdentifiableType(final String typeName, final JavaType<J> javaType, final IdentifiableDomainType<? super J> superType, final boolean hasIdClass, final boolean hasIdentifierProperty, final boolean versioned, final JpaMetamodelImplementor metamodel) {
        super(typeName, javaType, superType, metamodel);
        this.hasIdClass = hasIdClass;
        this.hasIdentifierProperty = hasIdentifierProperty;
        this.isVersioned = versioned;
    }
    
    @Override
    protected InFlightAccessImpl createInFlightAccess() {
        return new InFlightAccessImpl(super.createInFlightAccess());
    }
    
    @Override
    public InFlightAccessImpl getInFlightAccess() {
        return (InFlightAccessImpl)super.getInFlightAccess();
    }
    
    @Override
    public SqmPathSource<?> getIdentifierDescriptor() {
        return this.identifierDescriptor;
    }
    
    @Override
    public boolean hasIdClass() {
        return this.hasIdClass;
    }
    
    @Override
    public boolean hasSingleIdAttribute() {
        return !this.hasIdClass() && this.hasIdentifierProperty;
    }
    
    @Override
    public IdentifiableDomainType<? super J> getSuperType() {
        return (IdentifiableDomainType)super.getSuperType();
    }
    
    @Override
    public IdentifiableDomainType<? super J> getSupertype() {
        return this.getSuperType();
    }
    
    @Override
    public <Y> SingularPersistentAttribute<? super J, Y> getId(final Class<Y> javaType) {
        this.ensureNoIdClass();
        final SingularPersistentAttribute<? super J, ?> id = this.findIdAttribute();
        if (id != null) {
            this.checkType(id, javaType);
        }
        return (SingularPersistentAttribute<? super J, Y>)id;
    }
    
    private void ensureNoIdClass() {
        if (this.hasIdClass()) {
            throw new IllegalArgumentException("Illegal call to IdentifiableType#getId for class [" + this.getTypeName() + "] defined with @IdClass");
        }
    }
    
    @Override
    public SingularPersistentAttribute<? super J, ?> findIdAttribute() {
        if (this.id != null) {
            return this.id;
        }
        if (this.getSuperType() != null) {
            return this.getSuperType().findIdAttribute();
        }
        return null;
    }
    
    private void checkType(final SingularPersistentAttribute<?, ?> attribute, final Class<?> javaType) {
        if (!javaType.isAssignableFrom(attribute.getType().getJavaType())) {
            final JavaType<?> attributeJavaType = attribute.getAttributeJavaType();
            if (!(attributeJavaType instanceof PrimitiveJavaType) || ((PrimitiveJavaType)attributeJavaType).getPrimitiveClass() != javaType) {
                throw new IllegalArgumentException(String.format("Attribute [%s#%s : %s] not castable to requested type [%s]", this.getTypeName(), attribute.getName(), attribute.getType().getJavaType().getName(), javaType.getName()));
            }
        }
    }
    
    @Override
    public <Y> SingularPersistentAttribute<J, Y> getDeclaredId(final Class<Y> javaType) {
        this.ensureNoIdClass();
        if (this.id == null) {
            throw new IllegalArgumentException("The id attribute is not declared on this type [" + this.getTypeName());
        }
        this.checkType(this.id, javaType);
        return (SingularPersistentAttribute<J, Y>)this.id;
    }
    
    @Override
    public SimpleDomainType<?> getIdType() {
        final SingularPersistentAttribute<? super J, ?> id = this.findIdAttribute();
        if (id != null) {
            return id.getType();
        }
        final Set<SingularPersistentAttribute<? super J, ?>> idClassAttributes = this.getIdClassAttributesSafely();
        if (idClassAttributes != null && idClassAttributes.size() == 1) {
            return idClassAttributes.iterator().next().getType();
        }
        return null;
    }
    
    public Set<SingularPersistentAttribute<? super J, ?>> getIdClassAttributesSafely() {
        if (!this.hasIdClass()) {
            return null;
        }
        final HashSet obj;
        final Set<SingularPersistentAttribute<? super J, ?>> attributes = obj = new HashSet();
        Objects.requireNonNull(obj);
        this.visitIdClassAttributes((Consumer<SingularPersistentAttribute<? super J, ?>>)obj::add);
        if (attributes.isEmpty()) {
            return null;
        }
        return attributes;
    }
    
    @Override
    public Set<SingularAttribute<? super J, ?>> getIdClassAttributes() {
        if (!this.hasIdClass()) {
            throw new IllegalArgumentException("This class [" + this.getJavaType() + "] does not define an IdClass");
        }
        final HashSet obj;
        final Set<SingularAttribute<? super J, ?>> attributes = obj = new HashSet();
        Objects.requireNonNull(obj);
        this.visitIdClassAttributes((Consumer<SingularPersistentAttribute<? super J, ?>>)obj::add);
        if (attributes.isEmpty()) {
            throw new IllegalArgumentException("Unable to locate IdClass attributes [" + this.getJavaType());
        }
        return attributes;
    }
    
    @Override
    public void visitIdClassAttributes(final Consumer<SingularPersistentAttribute<? super J, ?>> attributeConsumer) {
        if (this.nonAggregatedIdAttributes != null) {
            this.nonAggregatedIdAttributes.forEach(attributeConsumer);
        }
        else if (this.getSuperType() != null) {
            this.getSuperType().visitIdClassAttributes(attributeConsumer);
        }
    }
    
    @Override
    public boolean hasVersionAttribute() {
        return this.isVersioned;
    }
    
    public boolean hasDeclaredVersionAttribute() {
        return this.isVersioned && this.versionAttribute != null;
    }
    
    @Override
    public <Y> SingularPersistentAttribute<? super J, Y> getVersion(final Class<Y> javaType) {
        if (!this.hasVersionAttribute()) {
            return null;
        }
        final SingularPersistentAttribute<? super J, ?> version = this.findVersionAttribute();
        if (version != null) {
            this.checkType(version, javaType);
        }
        return (SingularPersistentAttribute<? super J, Y>)version;
    }
    
    @Override
    public SingularPersistentAttribute<? super J, ?> findVersionAttribute() {
        if (this.versionAttribute != null) {
            return this.versionAttribute;
        }
        if (this.getSuperType() != null) {
            return this.getSuperType().findVersionAttribute();
        }
        return null;
    }
    
    @Override
    public List<? extends PersistentAttribute<? super J, ?>> findNaturalIdAttributes() {
        if (this.naturalIdAttributes != null) {
            return this.naturalIdAttributes;
        }
        if (this.getSuperType() != null) {
            return this.getSuperType().findNaturalIdAttributes();
        }
        return null;
    }
    
    @Override
    public <Y> SingularPersistentAttribute<J, Y> getDeclaredVersion(final Class<Y> javaType) {
        this.checkDeclaredVersion();
        this.checkType(this.versionAttribute, javaType);
        return (SingularPersistentAttribute<J, Y>)this.versionAttribute;
    }
    
    private void checkDeclaredVersion() {
        if (this.versionAttribute == null || (this.getSuperType() != null && this.getSuperType().hasVersionAttribute())) {
            throw new IllegalArgumentException("The version attribute is not declared by this type [" + this.getJavaType());
        }
    }
    
    public SingularAttribute<J, ?> getDeclaredVersion() {
        this.checkDeclaredVersion();
        return this.versionAttribute;
    }
    
    private SqmPathSource<?> interpretIdDescriptor() {
        AbstractIdentifiableType.log.tracef("Interpreting domain-model identifier descriptor", new Object[0]);
        if (this.getSuperType() != null && this.getSuperType().getIdentifierDescriptor() != null) {
            return this.getSuperType().getIdentifierDescriptor();
        }
        if (this.id != null) {
            final SimpleDomainType<?> type = this.id.getType();
            if (type instanceof BasicDomainType) {
                return new BasicSqmPathSource<Object>("{id}", this.id, (BasicDomainType)type, type.getExpressibleJavaType(), Bindable.BindableType.SINGULAR_ATTRIBUTE, this.id.isGeneric());
            }
            assert type instanceof EmbeddableDomainType;
            return new EmbeddedSqmPathSource<Object>("{id}", this.id, (EmbeddableDomainType)type, Bindable.BindableType.SINGULAR_ATTRIBUTE, this.id.isGeneric());
        }
        else if (this.nonAggregatedIdAttributes != null && !this.nonAggregatedIdAttributes.isEmpty()) {
            if (this.idClassType == null) {
                return new NonAggregatedCompositeSqmPathSource<Object>("{id}", null, Bindable.BindableType.SINGULAR_ATTRIBUTE, this);
            }
            return new EmbeddedSqmPathSource<Object>("{id}", null, this.idClassType, Bindable.BindableType.SINGULAR_ATTRIBUTE, false);
        }
        else {
            if (this.isIdMappingRequired()) {
                throw new UnsupportedMappingException("Could not build SqmPathSource for entity identifier : " + this.getTypeName());
            }
            return null;
        }
    }
    
    protected boolean isIdMappingRequired() {
        return true;
    }
    
    static {
        log = Logger.getLogger(AbstractIdentifiableType.class);
    }
    
    private class InFlightAccessImpl extends AbstractManagedType.InFlightAccessImpl
    {
        private final AttributeContainer.InFlightAccess<J> managedTypeAccess;
        
        private InFlightAccessImpl(final AttributeContainer.InFlightAccess<J> managedTypeAccess) {
            this.managedTypeAccess = managedTypeAccess;
        }
        
        @Override
        public void applyIdAttribute(final SingularPersistentAttribute<J, ?> idAttribute) {
            AbstractIdentifiableType.this.id = idAttribute;
            this.managedTypeAccess.addAttribute(idAttribute);
        }
        
        @Override
        public void applyNonAggregatedIdAttributes(final Set<SingularPersistentAttribute<? super J, ?>> idAttributes, final EmbeddableDomainType<?> idClassType) {
            if (AbstractIdentifiableType.this.id != null) {
                throw new IllegalArgumentException("`AbstractIdentifiableType#id` already set on call to `#applyNonAggregatedIdAttribute`");
            }
            if (AbstractIdentifiableType.this.nonAggregatedIdAttributes != null) {
                throw new IllegalStateException("Non-aggregated id attributes were already set");
            }
            if (idAttributes.isEmpty()) {
                AbstractIdentifiableType.this.nonAggregatedIdAttributes = Collections.EMPTY_SET;
            }
            else {
                for (final SingularPersistentAttribute<? super J, ?> idAttribute : idAttributes) {
                    if (AbstractIdentifiableType.this == idAttribute.getDeclaringType()) {
                        this.addAttribute((PersistentAttribute<? super J, ?>)idAttribute);
                    }
                }
                AbstractIdentifiableType.this.nonAggregatedIdAttributes = idAttributes;
            }
            AbstractIdentifiableType.this.idClassType = idClassType;
        }
        
        @Override
        public void applyIdClassAttributes(final Set<SingularPersistentAttribute<? super J, ?>> idClassAttributes) {
            this.applyNonAggregatedIdAttributes(idClassAttributes, null);
        }
        
        @Override
        public void applyVersionAttribute(final SingularPersistentAttribute<J, ?> versionAttribute) {
            AbstractIdentifiableType.this.versionAttribute = versionAttribute;
            this.managedTypeAccess.addAttribute(versionAttribute);
        }
        
        @Override
        public void applyNaturalIdAttribute(final PersistentAttribute<J, ?> naturalIdAttribute) {
            if (AbstractIdentifiableType.this.naturalIdAttributes == null) {
                AbstractIdentifiableType.this.naturalIdAttributes = new ArrayList<PersistentAttribute<J, ?>>();
            }
            AbstractIdentifiableType.this.naturalIdAttributes.add(naturalIdAttribute);
        }
        
        @Override
        public void addAttribute(final PersistentAttribute<J, ?> attribute) {
            this.managedTypeAccess.addAttribute(attribute);
        }
        
        @Override
        public void finishUp() {
            this.managedTypeAccess.finishUp();
            AbstractIdentifiableType.this.identifierDescriptor = AbstractIdentifiableType.this.interpretIdDescriptor();
        }
    }
}
