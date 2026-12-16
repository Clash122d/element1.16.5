// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import com.extendedclip.deluxemenus.libs.asm.TypePath;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;
import com.extendedclip.deluxemenus.libs.asm.RecordComponentVisitor;

public class RecordComponentRemapper extends RecordComponentVisitor
{
    protected final Remapper remapper;
    
    public RecordComponentRemapper(final RecordComponentVisitor recordComponentVisitor, final Remapper remapper) {
        this(458752, recordComponentVisitor, remapper);
    }
    
    protected RecordComponentRemapper(final int api, final RecordComponentVisitor recordComponentVisitor, final Remapper remapper) {
        super(api, recordComponentVisitor);
        this.remapper = remapper;
    }
    
    @Override
    public AnnotationVisitor visitAnnotationExperimental(final String descriptor, final boolean visible) {
        final AnnotationVisitor annotationVisitor = super.visitAnnotationExperimental(this.remapper.mapDesc(descriptor), visible);
        return (annotationVisitor == null) ? null : this.createAnnotationRemapper(annotationVisitor);
    }
    
    @Override
    public AnnotationVisitor visitTypeAnnotationExperimental(final int typeRef, final TypePath typePath, final String descriptor, final boolean visible) {
        final AnnotationVisitor annotationVisitor = super.visitTypeAnnotationExperimental(typeRef, typePath, this.remapper.mapDesc(descriptor), visible);
        return (annotationVisitor == null) ? null : this.createAnnotationRemapper(annotationVisitor);
    }
    
    protected AnnotationVisitor createAnnotationRemapper(final AnnotationVisitor annotationVisitor) {
        return new AnnotationRemapper(this.api, annotationVisitor, this.remapper);
    }
}
