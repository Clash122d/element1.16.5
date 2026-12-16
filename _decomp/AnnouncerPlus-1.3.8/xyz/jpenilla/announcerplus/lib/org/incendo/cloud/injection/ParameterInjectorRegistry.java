// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InjectionException;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.ServicePipeline;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class ParameterInjectorRegistry<C> implements InjectionService<C>
{
    private final List<Pair<Predicate<TypeToken<?>>, ParameterInjector<C, ?>>> injectors;
    private final ServicePipeline servicePipeline;
    
    public ParameterInjectorRegistry() {
        this.injectors = new ArrayList<Pair<Predicate<TypeToken<?>>, ParameterInjector<C, ?>>>();
        (this.servicePipeline = ServicePipeline.builder().build()).registerServiceType((TypeToken<? extends Service<Object, Object>>)new TypeToken<InjectionService<C>>() {}, (Service<Object, Object>)this);
    }
    
    public synchronized <T> ParameterInjectorRegistry<C> registerInjector(final Class<T> clazz, final ParameterInjector<C, T> injector) {
        return this.registerInjector((TypeToken<T>)TypeToken.get((Class<T>)clazz), injector);
    }
    
    @API(status = API.Status.STABLE)
    public synchronized <T> ParameterInjectorRegistry<C> registerInjector(final TypeToken<T> type, final ParameterInjector<C, T> injector) {
        return this.registerInjector(cl -> GenericTypeReflector.isSuperType(cl.getType(), type.getType()), injector);
    }
    
    @API(status = API.Status.STABLE)
    public synchronized <T> ParameterInjectorRegistry<C> registerInjector(final Predicate<TypeToken<?>> predicate, final ParameterInjector<C, T> injector) {
        this.injectors.add((Pair<Predicate<TypeToken<?>>, ParameterInjector<C, ?>>)Pair.of(predicate, injector));
        return this;
    }
    
    @Override
    public Object handle(final InjectionRequest<C> request) {
        for (final ParameterInjector<C, ?> injector : this.injectors(request.injectedType())) {
            final Object value = injector.create(request.commandContext(), request.annotationAccessor());
            if (value != null) {
                return value;
            }
        }
        return null;
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> getInjectable(final Class<T> clazz, final CommandContext<C> context, final AnnotationAccessor annotationAccessor) {
        return this.getInjectable((TypeToken<T>)TypeToken.get((Class<T>)clazz), context, annotationAccessor);
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> getInjectable(final TypeToken<T> type, final CommandContext<C> context, final AnnotationAccessor annotationAccessor) {
        final InjectionRequest<C> request = InjectionRequest.of(context, type, annotationAccessor);
        try {
            final Object rawResult = this.servicePipeline.pump(request).through((TypeToken<? extends Service<InjectionRequest<C>, Object>>)new TypeToken<InjectionService<C>>() {}).complete();
            if (!request.injectedClass().isInstance(rawResult)) {
                throw new IllegalStateException(String.format("Injector returned type %s which is not an instance of %s", rawResult.getClass().getName(), request.injectedClass().getName()));
            }
            final T result = (T)rawResult;
            return Optional.of(result);
        }
        catch (final IllegalStateException ignored) {
            return Optional.empty();
        }
        catch (final InjectionException injectionException) {
            throw injectionException;
        }
        catch (final Exception e) {
            throw new InjectionException(String.format("Failed to inject type %s", type.getType().getTypeName()), e);
        }
    }
    
    @API(status = API.Status.STABLE)
    public ParameterInjectorRegistry<C> registerInjectionService(final InjectionService<C> service) {
        this.servicePipeline.registerServiceImplementation((TypeToken<? extends Service<Object, Object>>)new TypeToken<InjectionService<C>>() {}, (Service<Object, Object>)service, (Collection<Predicate<Object>>)Collections.emptyList());
        return this;
    }
    
    private synchronized <T> Collection<ParameterInjector<C, ?>> injectors(final TypeToken<T> type) {
        return Collections.unmodifiableCollection((Collection<? extends ParameterInjector<C, ?>>)this.injectors.stream().filter(pair -> pair.first().test(type)).map((Function<? super Object, ?>)Pair::second).collect((Collector<? super Object, ?, Collection<? extends T>>)Collectors.toList()));
    }
}
