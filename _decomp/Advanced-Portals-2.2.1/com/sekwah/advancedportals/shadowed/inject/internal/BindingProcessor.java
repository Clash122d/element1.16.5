// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.inject.spi.PrivateElements;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.ConvertedConstantBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.ExposedBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.UntargettedBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.LinkedKeyBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderKeyBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.spi.InstanceBinding;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.ConstructorBinding;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.spi.ProviderInstanceBinding;
import com.sekwah.advancedportals.shadowed.inject.Binding;

final class BindingProcessor extends AbstractBindingProcessor
{
    private final Initializer initializer;
    
    BindingProcessor(final Errors errors, final Initializer initializer, final ProcessedBindingData processedBindingData) {
        super(errors, processedBindingData);
        this.initializer = initializer;
    }
    
    @Override
    public <T> Boolean visit(final Binding<T> command) {
        final Class<?> rawType = command.getKey().getTypeLiteral().getRawType();
        if (Void.class.equals(rawType)) {
            if (command instanceof ProviderInstanceBinding && ((ProviderInstanceBinding)command).getUserSuppliedProvider() instanceof ProviderMethod) {
                this.errors.voidProviderMethod();
            }
            else {
                this.errors.missingConstantValues();
            }
            return true;
        }
        if (rawType == Provider.class) {
            this.errors.bindingToProvider();
            return true;
        }
        return command.acceptTargetVisitor((BindingTargetVisitor<? super T, Boolean>)new Processor<T, Boolean>((BindingImpl)command) {
            @Override
            public Boolean visit(final ConstructorBinding<? extends T> binding) {
                this.prepareBinding();
                try {
                    final ConstructorBindingImpl<T> onInjector = ConstructorBindingImpl.create(BindingProcessor.this.injector, (Key<T>)this.key, binding.getConstructor(), this.source, this.scoping, BindingProcessor.this.errors, false, false);
                    this.scheduleInitialization(onInjector);
                    BindingProcessor.this.putBinding(onInjector);
                }
                catch (final ErrorsException e) {
                    BindingProcessor.this.errors.merge(e.getErrors());
                    BindingProcessor.this.putBinding(BindingProcessor.this.invalidBinding(BindingProcessor.this.injector, this.key, this.source));
                }
                return true;
            }
            
            @Override
            public Boolean visit(final InstanceBinding<? extends T> binding) {
                this.prepareBinding();
                final Set<InjectionPoint> injectionPoints = binding.getInjectionPoints();
                final T instance = (T)binding.getInstance();
                final Initializable<T> ref = BindingProcessor.this.initializer.requestInjection(BindingProcessor.this.injector, instance, (Binding<T>)binding, this.source, injectionPoints);
                final ConstantFactory<? extends T> factory = (ConstantFactory<? extends T>)new ConstantFactory<T>((Initializable<? extends T>)ref);
                final InternalFactory<? extends T> scopedFactory = (InternalFactory<? extends T>)Scoping.scope(this.key, BindingProcessor.this.injector, (InternalFactory<? extends T>)factory, this.source, this.scoping);
                BindingProcessor.this.putBinding(new InstanceBindingImpl<Object>(BindingProcessor.this.injector, this.key, this.source, scopedFactory, injectionPoints, instance));
                return true;
            }
            
            @Override
            public Boolean visit(final ProviderInstanceBinding<? extends T> binding) {
                this.prepareBinding();
                final com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T> provider = binding.getUserSuppliedProvider();
                if (provider instanceof InternalProviderInstanceBindingImpl.Factory) {
                    final InternalProviderInstanceBindingImpl.Factory<T> asProviderMethod = (InternalProviderInstanceBindingImpl.Factory)provider;
                    return this.visitInternalProviderInstanceBindingFactory(asProviderMethod);
                }
                final Set<InjectionPoint> injectionPoints = binding.getInjectionPoints();
                final Initializable<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>> initializable = BindingProcessor.this.initializer.requestInjection(BindingProcessor.this.injector, (com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>)provider, (Binding<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>>)null, this.source, injectionPoints);
                final InternalFactory<T> factory = new InternalFactoryToInitializableAdapter<T>(initializable, this.source, (ProvisionListenerStackCallback<T>)BindingProcessor.this.injector.provisionListenerStore.get(binding));
                final InternalFactory<? extends T> scopedFactory = (InternalFactory<? extends T>)Scoping.scope(this.key, BindingProcessor.this.injector, (InternalFactory<? extends T>)factory, this.source, this.scoping);
                BindingProcessor.this.putBinding(new ProviderInstanceBindingImpl<Object>(BindingProcessor.this.injector, this.key, this.source, scopedFactory, this.scoping, provider, injectionPoints));
                return true;
            }
            
            @Override
            public Boolean visit(final ProviderKeyBinding<? extends T> binding) {
                this.prepareBinding();
                final Key<? extends com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T>> providerKey = binding.getProviderKey();
                final BoundProviderFactory<T> boundProviderFactory = new BoundProviderFactory<T>(BindingProcessor.this.injector, providerKey, this.source, (ProvisionListenerStackCallback<T>)BindingProcessor.this.injector.provisionListenerStore.get(binding));
                BindingProcessor.this.processedBindingData.addCreationListener(boundProviderFactory);
                final InternalFactory<? extends T> scopedFactory = (InternalFactory<? extends T>)Scoping.scope(this.key, BindingProcessor.this.injector, (InternalFactory<? extends T>)boundProviderFactory, this.source, this.scoping);
                BindingProcessor.this.putBinding(new LinkedProviderBindingImpl<Object>(BindingProcessor.this.injector, this.key, this.source, scopedFactory, this.scoping, providerKey));
                return true;
            }
            
            @Override
            public Boolean visit(final LinkedKeyBinding<? extends T> binding) {
                this.prepareBinding();
                final Key<? extends T> linkedKey = binding.getLinkedKey();
                if (this.key.equals(linkedKey)) {
                    BindingProcessor.this.errors.recursiveBinding(this.key, linkedKey);
                }
                final FactoryProxy<T> factory = new FactoryProxy<T>(BindingProcessor.this.injector, (Key<T>)this.key, linkedKey, this.source);
                BindingProcessor.this.processedBindingData.addCreationListener(factory);
                final InternalFactory<? extends T> scopedFactory = (InternalFactory<? extends T>)Scoping.scope(this.key, BindingProcessor.this.injector, (InternalFactory<? extends T>)factory, this.source, this.scoping);
                BindingProcessor.this.putBinding(new LinkedBindingImpl<Object>(BindingProcessor.this.injector, this.key, this.source, scopedFactory, this.scoping, linkedKey));
                return true;
            }
            
            private Boolean visitInternalProviderInstanceBindingFactory(final InternalProviderInstanceBindingImpl.Factory<T> provider) {
                final InternalProviderInstanceBindingImpl<T> binding = new InternalProviderInstanceBindingImpl<T>(BindingProcessor.this.injector, (Key<T>)this.key, this.source, provider, (InternalFactory<? extends T>)Scoping.scope(this.key, BindingProcessor.this.injector, (InternalFactory<? extends T>)provider, this.source, this.scoping), this.scoping);
                switch (binding.getInitializationTiming()) {
                    case DELAYED: {
                        this.scheduleDelayedInitialization(binding);
                        break;
                    }
                    case EAGER: {
                        this.scheduleInitialization(binding);
                        break;
                    }
                    default: {
                        throw new AssertionError();
                    }
                }
                BindingProcessor.this.putBinding(binding);
                return true;
            }
            
            @Override
            public Boolean visit(final UntargettedBinding<? extends T> untargetted) {
                return false;
            }
            
            @Override
            public Boolean visit(final ExposedBinding<? extends T> binding) {
                throw new IllegalArgumentException("Cannot apply a non-module element");
            }
            
            @Override
            public Boolean visit(final ConvertedConstantBinding<? extends T> binding) {
                throw new IllegalArgumentException("Cannot apply a non-module element");
            }
            
            @Override
            public Boolean visit(final ProviderBinding<? extends T> binding) {
                throw new IllegalArgumentException("Cannot apply a non-module element");
            }
            
            @Override
            protected Boolean visitOther(final Binding<? extends T> binding) {
                throw new IllegalStateException("BindingProcessor should override all visitations");
            }
        });
    }
    
    @Override
    public Boolean visit(final PrivateElements privateElements) {
        for (final Key<?> key : privateElements.getExposedKeys()) {
            this.bindExposed(privateElements, key);
        }
        return false;
    }
    
    private <T> void bindExposed(final PrivateElements privateElements, final Key<T> key) {
        final ExposedKeyFactory<T> exposedKeyFactory = new ExposedKeyFactory<T>(key, privateElements);
        this.processedBindingData.addCreationListener(exposedKeyFactory);
        this.putBinding(new ExposedBindingImpl<Object>(this.injector, privateElements.getExposedSource(key), key, exposedKeyFactory, privateElements));
    }
}
