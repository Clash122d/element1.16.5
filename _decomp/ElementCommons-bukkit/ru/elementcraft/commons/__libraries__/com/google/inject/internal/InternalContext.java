// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.IdentityHashMap;

final class InternalContext implements AutoCloseable
{
    private final InjectorImpl.InjectorOptions options;
    private final IdentityHashMap<Object, ConstructionContext<?>> constructionContexts;
    private Dependency<?> dependency;
    private int enterCount;
    private final Object[] toClear;
    
    InternalContext(final InjectorImpl.InjectorOptions options, final Object[] toClear) {
        this.constructionContexts = new IdentityHashMap<Object, ConstructionContext<?>>();
        this.options = options;
        this.toClear = toClear;
        this.enterCount = 1;
    }
    
    void enter() {
        ++this.enterCount;
    }
    
    @Override
    public void close() {
        final int enterCount = this.enterCount - 1;
        this.enterCount = enterCount;
        final int newCount = enterCount;
        if (newCount < 0) {
            throw new IllegalStateException("Called close() too many times");
        }
        if (newCount == 0) {
            this.toClear[0] = null;
        }
    }
    
    InjectorImpl.InjectorOptions getInjectorOptions() {
        return this.options;
    }
    
     <T> ConstructionContext<T> getConstructionContext(final Object key) {
        ConstructionContext<T> constructionContext = (ConstructionContext<T>)this.constructionContexts.get(key);
        if (constructionContext == null) {
            constructionContext = new ConstructionContext<T>();
            this.constructionContexts.put(key, constructionContext);
        }
        return constructionContext;
    }
    
    Dependency<?> getDependency() {
        return this.dependency;
    }
    
    void setDependency(final Dependency<?> dependency) {
        this.dependency = dependency;
    }
}
