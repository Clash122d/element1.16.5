// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import net.skinsrestorer.shadow.injector.handlers.postconstruct.PostConstructMethodInvoker;
import net.skinsrestorer.shadow.injector.handlers.instantiation.DefaultInjectionProvider;
import net.skinsrestorer.shadow.injector.handlers.dependency.CyclicDependenciesDetector;
import net.skinsrestorer.shadow.injector.handlers.dependency.SingletonStoreDependencyHandler;
import net.skinsrestorer.shadow.injector.handlers.dependency.FactoryDependencyHandler;
import net.skinsrestorer.shadow.injector.handlers.instantiation.ProviderHandler;
import net.skinsrestorer.shadow.injector.handlers.dependency.SavedAnnotationsHandler;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import net.skinsrestorer.shadow.injector.handlers.Handler;
import java.util.List;

public class InjectorBuilder
{
    private InjectorConfig config;
    
    public InjectorBuilder() {
        this.config = new InjectorConfig();
    }
    
    public static List<Handler> createDefaultHandlers(final String rootPackage) {
        InjectorUtils.checkNotNull(rootPackage, "root package may not be null");
        return new ArrayList<Handler>(Arrays.asList(new SavedAnnotationsHandler(), new ProviderHandler(), new FactoryDependencyHandler(), new SingletonStoreDependencyHandler(), new CyclicDependenciesDetector(), new DefaultInjectionProvider(rootPackage), new PostConstructMethodInvoker()));
    }
    
    public static List<Handler> createInstantiationProviders(final String rootPackage) {
        InjectorUtils.checkNotNull(rootPackage, "root package may not be null");
        return new ArrayList<Handler>(Arrays.asList(new ProviderHandler(), new FactoryDependencyHandler(), new SingletonStoreDependencyHandler(), new DefaultInjectionProvider(rootPackage)));
    }
    
    public InjectorBuilder addDefaultHandlers(final String rootPackage) {
        return this.addHandlers(createDefaultHandlers(rootPackage));
    }
    
    public InjectorBuilder addHandlers(final Handler... handlers) {
        return this.addHandlers(Arrays.asList(handlers));
    }
    
    public InjectorBuilder addHandlers(final Collection<? extends Handler> handlers) {
        this.config.addHandlers(handlers);
        return this;
    }
    
    public Injector create() {
        return new InjectorImpl(this.config);
    }
}
