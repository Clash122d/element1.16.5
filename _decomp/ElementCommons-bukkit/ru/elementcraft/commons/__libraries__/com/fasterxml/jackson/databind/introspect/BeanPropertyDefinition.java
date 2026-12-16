// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyMetadata;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Named;

public abstract class BeanPropertyDefinition implements Named
{
    protected static final JsonInclude.Value EMPTY_INCLUDE;
    
    public abstract BeanPropertyDefinition withName(final PropertyName p0);
    
    public abstract BeanPropertyDefinition withSimpleName(final String p0);
    
    @Override
    public abstract String getName();
    
    public abstract PropertyName getFullName();
    
    public boolean hasName(final PropertyName name) {
        return this.getFullName().equals(name);
    }
    
    public abstract String getInternalName();
    
    public abstract PropertyName getWrapperName();
    
    public abstract boolean isExplicitlyIncluded();
    
    public boolean isExplicitlyNamed() {
        return this.isExplicitlyIncluded();
    }
    
    public abstract JavaType getPrimaryType();
    
    public abstract Class<?> getRawPrimaryType();
    
    public abstract PropertyMetadata getMetadata();
    
    public boolean isRequired() {
        return this.getMetadata().isRequired();
    }
    
    public boolean couldDeserialize() {
        return this.getMutator() != null;
    }
    
    public boolean couldSerialize() {
        return this.getAccessor() != null;
    }
    
    public abstract boolean hasGetter();
    
    public abstract boolean hasSetter();
    
    public abstract boolean hasField();
    
    public abstract boolean hasConstructorParameter();
    
    public abstract AnnotatedMethod getGetter();
    
    public abstract AnnotatedMethod getSetter();
    
    public abstract AnnotatedField getField();
    
    public abstract AnnotatedParameter getConstructorParameter();
    
    public Iterator<AnnotatedParameter> getConstructorParameters() {
        return ClassUtil.emptyIterator();
    }
    
    public AnnotatedMember getAccessor() {
        AnnotatedMember m = this.getGetter();
        if (m == null) {
            m = this.getField();
        }
        return m;
    }
    
    public AnnotatedMember getMutator() {
        AnnotatedMember acc = this.getConstructorParameter();
        if (acc == null) {
            acc = this.getSetter();
            if (acc == null) {
                acc = this.getField();
            }
        }
        return acc;
    }
    
    public AnnotatedMember getNonConstructorMutator() {
        AnnotatedMember m = this.getSetter();
        if (m == null) {
            m = this.getField();
        }
        return m;
    }
    
    public abstract AnnotatedMember getPrimaryMember();
    
    public Class<?>[] findViews() {
        return null;
    }
    
    public AnnotationIntrospector.ReferenceProperty findReferenceType() {
        return null;
    }
    
    public String findReferenceName() {
        final AnnotationIntrospector.ReferenceProperty ref = this.findReferenceType();
        return (ref == null) ? null : ref.getName();
    }
    
    public boolean isTypeId() {
        return false;
    }
    
    public ObjectIdInfo findObjectIdInfo() {
        return null;
    }
    
    public abstract JsonInclude.Value findInclusion();
    
    public List<PropertyName> findAliases() {
        return Collections.emptyList();
    }
    
    static {
        EMPTY_INCLUDE = JsonInclude.Value.empty();
    }
}
