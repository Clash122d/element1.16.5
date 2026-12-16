// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.transform;

import org.objectweb.asm.TypePath;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.AnnotationVisitor;
import net.sf.cglib.core.Constants;
import org.objectweb.asm.FieldVisitor;

public class FieldVisitorTee extends FieldVisitor
{
    private FieldVisitor fv1;
    private FieldVisitor fv2;
    
    public FieldVisitorTee(final FieldVisitor fv1, final FieldVisitor fv2) {
        super(Constants.ASM_API);
        this.fv1 = fv1;
        this.fv2 = fv2;
    }
    
    public AnnotationVisitor visitAnnotation(final String desc, final boolean visible) {
        return AnnotationVisitorTee.getInstance(this.fv1.visitAnnotation(desc, visible), this.fv2.visitAnnotation(desc, visible));
    }
    
    public void visitAttribute(final Attribute attr) {
        this.fv1.visitAttribute(attr);
        this.fv2.visitAttribute(attr);
    }
    
    public void visitEnd() {
        this.fv1.visitEnd();
        this.fv2.visitEnd();
    }
    
    public AnnotationVisitor visitTypeAnnotation(final int typeRef, final TypePath typePath, final String desc, final boolean visible) {
        return AnnotationVisitorTee.getInstance(this.fv1.visitTypeAnnotation(typeRef, typePath, desc, visible), this.fv2.visitTypeAnnotation(typeRef, typePath, desc, visible));
    }
}
