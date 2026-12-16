// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.function.Function;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class MappedSuperclass implements IdentifiableTypeClass
{
    private final MappedSuperclass superMappedSuperclass;
    private final PersistentClass superPersistentClass;
    private final List<Property> declaredProperties;
    private final Table implicitTable;
    private Class<?> mappedClass;
    private Property identifierProperty;
    private Property version;
    private Component identifierMapper;
    
    public MappedSuperclass(final MappedSuperclass superMappedSuperclass, final PersistentClass superPersistentClass, final Table implicitTable) {
        this.superMappedSuperclass = superMappedSuperclass;
        this.superPersistentClass = superPersistentClass;
        this.implicitTable = implicitTable;
        this.declaredProperties = new ArrayList<Property>();
    }
    
    public MappedSuperclass getSuperMappedSuperclass() {
        return this.superMappedSuperclass;
    }
    
    public boolean hasIdentifierProperty() {
        return this.getIdentifierProperty() != null;
    }
    
    public boolean isVersioned() {
        return this.getVersion() != null;
    }
    
    public PersistentClass getSuperPersistentClass() {
        return this.superPersistentClass;
    }
    
    @Override
    public List<Property> getDeclaredProperties() {
        return this.declaredProperties;
    }
    
    public void addDeclaredProperty(final Property p) {
        final String name = p.getName();
        for (final Property declaredProperty : this.declaredProperties) {
            if (name.equals(declaredProperty.getName())) {
                return;
            }
        }
        this.declaredProperties.add(p);
    }
    
    public Class<?> getMappedClass() {
        return this.mappedClass;
    }
    
    public void setMappedClass(final Class<?> mappedClass) {
        this.mappedClass = mappedClass;
    }
    
    public Property getIdentifierProperty() {
        Property propagatedIdentifierProp = this.identifierProperty;
        if (propagatedIdentifierProp == null) {
            if (this.superMappedSuperclass != null) {
                propagatedIdentifierProp = this.superMappedSuperclass.getIdentifierProperty();
            }
            if (propagatedIdentifierProp == null && this.superPersistentClass != null) {
                propagatedIdentifierProp = this.superPersistentClass.getIdentifierProperty();
            }
        }
        return propagatedIdentifierProp;
    }
    
    public Property getDeclaredIdentifierProperty() {
        return this.identifierProperty;
    }
    
    public void setDeclaredIdentifierProperty(final Property prop) {
        this.identifierProperty = prop;
    }
    
    public Property getVersion() {
        Property propagatedVersion = this.version;
        if (propagatedVersion == null) {
            if (this.superMappedSuperclass != null) {
                propagatedVersion = this.superMappedSuperclass.getVersion();
            }
            if (propagatedVersion == null && this.superPersistentClass != null) {
                propagatedVersion = this.superPersistentClass.getVersion();
            }
        }
        return propagatedVersion;
    }
    
    public Property getDeclaredVersion() {
        return this.version;
    }
    
    public void setDeclaredVersion(final Property prop) {
        this.version = prop;
    }
    
    public Component getIdentifierMapper() {
        Component propagatedMapper = this.identifierMapper;
        if (propagatedMapper == null) {
            if (this.superMappedSuperclass != null) {
                propagatedMapper = this.superMappedSuperclass.getIdentifierMapper();
            }
            if (propagatedMapper == null && this.superPersistentClass != null) {
                propagatedMapper = this.superPersistentClass.getIdentifierMapper();
            }
        }
        return propagatedMapper;
    }
    
    public Component getDeclaredIdentifierMapper() {
        return this.identifierMapper;
    }
    
    public void setDeclaredIdentifierMapper(final Component identifierMapper) {
        this.identifierMapper = identifierMapper;
    }
    
    public boolean hasProperty(final String name) {
        for (final Property property : this.getDeclaredProperties()) {
            if (property.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isPropertyDefinedInHierarchy(final String name) {
        return this.hasProperty(name) || (this.getSuperMappedSuperclass() != null && this.getSuperMappedSuperclass().isPropertyDefinedInHierarchy(name)) || (this.getSuperPersistentClass() != null && this.getSuperPersistentClass().isPropertyDefinedInHierarchy(name));
    }
    
    public void prepareForMappingModel() {
        this.declaredProperties.sort(Comparator.comparing((Function<? super Property, ? extends Comparable>)Property::getName));
    }
    
    @Override
    public Table findTable(final String name) {
        return null;
    }
    
    @Override
    public Table getTable(final String name) {
        return null;
    }
    
    @Override
    public Join findSecondaryTable(final String name) {
        return null;
    }
    
    @Override
    public Join getSecondaryTable(final String name) {
        return null;
    }
    
    @Override
    public IdentifiableTypeClass getSuperType() {
        if (this.superPersistentClass != null) {
            return this.superPersistentClass;
        }
        return this.superMappedSuperclass;
    }
    
    @Override
    public List<IdentifiableTypeClass> getSubTypes() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    @Override
    public Table getImplicitTable() {
        return this.implicitTable;
    }
    
    @Override
    public void applyProperty(final Property property) {
        assert property.getValue().getTable() != null;
        assert property.getValue().getTable().equals(this.getImplicitTable());
        this.addDeclaredProperty(property);
    }
}
