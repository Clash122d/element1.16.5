// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;

public final class ElementSource
{
    final ElementSource originalElementSource;
    final boolean trustedOriginalElementSource;
    final ModuleSource moduleSource;
    final Object declaringSource;
    final ModuleAnnotatedMethodScanner scanner;
    
    ElementSource(@Nullable final ElementSource originalSource, final boolean trustedOriginalSource, final Object declaringSource, final ModuleSource moduleSource, final ModuleAnnotatedMethodScanner scanner) {
        Preconditions.checkNotNull(declaringSource, (Object)"declaringSource cannot be null.");
        Preconditions.checkNotNull(moduleSource, (Object)"moduleSource cannot be null.");
        this.originalElementSource = originalSource;
        this.trustedOriginalElementSource = trustedOriginalSource;
        this.declaringSource = declaringSource;
        this.moduleSource = moduleSource;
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
    
    @Override
    public String toString() {
        return this.getDeclaringSource().toString();
    }
}
