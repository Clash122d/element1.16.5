// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverterBinding;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Stopwatch;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.ContinuousStopwatch;

public final class InternalInjectorCreator
{
    private final ContinuousStopwatch stopwatch;
    private final Errors errors;
    private final Initializer initializer;
    private final ProcessedBindingData processedBindingData;
    private final InjectionRequestProcessor injectionRequestProcessor;
    private final InjectorShell.Builder shellBuilder;
    private List<InjectorShell> shells;
    
    public InternalInjectorCreator() {
        this.stopwatch = new ContinuousStopwatch(Stopwatch.createUnstarted());
        this.errors = new Errors();
        this.initializer = new Initializer();
        this.shellBuilder = new InjectorShell.Builder();
        this.injectionRequestProcessor = new InjectionRequestProcessor(this.errors, this.initializer);
        this.processedBindingData = new ProcessedBindingData();
    }
    
    public InternalInjectorCreator stage(final Stage stage) {
        this.shellBuilder.stage(stage);
        return this;
    }
    
    public InternalInjectorCreator parentInjector(final InjectorImpl parent) {
        this.shellBuilder.parent(parent);
        return this;
    }
    
    public InternalInjectorCreator addModules(final Iterable<? extends Module> modules) {
        this.shellBuilder.addModules(modules);
        return this;
    }
    
    public Injector build() {
        if (this.shellBuilder == null) {
            throw new AssertionError((Object)"Already built, builders are not reusable.");
        }
        synchronized (this.shellBuilder.lock()) {
            this.shells = this.shellBuilder.build(this.initializer, this.processedBindingData, this.stopwatch, this.errors);
            this.stopwatch.resetAndLog("Injector construction");
            this.initializeStatically();
        }
        this.injectDynamically();
        if (this.shellBuilder.getStage() == Stage.TOOL) {
            return new ToolStageInjector(this.primaryInjector());
        }
        return this.primaryInjector();
    }
    
    private void initializeStatically() {
        this.processedBindingData.initializeBindings();
        this.stopwatch.resetAndLog("Binding initialization");
        for (final InjectorShell shell : this.shells) {
            shell.getInjector().getBindingData().indexBindingsByType();
        }
        this.stopwatch.resetAndLog("Binding indexing");
        this.injectionRequestProcessor.process(this.shells);
        this.stopwatch.resetAndLog("Collecting injection requests");
        this.processedBindingData.runCreationListeners(this.errors);
        this.stopwatch.resetAndLog("Binding validation");
        this.injectionRequestProcessor.validate();
        this.stopwatch.resetAndLog("Static validation");
        this.initializer.validateOustandingInjections(this.errors);
        this.stopwatch.resetAndLog("Instance member validation");
        new LookupProcessor(this.errors).process(this.shells);
        for (final InjectorShell shell : this.shells) {
            ((DeferredLookups)shell.getInjector().lookups).initialize(this.errors);
        }
        this.stopwatch.resetAndLog("Provider verification");
        this.processedBindingData.initializeDelayedBindings();
        this.stopwatch.resetAndLog("Delayed Binding initialization");
        for (final InjectorShell shell : this.shells) {
            if (!shell.getElements().isEmpty()) {
                throw new AssertionError((Object)("Failed to execute " + shell.getElements()));
            }
        }
        this.errors.throwCreationExceptionIfErrorsExist();
    }
    
    private Injector primaryInjector() {
        return this.shells.get(0).getInjector();
    }
    
    private void injectDynamically() {
        this.injectionRequestProcessor.injectMembers();
        this.stopwatch.resetAndLog("Static member injection");
        this.initializer.injectAll(this.errors);
        this.stopwatch.resetAndLog("Instance injection");
        this.errors.throwCreationExceptionIfErrorsExist();
        if (this.shellBuilder.getStage() != Stage.TOOL) {
            for (final InjectorShell shell : this.shells) {
                this.loadEagerSingletons(shell.getInjector(), this.shellBuilder.getStage(), this.errors);
            }
            this.stopwatch.resetAndLog("Preloading singletons");
        }
        this.errors.throwCreationExceptionIfErrorsExist();
    }
    
