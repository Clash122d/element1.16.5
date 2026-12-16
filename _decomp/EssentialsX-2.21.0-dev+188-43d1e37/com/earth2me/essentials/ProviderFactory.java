// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.lang.reflect.Constructor;
import com.earth2me.essentials.paperlib.PaperLib;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.essentialsx.providers.ProviderTest;
import java.util.Iterator;
import java.util.logging.Level;
import net.essentialsx.providers.ProviderData;
import java.lang.annotation.Annotation;
import net.essentialsx.providers.NullableProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.ess3.provider.Provider;
import java.util.Map;

public class ProviderFactory
{
    private final Map<Class<? extends Provider>, Provider> providers;
    private final Map<Class<? extends Provider>, List<Class<? extends Provider>>> registeredProviders;
    private final Essentials essentials;
    
    public ProviderFactory(final Essentials essentials) {
        this.providers = new HashMap<Class<? extends Provider>, Provider>();
        this.registeredProviders = new HashMap<Class<? extends Provider>, List<Class<? extends Provider>>>();
        this.essentials = essentials;
    }
    
    public <P extends Provider> P get(final Class<P> providerClass) {
        final Provider provider = this.providers.get(providerClass);
        if (provider == null) {
            return null;
        }
        return (P)provider;
    }
    
    @SafeVarargs
    public final void registerProvider(final Class<? extends Provider>... toRegister) {
        for (final Class<? extends Provider> provider : toRegister) {
            final Class<?> superclass = (provider.getInterfaces().length > 0) ? provider.getInterfaces()[0] : provider.getSuperclass();
            if (Provider.class.isAssignableFrom(superclass)) {
                this.registeredProviders.computeIfAbsent((Class<? extends Provider>)superclass, k -> new ArrayList()).add(provider);
                if (this.essentials.getSettings().isDebug()) {
                    this.essentials.getLogger().info("Registered provider " + provider.getSimpleName() + " for " + superclass.getSimpleName());
                }
            }
        }
    }
    
    public void finalizeRegistration() {
        for (final Map.Entry<Class<? extends Provider>, List<Class<? extends Provider>>> entry : this.registeredProviders.entrySet()) {
            final Class<? extends Provider> providerClass = entry.getKey();
            final boolean nullable = providerClass.isAnnotationPresent(NullableProvider.class);
            Class<? extends Provider> highestProvider = null;
            ProviderData highestProviderData = null;
            int highestWeight = -1;
            for (final Class<? extends Provider> provider : entry.getValue()) {
                try {
                    final ProviderData providerData = provider.getAnnotation(ProviderData.class);
                    if (providerData.weight() <= highestWeight || !this.testProvider(provider)) {
                        continue;
                    }
                    highestWeight = providerData.weight();
                    highestProvider = provider;
                    highestProviderData = providerData;
                }
                catch (final Throwable e) {
                    this.essentials.getLogger().log(Level.SEVERE, "Failed to initialize provider " + provider.getName(), e);
                }
            }
            if (highestProvider != null) {
                this.essentials.getLogger().info("Selected " + highestProviderData.description() + " as the provider for " + providerClass.getSimpleName());
                this.providers.put(providerClass, this.getProviderInstance(highestProvider));
            }
            else {
                if (!nullable) {
                    throw new IllegalStateException("No provider found for " + providerClass.getName());
                }
                this.essentials.getLogger().info("No provider found for " + providerClass.getSimpleName() + ", but it is nullable");
            }
        }
        this.registeredProviders.clear();
    }
    
    private boolean testProvider(final Class<?> providerClass) throws InvocationTargetException, IllegalAccessException {
        try {
            for (final Method method : providerClass.getMethods()) {
                if (method.isAnnotationPresent(ProviderTest.class)) {
                    return (boolean)method.invoke(null, new Object[0]);
                }
            }
            return true;
        }
        catch (final NoClassDefFoundError ignored) {
            return false;
        }
    }
    
    private <P extends Provider> P getProviderInstance(final Class<P> provider) {
        try {
            final Constructor<?> constructor = provider.getConstructors()[0];
            if (constructor.getParameterTypes().length == 0) {
                return (P)constructor.newInstance(new Object[0]);
            }
            final Object[] args = new Object[constructor.getParameterTypes().length];
            for (int i = 0; i < args.length; ++i) {
                final Class<?> paramType = constructor.getParameterTypes()[i];
                if (paramType.isAssignableFrom(Plugin.class)) {
                    args[i] = this.essentials;
                }
                else {
                    if (!paramType.isAssignableFrom(Boolean.TYPE)) {
                        throw new IllegalArgumentException("Unsupported parameter type " + paramType.getName());
                    }
                    args[i] = PaperLib.isPaper();
                }
            }
            return (P)constructor.newInstance(args);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            try {
                return provider.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException ex) {
                e.printStackTrace();
                throw new RuntimeException(ex);
            }
        }
    }
}
