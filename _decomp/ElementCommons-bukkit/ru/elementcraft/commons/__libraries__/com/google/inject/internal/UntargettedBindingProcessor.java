// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.UntargettedBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

class UntargettedBindingProcessor extends AbstractBindingProcessor
{
    UntargettedBindingProcessor(final Errors errors, final ProcessedBindingData processedBindingData) {
        super(errors, processedBindingData);
    }
    
    @Override
    public <T> Boolean visit(final Binding<T> binding) {
        return binding.acceptTargetVisitor((BindingTargetVisitor<? super T, Boolean>)new Processor<T, Boolean>((BindingImpl)binding) {
            @Override
            public Boolean visit(final UntargettedBinding<? extends T> untargetted) {
                this.prepareBinding();
                if (this.key.getAnnotationType() != null) {
                    UntargettedBindingProcessor.this.errors.missingImplementationWithHint(this.key, UntargettedBindingProcessor.this.injector);
                    UntargettedBindingProcessor.this.putBinding(UntargettedBindingProcessor.this.invalidBinding(UntargettedBindingProcessor.this.injector, this.key, this.source));
                    return true;
                }
                try {
                    final InjectorImpl injector = UntargettedBindingProcessor.this.injector;
                    final Key<T> key = this.key;
                    final Scoping scoping = this.scoping;
                    final Object source = this.source;
                    final Errors errors = UntargettedBindingProcessor.this.errors;
                    final boolean jitBinding = false;
                    final ProcessedBindingData processedBindingData = UntargettedBindingProcessor.this.processedBindingData;
                    Objects.requireNonNull(processedBindingData);
                    final BindingImpl<T> binding = injector.createUninitializedBinding((Key<T>)key, scoping, source, errors, jitBinding, processedBindingData::addCreationListener);
                    this.scheduleInitialization(binding);
                    UntargettedBindingProcessor.this.putBinding(binding);
                }
                catch (final ErrorsException e) {
                    UntargettedBindingProcessor.this.errors.merge(e.getErrors());
                    UntargettedBindingProcessor.this.putBinding(UntargettedBindingProcessor.this.invalidBinding(UntargettedBindingProcessor.this.injector, this.key, this.source));
                }
                return true;
            }
            
            @Override
            protected Boolean visitOther(final Binding<? extends T> binding) {
                return false;
            }
        });
    }
}
