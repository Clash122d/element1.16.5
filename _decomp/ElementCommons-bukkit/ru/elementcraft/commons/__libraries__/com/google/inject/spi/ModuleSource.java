// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;

final class ModuleSource
{
    private final String moduleClassName;
    private final ModuleSource parent;
    private final BindingSourceRestriction.PermitMap permitMap;
    
    ModuleSource(final Class<?> moduleClass, final BindingSourceRestriction.PermitMap permitMap) {
        this(null, moduleClass, permitMap);
    }
    
    private ModuleSource(@Nullable final ModuleSource parent, final Class<?> moduleClass, final BindingSourceRestriction.PermitMap permitMap) {
        Preconditions.checkNotNull(moduleClass, (Object)"module cannot be null.");
        this.parent = parent;
        this.moduleClassName = moduleClass.getName();
        this.permitMap = permitMap;
    }
    
    String getModuleClassName() {
        return this.moduleClassName;
    }
    
    ModuleSource createChild(final Class<?> moduleClass) {
        return new ModuleSource(this, moduleClass, this.permitMap);
    }
    
    ModuleSource getParent() {
        return this.parent;
    }
    
    List<String> getModuleClassNames() {
        final ImmutableList.Builder<String> classNames = ImmutableList.builder();
        for (ModuleSource current = this; current != null; current = current.parent) {
            final String className = current.moduleClassName;
            classNames.add(className);
        }
        return classNames.build();
    }
    
    int size() {
        if (this.parent == null) {
            return 1;
        }
        return this.parent.size() + 1;
    }
    
    BindingSourceRestriction.PermitMap getPermitMap() {
        return this.permitMap;
    }
}
