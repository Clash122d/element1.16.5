// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Basic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.util.concurrent.ConcurrentHashMap;

public class DefaultEnhancementContext implements EnhancementContext
{
    private final ConcurrentHashMap<String, Type.PersistenceType> discoveredTypes;
    
    public DefaultEnhancementContext() {
        this.discoveredTypes = new ConcurrentHashMap<String, Type.PersistenceType>();
    }
    
    @Override
    public ClassLoader getLoadingClassLoader() {
        return this.getClass().getClassLoader();
    }
    
    @Override
    public boolean isEntityClass(final UnloadedClass classDescriptor) {
        return classDescriptor.hasAnnotation(Entity.class);
    }
    
    @Override
    public boolean isCompositeClass(final UnloadedClass classDescriptor) {
        return classDescriptor.hasAnnotation(Embeddable.class) || this.discoveredTypes.get(classDescriptor.getName()) == Type.PersistenceType.EMBEDDABLE;
    }
    
    @Override
    public boolean isMappedSuperclassClass(final UnloadedClass classDescriptor) {
        return classDescriptor.hasAnnotation(MappedSuperclass.class);
    }
    
    @Override
    public boolean doBiDirectionalAssociationManagement(final UnloadedField field) {
        return true;
    }
    
    @Override
    public boolean doDirtyCheckingInline(final UnloadedClass classDescriptor) {
        return true;
    }
    
    @Override
    public boolean doExtendedEnhancement(final UnloadedClass classDescriptor) {
        return false;
    }
    
    @Override
    public boolean hasLazyLoadableAttributes(final UnloadedClass classDescriptor) {
        return true;
    }
    
    @Override
    public boolean isLazyLoadable(final UnloadedField field) {
        return true;
    }
    
    @Override
    public boolean isPersistentField(final UnloadedField ctField) {
        return !ctField.hasAnnotation(Transient.class);
    }
    
    @Override
    public boolean isMappedCollection(final UnloadedField field) {
        return field.hasAnnotation(OneToMany.class) || field.hasAnnotation(ManyToMany.class) || field.hasAnnotation(ElementCollection.class) || !field.hasAnnotation(Basic.class);
    }
    
    @Override
    public UnloadedField[] order(final UnloadedField[] persistentFields) {
        return persistentFields;
    }
    
    @Override
    public boolean isDiscoveredType(final UnloadedClass classDescriptor) {
        return this.discoveredTypes.containsKey(classDescriptor.getName());
    }
    
    @Override
    public void registerDiscoveredType(final UnloadedClass classDescriptor, final Type.PersistenceType type) {
        this.discoveredTypes.put(classDescriptor.getName(), type);
    }
}
