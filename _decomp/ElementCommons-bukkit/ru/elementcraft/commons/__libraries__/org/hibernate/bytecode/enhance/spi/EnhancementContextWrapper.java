// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;

public class EnhancementContextWrapper implements EnhancementContext
{
    private final ClassLoader loadingClassloader;
    private final EnhancementContext wrappedContext;
    
    public EnhancementContextWrapper(final EnhancementContext wrappedContext, final ClassLoader loadingClassloader) {
        this.wrappedContext = wrappedContext;
        this.loadingClassloader = loadingClassloader;
    }
    
    @Override
    public ClassLoader getLoadingClassLoader() {
        return this.loadingClassloader;
    }
    
    @Override
    public boolean isEntityClass(final UnloadedClass classDescriptor) {
        return this.wrappedContext.isEntityClass(classDescriptor);
    }
    
    @Override
    public boolean isCompositeClass(final UnloadedClass classDescriptor) {
        return this.wrappedContext.isCompositeClass(classDescriptor);
    }
    
    @Override
    public boolean isMappedSuperclassClass(final UnloadedClass classDescriptor) {
        return this.wrappedContext.isMappedSuperclassClass(classDescriptor);
    }
    
    @Override
    public boolean doBiDirectionalAssociationManagement(final UnloadedField field) {
        return this.wrappedContext.doBiDirectionalAssociationManagement(field);
    }
    
    @Override
    public boolean doDirtyCheckingInline(final UnloadedClass classDescriptor) {
        return this.wrappedContext.doDirtyCheckingInline(classDescriptor);
    }
    
    @Override
    public boolean doExtendedEnhancement(final UnloadedClass classDescriptor) {
        return this.wrappedContext.doExtendedEnhancement(classDescriptor);
    }
    
    @Override
    public boolean hasLazyLoadableAttributes(final UnloadedClass classDescriptor) {
        return this.wrappedContext.hasLazyLoadableAttributes(classDescriptor);
    }
    
    @Override
    public boolean isPersistentField(final UnloadedField ctField) {
        return this.wrappedContext.isPersistentField(ctField);
    }
    
    @Override
    public UnloadedField[] order(final UnloadedField[] persistentFields) {
        return this.wrappedContext.order(persistentFields);
    }
    
    @Override
    public boolean isLazyLoadable(final UnloadedField field) {
        return this.wrappedContext.isLazyLoadable(field);
    }
    
    @Override
    public boolean isMappedCollection(final UnloadedField field) {
        return this.wrappedContext.isMappedCollection(field);
    }
    
    @Override
    public boolean isDiscoveredType(final UnloadedClass classDescriptor) {
        return this.wrappedContext.isDiscoveredType(classDescriptor);
    }
    
    @Override
    public void registerDiscoveredType(final UnloadedClass classDescriptor, final Type.PersistenceType type) {
        this.wrappedContext.registerDiscoveredType(classDescriptor, type);
    }
}
