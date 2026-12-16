// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.enhance;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContextWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.Enhancer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.TransformerException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy.CorePrefixFilter;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.BytecodeProviderInitiator;
import java.util.Objects;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ClassTransformer;

public class EnhancingClassTransformerImpl implements ClassTransformer
{
    private final EnhancementContext enhancementContext;
    private final BytecodeProvider bytecodeProvider;
    private final ReentrantLock lock;
    private volatile WeakReference<Entry> entryReference;
    
    public EnhancingClassTransformerImpl(final EnhancementContext enhancementContext) {
        this.lock = new ReentrantLock();
        Objects.requireNonNull(enhancementContext);
        this.enhancementContext = enhancementContext;
        final BytecodeProvider overriddenProvider = enhancementContext.getBytecodeProvider();
        this.bytecodeProvider = ((overriddenProvider == null) ? BytecodeProviderInitiator.buildDefaultBytecodeProvider() : overriddenProvider);
    }
    
    @Override
    public byte[] transform(final ClassLoader loader, final String className, final Class<?> classBeingRedefined, final ProtectionDomain protectionDomain, final byte[] classfileBuffer) throws TransformerException {
        final String classNameDotFormat = className.replace('/', '.');
        if (CorePrefixFilter.DEFAULT_INSTANCE.isCoreClassName(classNameDotFormat)) {
            return null;
        }
        try {
            return this.getEnhancer(loader).enhance(className, classfileBuffer);
        }
        catch (final Exception e) {
            throw new TransformerException("Error performing enhancement of " + className, (Throwable)e);
        }
        finally {
            this.bytecodeProvider.resetCaches();
        }
    }
    
    @Override
    public void discoverTypes(final ClassLoader loader, final String className) {
        this.getEnhancer(loader).discoverTypes(className, null);
    }
    
    private Enhancer getEnhancer(final ClassLoader loader) {
        Entry enhancerEntry = getEnhancerEntry(this.entryReference, loader);
        if (enhancerEntry == null) {
            this.lock.lock();
            try {
                enhancerEntry = getEnhancerEntry(this.entryReference, loader);
                if (enhancerEntry == null) {
                    enhancerEntry = new Entry(loader, this.createEnhancer(loader));
                    this.entryReference = new WeakReference<Entry>(enhancerEntry);
                }
            }
            finally {
                this.lock.unlock();
            }
        }
        return enhancerEntry.enhancer;
    }
    
    private static Entry getEnhancerEntry(final WeakReference<Entry> weakReference, final ClassLoader loader) {
        if (weakReference == null) {
            return null;
        }
        final Entry entry = weakReference.get();
        if (entry == null || entry.classLoader != loader) {
            return null;
        }
        return entry;
    }
    
    private Enhancer createEnhancer(final ClassLoader loader) {
        return this.bytecodeProvider.getEnhancer(new EnhancementContextWrapper(this.enhancementContext, loader));
    }
    
    private static class Entry
    {
        final ClassLoader classLoader;
        final Enhancer enhancer;
        
        public Entry(final ClassLoader classLoader, final Enhancer enhancer) {
            this.classLoader = classLoader;
            this.enhancer = enhancer;
        }
    }
}
