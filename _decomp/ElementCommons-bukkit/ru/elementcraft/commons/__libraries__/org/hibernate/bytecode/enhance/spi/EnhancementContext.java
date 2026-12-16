// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;

public interface EnhancementContext
{
    ClassLoader getLoadingClassLoader();
    
    boolean isEntityClass(final UnloadedClass p0);
    
    boolean isCompositeClass(final UnloadedClass p0);
    
    boolean isMappedSuperclassClass(final UnloadedClass p0);
    
    boolean doBiDirectionalAssociationManagement(final UnloadedField p0);
    
    @Deprecated(forRemoval = true)
    boolean doDirtyCheckingInline(final UnloadedClass p0);
    
    boolean doExtendedEnhancement(final UnloadedClass p0);
    
    @Deprecated(forRemoval = true)
    boolean hasLazyLoadableAttributes(final UnloadedClass p0);
    
    boolean isPersistentField(final UnloadedField p0);
    
    UnloadedField[] order(final UnloadedField[] p0);
    
    boolean isLazyLoadable(final UnloadedField p0);
    
    boolean isMappedCollection(final UnloadedField p0);
    
    boolean isDiscoveredType(final UnloadedClass p0);
    
    void registerDiscoveredType(final UnloadedClass p0, final Type.PersistenceType p1);
    
    @Incubating
    default UnsupportedEnhancementStrategy getUnsupportedEnhancementStrategy() {
        return UnsupportedEnhancementStrategy.SKIP;
    }
    
    @Incubating
    default BytecodeProvider getBytecodeProvider() {
        return null;
    }
}
