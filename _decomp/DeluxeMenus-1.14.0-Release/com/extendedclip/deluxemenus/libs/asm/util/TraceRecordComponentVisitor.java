// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.Attribute;
import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;

@Deprecated
public final class TraceRecordComponentVisitor extends RecordComponentVisitor
{
    @Deprecated
    public final Printer printerExperimental;
    
    @Deprecated
    public TraceRecordComponentVisitor(final Printer printer) {
        this(null, printer);
    }
    
    @Deprecated
    public TraceRecordComponentVisitor(final RecordComponentVisitor recordComponentVisitor, final Printer printer) {
        super(17301504, recordComponentVisitor);
        this.printerExperimental = printer;
    }
    
    @Override
    public AnnotationVisitor visitAnnotationExperimental(final String descriptor, final boolean visible) {
        final Printer annotationPrinter = this.printerExperimental.visitRecordComponentAnnotationExperimental(descriptor, visible);
        return new TraceAnnotationVisitor(super.visitAnnotationExperimental(descriptor, visible), annotationPrinter);
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        final Printer annotationPrinter = this.printerExperimental.visitRecordComponentTypeAnnotationExperimental(typeRef, typePath, descriptor, visible);
        return new TraceAnnotationVisitor(super.visitTypeAnnotationExperimental(typeRef, typePath, descriptor, visible), annotationPrinter);
    }
    
    @Override
    public void visitAttributeExperimental(final Attribute attribute) {
        this.printerExperimental.visitRecordComponentAttributeExperimental(attribute);
        super.visitAttributeExperimental(attribute);
    }
    
    @Override
    public void visitEndExperimental() {
        this.printerExperimental.visitRecordComponentEndExperimental();
        super.visitEndExperimental();
    }
}
