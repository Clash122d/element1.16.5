// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;

public final class TraceAnnotationVisitor extends AnnotationVisitor
{
    private final Printer printer;
    
    public TraceAnnotationVisitor(final Printer printer) {
        this(null, printer);
    }
    
    public TraceAnnotationVisitor(final AnnotationVisitor annotationVisitor, final Printer printer) {
        super(458752, annotationVisitor);
        this.printer = printer;
    }
    
    @Override
    public void visit(final String name, final Object value) {
        this.printer.visit(name, value);
        super.visit(name, value);
    }
    
    @Override
    public void visitEnum(final String name, final String descriptor, final String value) {
        this.printer.visitEnum(name, descriptor, value);
        super.visitEnum(name, descriptor, value);
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String name, final String descriptor) {
        final Printer annotationPrinter = this.printer.visitAnnotation(name, descriptor);
        return new TraceAnnotationVisitor(super.visitAnnotation(name, descriptor), annotationPrinter);
    }
    
    @Override
    public AnnotationVisitor visitArray(final String name) {
        final Printer arrayPrinter = this.printer.visitArray(name);
        return new TraceAnnotationVisitor(super.visitArray(name), arrayPrinter);
    }
    
    @Override
    public void visitEnd() {
        this.printer.visitAnnotationEnd();
        super.visitEnd();
    }
}
