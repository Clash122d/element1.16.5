// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ScopeBinding;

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
