// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import java.lang.reflect.Type;
import net.skinsrestorer.shadow.injector.context.ResolutionType;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.injector.context.StandardResolutionType;
import java.util.Collections;
import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import java.util.List;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import net.skinsrestorer.shadow.injector.utils.ReflectionUtils;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import net.skinsrestorer.shadow.javax.inject.Provider;
import java.util.HashMap;
import java.util.Map;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public class ProviderHandler implements Handler
{
    protected Map<Class<?>, ProviderBasedInstantiation<?>> providers;
    
    public ProviderHandler() {
        this.providers = new HashMap<Class<?>, ProviderBasedInstantiation<?>>();
    }
    
    @Override
    public <T> void onProvider(final Class<T> clazz, final Provider<? extends T> provider) {
        InjectorUtils.checkArgument(!this.providers.containsKey(clazz), "Provider already registered for " + clazz);
        this.providers.put(clazz, new InstantiationByProvider<Object>(provider));
    }
    
    @Override
    public <T, P extends Provider<? extends T>> void onProviderClass(final Class<T> clazz, final Class<P> providerClass) {
        InjectorUtils.checkArgument(!this.providers.containsKey(clazz), "Provider already registered for " + clazz);
        this.providers.put(clazz, new InstantiationByProviderClass<Object>(providerClass));
    }
    
    @Override
    public Resolution<?> resolve(final ResolutionContext context) {
        if (Provider.class.equals(context.getIdentifier().getTypeAsClass())) {
            return this.handleProviderRequest(context);
        }
        return this.providers.get(context.getIdentifier().getTypeAsClass());
    }
    
    @Nullable
    private Resolution<?> handleProviderRequest(final ResolutionContext context) {
        final Class<?> genericType = ReflectionUtils.getGenericType(context.getIdentifier().getType());
        if (genericType == null) {
            throw new InjectorException("Injection of a provider was requested but no generic type was given");
        }
        final ProviderBasedInstantiation<?> givenInstantiation = this.providers.get(genericType);
        if (givenInstantiation == null) {
            final Provider<?> defaultProvider = () -> context.getInjector().newInstance((Class<Object>)genericType);
            return new SimpleResolution<Object>(defaultProvider);
        }
        return givenInstantiation.createProviderResolution();
    }
    
    private static final class InstantiationByProvider<T> implements ProviderBasedInstantiation<T>
    {
        private final Provider<? extends T> provider;
        
        InstantiationByProvider(final Provider<? extends T> provider) {
            this.provider = provider;
        }
        
        @Override
        public List<ObjectIdentifier> getDependencies() {
            return Collections.emptyList();
        }
        
        @Override
        public T instantiateWith(final Object... values) {
            InjectorUtils.checkArgument(values.length == 0, "No dependencies expected");
            return (T)this.provider.get();
        }
        
        @Override
        public boolean isInstantiation() {
            return true;
        }
        
        @Override
        public Resolution<Provider<? extends T>> createProviderResolution() {
            return new SimpleResolution<Provider<? extends T>>(this.provider);
        }
    }
    
    private static final class InstantiationByProviderClass<T> implements ProviderBasedInstantiation<T>
    {
        private final Class<? extends Provider<? extends T>> providerClass;
        
        InstantiationByProviderClass(final Class<? extends Provider<? extends T>> providerClass) {
            this.providerClass = providerClass;
        }
        
        @Override
        public List<ObjectIdentifier> getDependencies() {
            return Collections.singletonList(new ObjectIdentifier(StandardResolutionType.SINGLETON, this.providerClass, new Annotation[0]));
        }
        
        @Override
        public T instantiateWith(final Object... values) {
            InjectorUtils.checkArgument(values.length == 1 && this.providerClass.isInstance(values[0]), "Expected one dependency of type " + this.providerClass);
            return ((Provider)values[0]).get();
        }
        
        @Override
        public boolean isInstantiation() {
            return true;
        }
        
        @Override
        public Resolution<Provider<? extends T>> createProviderResolution() {
            return new Resolution<Provider<? extends T>>() {
                @Override
                public List<ObjectIdentifier> getDependencies() {
                    return Collections.singletonList(new ObjectIdentifier(StandardResolutionType.SINGLETON, InstantiationByProviderClass.this.providerClass, new Annotation[0]));
                }
                
                @Override
                public Provider<? extends T> instantiateWith(final Object... values) {
                    InjectorUtils.checkArgument(values.length == 1 && InstantiationByProviderClass.this.providerClass.isInstance(values[0]), "Expected one dependency of type " + InstantiationByProviderClass.this.providerClass);
                    return (Provider)values[0];
                }
            };
        }
    }
    
    private interface ProviderBasedInstantiation<T> extends Resolution<T>
    {
        Resolution<Provider<? extends T>> createProviderResolution();
    }
}
