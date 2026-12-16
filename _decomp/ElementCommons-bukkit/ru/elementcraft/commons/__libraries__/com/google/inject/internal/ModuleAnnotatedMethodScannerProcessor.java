// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScannerBinding;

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
