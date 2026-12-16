// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector;

import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import java.lang.reflect.Type;
import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import net.skinsrestorer.shadow.javax.inject.Provider;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import net.skinsrestorer.shadow.injector.context.ResolutionType;
import net.skinsrestorer.shadow.injector.context.StandardResolutionType;
import java.util.Iterator;
import net.skinsrestorer.shadow.injector.handlers.Handler;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.util.HashMap;
import java.util.Map;

public class InjectorImpl implements Injector
{
    protected Map<Class<?>, Object> objects;
    protected InjectorConfig config;
    
    protected InjectorImpl(final InjectorConfig config) {
        this.config = config;
        (this.objects = new HashMap<Class<?>, Object>()).put(Injector.class, this);
    }
    
    @Override
    public <T> void register(final Class<? super T> clazz, final T object) {
        if (this.objects.containsKey(clazz)) {
            throw new InjectorException("There is already an object present for " + clazz);
        }
        InjectorUtils.checkNotNull(object);
        this.objects.put(clazz, object);
    }
    
    @Override
    public void provide(final Class<? extends Annotation> clazz, final Object object) {
        InjectorUtils.checkNotNull(clazz, "Provided annotation may not be null");
        try {
            for (final Handler handler : this.config.getHandlers()) {
                handler.onAnnotation(clazz, object);
            }
        }
        catch (final Exception e) {
            InjectorUtils.rethrowException(e);
        }
    }
    
    @Override
    public <T> T getSingleton(final Class<T> clazz) {
        return this.resolve(StandardResolutionType.SINGLETON, clazz);
    }
    
    @Override
    public <T> T newInstance(final Class<T> clazz) {
        return this.resolve(StandardResolutionType.REQUEST_SCOPED, clazz);
    }
    
    @Override
    public <T> T getIfAvailable(final Class<T> clazz) {
        return clazz.cast(this.objects.get(clazz));
    }
    
    @Override
    public <T> T createIfHasDependencies(final Class<T> clazz) {
        return this.resolve(StandardResolutionType.REQUEST_SCOPED_IF_HAS_DEPENDENCIES, clazz);
    }
    
    @Override
    public <T> Collection<T> retrieveAllOfType(final Class<T> clazz) {
        final List<T> instances = new ArrayList<T>();
        for (final Object object : this.objects.values()) {
            if (clazz.isInstance(object)) {
                instances.add(clazz.cast(object));
            }
        }
        return instances;
    }
    
    @Override
    public <T> void registerProvider(final Class<T> clazz, final Provider<? extends T> provider) {
        InjectorUtils.checkNotNull(clazz, "Class may not be null");
        InjectorUtils.checkNotNull(provider, "Provider may not be null");
        try {
            for (final Handler handler : this.config.getHandlers()) {
                handler.onProvider(clazz, provider);
            }
        }
        catch (final Exception e) {
            InjectorUtils.rethrowException(e);
        }
    }
    
    @Override
    public <T, P extends Provider<? extends T>> void registerProvider(final Class<T> clazz, final Class<P> providerClass) {
        InjectorUtils.checkNotNull(clazz, "Class may not be null");
        InjectorUtils.checkNotNull(providerClass, "Provider class may not be null");
        try {
            for (final Handler handler : this.config.getHandlers()) {
                handler.onProviderClass(clazz, providerClass);
            }
        }
        catch (final Exception e) {
            InjectorUtils.rethrowException(e);
        }
    }
    
    public InjectorConfig getConfig() {
        return this.config;
    }
    
    private <T> T resolve(final ResolutionType resolutionType, final Class<?> clazz) {
        return (T)this.resolveContext(new ResolutionContext(this, new ObjectIdentifier(resolutionType, clazz, new Annotation[0])));
    }
    
