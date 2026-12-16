// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;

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
        final String value = String.valueOf(this.scanner);
        final String value2 = String.valueOf(this.scanner.annotationClasses());
        final String value3 = String.valueOf(Errors.convert(this.source));
        return new StringBuilder(29 + String.valueOf(value).length() + String.valueOf(value2).length() + String.valueOf(value3).length()).append(value).append(" which scans for ").append(value2).append(" (bound at ").append(value3).append(")").toString();
    }
}
