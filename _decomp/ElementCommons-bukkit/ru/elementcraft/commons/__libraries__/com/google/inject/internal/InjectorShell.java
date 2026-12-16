// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScannerBinding;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scopes;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListenerBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListenerBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingSourceRestriction;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Elements;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.ContinuousStopwatch;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.PrivateElements;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import java.util.List;

final class InjectorShell
{
    private final List<Element> elements;
    private final InjectorImpl injector;
    
    private InjectorShell(final List<Element> elements, final InjectorImpl injector) {
        this.elements = elements;
        this.injector = injector;
    }
    
    InjectorImpl getInjector() {
        return this.injector;
    }
    
    List<Element> getElements() {
        return this.elements;
    }
    
    private static void bindInjector(final InjectorImpl injector) {
        final Key<Injector> key = Key.get(Injector.class);
        final InjectorFactory injectorFactory = new InjectorFactory((Injector)injector);
        injector.getBindingData().putBinding(key, new ProviderInstanceBindingImpl<Object>(injector, key, SourceProvider.UNKNOWN_SOURCE, injectorFactory, Scoping.UNSCOPED, injectorFactory, (Set<InjectionPoint>)ImmutableSet.of()));
    }
    
    private static void bindLogger(final InjectorImpl injector) {
        final Key<Logger> key = Key.get(Logger.class);
        final LoggerFactory loggerFactory = new LoggerFactory();
        injector.getBindingData().putBinding(key, new ProviderInstanceBindingImpl<Object>(injector, key, SourceProvider.UNKNOWN_SOURCE, loggerFactory, Scoping.UNSCOPED, loggerFactory, (Set<InjectionPoint>)ImmutableSet.of()));
    }
    
    private static void bindStage(final InjectorImpl injector, final Stage stage) {
        final Key<Stage> key = Key.get(Stage.class);
        final InstanceBindingImpl<Stage> stageBinding = new InstanceBindingImpl<Stage>(injector, key, SourceProvider.UNKNOWN_SOURCE, new ConstantFactory<Stage>(Initializables.of(stage)), (Set<InjectionPoint>)ImmutableSet.of(), stage);
        injector.getBindingData().putBinding(key, stageBinding);
    }
    
    static class Builder
    {
        private final List<Element> elements;
        private final List<Module> modules;
        private InjectorBindingData bindingData;
        private InjectorJitBindingData jitBindingData;
        private InjectorImpl parent;
        private InjectorImpl.InjectorOptions options;
        private Stage stage;
        private PrivateElementsImpl privateElements;
        
        Builder() {
            this.elements = (List<Element>)Lists.newArrayList();
            this.modules = (List<Module>)Lists.newArrayList();
        }
        
        Builder stage(final Stage stage) {
            this.stage = stage;
            return this;
        }
        
        Builder parent(final InjectorImpl parent) {
            this.parent = parent;
            this.jitBindingData = new InjectorJitBindingData(Optional.of(parent.getJitBindingData()));
            this.bindingData = new InjectorBindingData(Optional.of(parent.getBindingData()));
            this.options = parent.options;
            this.stage = this.options.stage;
            return this;
        }
        
        Builder privateElements(final PrivateElements privateElements) {
            this.privateElements = (PrivateElementsImpl)privateElements;
            this.elements.addAll(privateElements.getElements());
            return this;
        }
        
        void addModules(final Iterable<? extends Module> modules) {
            for (final Module module : modules) {
                this.modules.add(module);
            }
        }
        
        Stage getStage() {
            return this.options.stage;
        }
        
        Object lock() {
            if (this.bindingData == null) {
                this.jitBindingData = new InjectorJitBindingData(Optional.empty());
                this.bindingData = new InjectorBindingData(Optional.empty());
            }
            return this.jitBindingData.lock();
        }
        
