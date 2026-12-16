// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.List;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.lang.reflect.Type;
import java.util.Map;

public final class ServicePipeline
{
    private final Object lock;
    private final Map<Type, ServiceRepository<?, ?>> repositories;
    private final Executor executor;
    
    ServicePipeline(final Executor executor) {
        this.lock = new Object();
        this.repositories = new HashMap<Type, ServiceRepository<?, ?>>();
        this.executor = executor;
    }
    
    public static ServicePipelineBuilder builder() {
        return new ServicePipelineBuilder();
    }
    
    public <Context, Result> ServicePipeline registerServiceType(final TypeToken<? extends Service<Context, Result>> type, final Service<Context, Result> defaultImplementation) {
        synchronized (this.lock) {
            if (this.repositories.containsKey(type.getType())) {
                throw new IllegalArgumentException(String.format("Service of type '%s' has already been registered", type.getType().getTypeName()));
            }
            final ServiceRepository<Context, Result> repository = new ServiceRepository<Context, Result>(type);
            repository.registerImplementation(defaultImplementation, (Collection<Predicate<Context>>)Collections.emptyList());
            this.repositories.put(type.getType(), repository);
            return this;
        }
    }
    
    public <T> ServicePipeline registerMethods(final T instance) throws Exception {
        synchronized (this.lock) {
            final Map<? extends Service<?, ?>, TypeToken<? extends Service<?, ?>>> services = AnnotatedMethodServiceFactory.INSTANCE.lookupServices(instance);
            for (final Map.Entry<? extends Service<?, ?>, TypeToken<? extends Service<?, ?>>> serviceEntry : services.entrySet()) {
                final TypeToken<? extends Service<?, ?>> type = serviceEntry.getValue();
                final ServiceRepository<?, ?> repository = this.repositories.get(type.getType());
                if (repository == null) {
                    throw new IllegalArgumentException(String.format("No service registered for type '%s'", type.getType().getTypeName()));
                }
                repository.registerImplementation((Service)serviceEntry.getKey(), (Collection<Predicate<?>>)Collections.emptyList());
            }
        }
        return this;
    }
    
    public <Context, Result> ServicePipeline registerServiceImplementation(final TypeToken<? extends Service<Context, Result>> type, final Service<Context, Result> implementation, final Collection<Predicate<Context>> filters) {
        synchronized (this.lock) {
            final ServiceRepository<Context, Result> repository = this.getRepository(type);
            repository.registerImplementation(implementation, filters);
        }
        return this;
    }
    
    public <Context, Result> ServicePipeline registerServiceImplementation(final Class<? extends Service<Context, Result>> type, final Service<Context, Result> implementation, final Collection<Predicate<Context>> filters) {
        return this.registerServiceImplementation((TypeToken<? extends Service<Context, Result>>)TypeToken.get((Class<? extends Service<Context, Result>>)type), implementation, filters);
    }
    
    public <Context> ServicePump<Context> pump(final Context context) {
        return new ServicePump<Context>(this, context);
    }
    
     <Context, Result> ServiceRepository<Context, Result> getRepository(final TypeToken<? extends Service<Context, Result>> type) {
        final ServiceRepository<Context, Result> repository = (ServiceRepository<Context, Result>)this.repositories.get(type.getType());
        if (repository == null) {
            throw new IllegalArgumentException(String.format("No service registered for type '%s'", type.getType().getTypeName()));
        }
        return repository;
    }
    
    public Collection<Type> recognizedTypes() {
        return Collections.unmodifiableCollection((Collection<? extends Type>)this.repositories.keySet());
    }
    
    public <Context, Result, S extends Service<Context, Result>> Collection<TypeToken<? extends S>> getImplementations(final TypeToken<S> type) {
        final ServiceRepository<Context, Result> repository = this.getRepository((TypeToken<? extends Service<Context, Result>>)type);
        final List<TypeToken<? extends S>> collection = new LinkedList<TypeToken<? extends S>>();
        final LinkedList<? extends ServiceRepository.ServiceWrapper<? extends Service<Context, Result>>> queue = repository.queue();
        queue.sort(null);
        Collections.reverse(queue);
        for (final ServiceRepository.ServiceWrapper<? extends Service<Context, Result>> wrapper : queue) {
            collection.add(TypeToken.get(((Service<Context, Result>)wrapper.implementation()).getClass()));
        }
        return (Collection<TypeToken<? extends S>>)Collections.unmodifiableList((List<?>)collection);
    }
    
    Executor executor() {
        return this.executor;
    }
}
