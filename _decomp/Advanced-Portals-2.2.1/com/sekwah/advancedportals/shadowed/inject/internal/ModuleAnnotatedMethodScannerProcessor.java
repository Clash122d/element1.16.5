// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.ModuleAnnotatedMethodScannerBinding;

final class ModuleAnnotatedMethodScannerProcessor extends AbstractProcessor
{
    ModuleAnnotatedMethodScannerProcessor(final Errors errors) {
        super(errors);
    }
    
    @Override
    public Boolean visit(final ModuleAnnotatedMethodScannerBinding command) {
        this.injector.getBindingData().addScanner(command);
        return true;
    }
}