        List<InjectorShell> build(final Initializer initializer, final ProcessedBindingData processedBindingData, final ContinuousStopwatch stopwatch, final Errors errors) {
            Preconditions.checkState(this.stage != null, (Object)"Stage not initialized");
            Preconditions.checkState(this.privateElements == null || this.parent != null, (Object)"PrivateElements with no parent");
            Preconditions.checkState(this.bindingData != null, (Object)"no binding data. Did you remember to lock() ?");
            Preconditions.checkState((this.privateElements == null && this.elements.isEmpty()) || this.modules.isEmpty(), (Object)"The shell is either built from modules (root) or from PrivateElements (children).");
            if (this.parent == null) {
                this.modules.add(0, new RootModule());
            }
            else {
                this.modules.add(0, new InheritedScannersModule(this.parent.getBindingData()));
            }
            this.elements.addAll(Elements.getElements(this.stage, this.modules));
            if (this.privateElements == null) {
                this.elements.addAll(BindingSourceRestriction.check(GuiceInternal.GUICE_INTERNAL, this.elements));
            }
            final InjectorOptionsProcessor optionsProcessor = new InjectorOptionsProcessor(errors);
            optionsProcessor.process(null, this.elements);
            this.options = optionsProcessor.getOptions(this.stage, this.options);
            final InjectorImpl injector = new InjectorImpl(this.parent, this.bindingData, this.jitBindingData, this.options);
            if (this.privateElements != null) {
                this.privateElements.initInjector(injector);
            }
            if (this.parent == null) {
                TypeConverterBindingProcessor.prepareBuiltInConverters(injector);
            }
            stopwatch.resetAndLog("Module execution");
            new MessageProcessor(errors).process(injector, this.elements);
            new InterceptorBindingProcessor(errors).process(injector, this.elements);
            stopwatch.resetAndLog("Interceptors creation");
            new ListenerBindingProcessor(errors).process(injector, this.elements);
            final List<TypeListenerBinding> typeListenerBindings = injector.getBindingData().getTypeListenerBindings();
            injector.membersInjectorStore = new MembersInjectorStore(injector, typeListenerBindings);
            final List<ProvisionListenerBinding> provisionListenerBindings = injector.getBindingData().getProvisionListenerBindings();
            injector.provisionListenerStore = new ProvisionListenerCallbackStore(provisionListenerBindings);
            stopwatch.resetAndLog("TypeListeners & ProvisionListener creation");
            new ScopeBindingProcessor(errors).process(injector, this.elements);
            stopwatch.resetAndLog("Scopes creation");
            new TypeConverterBindingProcessor(errors).process(injector, this.elements);
            stopwatch.resetAndLog("Converters creation");
            bindStage(injector, this.stage);
            bindInjector(injector);
            bindLogger(injector);
            new BindingProcessor(errors, initializer, processedBindingData).process(injector, this.elements);
            new UntargettedBindingProcessor(errors, processedBindingData).process(injector, this.elements);
            stopwatch.resetAndLog("Binding creation");
            new ModuleAnnotatedMethodScannerProcessor(errors).process(injector, this.elements);
            stopwatch.resetAndLog("Module annotated method scanners creation");
            final List<InjectorShell> injectorShells = (List<InjectorShell>)Lists.newArrayList();
            injectorShells.add(new InjectorShell(this.elements, injector, null));
            final PrivateElementProcessor processor = new PrivateElementProcessor(errors);
            processor.process(injector, this.elements);
            for (final Builder builder : processor.getInjectorShellBuilders()) {
                injectorShells.addAll(builder.build(initializer, processedBindingData, stopwatch, errors));
            }
            stopwatch.resetAndLog("Private environment creation");
            return injectorShells;
        }
    }
    
    private static class InjectorFactory implements InternalFactory<Injector>, Provider<Injector>
    {
        private final Injector injector;
        
        private InjectorFactory(final Injector injector) {
            this.injector = injector;
        }
        
        @Override
        public Injector get(final InternalContext context, final Dependency<?> dependency, final boolean linked) {
            return this.injector;
        }
        
        @Override
        public Injector get() {
            return this.injector;
        }
        
        @Override
        public String toString() {
            return "Provider<Injector>";
        }
    }
    
    private static class LoggerFactory implements InternalFactory<Logger>, Provider<Logger>
    {
        @Override
        public Logger get(final InternalContext context, final Dependency<?> dependency, final boolean linked) {
            final InjectionPoint injectionPoint = dependency.getInjectionPoint();
            return (injectionPoint == null) ? Logger.getAnonymousLogger() : Logger.getLogger(injectionPoint.getMember().getDeclaringClass().getName());
        }
        
        @Override
        public Logger get() {
            return Logger.getAnonymousLogger();
        }
        
        @Override
        public String toString() {
            return "Provider<Logger>";
        }
    }
    
    private static class RootModule implements Module
    {
        @Override
        public void configure(Binder binder) {
            binder = binder.withSource(SourceProvider.UNKNOWN_SOURCE);
            binder.bindScope(Singleton.class, Scopes.SINGLETON);
            binder.bindScope(ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton.class, Scopes.SINGLETON);
        }
    }
    
    private static class InheritedScannersModule implements Module
    {
        private final InjectorBindingData bindingData;
        
        InheritedScannersModule(final InjectorBindingData bindingData) {
            this.bindingData = bindingData;
        }
        
        @Override
        public void configure(final Binder binder) {
            for (final ModuleAnnotatedMethodScannerBinding binding : this.bindingData.getScannerBindings()) {
                binding.applyTo(binder);
            }
        }
    }
}