    void loadEagerSingletons(final InjectorImpl injector, final Stage stage, final Errors errors) {
        final List<BindingImpl<?>> candidateBindings = new ArrayList<BindingImpl<?>>();
        final Collection<BindingImpl<?>> bindingsAtThisLevel = injector.getBindingData().getExplicitBindingsThisLevel().values();
        candidateBindings.addAll(bindingsAtThisLevel);
        synchronized (injector.getJitBindingData().lock()) {
            candidateBindings.addAll(injector.getJitBindingData().getJitBindings().values());
        }
        final InternalContext context = injector.enterContext();
        try {
            for (final BindingImpl<?> binding : candidateBindings) {
                if (this.isEagerSingleton(injector, binding, stage)) {
                    final Dependency<?> dependency = Dependency.get(binding.getKey());
                    try {
                        binding.getInternalFactory().get(context, dependency, false);
                    }
                    catch (final InternalProvisionException e) {
                        errors.withSource(dependency).merge(e);
                    }
                }
            }
        }
        finally {
            context.close();
        }
    }
    
    private boolean isEagerSingleton(final InjectorImpl injector, final BindingImpl<?> binding, final Stage stage) {
        if (binding.getScoping().isEagerSingleton(stage)) {
            return true;
        }
        if (binding instanceof LinkedBindingImpl) {
            final Key<?> linkedBinding = ((LinkedBindingImpl)binding).getLinkedKey();
            return binding.getScoping().isNoScope() && this.isEagerSingleton(injector, injector.getBinding(linkedBinding), stage);
        }
        return false;
    }
    
    static class ToolStageInjector implements Injector
    {
        private final Injector delegateInjector;
        
        ToolStageInjector(final Injector delegateInjector) {
            this.delegateInjector = delegateInjector;
        }
        
        @Override
        public void injectMembers(final Object o) {
            throw new UnsupportedOperationException("Injector.injectMembers(Object) is not supported in Stage.TOOL");
        }
        
        @Override
        public Map<Key<?>, Binding<?>> getBindings() {
            return this.delegateInjector.getBindings();
        }
        
        @Override
        public Map<Key<?>, Binding<?>> getAllBindings() {
            return this.delegateInjector.getAllBindings();
        }
        
        @Override
        public <T> Binding<T> getBinding(final Key<T> key) {
            return this.delegateInjector.getBinding(key);
        }
        
        @Override
        public <T> Binding<T> getBinding(final Class<T> type) {
            return this.delegateInjector.getBinding(type);
        }
        
        @Override
        public <T> Binding<T> getExistingBinding(final Key<T> key) {
            return this.delegateInjector.getExistingBinding(key);
        }
        
        @Override
        public <T> List<Binding<T>> findBindingsByType(final TypeLiteral<T> type) {
            return this.delegateInjector.findBindingsByType(type);
        }
        
        @Override
        public Injector getParent() {
            return this.delegateInjector.getParent();
        }
        
        @Override
        public Injector createChildInjector(final Iterable<? extends Module> modules) {
            return this.delegateInjector.createChildInjector(modules);
        }
        
        @Override
        public Injector createChildInjector(final Module... modules) {
            return this.delegateInjector.createChildInjector(modules);
        }
        
        @Override
        public Map<Class<? extends Annotation>, Scope> getScopeBindings() {
            return this.delegateInjector.getScopeBindings();
        }
        
        @Override
        public Set<TypeConverterBinding> getTypeConverterBindings() {
            return this.delegateInjector.getTypeConverterBindings();
        }
        
        @Override
        public List<Element> getElements() {
            return this.delegateInjector.getElements();
        }
        
        @Override
        public Map<TypeLiteral<?>, List<InjectionPoint>> getAllMembersInjectorInjectionPoints() {
            return this.delegateInjector.getAllMembersInjectorInjectionPoints();
        }
        
        @Override
        public <T> Provider<T> getProvider(final Key<T> key) {
            throw new UnsupportedOperationException("Injector.getProvider(Key<T>) is not supported in Stage.TOOL");
        }
        
        @Override
        public <T> Provider<T> getProvider(final Class<T> type) {
            throw new UnsupportedOperationException("Injector.getProvider(Class<T>) is not supported in Stage.TOOL");
        }
        
        @Override
        public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral) {
            throw new UnsupportedOperationException("Injector.getMembersInjector(TypeLiteral<T>) is not supported in Stage.TOOL");
        }
        
        @Override
        public <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
            throw new UnsupportedOperationException("Injector.getMembersInjector(Class<T>) is not supported in Stage.TOOL");
        }
        
        @Override
        public <T> T getInstance(final Key<T> key) {
            throw new UnsupportedOperationException("Injector.getInstance(Key<T>) is not supported in Stage.TOOL");
        }
        
        @Override
        public <T> T getInstance(final Class<T> type) {
            throw new UnsupportedOperationException("Injector.getInstance(Class<T>) is not supported in Stage.TOOL");
        }
    }
}
