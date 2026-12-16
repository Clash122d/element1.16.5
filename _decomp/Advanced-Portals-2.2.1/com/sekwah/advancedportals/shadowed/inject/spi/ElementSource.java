// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.List;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.shadowed.inject.internal.util.StackTraceElements;

public final class ElementSource
{
    final ElementSource originalElementSource;
    final boolean trustedOriginalElementSource;
    final ModuleSource moduleSource;
    final StackTraceElements.InMemoryStackTraceElement[] partialCallStack;
    final Object declaringSource;
    final ModuleAnnotatedMethodScanner scanner;
    
    ElementSource(@Nullable final ElementSource originalSource, final boolean trustedOriginalSource, final Object declaringSource, final ModuleSource moduleSource, final StackTraceElement[] partialCallStack, final ModuleAnnotatedMethodScanner scanner) {
        Preconditions.checkNotNull(declaringSource, (Object)"declaringSource cannot be null.");
        Preconditions.checkNotNull(moduleSource, (Object)"moduleSource cannot be null.");
        Preconditions.checkNotNull(partialCallStack, (Object)"partialCallStack cannot be null.");
        this.originalElementSource = originalSource;
        this.trustedOriginalElementSource = trustedOriginalSource;
        this.declaringSource = declaringSource;
        this.moduleSource = moduleSource;
        this.partialCallStack = StackTraceElements.convertToInMemoryStackTraceElement(partialCallStack);
        this.scanner = scanner;
    }
    
    public ElementSource getOriginalElementSource() {
        return this.originalElementSource;
    }
    
    public Object getDeclaringSource() {
        return this.declaringSource;
    }
    
    public List<String> getModuleClassNames() {
        return this.moduleSource.getModuleClassNames();
    }
    
    public List<Integer> getModuleConfigurePositionsInStackTrace() {
        final int size = this.moduleSource.size();
        final Integer[] positions = new Integer[size];
        int chunkSize = this.partialCallStack.length;
        positions[0] = chunkSize - 1;
        ModuleSource current = this.moduleSource;
        for (int cursor = 1; cursor < size; ++cursor) {
            chunkSize = current.getPartialCallStackSize();
            positions[cursor] = positions[cursor - 1] + chunkSize;
            current = current.getParent();
        }
        return ImmutableList.copyOf(positions);
    }
    
    public StackTraceElement[] getStackTrace() {
        final int modulesCallStackSize = this.moduleSource.getStackTraceSize();
        final int chunkSize = this.partialCallStack.length;
        final int size = this.moduleSource.getStackTraceSize() + chunkSize;
        final StackTraceElement[] callStack = new StackTraceElement[size];
        System.arraycopy(StackTraceElements.convertToStackTraceElement(this.partialCallStack), 0, callStack, 0, chunkSize);
        System.arraycopy(this.moduleSource.getStackTrace(), 0, callStack, chunkSize, modulesCallStackSize);
        return callStack;
    }
    
    @Override
    public String toString() {
        return this.getDeclaringSource().toString();
    }
}
