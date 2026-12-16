// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.BindingTargetVisitor;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.inject.spi.UntargettedBinding;
import com.sekwah.advancedportals.shadowed.inject.Binding;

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
                    final BindingImpl<T> binding = UntargettedBindingProcessor.this.injector.createUninitializedBinding((Key<T>)this.key, this.scoping, this.source, UntargettedBindingProcessor.this.errors, false);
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
