// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.lang.annotation.Annotation;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Scope;
import com.sekwah.advancedportals.shadowed.inject.spi.ScopeBinding;

final class ScopeBindingProcessor extends AbstractProcessor
{
    ScopeBindingProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final ScopeBinding command) {
        final Scope scope = Preconditions.checkNotNull(command.getScope(), (Object)"scope");
        final Class<? extends Annotation> annotationType = Preconditions.checkNotNull(command.getAnnotationType(), (Object)"annotation type");
        if (!Annotations.isScopeAnnotation(annotationType)) {
            this.errors.missingScopeAnnotation(annotationType);
        }
        if (!Annotations.isRetainedAtRuntime(annotationType)) {
            this.errors.missingRuntimeRetention(annotationType);
        }
        final ScopeBinding existing = this.injector.getBindingData().getScopeBinding(annotationType);
        if (existing != null) {
            if (!scope.equals(existing.getScope())) {
                this.errors.duplicateScopes(existing, annotationType, scope);
            }
        }
        else {
            this.injector.getBindingData().putScopeBinding(annotationType, command);
        }
        return true;
    }
}
