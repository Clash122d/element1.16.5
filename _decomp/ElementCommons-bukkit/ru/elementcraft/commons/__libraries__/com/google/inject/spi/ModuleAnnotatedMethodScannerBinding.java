// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Errors;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;

public final class ModuleAnnotatedMethodScannerBinding implements Element
{
    private final Object source;
    private final ModuleAnnotatedMethodScanner scanner;
    
    public ModuleAnnotatedMethodScannerBinding(final Object source, final ModuleAnnotatedMethodScanner scanner) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.scanner = Preconditions.checkNotNull(scanner, (Object)"scanner");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public ModuleAnnotatedMethodScanner getScanner() {
        return this.scanner;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).scanModulesForAnnotatedMethods(this.scanner);
    }
    
    @Override
    public String toString() {
        return this.scanner + " which scans for " + this.scanner.annotationClasses() + " (bound at " + Errors.convert(this.source) + ")";
    }
}
