// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.AnnotationVisitor;

public class CheckAnnotationAdapter extends AnnotationVisitor
{
    private final boolean useNamedValue;
    private boolean visitEndCalled;
    
    public CheckAnnotationAdapter(final AnnotationVisitor annotationVisitor) {
        this(annotationVisitor, true);
    }
    
    CheckAnnotationAdapter(final AnnotationVisitor annotationVisitor, final boolean useNamedValues) {
        super(458752, annotationVisitor);
        this.useNamedValue = useNamedValues;
    }
    
    @Override
    public void visit(final String name, final Object value) {
        this.checkVisitEndNotCalled();
        this.checkName(name);
        if (!(value instanceof Byte) && !(value instanceof Boolean) && !(value instanceof Character) && !(value instanceof Short) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof String) && !(value instanceof Type) && !(value instanceof byte[]) && !(value instanceof boolean[]) && !(value instanceof char[]) && !(value instanceof short[]) && !(value instanceof int[]) && !(value instanceof long[]) && !(value instanceof float[]) && !(value instanceof double[])) {
            throw new IllegalArgumentException("Invalid annotation value");
        }
        if (value instanceof Type && ((Type)value).getSort() == 11) {
            throw new IllegalArgumentException("Invalid annotation value");
        }
        super.visit(name, value);
    }
    
    @Override
    public void visitEnum(final String name, final String descriptor, final String value) {
        this.checkVisitEndNotCalled();
        this.checkName(name);
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        if (value == null) {
            throw new IllegalArgumentException("Invalid enum value");
        }
        super.visitEnum(name, descriptor, value);
    }
    
    @Override
    public AnnotationVisitor visitAnnotation(final String name, final String descriptor) {
        this.checkVisitEndNotCalled();
        this.checkName(name);
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(name, descriptor));
    }
    
    @Override
    public AnnotationVisitor visitArray(final String name) {
        this.checkVisitEndNotCalled();
        this.checkName(name);
        return new CheckAnnotationAdapter(super.visitArray(name), false);
    }
    
    @Override
    public void visitEnd() {
        this.checkVisitEndNotCalled();
        this.visitEndCalled = true;
        super.visitEnd();
    }
    
    private void checkName(final String name) {
        if (this.useNamedValue && name == null) {
            throw new IllegalArgumentException("Annotation value name must not be null");
        }
    }
    
    private void checkVisitEndNotCalled() {
        if (this.visitEndCalled) {
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        }
    }
}
