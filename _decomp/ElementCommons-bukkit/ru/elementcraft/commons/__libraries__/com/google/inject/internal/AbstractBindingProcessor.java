// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.DefaultBindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

abstract class AbstractBindingProcessor extends AbstractProcessor
{
    private static final ImmutableSet<Class<?>> FORBIDDEN_TYPES;
    protected final ProcessedBindingData processedBindingData;
    
    AbstractBindingProcessor(final Errors errors, final ProcessedBindingData processedBindingData) {
        super(errors);
        this.processedBindingData = processedBindingData;
    }
    
    protected <T> UntargettedBindingImpl<T> invalidBinding(final InjectorImpl injector, final Key<T> key, final Object source) {
        return new UntargettedBindingImpl<T>(injector, key, source);
    }
    
    protected void putBinding(final BindingImpl<?> binding) {
        final Key<?> key = binding.getKey();
        final Class<?> rawType = key.getTypeLiteral().getRawType();
        if (AbstractBindingProcessor.FORBIDDEN_TYPES.contains(rawType)) {
            this.errors.cannotBindToGuiceType(rawType.getSimpleName());
            return;
        }
        final BindingImpl<?> original = this.injector.getExistingBinding(key);
        Label_0125: {
            if (original != null) {
                if (this.injector.getBindingData().getExplicitBinding(key) != null) {
                    try {
                        if (!isOkayDuplicate(original, binding, this.injector.getBindingData())) {
                            this.errors.bindingAlreadySet(binding, original);
                            return;
                        }
                        break Label_0125;
                    }
                    catch (final Throwable t) {
                        this.errors.errorCheckingDuplicateBinding(key, original.getSource(), t);
                        return;
                    }
                }
                this.errors.jitBindingAlreadySet(key);
                return;
            }
        }
        this.injector.getJitBindingData().banKeyInParent(key, this.injector.getBindingData(), binding.getSource());
        this.injector.getBindingData().putBinding(key, binding);
    }
    
    private static boolean isOkayDuplicate(BindingImpl<?> original, final BindingImpl<?> binding, final InjectorBindingData bindingData) {
        if (original instanceof ExposedBindingImpl) {
            final ExposedBindingImpl<?> exposed = (ExposedBindingImpl)original;
            final InjectorImpl exposedFrom = (InjectorImpl)exposed.getPrivateElements().getInjector();
            return exposedFrom == binding.getInjector();
        }
        original = bindingData.getExplicitBindingsThisLevel().get(binding.getKey());
        return original != null && original.equals(binding);
    }
    
    private <T> void validateKey(final Object source, final Key<T> key) {
        Annotations.checkForMisplacedScopeAnnotations(key.getTypeLiteral().getRawType(), source, this.errors);
    }
    
    static {
        FORBIDDEN_TYPES = ImmutableSet.of(AbstractModule.class, (Class<AbstractModule>)Binder.class, (Class<AbstractModule>)Binding.class, (Class<AbstractModule>)Injector.class, (Class<AbstractModule>)Key.class, (Class<AbstractModule>)MembersInjector.class, Module.class, Provider.class, Scope.class, Stage.class, TypeLiteral.class);
    }
    
    abstract class Processor<T, V> extends DefaultBindingTargetVisitor<T, V>
    {
        final Object source;
        final Key<T> key;
        final Class<? super T> rawType;
        Scoping scoping;
        
        Processor(final BindingImpl<T> binding) {
            this.source = binding.getSource();
            this.key = binding.getKey();
            this.rawType = this.key.getTypeLiteral().getRawType();
            this.scoping = binding.getScoping();
        }
        
        protected void prepareBinding() {
            AbstractBindingProcessor.this.validateKey(this.source, (Key<Object>)this.key);
            this.scoping = Scoping.makeInjectable(this.scoping, AbstractBindingProcessor.this.injector, AbstractBindingProcessor.this.errors);
        }
        
        protected void scheduleInitialization(final BindingImpl<?> binding) {
            AbstractBindingProcessor.this.processedBindingData.addUninitializedBinding(() -> this.initializeBinding(binding));
        }
        
        protected void scheduleDelayedInitialization(final BindingImpl<?> binding) {
            AbstractBindingProcessor.this.processedBindingData.addDelayedUninitializedBinding(() -> this.initializeBinding(binding));
        }
        
        private void initializeBinding(final BindingImpl<?> binding) {
            try {
                binding.getInjector().initializeBinding(binding, AbstractBindingProcessor.this.errors.withSource(this.source));
            }
            catch (final ErrorsException e) {
                AbstractBindingProcessor.this.errors.merge(e.getErrors());
            }
        }
    }
}
