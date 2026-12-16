// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.spi;

import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.ServiceLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;

public class PersistenceProviderResolverHolder
{
    private static PersistenceProviderResolver singleton;
    
    public static PersistenceProviderResolver getPersistenceProviderResolver() {
        return PersistenceProviderResolverHolder.singleton;
    }
    
    public static void setPersistenceProviderResolver(final PersistenceProviderResolver resolver) {
        if (resolver == null) {
            PersistenceProviderResolverHolder.singleton = new DefaultPersistenceProviderResolver();
        }
        else {
            PersistenceProviderResolverHolder.singleton = resolver;
        }
    }
    
    static {
        PersistenceProviderResolverHolder.singleton = new DefaultPersistenceProviderResolver();
    }
    
    private static class DefaultPersistenceProviderResolver implements PersistenceProviderResolver
    {
        private volatile HashMap<CacheKey, PersistenceProviderReference> providers;
        private static final ReferenceQueue referenceQueue;
        private static final String LOGGER_SUBSYSTEM = "ru.elementcraft.commons.__libraries__.jakarta.persistence.spi";
        private Logger logger;
        
        private DefaultPersistenceProviderResolver() {
            this.providers = new HashMap<CacheKey, PersistenceProviderReference>();
        }
        
        @Override
        public List<PersistenceProvider> getPersistenceProviders() {
            this.processQueue();
            final ClassLoader loader = getContextClassLoader();
            final CacheKey cacheKey = new CacheKey(loader);
            PersistenceProviderReference providersReferent = this.providers.get(cacheKey);
            List<PersistenceProvider> loadedProviders = null;
            if (providersReferent != null) {
                loadedProviders = providersReferent.get();
            }
            if (loadedProviders == null) {
                loadedProviders = new ArrayList<PersistenceProvider>();
                final Iterator<PersistenceProvider> ipp = ServiceLoader.load(PersistenceProvider.class, loader).iterator();
                try {
                    while (ipp.hasNext()) {
                        try {
                            final PersistenceProvider pp = ipp.next();
                            loadedProviders.add(pp);
                        }
                        catch (final ServiceConfigurationError sce) {
                            this.log(Level.FINEST, sce.toString());
                        }
                    }
                }
                catch (final ServiceConfigurationError sce) {
                    this.log(Level.FINEST, sce.toString());
                }
                if (loadedProviders.isEmpty()) {
                    this.log(Level.WARNING, "No valid providers found.");
                }
                providersReferent = new PersistenceProviderReference(loadedProviders, DefaultPersistenceProviderResolver.referenceQueue, cacheKey);
                this.providers.put(cacheKey, providersReferent);
            }
            return loadedProviders;
        }
        
        private void processQueue() {
            CacheKeyReference ref;
            while ((ref = (CacheKeyReference)DefaultPersistenceProviderResolver.referenceQueue.poll()) != null) {
                this.providers.remove(ref.getCacheKey());
            }
        }
        
        private static ClassLoader getContextClassLoader() {
            if (System.getSecurityManager() == null) {
                return Thread.currentThread().getContextClassLoader();
            }
            return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
                @Override
                public ClassLoader run() {
                    return Thread.currentThread().getContextClassLoader();
                }
            });
        }
        
        private void log(final Level level, final String message) {
            if (this.logger == null) {
                this.logger = Logger.getLogger("ru.elementcraft.commons.__libraries__.jakarta.persistence.spi");
            }
            this.logger.log(level, "ru.elementcraft.commons.__libraries__.jakarta.persistence.spi::" + message);
        }
        
        @Override
        public void clearCachedProviders() {
            this.providers.clear();
        }
        
        static {
            referenceQueue = new ReferenceQueue();
        }
        
        private class CacheKey implements Cloneable
        {
            private LoaderReference loaderRef;
            private int hashCodeCache;
            
            CacheKey(final ClassLoader loader) {
                if (loader == null) {
                    this.loaderRef = null;
                }
                else {
                    this.loaderRef = new LoaderReference(loader, DefaultPersistenceProviderResolver.referenceQueue, this);
                }
                this.calculateHashCode();
            }
            
            ClassLoader getLoader() {
                return (this.loaderRef != null) ? this.loaderRef.get() : null;
            }
            
            @Override
            public boolean equals(final Object other) {
                if (this == other) {
                    return true;
                }
                try {
                    final CacheKey otherEntry = (CacheKey)other;
                    if (this.hashCodeCache != otherEntry.hashCodeCache) {
                        return false;
                    }
                    if (this.loaderRef == null) {
                        return otherEntry.loaderRef == null;
                    }
                    final ClassLoader loader = this.loaderRef.get();
                    return otherEntry.loaderRef != null && loader != null && loader == otherEntry.loaderRef.get();
                }
                catch (final NullPointerException ex) {}
                catch (final ClassCastException ex2) {}
                return false;
            }
            
            @Override
            public int hashCode() {
                return this.hashCodeCache;
            }
            
            private void calculateHashCode() {
                final ClassLoader loader = this.getLoader();
                if (loader != null) {
                    this.hashCodeCache = loader.hashCode();
                }
            }
            
            public Object clone() {
                try {
                    final CacheKey clone = (CacheKey)super.clone();
                    if (this.loaderRef != null) {
                        clone.loaderRef = new LoaderReference(this.loaderRef.get(), DefaultPersistenceProviderResolver.referenceQueue, clone);
                    }
                    return clone;
                }
                catch (final CloneNotSupportedException e) {
                    throw new InternalError();
                }
            }
            
            @Override
            public String toString() {
                return "CacheKey[" + this.getLoader() + ")]";
            }
        }
        
        private class LoaderReference extends WeakReference<ClassLoader> implements CacheKeyReference
        {
            private CacheKey cacheKey;
            
            LoaderReference(final ClassLoader referent, final ReferenceQueue q, final CacheKey key) {
                super(referent, q);
                this.cacheKey = key;
            }
            
            @Override
            public CacheKey getCacheKey() {
                return this.cacheKey;
            }
        }
        
        private class PersistenceProviderReference extends SoftReference<List<PersistenceProvider>> implements CacheKeyReference
        {
            private CacheKey cacheKey;
            
            PersistenceProviderReference(final List<PersistenceProvider> referent, final ReferenceQueue q, final CacheKey key) {
                super(referent, q);
                this.cacheKey = key;
            }
            
            @Override
            public CacheKey getCacheKey() {
                return this.cacheKey;
            }
        }
        
        private interface CacheKeyReference
        {
            CacheKey getCacheKey();
        }
    }
}
