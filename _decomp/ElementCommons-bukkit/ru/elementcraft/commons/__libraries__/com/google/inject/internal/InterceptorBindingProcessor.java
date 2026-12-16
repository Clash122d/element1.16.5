// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InterceptorBinding;

final class InterceptorBindingProcessor extends AbstractProcessor
{
    InterceptorBindingProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final InterceptorBinding command) {
        if (InternalFlags.isBytecodeGenEnabled()) {
            this.injector.getBindingData().addInterceptorBinding(command);
        }
        else {
            this.errors.aopDisabled(command);
        }
        return true;
    }
}
