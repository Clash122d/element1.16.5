// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal;

import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

abstract class AggregatedServiceLoader<S>
{
    private static final CoreMessageLogger log;
    
    static <S> AggregatedServiceLoader<S> create(final AggregatedClassLoader aggregatedClassLoader, final Class<S> serviceContract) {
        return new ClassPathAndModulePathAggregatedServiceLoader<S>(aggregatedClassLoader, serviceContract);
    }
    
    public abstract Collection<S> getAll();
    
    public abstract void close();
    
    static {
        log = CoreLogging.messageLogger(AggregatedServiceLoader.class);
    }
    
    private static class ClassPathAndModulePathAggregatedServiceLoader<S> extends AggregatedServiceLoader<S>
    {
        private final Class<S> serviceContract;
        private final ServiceLoader<S> aggregatedClassLoaderServiceLoader;
        private final List<ServiceLoader<S>> delegates;
        private Collection<S> cache;
        
        private ClassPathAndModulePathAggregatedServiceLoader(final AggregatedClassLoader aggregatedClassLoader, final Class<S> serviceContract) {
            this.cache = null;
            this.serviceContract = serviceContract;
            this.delegates = new ArrayList<ServiceLoader<S>>();
            this.aggregatedClassLoaderServiceLoader = ServiceLoader.load(serviceContract, aggregatedClassLoader);
            final Iterator<ClassLoader> clIterator = aggregatedClassLoader.newClassLoaderIterator();
            while (clIterator.hasNext()) {
                this.delegates.add(ServiceLoader.load(serviceContract, clIterator.next()));
            }
        }
        
        @Override
        public Collection<S> getAll() {
            if (this.cache == null) {
                this.cache = Collections.unmodifiableCollection(this.loadAll());
            }
            return this.cache;
        }
        
        private Collection<S> loadAll() {
            final Set<String> alreadyEncountered = new HashSet<String>();
            final Set<S> result = new LinkedHashSet<S>();
            for (final ServiceLoader.Provider<S> provider : this.aggregatedClassLoaderServiceLoader.stream()) {
                this.collectServiceIfNotDuplicate(result, alreadyEncountered, provider);
            }
            for (final ServiceLoader<S> delegate : this.delegates) {
                final Iterator<ServiceLoader.Provider<S>> providerIterator = delegate.stream().iterator();
                while (this.hasNextIgnoringServiceConfigurationError(providerIterator)) {
                    final ServiceLoader.Provider<S> provider2 = providerIterator.next();
                    this.collectServiceIfNotDuplicate(result, alreadyEncountered, provider2);
                }
            }
            return result;
        }
        
        private boolean hasNextIgnoringServiceConfigurationError(final Iterator<?> iterator) {
            try {
                return iterator.hasNext();
            }
            catch (final ServiceConfigurationError e) {
                AggregatedServiceLoader.log.ignoringServiceConfigurationError(this.serviceContract, e);
                return iterator.hasNext();
            }
        }
        
        private void collectServiceIfNotDuplicate(final Set<S> result, final Set<String> alreadyEncountered, final ServiceLoader.Provider<S> provider) {
            final Class<? extends S> type = provider.type();
            final String typeName = type.getName();
            if (alreadyEncountered.add(typeName)) {
                result.add(provider.get());
            }
        }
        
        @Override
        public void close() {
            this.cache = null;
        }
    }
}
