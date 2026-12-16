// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.ProvisionListenerBinding;
import com.sekwah.advancedportals.shadowed.inject.spi.TypeListenerBinding;

final class ListenerBindingProcessor extends AbstractProcessor
{
    ListenerBindingProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final TypeListenerBinding binding) {
        this.injector.getBindingData().addTypeListener(binding);
        return true;
    }
    
    @Override
    public Boolean visit(final ProvisionListenerBinding binding) {
        this.injector.getBindingData().addProvisionListener(binding);
        return true;
    }
}
