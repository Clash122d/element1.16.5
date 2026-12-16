// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.List;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.shadowed.inject.internal.util.StackTraceElements;

final class ModuleSource
{
    private final String moduleClassName;
    private final ModuleSource parent;
    private final BindingSourceRestriction.PermitMap permitMap;
    private final StackTraceElements.InMemoryStackTraceElement[] partialCallStack;
    
    ModuleSource(final Class<?> moduleClass, final StackTraceElement[] partialCallStack, final BindingSourceRestriction.PermitMap permitMap) {
        this(null, moduleClass, partialCallStack, permitMap);
    }
    
    private ModuleSource(@Nullable final ModuleSource parent, final Class<?> moduleClass, final StackTraceElement[] partialCallStack, final BindingSourceRestriction.PermitMap permitMap) {
        Preconditions.checkNotNull(moduleClass, (Object)"module cannot be null.");
        Preconditions.checkNotNull(partialCallStack, (Object)"partialCallStack cannot be null.");
        this.parent = parent;
        this.moduleClassName = moduleClass.getName();
        this.partialCallStack = StackTraceElements.convertToInMemoryStackTraceElement(partialCallStack);
        this.permitMap = permitMap;
    }
    
    String getModuleClassName() {
        return this.moduleClassName;
    }
    
    StackTraceElement[] getPartialCallStack() {
        return StackTraceElements.convertToStackTraceElement(this.partialCallStack);
    }
    
    int getPartialCallStackSize() {
        return this.partialCallStack.length;
    }
    
    ModuleSource createChild(final Class<?> moduleClass, final StackTraceElement[] partialCallStack) {
        return new ModuleSource(this, moduleClass, partialCallStack, this.permitMap);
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
    
    int getStackTraceSize() {
        if (this.parent == null) {
            return this.partialCallStack.length;
        }
        return this.parent.getStackTraceSize() + this.partialCallStack.length;
    }
    
    StackTraceElement[] getStackTrace() {
        final int stackTraceSize = this.getStackTraceSize();
        final StackTraceElement[] callStack = new StackTraceElement[stackTraceSize];
        int cursor = 0;
        int chunkSize;
        for (ModuleSource current = this; current != null; current = current.parent, cursor += chunkSize) {
            final StackTraceElement[] chunk = StackTraceElements.convertToStackTraceElement(current.partialCallStack);
            chunkSize = chunk.length;
            System.arraycopy(chunk, 0, callStack, cursor, chunkSize);
        }
        return callStack;
    }
    
    BindingSourceRestriction.PermitMap getPermitMap() {
        return this.permitMap;
    }
}
