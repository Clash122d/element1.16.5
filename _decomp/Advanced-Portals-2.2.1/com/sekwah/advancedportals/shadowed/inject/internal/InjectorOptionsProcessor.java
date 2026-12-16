// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.Stage;
import com.sekwah.advancedportals.shadowed.inject.spi.RequireExactBindingAnnotationsOption;
import com.sekwah.advancedportals.shadowed.inject.spi.RequireAtInjectOnConstructorsOption;
import com.sekwah.advancedportals.shadowed.inject.spi.RequireExplicitBindingsOption;
import com.sekwah.advancedportals.shadowed.inject.spi.DisableCircularProxiesOption;

class InjectorOptionsProcessor extends AbstractProcessor
{
    private boolean disableCircularProxies;
    private boolean jitDisabled;
    private boolean atInjectRequired;
    private boolean exactBindingAnnotationsRequired;
    
    InjectorOptionsProcessor(final Errors errors) {
        super(errors);
        this.disableCircularProxies = false;
        this.jitDisabled = false;
        this.atInjectRequired = false;
        this.exactBindingAnnotationsRequired = false;
    }
    
    @Override
    public Boolean visit(final DisableCircularProxiesOption option) {
        this.disableCircularProxies = true;
        return true;
    }
    
    @Override
    public Boolean visit(final RequireExplicitBindingsOption option) {
        this.jitDisabled = true;
        return true;
    }
    
    @Override
    public Boolean visit(final RequireAtInjectOnConstructorsOption option) {
        this.atInjectRequired = true;
        return true;
    }
    
    @Override
    public Boolean visit(final RequireExactBindingAnnotationsOption option) {
        this.exactBindingAnnotationsRequired = true;
        return true;
    }
    
    InjectorImpl.InjectorOptions getOptions(final Stage stage, final InjectorImpl.InjectorOptions parentOptions) {
        Preconditions.checkNotNull(stage, (Object)"stage must be set");
        if (parentOptions == null) {
            return new InjectorImpl.InjectorOptions(stage, this.jitDisabled, this.disableCircularProxies, this.atInjectRequired, this.exactBindingAnnotationsRequired);
        }
        Preconditions.checkState(stage == parentOptions.stage, (Object)"child & parent stage don't match");
        return new InjectorImpl.InjectorOptions(stage, this.jitDisabled || parentOptions.jitDisabled, this.disableCircularProxies || parentOptions.disableCircularProxies, this.atInjectRequired || parentOptions.atInjectRequired, this.exactBindingAnnotationsRequired || parentOptions.exactBindingAnnotationsRequired);
    }
}
