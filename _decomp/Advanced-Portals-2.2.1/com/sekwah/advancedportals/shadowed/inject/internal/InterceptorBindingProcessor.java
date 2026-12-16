// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.InterceptorBinding;

final class InterceptorBindingProcessor extends AbstractProcessor
{
    InterceptorBindingProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final InterceptorBinding command) {
        if (InternalFlags.isBytecodeGenEnabled()) {
            this.injector.getBindingData().addMethodAspect(new MethodAspect(command.getClassMatcher(), command.getMethodMatcher(), command.getInterceptors()));
        }
        else {
            this.errors.aopDisabled(command);
        }
        return true;
    }
}