    @Nullable
    protected Object resolveContext(final ResolutionContext context) {
        if (context.getIdentifier().getResolutionType() == StandardResolutionType.SINGLETON) {
            final Object knownSingleton = this.objects.get(context.getIdentifier().getTypeAsClass());
            if (knownSingleton != null) {
                return knownSingleton;
            }
        }
        final Resolution<?> resolution = this.findResolutionOrFail(context);
        if (isContextChildOfOptionalRequest(context) && resolution.isInstantiation()) {
            return null;
        }
        final Object[] resolvedDependencies = this.resolveDependencies(context, resolution);
        if (InjectorUtils.containsNullValue(resolvedDependencies)) {
            this.throwForUnexpectedNullDependency(context);
            return null;
        }
        final Object object = this.runPostConstructHandlers(resolution.instantiateWith(resolvedDependencies), context, resolution);
        if (resolution.isInstantiation() && context.getIdentifier().getResolutionType() == StandardResolutionType.SINGLETON) {
            this.register((Class<? super Object>)context.getOriginalIdentifier().getTypeAsClass(), object);
        }
        return object;
    }
    
    protected Object[] resolveDependencies(final ResolutionContext context, final Resolution<?> resolution) {
        final int totalDependencies = resolution.getDependencies().size();
        final Object[] resolvedDependencies = new Object[totalDependencies];
        int index = 0;
        for (final ObjectIdentifier dependencyId : resolution.getDependencies()) {
            final Object dependency = this.resolveContext(context.createChildContext(dependencyId));
            if (dependency == null) {
                break;
            }
            resolvedDependencies[index] = dependency;
            ++index;
        }
        return resolvedDependencies;
    }
    
    protected void throwForUnexpectedNullDependency(final ResolutionContext context) {
        if (context.getIdentifier().getResolutionType() == StandardResolutionType.REQUEST_SCOPED_IF_HAS_DEPENDENCIES || isContextChildOfOptionalRequest(context)) {
            return;
        }
        throw new InjectorException("Found null returned as dependency while resolving '" + context.getIdentifier() + "'");
    }
    
    private static boolean isContextChildOfOptionalRequest(final ResolutionContext context) {
        return !context.getParents().isEmpty() && context.getParents().get(0).getIdentifier().getResolutionType() == StandardResolutionType.REQUEST_SCOPED_IF_HAS_DEPENDENCIES;
    }
    
    protected Resolution<?> findResolutionOrFail(final ResolutionContext context) {
        try {
            for (final Handler handler : this.config.getHandlers()) {
                final Resolution<?> resolution = handler.resolve(context);
                if (resolution != null) {
                    return resolution;
                }
            }
        }
        catch (final Exception e) {
            InjectorUtils.rethrowException(e);
        }
        final Class<?> clazz = context.getIdentifier().getTypeAsClass();
        if (!InjectorUtils.canInstantiate(clazz)) {
            final String hint = clazz.isPrimitive() ? "Primitive types must be provided by default. " : (clazz.isArray() ? "By default, arrays cannot be injected. " : "");
            throw new InjectorException(String.format("Did not find instantiation method for '%s'. %sThis class cannot be instantiated; please check the class or your handlers.", clazz, hint));
        }
        throw new InjectorException("Did not find instantiation method for '" + context.getIdentifier().getTypeAsClass() + "'. Make sure your class conforms to one of the registered instantiations. If default: make sure you have a constructor with @Inject or fields with @Inject. Fields with @Inject require the default constructor");
    }
    
    protected <T> T runPostConstructHandlers(final T instance, final ResolutionContext context, final Resolution<?> resolution) {
        if (!resolution.isInstantiation()) {
            return instance;
        }
        T object = instance;
        try {
            for (final Handler handler : this.config.getHandlers()) {
                object = InjectorUtils.firstNotNull((T)handler.postProcess((T)object, context, resolution), object);
            }
        }
        catch (final Exception e) {
            InjectorUtils.rethrowException(e);
        }
        return object;
    }
}
